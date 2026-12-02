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
public final class sz8 extends e implements kr7 {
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
    public ub9 b;
    public boolean b0;
    public qz8 c;
    public boolean c0;
    public AnimatorSet d;
    public final atb e;
    public final long f;
    public final long h;
    public final boolean n;
    public boolean r;
    public rz8 s;
    public g92 w;
    public int x;
    public int y;

    public sz8(Bundle bundle, atb atbVar) {
        super(bundle);
        this.e = atbVar;
        this.f = bundle.getLong("dialog_id");
        this.h = bundle.getLong("topic_id");
        this.n = bundle.getBoolean("exception", false);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(etb.U7));
        hashSet.add(Integer.valueOf(etb.T7));
        hashSet.add(Integer.valueOf(etb.S7));
        hashSet.add(Integer.valueOf(etb.R7));
        hashSet.add(Integer.valueOf(etb.Q7));
        hashSet.add(Integer.valueOf(etb.P7));
        hashSet.add(Integer.valueOf(etb.O7));
        hashSet.add(Integer.valueOf(etb.J7));
        hashSet.add(Integer.valueOf(etb.G6));
        hashSet.add(Integer.valueOf(etb.z6));
        hashSet.add(Integer.valueOf(etb.h7));
        hashSet.add(Integer.valueOf(etb.g7));
        hashSet.add(Integer.valueOf(etb.B6));
        hashSet.add(Integer.valueOf(etb.I6));
        hashSet.add(Integer.valueOf(etb.L6));
        hashSet.add(Integer.valueOf(etb.d7));
        hashSet.add(Integer.valueOf(etb.i6));
        hashSet.add(Integer.valueOf(etb.t8));
        hashSet.add(Integer.valueOf(etb.A8));
        hashSet.add(Integer.valueOf(etb.s8));
        hashSet.add(Integer.valueOf(etb.d6));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        long j = this.f;
        long j2 = this.h;
        String p = pt7.p(j, j2, false);
        this.simpleActionBar.setActionBarMenuOnItemClick(new pz8(this, p));
        atb atbVar = this.e;
        g92 g92Var = new g92(context, null, false, atbVar);
        this.w = g92Var;
        g92Var.setOccupyStatusBar(!gl.P1());
        if (j < 0) {
            if (j2 != 0) {
                TLRPC.TL_forumTopic f = getMessagesController().h4.f(-j, j2);
                qq4.q(this.w.getAvatarImageView(), f, false, true, atbVar);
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
        lqa lqaVar = this.simpleActionBar;
        if (this.n) {
            lqaVar.setSubtitle(ue6.M0(2131747609, null));
            this.simpleActionBar.C(1, ue6.M0(2131745661, null), null, null);
        } else {
            lqaVar.setSubtitle(ue6.M0(2131751641, null));
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ub9 ub9Var = new ub9(context, null);
        this.b = ub9Var;
        ub9Var.x1();
        this.b.setSectionsDrawBackground(true);
        frameLayout.addView(this.b, vxe.c(-1.0f, -1));
        ub9 ub9Var2 = this.b;
        qz8 qz8Var = new qz8(this, context);
        this.c = qz8Var;
        ub9Var2.setAdapter(qz8Var);
        this.b.setItemAnimator(null);
        this.b.setLayoutAnimation(null);
        this.b.setLayoutManager(new yr((byte) 14));
        this.b.setOnItemClickListener(new hr((kr7) this, context, (Object) p, (byte) 3));
        this.a = frameLayout;
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == or7.f0) {
            try {
                this.c.f();
            } catch (Exception unused) {
            }
        }
    }

    @Override
    public final ub9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final atb getResourceProvider() {
        return this.e;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        fb2 fb2Var = new fb2(this, (byte) 7);
        arrayList.add(new eub(this.b, 0, new Class[]{bqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (dub) null, etb.M6));
        arrayList.add(new eub(this.b, 0, new Class[]{bqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (dub) null, etb.N6));
        arrayList.add(new eub(this.b, 0, new Class[]{zfc.class}, new String[]{"statusColor"}, (Drawable[]) null, fb2Var, etb.y6));
        arrayList.add(new eub(this.b, 0, new Class[]{zfc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, fb2Var, etb.n6));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void m0(String str) {
        this.c0 = true;
        SharedPreferences.Editor edit = fg7.s1(this.currentAccount).X3.edit();
        SharedPreferences.Editor putBoolean = edit.putBoolean("custom_" + str, false);
        putBoolean.remove("notify2_" + str).apply();
        finishFragment();
        rz8 rz8Var = this.s;
        if (rz8Var != null) {
            rz8Var.m();
        }
    }

    public final void n0(int i, int i2, String str) {
        SharedPreferences.Editor edit = fg7.s1(this.currentAccount).X3.edit();
        SharedPreferences.Editor putInt = edit.putInt("smart_max_count_" + str, i);
        putInt.putInt("smart_delay_" + str, i2).apply();
        qz8 qz8Var = this.c;
        if (qz8Var != null) {
            qz8Var.g(this.J);
        }
    }

    public final void o0(Context context, String str, View view, int i) {
        String str2;
        int w0;
        int w02;
        int w03;
        int w04;
        int w05;
        String str3;
        if (view.isEnabled()) {
            int i2 = this.Y;
            atb atbVar = this.e;
            Parcelable parcelable = null;
            if (i == i2) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, atbVar, context);
                String M0 = ue6.M0(2131745816, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = ue6.M0(2131745817, null);
                alertDialog$Builder.j(ue6.M0(2131745832, null), new nz8(this, str));
                alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                showDialog(hdVar);
                TextView textView = (TextView) hdVar.c(-1);
                if (textView != null) {
                    cub.X(textView, etb.q7, null);
                }
            } else if (i == this.H) {
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", this.f);
                bundle.putLong("topic_id", this.h);
                presentFragment(new iu7(bundle, atbVar));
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
                    public final sz8 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r2;
                        sz8 sz8Var = this.b;
                        switch (b) {
                            case 0:
                                qz8 qz8Var = sz8Var.c;
                                if (qz8Var != null) {
                                    qz8Var.g(sz8Var.I);
                                    return;
                                }
                                return;
                            case 1:
                                qz8 qz8Var2 = sz8Var.c;
                                if (qz8Var2 != null) {
                                    qz8Var2.g(sz8Var.T);
                                    return;
                                }
                                return;
                            case 2:
                                qz8 qz8Var3 = sz8Var.c;
                                if (qz8Var3 != null) {
                                    qz8Var3.g(sz8Var.K);
                                    return;
                                }
                                return;
                            default:
                                qz8 qz8Var4 = sz8Var.c;
                                if (qz8Var4 != null) {
                                    qz8Var4.g(sz8Var.W);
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
                    bqb bqbVar = (bqb) view;
                    boolean z = !bqbVar.e.h;
                    this.r = z;
                    bqbVar.setChecked(z);
                    int childCount = this.b.getChildCount();
                    ArrayList arrayList = new ArrayList();
                    for (int i4 = 0; i4 < childCount; i4++) {
                        eb9 eb9Var = (eb9) this.b.U(this.b.getChildAt(i4));
                        int i5 = eb9Var.f;
                        View view2 = eb9Var.a;
                        int b = eb9Var.b();
                        if (b != this.F && b != this.Y) {
                            if (i5 != 0) {
                                if (i5 != 1) {
                                    if (i5 != 2) {
                                        if (i5 != 3) {
                                            if (i5 != 4) {
                                                if (i5 == 7 && b == this.G) {
                                                    ((bqb) view2).e(arrayList, this.r);
                                                }
                                            } else {
                                                ((a79) view2).b(arrayList, this.r);
                                            }
                                        } else {
                                            ((dqb) view2).a(arrayList, this.r);
                                        }
                                    } else {
                                        ((nqb) view2).c(arrayList, this.r);
                                    }
                                } else {
                                    ((vrb) view2).a(arrayList, this.r);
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
                        this.d.addListener(new ua8(this, (byte) 24));
                        this.d.setDuration(150L);
                        this.d.start();
                    }
                } else if (i == this.G) {
                    bqb bqbVar2 = (bqb) view;
                    Switch r3 = bqbVar2.e;
                    fg7.s1(this.currentAccount).X3.edit().putBoolean(m00.i("content_preview_", str), !r3.h).apply();
                    bqbVar2.setChecked(!r3.h);
                } else if (i == this.T) {
                    showDialog(ij.V(getParentActivity(), this.f, this.h, m00.i("calls_vibrate_", str), new Runnable(this) {
                        public final sz8 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r2;
                            sz8 sz8Var = this.b;
                            switch (b2) {
                                case 0:
                                    qz8 qz8Var = sz8Var.c;
                                    if (qz8Var != null) {
                                        qz8Var.g(sz8Var.I);
                                        return;
                                    }
                                    return;
                                case 1:
                                    qz8 qz8Var2 = sz8Var.c;
                                    if (qz8Var2 != null) {
                                        qz8Var2.g(sz8Var.T);
                                        return;
                                    }
                                    return;
                                case 2:
                                    qz8 qz8Var3 = sz8Var.c;
                                    if (qz8Var3 != null) {
                                        qz8Var3.g(sz8Var.K);
                                        return;
                                    }
                                    return;
                                default:
                                    qz8 qz8Var4 = sz8Var.c;
                                    if (qz8Var4 != null) {
                                        qz8Var4.g(sz8Var.W);
                                        return;
                                    }
                                    return;
                            }
                        }
                    }, this.e));
                } else if (i == this.K) {
                    showDialog(ij.F(getParentActivity(), this.f, this.h, -1, new Runnable(this) {
                        public final sz8 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r2;
                            sz8 sz8Var = this.b;
                            switch (b2) {
                                case 0:
                                    qz8 qz8Var = sz8Var.c;
                                    if (qz8Var != null) {
                                        qz8Var.g(sz8Var.I);
                                        return;
                                    }
                                    return;
                                case 1:
                                    qz8 qz8Var2 = sz8Var.c;
                                    if (qz8Var2 != null) {
                                        qz8Var2.g(sz8Var.T);
                                        return;
                                    }
                                    return;
                                case 2:
                                    qz8 qz8Var3 = sz8Var.c;
                                    if (qz8Var3 != null) {
                                        qz8Var3.g(sz8Var.K);
                                        return;
                                    }
                                    return;
                                default:
                                    qz8 qz8Var4 = sz8Var.c;
                                    if (qz8Var4 != null) {
                                        qz8Var4.g(sz8Var.W);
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
                        nz8 nz8Var = new nz8(this, str);
                        Pattern pattern2 = ij.a;
                        if (parentActivity2 != null) {
                            int i6 = etb.j5;
                            if (atbVar != null) {
                                w0 = atbVar.g(i6);
                                w02 = atbVar.g(etb.h5);
                                atbVar.g(etb.Aj);
                                atbVar.g(etb.Ej);
                                atbVar.g(etb.E8);
                                atbVar.g(etb.G8);
                                atbVar.g(etb.i6);
                                w03 = atbVar.g(etb.Ji);
                                w04 = atbVar.g(etb.Fi);
                                w05 = atbVar.g(etb.Hi);
                            } else {
                                w0 = etb.w0(null, i6, false);
                                w02 = etb.w0(null, etb.h5, false);
                                etb.w0(null, etb.Aj, false);
                                etb.w0(null, etb.Ej, false);
                                etb.w0(null, etb.E8, false);
                                etb.w0(null, etb.G8, false);
                                etb.w0(null, etb.i6, false);
                                w03 = etb.w0(null, etb.Ji, false);
                                w04 = etb.w0(null, etb.Fi, false);
                                w05 = etb.w0(null, etb.Hi, false);
                            }
                            int i7 = w04;
                            int i8 = w05;
                            sed sedVar = new sed(parentActivity2, atbVar);
                            ((yx0) sedVar.a).u0 = false;
                            pu7 pu7Var = new pu7(parentActivity2, atbVar);
                            pu7Var.setMinValue(0);
                            pu7Var.setMaxValue(10);
                            pu7Var.setTextColor(w0);
                            pu7Var.setValue(i3 - 1);
                            pu7Var.setWrapSelectorWheel(false);
                            pu7Var.setFormatter(new e((byte) 28));
                            pu7 pu7Var2 = new pu7(parentActivity2, atbVar);
                            pu7Var2.setMinValue(0);
                            pu7Var2.setMaxValue(10);
                            pu7Var2.setTextColor(w0);
                            pu7Var2.setValue((g2 / 60) - 1);
                            pu7Var2.setWrapSelectorWheel(false);
                            pu7Var2.setFormatter(new e((byte) 29));
                            pu7 pu7Var3 = new pu7(parentActivity2, atbVar);
                            pu7Var3.setMinValue(0);
                            pu7Var3.setMaxValue(0);
                            pu7Var3.setTextColor(w0);
                            pu7Var3.setValue(0);
                            pu7Var3.setWrapSelectorWheel(false);
                            pu7Var3.setFormatter(new ag((byte) 0));
                            zh zhVar = new zh(parentActivity2, pu7Var, pu7Var2, pu7Var3, (byte) 5);
                            zhVar.setOrientation(1);
                            FrameLayout frameLayout = new FrameLayout(parentActivity2);
                            zhVar.addView(frameLayout, vxe.t(-1, -2, 51, 22, 0, 0, 4));
                            TextView textView2 = new TextView(parentActivity2);
                            textView2.setText(ue6.M0(2131747835, null));
                            textView2.setTextColor(w0);
                            et2.s(textView2, 1, 20.0f);
                            frameLayout.addView(textView2, vxe.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                            textView2.setOnTouchListener(new p8((byte) 5));
                            LinearLayout linearLayout = new LinearLayout(parentActivity2);
                            linearLayout.setOrientation(0);
                            linearLayout.setWeightSum(1.0f);
                            zhVar.addView(linearLayout, vxe.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                            wb wbVar = new wb(parentActivity2, (byte) 5);
                            linearLayout.addView(pu7Var, vxe.l(0.4f, 0, 270));
                            linearLayout.addView(pu7Var3, vxe.p(0, -2, 0.2f, 16));
                            linearLayout.addView(pu7Var2, vxe.l(0.4f, 0, 270));
                            wbVar.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
                            wbVar.setGravity(17);
                            wbVar.setTextColor(w03);
                            wbVar.setTextSize(1, 14.0f);
                            wbVar.setTypeface(gl.o());
                            int M = gl.M(8.0f);
                            wbVar.setBackgroundDrawable(etb.i0(M, M, M, M, i7, i8, i8));
                            wbVar.setText(ue6.M0(2131753851, null));
                            zhVar.addView(wbVar, vxe.t(-1, 48, 83, 16, 15, 16, 16));
                            ag agVar = new ag((byte) 18);
                            pu7Var.setOnValueChangedListener(agVar);
                            pu7Var2.setOnValueChangedListener(agVar);
                            wbVar.setOnClickListener(new bg(pu7Var, pu7Var2, nz8Var, sedVar, (byte) 0));
                            yx0 yx0Var = (yx0) sedVar.a;
                            yx0Var.N = zhVar;
                            yx0Var.show();
                            yx0Var.o0(w02);
                            yx0Var.H(w02);
                        }
                    }
                } else if (i == this.W) {
                    if (getParentActivity() != null) {
                        showDialog(ij.t(getParentActivity(), this.f, this.h, -1, new Runnable(this) {
                            public final sz8 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b2 = r2;
                                sz8 sz8Var = this.b;
                                switch (b2) {
                                    case 0:
                                        qz8 qz8Var = sz8Var.c;
                                        if (qz8Var != null) {
                                            qz8Var.g(sz8Var.I);
                                            return;
                                        }
                                        return;
                                    case 1:
                                        qz8 qz8Var2 = sz8Var.c;
                                        if (qz8Var2 != null) {
                                            qz8Var2.g(sz8Var.T);
                                            return;
                                        }
                                        return;
                                    case 2:
                                        qz8 qz8Var3 = sz8Var.c;
                                        if (qz8Var3 != null) {
                                            qz8Var3.g(sz8Var.K);
                                            return;
                                        }
                                        return;
                                    default:
                                        qz8 qz8Var4 = sz8Var.c;
                                        if (qz8Var4 != null) {
                                            qz8Var4.g(sz8Var.W);
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, this.e));
                    }
                } else if (i == this.N) {
                    fg7.s1(this.currentAccount).X3.edit().putInt("popup_" + str, 1).apply();
                    ((a79) view).a(true, true);
                    View findViewWithTag = this.b.findViewWithTag(2);
                    if (findViewWithTag != null) {
                        ((a79) findViewWithTag).a(false, true);
                    }
                } else if (i == this.O) {
                    fg7.s1(this.currentAccount).X3.edit().putInt("popup_" + str, 2).apply();
                    ((a79) view).a(true, true);
                    View findViewWithTag2 = this.b.findViewWithTag(1);
                    if (findViewWithTag2 != null) {
                        ((a79) findViewWithTag2).a(false, true);
                    }
                } else if (i == this.Q) {
                    bqb bqbVar3 = (bqb) view;
                    boolean z2 = bqbVar3.e.h;
                    boolean z3 = !z2;
                    bqbVar3.setChecked(z3);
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
                    str = ue6.M0(2131744995, null);
                } else {
                    str = ringtone.getTitle(getParentActivity());
                }
                ringtone.stop();
            }
            SharedPreferences.Editor edit = fg7.s1(this.currentAccount).X3.edit();
            String p = pt7.p(this.f, this.h, false);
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
            qz8 qz8Var = this.c;
            if (qz8Var != null) {
                if (i == 13) {
                    i3 = this.S;
                } else {
                    i3 = this.H;
                }
                qz8Var.g(i3);
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sz8.onFragmentCreate():boolean");
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (!this.c0) {
            String p = pt7.p(this.f, this.h, false);
            SharedPreferences.Editor edit = fg7.s1(this.currentAccount).X3.edit();
            edit.putBoolean("custom_" + p, true).apply();
        }
        or7.f(this.currentAccount).n(this, or7.f0);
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
            this.a.addView(this.w.e, vxe.e(42, 42, 53));
        }
        gl.w3(this.w.e, 0, ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() - gl.M(42.0f)) / 2) + this.mSystemInsets.b, gl.M(6.0f), 0);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
