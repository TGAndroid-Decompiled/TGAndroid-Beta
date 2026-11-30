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
public final class oy8 extends e implements hq7 {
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
    public ra9 b;
    public boolean b0;
    public my8 c;
    public boolean c0;
    public AnimatorSet d;
    public final trb e;
    public final long f;
    public final long h;
    public final boolean n;
    public boolean r;
    public ny8 s;
    public m82 w;
    public int x;
    public int y;

    public oy8(Bundle bundle, trb trbVar) {
        super(bundle);
        this.e = trbVar;
        this.f = bundle.getLong("dialog_id");
        this.h = bundle.getLong("topic_id");
        this.n = bundle.getBoolean("exception", false);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xrb.U7));
        hashSet.add(Integer.valueOf(xrb.T7));
        hashSet.add(Integer.valueOf(xrb.S7));
        hashSet.add(Integer.valueOf(xrb.R7));
        hashSet.add(Integer.valueOf(xrb.Q7));
        hashSet.add(Integer.valueOf(xrb.P7));
        hashSet.add(Integer.valueOf(xrb.O7));
        hashSet.add(Integer.valueOf(xrb.J7));
        hashSet.add(Integer.valueOf(xrb.G6));
        hashSet.add(Integer.valueOf(xrb.z6));
        hashSet.add(Integer.valueOf(xrb.h7));
        hashSet.add(Integer.valueOf(xrb.g7));
        hashSet.add(Integer.valueOf(xrb.B6));
        hashSet.add(Integer.valueOf(xrb.I6));
        hashSet.add(Integer.valueOf(xrb.L6));
        hashSet.add(Integer.valueOf(xrb.d7));
        hashSet.add(Integer.valueOf(xrb.i6));
        hashSet.add(Integer.valueOf(xrb.t8));
        hashSet.add(Integer.valueOf(xrb.A8));
        hashSet.add(Integer.valueOf(xrb.s8));
        hashSet.add(Integer.valueOf(xrb.d6));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        long j = this.f;
        long j2 = this.h;
        String p = ls7.p(j, j2, false);
        this.simpleActionBar.setActionBarMenuOnItemClick(new ly8(this, p));
        trb trbVar = this.e;
        m82 m82Var = new m82(context, null, false, trbVar);
        this.w = m82Var;
        m82Var.setOccupyStatusBar(!hl.P1());
        if (j < 0) {
            if (j2 != 0) {
                TLRPC.TL_forumTopic f = getMessagesController().h4.f(-j, j2);
                up4.q(this.w.getAvatarImageView(), f, false, true, trbVar);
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
                this.simpleActionBar.setTitle(wv2.m(0, X1.first_name, X1.last_name));
            }
        }
        cpa cpaVar = this.simpleActionBar;
        if (this.n) {
            cpaVar.setSubtitle(xd6.M0(2131747614, null));
            this.simpleActionBar.t(xd6.M0(2131745666, null));
        } else {
            cpaVar.setSubtitle(xd6.M0(2131751641, null));
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ra9 ra9Var = new ra9(context, null);
        this.b = ra9Var;
        ra9Var.u1();
        this.b.setSectionsDrawBackground(true);
        frameLayout.addView(this.b, rwe.c(-1.0f, -1));
        ra9 ra9Var2 = this.b;
        my8 my8Var = new my8(this, context);
        this.c = my8Var;
        ra9Var2.setAdapter(my8Var);
        this.b.setItemAnimator(null);
        this.b.setLayoutAnimation(null);
        this.b.setLayoutManager(new zr((byte) 14));
        this.b.setOnItemClickListener(new ir((hq7) this, context, (Object) p, (byte) 3));
        this.a = frameLayout;
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.f0) {
            try {
                this.c.f();
            } catch (Exception unused) {
            }
        }
    }

    @Override
    public final ra9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final trb getResourceProvider() {
        return this.e;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        la2 la2Var = new la2(this, (byte) 7);
        arrayList.add(new xsb(this.b, 0, new Class[]{tob.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, xrb.M6));
        arrayList.add(new xsb(this.b, 0, new Class[]{tob.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, xrb.N6));
        arrayList.add(new xsb(this.b, 0, new Class[]{sec.class}, new String[]{"statusColor"}, (Drawable[]) null, la2Var, xrb.y6));
        arrayList.add(new xsb(this.b, 0, new Class[]{sec.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, la2Var, xrb.n6));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void l0(String str) {
        this.c0 = true;
        SharedPreferences.Editor edit = ef7.s1(this.currentAccount).X3.edit();
        SharedPreferences.Editor putBoolean = edit.putBoolean("custom_" + str, false);
        putBoolean.remove("notify2_" + str).apply();
        finishFragment();
        ny8 ny8Var = this.s;
        if (ny8Var != null) {
            ny8Var.j();
        }
    }

    public final void m0(int i, int i2, String str) {
        SharedPreferences.Editor edit = ef7.s1(this.currentAccount).X3.edit();
        SharedPreferences.Editor putInt = edit.putInt("smart_max_count_" + str, i);
        putInt.putInt("smart_delay_" + str, i2).apply();
        my8 my8Var = this.c;
        if (my8Var != null) {
            my8Var.g(this.J);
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
            trb trbVar = this.e;
            Parcelable parcelable = null;
            if (i == i2) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, trbVar, context);
                String M0 = xd6.M0(2131745821, null);
                id idVar = alertDialog$Builder.a;
                idVar.S = M0;
                idVar.U = xd6.M0(2131745822, null);
                alertDialog$Builder.j(xd6.M0(2131745837, null), new jy8(this, str));
                alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                showDialog(idVar);
                TextView textView = (TextView) idVar.c(-1);
                if (textView != null) {
                    vsb.X(textView, xrb.q7, null);
                }
            } else if (i == this.H) {
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", this.f);
                bundle.putLong("topic_id", this.h);
                presentFragment(new dt7(bundle, trbVar));
            } else if (i == this.S) {
                try {
                    Intent intent = new Intent("android.intent.action.RINGTONE_PICKER");
                    intent.putExtra("android.intent.extra.ringtone.TYPE", 1);
                    intent.putExtra("android.intent.extra.ringtone.SHOW_DEFAULT", true);
                    intent.putExtra("android.intent.extra.ringtone.SHOW_SILENT", true);
                    intent.putExtra("android.intent.extra.ringtone.DEFAULT_URI", RingtoneManager.getDefaultUri(1));
                    SharedPreferences sharedPreferences = ef7.s1(this.currentAccount).X3;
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
                    ed4.g(e, true);
                }
            } else if (i == this.I) {
                Activity parentActivity = getParentActivity();
                Runnable runnable = new Runnable(this) {
                    public final oy8 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r2;
                        oy8 oy8Var = this.b;
                        switch (b) {
                            case 0:
                                my8 my8Var = oy8Var.c;
                                if (my8Var != null) {
                                    my8Var.g(oy8Var.I);
                                    return;
                                }
                                return;
                            case 1:
                                my8 my8Var2 = oy8Var.c;
                                if (my8Var2 != null) {
                                    my8Var2.g(oy8Var.T);
                                    return;
                                }
                                return;
                            case 2:
                                my8 my8Var3 = oy8Var.c;
                                if (my8Var3 != null) {
                                    my8Var3.g(oy8Var.K);
                                    return;
                                }
                                return;
                            default:
                                my8 my8Var4 = oy8Var.c;
                                if (my8Var4 != null) {
                                    my8Var4.g(oy8Var.W);
                                    return;
                                }
                                return;
                        }
                    }
                };
                Pattern pattern = jj.a;
                long j = this.f;
                if (j != 0) {
                    str3 = uv6.n(j, "vibrate_");
                } else {
                    str3 = "vibrate_messages";
                }
                showDialog(jj.V(parentActivity, j, this.h, str3, runnable, this.e));
            } else {
                int i3 = 2;
                if (i == this.F) {
                    tob tobVar = (tob) view;
                    boolean z = !tobVar.e.h;
                    this.r = z;
                    tobVar.setChecked(z);
                    int childCount = this.b.getChildCount();
                    ArrayList arrayList = new ArrayList();
                    for (int i4 = 0; i4 < childCount; i4++) {
                        ba9 ba9Var = (ba9) this.b.U(this.b.getChildAt(i4));
                        int i5 = ba9Var.f;
                        View view2 = ba9Var.a;
                        int b = ba9Var.b();
                        if (b != this.F && b != this.Y) {
                            if (i5 != 0) {
                                if (i5 != 1) {
                                    if (i5 != 2) {
                                        if (i5 != 3) {
                                            if (i5 != 4) {
                                                if (i5 == 7 && b == this.G) {
                                                    ((tob) view2).e(arrayList, this.r);
                                                }
                                            } else {
                                                ((w59) view2).b(arrayList, this.r);
                                            }
                                        } else {
                                            ((vob) view2).a(arrayList, this.r);
                                        }
                                    } else {
                                        ((fpb) view2).c(arrayList, this.r);
                                    }
                                } else {
                                    ((oqb) view2).a(arrayList, this.r);
                                }
                            } else {
                                ((oh5) view2).a(arrayList, this.r);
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
                        this.d.addListener(new sb8(this, (byte) 22));
                        this.d.setDuration(150L);
                        this.d.start();
                    }
                } else if (i == this.G) {
                    tob tobVar2 = (tob) view;
                    Switch r3 = tobVar2.e;
                    ef7.s1(this.currentAccount).X3.edit().putBoolean(b00.i("content_preview_", str), !r3.h).apply();
                    tobVar2.setChecked(!r3.h);
                } else if (i == this.T) {
                    showDialog(jj.V(getParentActivity(), this.f, this.h, b00.i("calls_vibrate_", str), new Runnable(this) {
                        public final oy8 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r2;
                            oy8 oy8Var = this.b;
                            switch (b2) {
                                case 0:
                                    my8 my8Var = oy8Var.c;
                                    if (my8Var != null) {
                                        my8Var.g(oy8Var.I);
                                        return;
                                    }
                                    return;
                                case 1:
                                    my8 my8Var2 = oy8Var.c;
                                    if (my8Var2 != null) {
                                        my8Var2.g(oy8Var.T);
                                        return;
                                    }
                                    return;
                                case 2:
                                    my8 my8Var3 = oy8Var.c;
                                    if (my8Var3 != null) {
                                        my8Var3.g(oy8Var.K);
                                        return;
                                    }
                                    return;
                                default:
                                    my8 my8Var4 = oy8Var.c;
                                    if (my8Var4 != null) {
                                        my8Var4.g(oy8Var.W);
                                        return;
                                    }
                                    return;
                            }
                        }
                    }, this.e));
                } else if (i == this.K) {
                    showDialog(jj.F(getParentActivity(), this.f, this.h, -1, new Runnable(this) {
                        public final oy8 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r2;
                            oy8 oy8Var = this.b;
                            switch (b2) {
                                case 0:
                                    my8 my8Var = oy8Var.c;
                                    if (my8Var != null) {
                                        my8Var.g(oy8Var.I);
                                        return;
                                    }
                                    return;
                                case 1:
                                    my8 my8Var2 = oy8Var.c;
                                    if (my8Var2 != null) {
                                        my8Var2.g(oy8Var.T);
                                        return;
                                    }
                                    return;
                                case 2:
                                    my8 my8Var3 = oy8Var.c;
                                    if (my8Var3 != null) {
                                        my8Var3.g(oy8Var.K);
                                        return;
                                    }
                                    return;
                                default:
                                    my8 my8Var4 = oy8Var.c;
                                    if (my8Var4 != null) {
                                        my8Var4.g(oy8Var.W);
                                        return;
                                    }
                                    return;
                            }
                        }
                    }, this.e));
                } else if (i == this.J) {
                    if (getParentActivity() != null) {
                        SharedPreferences sharedPreferences2 = ef7.s1(this.currentAccount).X3;
                        int g = uv6.g("smart_max_count_", str, sharedPreferences2, 2);
                        int g2 = uv6.g("smart_delay_", str, sharedPreferences2, 180);
                        if (g != 0) {
                            i3 = g;
                        }
                        Activity parentActivity2 = getParentActivity();
                        jy8 jy8Var = new jy8(this, str);
                        Pattern pattern2 = jj.a;
                        if (parentActivity2 != null) {
                            int i6 = xrb.j5;
                            if (trbVar != null) {
                                w0 = trbVar.f(i6);
                                w02 = trbVar.f(xrb.h5);
                                trbVar.f(xrb.Aj);
                                trbVar.f(xrb.Ej);
                                trbVar.f(xrb.E8);
                                trbVar.f(xrb.G8);
                                trbVar.f(xrb.i6);
                                w03 = trbVar.f(xrb.Ji);
                                w04 = trbVar.f(xrb.Fi);
                                w05 = trbVar.f(xrb.Hi);
                            } else {
                                w0 = xrb.w0(null, i6, false);
                                w02 = xrb.w0(null, xrb.h5, false);
                                xrb.w0(null, xrb.Aj, false);
                                xrb.w0(null, xrb.Ej, false);
                                xrb.w0(null, xrb.E8, false);
                                xrb.w0(null, xrb.G8, false);
                                xrb.w0(null, xrb.i6, false);
                                w03 = xrb.w0(null, xrb.Ji, false);
                                w04 = xrb.w0(null, xrb.Fi, false);
                                w05 = xrb.w0(null, xrb.Hi, false);
                            }
                            int i7 = w04;
                            int i8 = w05;
                            pdd pddVar = new pdd(parentActivity2, trbVar);
                            Object obj = pddVar.b;
                            ((nx0) obj).w0 = false;
                            kt7 kt7Var = new kt7(parentActivity2, trbVar);
                            kt7Var.setMinValue(0);
                            kt7Var.setMaxValue(10);
                            kt7Var.setTextColor(w0);
                            kt7Var.setValue(i3 - 1);
                            kt7Var.setWrapSelectorWheel(false);
                            kt7Var.setFormatter(new e((byte) 28));
                            kt7 kt7Var2 = new kt7(parentActivity2, trbVar);
                            kt7Var2.setMinValue(0);
                            kt7Var2.setMaxValue(10);
                            kt7Var2.setTextColor(w0);
                            kt7Var2.setValue((g2 / 60) - 1);
                            kt7Var2.setWrapSelectorWheel(false);
                            kt7Var2.setFormatter(new e((byte) 29));
                            kt7 kt7Var3 = new kt7(parentActivity2, trbVar);
                            kt7Var3.setMinValue(0);
                            kt7Var3.setMaxValue(0);
                            kt7Var3.setTextColor(w0);
                            kt7Var3.setValue(0);
                            kt7Var3.setWrapSelectorWheel(false);
                            kt7Var3.setFormatter(new bg((byte) 0));
                            ai aiVar = new ai(parentActivity2, kt7Var, kt7Var2, kt7Var3, (byte) 5);
                            aiVar.setOrientation(1);
                            FrameLayout frameLayout = new FrameLayout(parentActivity2);
                            aiVar.addView(frameLayout, rwe.t(-1, -2, 51, 22, 0, 0, 4));
                            TextView textView2 = new TextView(parentActivity2);
                            textView2.setText(xd6.M0(2131747840, null));
                            textView2.setTextColor(w0);
                            ls2.s(textView2, 1, 20.0f);
                            frameLayout.addView(textView2, rwe.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                            textView2.setOnTouchListener(new p8((byte) 5));
                            LinearLayout linearLayout = new LinearLayout(parentActivity2);
                            linearLayout.setOrientation(0);
                            linearLayout.setWeightSum(1.0f);
                            aiVar.addView(linearLayout, rwe.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                            xb xbVar = new xb(parentActivity2, (byte) 5);
                            linearLayout.addView(kt7Var, rwe.l(0.4f, 0, 270));
                            linearLayout.addView(kt7Var3, rwe.p(0, -2, 0.2f, 16));
                            linearLayout.addView(kt7Var2, rwe.l(0.4f, 0, 270));
                            xbVar.setPadding(hl.M(34.0f), 0, hl.M(34.0f), 0);
                            xbVar.setGravity(17);
                            xbVar.setTextColor(w03);
                            xbVar.setTextSize(1, 14.0f);
                            xbVar.setTypeface(hl.o());
                            int M = hl.M(8.0f);
                            xbVar.setBackgroundDrawable(xrb.i0(M, M, M, M, i7, i8, i8));
                            xbVar.setText(xd6.M0(2131753851, null));
                            aiVar.addView(xbVar, rwe.t(-1, 48, 83, 16, 15, 16, 16));
                            bg bgVar = new bg((byte) 18);
                            kt7Var.setOnValueChangedListener(bgVar);
                            kt7Var2.setOnValueChangedListener(bgVar);
                            xbVar.setOnClickListener(new cg(kt7Var, kt7Var2, jy8Var, pddVar, (byte) 0));
                            nx0 nx0Var = (nx0) obj;
                            nx0Var.O = aiVar;
                            nx0Var.show();
                            nx0Var.t0(w02);
                            nx0Var.K(w02);
                        }
                    }
                } else if (i == this.W) {
                    if (getParentActivity() != null) {
                        showDialog(jj.t(getParentActivity(), this.f, this.h, -1, new Runnable(this) {
                            public final oy8 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b2 = r2;
                                oy8 oy8Var = this.b;
                                switch (b2) {
                                    case 0:
                                        my8 my8Var = oy8Var.c;
                                        if (my8Var != null) {
                                            my8Var.g(oy8Var.I);
                                            return;
                                        }
                                        return;
                                    case 1:
                                        my8 my8Var2 = oy8Var.c;
                                        if (my8Var2 != null) {
                                            my8Var2.g(oy8Var.T);
                                            return;
                                        }
                                        return;
                                    case 2:
                                        my8 my8Var3 = oy8Var.c;
                                        if (my8Var3 != null) {
                                            my8Var3.g(oy8Var.K);
                                            return;
                                        }
                                        return;
                                    default:
                                        my8 my8Var4 = oy8Var.c;
                                        if (my8Var4 != null) {
                                            my8Var4.g(oy8Var.W);
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, this.e));
                    }
                } else if (i == this.N) {
                    ef7.s1(this.currentAccount).X3.edit().putInt("popup_" + str, 1).apply();
                    ((w59) view).a(true, true);
                    View findViewWithTag = this.b.findViewWithTag(2);
                    if (findViewWithTag != null) {
                        ((w59) findViewWithTag).a(false, true);
                    }
                } else if (i == this.O) {
                    ef7.s1(this.currentAccount).X3.edit().putInt("popup_" + str, 2).apply();
                    ((w59) view).a(true, true);
                    View findViewWithTag2 = this.b.findViewWithTag(1);
                    if (findViewWithTag2 != null) {
                        ((w59) findViewWithTag2).a(false, true);
                    }
                } else if (i == this.Q) {
                    tob tobVar3 = (tob) view;
                    boolean z2 = tobVar3.e.h;
                    boolean z3 = !z2;
                    tobVar3.setChecked(z3);
                    SharedPreferences.Editor edit = ef7.s1(this.currentAccount).X3.edit();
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
                        str = xd6.M0(2131751556, null);
                    } else {
                        str = ringtone.getTitle(getParentActivity());
                    }
                } else if (uri.equals(Settings.System.DEFAULT_NOTIFICATION_URI)) {
                    str = xd6.M0(2131745000, null);
                } else {
                    str = ringtone.getTitle(getParentActivity());
                }
                ringtone.stop();
            }
            SharedPreferences.Editor edit = ef7.s1(this.currentAccount).X3.edit();
            String p = ls7.p(this.f, this.h, false);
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
            my8 my8Var = this.c;
            if (my8Var != null) {
                if (i == 13) {
                    i3 = this.S;
                } else {
                    i3 = this.H;
                }
                my8Var.g(i3);
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oy8.onFragmentCreate():boolean");
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (!this.c0) {
            String p = ls7.p(this.f, this.h, false);
            SharedPreferences.Editor edit = ef7.s1(this.currentAccount).X3.edit();
            edit.putBoolean("custom_" + p, true).apply();
        }
        lq7.f(this.currentAccount).n(this, lq7.f0);
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        super.onInsets(i, i2, i3, i4);
        hl.w3(this.w.e, 0, ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() - hl.M(42.0f)) / 2) + this.mSystemInsets.b, hl.M(6.0f), 0);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        hl.C2(this.w.e);
        if (!this.n) {
            this.a.addView(this.w.e, rwe.e(42, 42, 53));
        }
        hl.w3(this.w.e, 0, ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() - hl.M(42.0f)) / 2) + this.mSystemInsets.b, hl.M(6.0f), 0);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
