package defpackage;

import android.animation.AnimatorSet;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.media.Ringtone;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.provider.Settings;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.regex.Pattern;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.Switch;
public final class oz8 extends e implements gr7 {
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public int V;
    public int W;
    public int X;
    public int Y;
    public int Z;
    public FrameLayout a;
    public int a0;
    public qb9 b;
    public boolean b0;
    public mz8 c;
    public boolean c0;
    public AnimatorSet d;
    public final vsb e;
    public final long f;
    public final long h;
    public final boolean n;
    public boolean r;
    public nz8 s;
    public g92 w;
    public int x;
    public int y;

    public oz8(Bundle bundle, vsb vsbVar) {
        super(bundle);
        this.e = vsbVar;
        this.f = bundle.getLong("dialog_id");
        this.h = bundle.getLong("topic_id");
        this.n = bundle.getBoolean("exception", false);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(zsb.U7));
        hashSet.add(Integer.valueOf(zsb.T7));
        hashSet.add(Integer.valueOf(zsb.S7));
        hashSet.add(Integer.valueOf(zsb.R7));
        hashSet.add(Integer.valueOf(zsb.Q7));
        hashSet.add(Integer.valueOf(zsb.P7));
        hashSet.add(Integer.valueOf(zsb.O7));
        hashSet.add(Integer.valueOf(zsb.J7));
        hashSet.add(Integer.valueOf(zsb.G6));
        hashSet.add(Integer.valueOf(zsb.z6));
        hashSet.add(Integer.valueOf(zsb.h7));
        hashSet.add(Integer.valueOf(zsb.g7));
        hashSet.add(Integer.valueOf(zsb.B6));
        hashSet.add(Integer.valueOf(zsb.I6));
        hashSet.add(Integer.valueOf(zsb.L6));
        hashSet.add(Integer.valueOf(zsb.d7));
        hashSet.add(Integer.valueOf(zsb.i6));
        hashSet.add(Integer.valueOf(zsb.t8));
        hashSet.add(Integer.valueOf(zsb.A8));
        hashSet.add(Integer.valueOf(zsb.s8));
        hashSet.add(Integer.valueOf(zsb.d6));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        long j = this.f;
        long j2 = this.h;
        String p = lt7.p(j, j2, false);
        this.simpleActionBar.setActionBarMenuOnItemClick(new lz8(this, p));
        vsb vsbVar = this.e;
        g92 g92Var = new g92(context, null, false, vsbVar);
        this.w = g92Var;
        g92Var.setOccupyStatusBar(!gl.P1());
        if (j < 0) {
            if (j2 != 0) {
                TLRPC.TL_forumTopic f = getMessagesController().h4.f(-j, j2);
                qq4.q(this.w.getAvatarImageView(), f, false, true, vsbVar);
                this.simpleActionBar.setTitle(f.title);
            } else {
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j));
                this.w.setChatAvatar(M0);
                this.simpleActionBar.setTitle(M0.title);
            }
        } else {
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j));
            if (X1 != null) {
                this.w.setUserAvatar(X1);
                this.simpleActionBar.setTitle(pw2.m(0, X1.first_name, X1.last_name));
            }
        }
        hqa hqaVar = this.simpleActionBar;
        if (this.n) {
            hqaVar.setSubtitle(ue6.M0(2131747614, null));
            this.simpleActionBar.C(1, ue6.M0(2131745666, null), null, null);
        } else {
            hqaVar.setSubtitle(ue6.M0(2131751641, null));
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        qb9 qb9Var = new qb9(context, null);
        this.b = qb9Var;
        qb9Var.x1();
        this.b.setSectionsDrawBackground(true);
        frameLayout.addView(this.b, rxe.c(-1.0f, -1));
        qb9 qb9Var2 = this.b;
        mz8 mz8Var = new mz8(this, context);
        this.c = mz8Var;
        qb9Var2.setAdapter(mz8Var);
        this.b.setItemAnimator(null);
        this.b.setLayoutAnimation(null);
        this.b.setLayoutManager(new yr((byte) 14));
        this.b.setOnItemClickListener(new hr((gr7) this, context, (Object) p, (byte) 3));
        this.a = frameLayout;
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == kr7.f0) {
            try {
                this.c.f();
            } catch (Exception unused) {
            }
        }
    }

    @Override
    public final qb9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final vsb getResourceProvider() {
        return this.e;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        fb2 fb2Var = new fb2(this, (byte) 7);
        arrayList.add(new ztb(this.b, 0, new Class[]{wpb.class}, new String[]{"checkBox"}, (Drawable[]) null, (ytb) null, zsb.M6));
        arrayList.add(new ztb(this.b, 0, new Class[]{wpb.class}, new String[]{"checkBox"}, (Drawable[]) null, (ytb) null, zsb.N6));
        arrayList.add(new ztb(this.b, 0, new Class[]{ufc.class}, new String[]{"statusColor"}, (Drawable[]) null, fb2Var, zsb.y6));
        arrayList.add(new ztb(this.b, 0, new Class[]{ufc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, fb2Var, zsb.n6));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void l0(String str) {
        this.c0 = true;
        SharedPreferences.Editor edit = fg7.s1(this.currentAccount).X3.edit();
        SharedPreferences.Editor putBoolean = edit.putBoolean("custom_" + str, false);
        putBoolean.remove("notify2_" + str).apply();
        finishFragment();
        nz8 nz8Var = this.s;
        if (nz8Var != null) {
            nz8Var.m();
        }
    }

    public final void m0(int i, int i2, String str) {
        SharedPreferences.Editor edit = fg7.s1(this.currentAccount).X3.edit();
        SharedPreferences.Editor putInt = edit.putInt("smart_max_count_" + str, i);
        putInt.putInt("smart_delay_" + str, i2).apply();
        mz8 mz8Var = this.c;
        if (mz8Var != null) {
            mz8Var.g(this.J);
        }
    }

    public final void n0(Context context, String str, View view, int i) {
        String str2;
        int w0;
        int w02;
        int w03;
        int w04;
        int w05;
        String str3;
        if (view.isEnabled()) {
            int i2 = this.Y;
            vsb vsbVar = this.e;
            Parcelable parcelable = null;
            if (i == i2) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, vsbVar, context);
                String M0 = ue6.M0(2131745821, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = ue6.M0(2131745822, null);
                alertDialog$Builder.j(ue6.M0(2131745837, null), new jz8(this, str));
                alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                showDialog(hdVar);
                TextView textView = (TextView) hdVar.c(-1);
                if (textView != null) {
                    xtb.X(textView, zsb.q7, null);
                }
            } else if (i == this.H) {
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", this.f);
                bundle.putLong("topic_id", this.h);
                presentFragment(new eu7(bundle, vsbVar));
            } else if (i == this.S) {
                try {
                    Intent intent = new Intent("android.intent.action.RINGTONE_PICKER");
                    intent.putExtra("android.intent.extra.ringtone.TYPE", 1);
                    intent.putExtra("android.intent.extra.ringtone.SHOW_DEFAULT", true);
                    intent.putExtra("android.intent.extra.ringtone.SHOW_SILENT", true);
                    intent.putExtra("android.intent.extra.ringtone.DEFAULT_URI", RingtoneManager.getDefaultUri(1));
                    SharedPreferences sharedPreferences = fg7.s1(this.currentAccount).X3;
                    Uri uri = Settings.System.DEFAULT_NOTIFICATION_URI;
                    if (uri != null) {
                        str2 = uri.getPath();
                    } else {
                        str2 = null;
                    }
                    String string = sharedPreferences.getString("ringtone_path_" + str, str2);
                    if (string != null && !string.equals("NoSound")) {
                        parcelable = string.equals(str2) ? uri : Uri.parse(string);
                    }
                    intent.putExtra("android.intent.extra.ringtone.EXISTING_URI", parcelable);
                    startActivityForResult(intent, 13);
                } catch (Exception e) {
                    zd4.g(e, true);
                }
            } else if (i == this.I) {
                Activity parentActivity = getParentActivity();
                Runnable runnable = new Runnable(this) {
                    public final oz8 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r2;
                        oz8 oz8Var = this.b;
                        switch (b) {
                            case 0:
                                mz8 mz8Var = oz8Var.c;
                                if (mz8Var != null) {
                                    mz8Var.g(oz8Var.I);
                                    return;
                                }
                                return;
                            case 1:
                                mz8 mz8Var2 = oz8Var.c;
                                if (mz8Var2 != null) {
                                    mz8Var2.g(oz8Var.T);
                                    return;
                                }
                                return;
                            case 2:
                                mz8 mz8Var3 = oz8Var.c;
                                if (mz8Var3 != null) {
                                    mz8Var3.g(oz8Var.K);
                                    return;
                                }
                                return;
                            default:
                                mz8 mz8Var4 = oz8Var.c;
                                if (mz8Var4 != null) {
                                    mz8Var4.g(oz8Var.W);
                                    return;
                                }
                                return;
                        }
                    }
                };
                Pattern pattern = ij.a;
                long j = this.f;
                if (j != 0) {
                    str3 = rw6.n(j, "vibrate_");
                } else {
                    str3 = "vibrate_messages";
                }
                showDialog(ij.V(parentActivity, j, this.h, str3, runnable, this.e));
            } else {
                int i3 = 2;
                if (i == this.F) {
                    wpb wpbVar = (wpb) view;
                    boolean z = !wpbVar.e.h;
                    this.r = z;
                    wpbVar.setChecked(z);
                    int childCount = this.b.getChildCount();
                    ArrayList arrayList = new ArrayList();
                    for (int i4 = 0; i4 < childCount; i4++) {
                        ab9 ab9Var = (ab9) this.b.U(this.b.getChildAt(i4));
                        int i5 = ab9Var.f;
                        View view2 = ab9Var.a;
                        int b = ab9Var.b();
                        if (b != this.F && b != this.Y) {
                            if (i5 != 0) {
                                if (i5 != 1) {
                                    if (i5 != 2) {
                                        if (i5 != 3) {
                                            if (i5 != 4) {
                                                if (i5 == 7 && b == this.G) {
                                                    ((wpb) view2).e(arrayList, this.r);
                                                }
                                            } else {
                                                ((v69) view2).b(arrayList, this.r);
                                            }
                                        } else {
                                            ((ypb) view2).a(arrayList, this.r);
                                        }
                                    } else {
                                        ((iqb) view2).c(arrayList, this.r);
                                    }
                                } else {
                                    ((qrb) view2).a(arrayList, this.r);
                                }
                            } else {
                                ((li5) view2).a(arrayList, this.r);
                            }
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        AnimatorSet animatorSet = this.d;
                        if (animatorSet != null) {
                            animatorSet.cancel();
                        }
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        this.d = animatorSet2;
                        animatorSet2.playTogether(arrayList);
                        this.d.addListener(new qa8(this, (byte) 24));
                        this.d.setDuration(150L);
                        this.d.start();
                    }
                } else if (i == this.G) {
                    wpb wpbVar2 = (wpb) view;
                    Switch r3 = wpbVar2.e;
                    fg7.s1(this.currentAccount).X3.edit().putBoolean(m00.i("content_preview_", str), !r3.h).apply();
                    wpbVar2.setChecked(!r3.h);
                } else if (i == this.T) {
                    showDialog(ij.V(getParentActivity(), this.f, this.h, m00.i("calls_vibrate_", str), new Runnable(this) {
                        public final oz8 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r2;
                            oz8 oz8Var = this.b;
                            switch (b2) {
                                case 0:
                                    mz8 mz8Var = oz8Var.c;
                                    if (mz8Var != null) {
                                        mz8Var.g(oz8Var.I);
                                        return;
                                    }
                                    return;
                                case 1:
                                    mz8 mz8Var2 = oz8Var.c;
                                    if (mz8Var2 != null) {
                                        mz8Var2.g(oz8Var.T);
                                        return;
                                    }
                                    return;
                                case 2:
                                    mz8 mz8Var3 = oz8Var.c;
                                    if (mz8Var3 != null) {
                                        mz8Var3.g(oz8Var.K);
                                        return;
                                    }
                                    return;
                                default:
                                    mz8 mz8Var4 = oz8Var.c;
                                    if (mz8Var4 != null) {
                                        mz8Var4.g(oz8Var.W);
                                        return;
                                    }
                                    return;
                            }
                        }
                    }, this.e));
                } else if (i == this.K) {
                    showDialog(ij.F(getParentActivity(), this.f, this.h, -1, new Runnable(this) {
                        public final oz8 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r2;
                            oz8 oz8Var = this.b;
                            switch (b2) {
                                case 0:
                                    mz8 mz8Var = oz8Var.c;
                                    if (mz8Var != null) {
                                        mz8Var.g(oz8Var.I);
                                        return;
                                    }
                                    return;
                                case 1:
                                    mz8 mz8Var2 = oz8Var.c;
                                    if (mz8Var2 != null) {
                                        mz8Var2.g(oz8Var.T);
                                        return;
                                    }
                                    return;
                                case 2:
                                    mz8 mz8Var3 = oz8Var.c;
                                    if (mz8Var3 != null) {
                                        mz8Var3.g(oz8Var.K);
                                        return;
                                    }
                                    return;
                                default:
                                    mz8 mz8Var4 = oz8Var.c;
                                    if (mz8Var4 != null) {
                                        mz8Var4.g(oz8Var.W);
                                        return;
                                    }
                                    return;
                            }
                        }
                    }, this.e));
                } else if (i == this.J) {
                    if (getParentActivity() != null) {
                        SharedPreferences sharedPreferences2 = fg7.s1(this.currentAccount).X3;
                        int g = rw6.g("smart_max_count_", str, sharedPreferences2, 2);
                        int g2 = rw6.g("smart_delay_", str, sharedPreferences2, 180);
                        if (g != 0) {
                            i3 = g;
                        }
                        Activity parentActivity2 = getParentActivity();
                        jz8 jz8Var = new jz8(this, str);
                        Pattern pattern2 = ij.a;
                        if (parentActivity2 != null) {
                            int i6 = zsb.j5;
                            if (vsbVar != null) {
                                w0 = vsbVar.g(i6);
                                w02 = vsbVar.g(zsb.h5);
                                vsbVar.g(zsb.Aj);
                                vsbVar.g(zsb.Ej);
                                vsbVar.g(zsb.E8);
                                vsbVar.g(zsb.G8);
                                vsbVar.g(zsb.i6);
                                w03 = vsbVar.g(zsb.Ji);
                                w04 = vsbVar.g(zsb.Fi);
                                w05 = vsbVar.g(zsb.Hi);
                            } else {
                                w0 = zsb.w0(null, i6, false);
                                w02 = zsb.w0(null, zsb.h5, false);
                                zsb.w0(null, zsb.Aj, false);
                                zsb.w0(null, zsb.Ej, false);
                                zsb.w0(null, zsb.E8, false);
                                zsb.w0(null, zsb.G8, false);
                                zsb.w0(null, zsb.i6, false);
                                w03 = zsb.w0(null, zsb.Ji, false);
                                w04 = zsb.w0(null, zsb.Fi, false);
                                w05 = zsb.w0(null, zsb.Hi, false);
                            }
                            int i7 = w04;
                            int i8 = w05;
                            oed oedVar = new oed(parentActivity2, vsbVar);
                            ((yx0) oedVar.a).u0 = false;
                            lu7 lu7Var = new lu7(parentActivity2, vsbVar);
                            lu7Var.setMinValue(0);
                            lu7Var.setMaxValue(10);
                            lu7Var.setTextColor(w0);
                            lu7Var.setValue(i3 - 1);
                            lu7Var.setWrapSelectorWheel(false);
                            lu7Var.setFormatter(new e((byte) 28));
                            lu7 lu7Var2 = new lu7(parentActivity2, vsbVar);
                            lu7Var2.setMinValue(0);
                            lu7Var2.setMaxValue(10);
                            lu7Var2.setTextColor(w0);
                            lu7Var2.setValue((g2 / 60) - 1);
                            lu7Var2.setWrapSelectorWheel(false);
                            lu7Var2.setFormatter(new e((byte) 29));
                            lu7 lu7Var3 = new lu7(parentActivity2, vsbVar);
                            lu7Var3.setMinValue(0);
                            lu7Var3.setMaxValue(0);
                            lu7Var3.setTextColor(w0);
                            lu7Var3.setValue(0);
                            lu7Var3.setWrapSelectorWheel(false);
                            lu7Var3.setFormatter(new ag((byte) 0));
                            zh zhVar = new zh(parentActivity2, lu7Var, lu7Var2, lu7Var3, (byte) 5);
                            zhVar.setOrientation(1);
                            FrameLayout frameLayout = new FrameLayout(parentActivity2);
                            zhVar.addView(frameLayout, rxe.t(-1, -2, 51, 22, 0, 0, 4));
                            TextView textView2 = new TextView(parentActivity2);
                            textView2.setText(ue6.M0(2131747840, null));
                            textView2.setTextColor(w0);
                            et2.s(textView2, 1, 20.0f);
                            frameLayout.addView(textView2, rxe.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                            textView2.setOnTouchListener(new p8((byte) 5));
                            LinearLayout linearLayout = new LinearLayout(parentActivity2);
                            linearLayout.setOrientation(0);
                            linearLayout.setWeightSum(1.0f);
                            zhVar.addView(linearLayout, rxe.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                            wb wbVar = new wb(parentActivity2, (byte) 5);
                            linearLayout.addView(lu7Var, rxe.l(0.4f, 0, 270));
                            linearLayout.addView(lu7Var3, rxe.p(0, -2, 0.2f, 16));
                            linearLayout.addView(lu7Var2, rxe.l(0.4f, 0, 270));
                            wbVar.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
                            wbVar.setGravity(17);
                            wbVar.setTextColor(w03);
                            wbVar.setTextSize(1, 14.0f);
                            wbVar.setTypeface(gl.o());
                            int M = gl.M(8.0f);
                            wbVar.setBackgroundDrawable(zsb.i0(M, M, M, M, i7, i8, i8));
                            wbVar.setText(ue6.M0(2131753851, null));
                            zhVar.addView(wbVar, rxe.t(-1, 48, 83, 16, 15, 16, 16));
                            ag agVar = new ag((byte) 18);
                            lu7Var.setOnValueChangedListener(agVar);
                            lu7Var2.setOnValueChangedListener(agVar);
                            wbVar.setOnClickListener(new bg(lu7Var, lu7Var2, jz8Var, oedVar, (byte) 0));
                            yx0 yx0Var = (yx0) oedVar.a;
                            yx0Var.N = zhVar;
                            yx0Var.show();
                            yx0Var.o0(w02);
                            yx0Var.H(w02);
                        }
                    }
                } else if (i == this.W) {
                    if (getParentActivity() != null) {
                        showDialog(ij.t(getParentActivity(), this.f, this.h, -1, new Runnable(this) {
                            public final oz8 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b2 = r2;
                                oz8 oz8Var = this.b;
                                switch (b2) {
                                    case 0:
                                        mz8 mz8Var = oz8Var.c;
                                        if (mz8Var != null) {
                                            mz8Var.g(oz8Var.I);
                                            return;
                                        }
                                        return;
                                    case 1:
                                        mz8 mz8Var2 = oz8Var.c;
                                        if (mz8Var2 != null) {
                                            mz8Var2.g(oz8Var.T);
                                            return;
                                        }
                                        return;
                                    case 2:
                                        mz8 mz8Var3 = oz8Var.c;
                                        if (mz8Var3 != null) {
                                            mz8Var3.g(oz8Var.K);
                                            return;
                                        }
                                        return;
                                    default:
                                        mz8 mz8Var4 = oz8Var.c;
                                        if (mz8Var4 != null) {
                                            mz8Var4.g(oz8Var.W);
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, this.e));
                    }
                } else if (i == this.N) {
                    fg7.s1(this.currentAccount).X3.edit().putInt("popup_" + str, 1).apply();
                    ((v69) view).a(true, true);
                    View findViewWithTag = this.b.findViewWithTag(2);
                    if (findViewWithTag != null) {
                        ((v69) findViewWithTag).a(false, true);
                    }
                } else if (i == this.O) {
                    fg7.s1(this.currentAccount).X3.edit().putInt("popup_" + str, 2).apply();
                    ((v69) view).a(true, true);
                    View findViewWithTag2 = this.b.findViewWithTag(1);
                    if (findViewWithTag2 != null) {
                        ((v69) findViewWithTag2).a(false, true);
                    }
                } else if (i == this.Q) {
                    wpb wpbVar3 = (wpb) view;
                    boolean z2 = wpbVar3.e.h;
                    boolean z3 = !z2;
                    wpbVar3.setChecked(z3);
                    SharedPreferences.Editor edit = fg7.s1(this.currentAccount).X3.edit();
                    if (this.b0 && !z2) {
                        edit.remove("stories_" + str);
                    } else {
                        edit.putBoolean("stories_" + str, z3);
                    }
                    edit.apply();
                    getNotificationsController().c0(this.f, this.h, true);
                }
            }
        }
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        int i3;
        Ringtone ringtone;
        if (i2 == -1 && intent != null) {
            Uri uri = (Uri) intent.getParcelableExtra("android.intent.extra.ringtone.PICKED_URI");
            String str = null;
            if (uri != null && (ringtone = RingtoneManager.getRingtone(a.b, uri)) != null) {
                if (i == 13) {
                    if (uri.equals(Settings.System.DEFAULT_RINGTONE_URI)) {
                        str = ue6.M0(2131751556, null);
                    } else {
                        str = ringtone.getTitle(getParentActivity());
                    }
                } else if (uri.equals(Settings.System.DEFAULT_NOTIFICATION_URI)) {
                    str = ue6.M0(2131745000, null);
                } else {
                    str = ringtone.getTitle(getParentActivity());
                }
                ringtone.stop();
            }
            SharedPreferences.Editor edit = fg7.s1(this.currentAccount).X3.edit();
            String p = lt7.p(this.f, this.h, false);
            if (i == 12) {
                if (str != null) {
                    edit.putString("sound_" + p, str);
                    edit.putString("sound_path_" + p, uri.toString());
                } else {
                    edit.putString("sound_" + p, "NoSound");
                    edit.putString("sound_path_" + p, "NoSound");
                }
                getNotificationsController().f(this.f, this.h);
            } else if (i == 13) {
                if (str != null) {
                    edit.putString("ringtone_" + p, str);
                    edit.putString("ringtone_path_" + p, uri.toString());
                } else {
                    edit.putString("ringtone_" + p, "NoSound");
                    edit.putString("ringtone_path_" + p, "NoSound");
                }
            }
            edit.apply();
            mz8 mz8Var = this.c;
            if (mz8Var != null) {
                if (i == 13) {
                    i3 = this.S;
                } else {
                    i3 = this.H;
                }
                mz8Var.g(i3);
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oz8.onFragmentCreate():boolean");
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (!this.c0) {
            String p = lt7.p(this.f, this.h, false);
            SharedPreferences.Editor edit = fg7.s1(this.currentAccount).X3.edit();
            edit.putBoolean("custom_" + p, true).apply();
        }
        kr7.f(this.currentAccount).n(this, kr7.f0);
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        super.onInsets(i, i2, i3, i4);
        gl.w3(this.w.e, 0, ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() - gl.M(42.0f)) / 2) + this.mSystemInsets.b, gl.M(6.0f), 0);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        gl.C2(this.w.e);
        if (!this.n) {
            this.a.addView(this.w.e, rxe.e(42, 42, 53));
        }
        gl.w3(this.w.e, 0, ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() - gl.M(42.0f)) / 2) + this.mSystemInsets.b, gl.M(6.0f), 0);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
