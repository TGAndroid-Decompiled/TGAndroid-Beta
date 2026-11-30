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
public final class fx8 extends e implements ap7 {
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
    public l99 b;
    public boolean b0;
    public dx8 c;
    public boolean c0;
    public AnimatorSet d;
    public final kqb e;
    public final long f;
    public final long h;
    public final boolean n;
    public boolean r;
    public ex8 s;
    public l82 w;
    public int x;
    public int y;

    public fx8(Bundle bundle, kqb kqbVar) {
        super(bundle);
        this.e = kqbVar;
        this.f = bundle.getLong("dialog_id");
        this.h = bundle.getLong("topic_id");
        this.n = bundle.getBoolean("exception", false);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(pqb.U7));
        hashSet.add(Integer.valueOf(pqb.T7));
        hashSet.add(Integer.valueOf(pqb.S7));
        hashSet.add(Integer.valueOf(pqb.R7));
        hashSet.add(Integer.valueOf(pqb.Q7));
        hashSet.add(Integer.valueOf(pqb.P7));
        hashSet.add(Integer.valueOf(pqb.O7));
        hashSet.add(Integer.valueOf(pqb.J7));
        hashSet.add(Integer.valueOf(pqb.G6));
        hashSet.add(Integer.valueOf(pqb.z6));
        hashSet.add(Integer.valueOf(pqb.h7));
        hashSet.add(Integer.valueOf(pqb.g7));
        hashSet.add(Integer.valueOf(pqb.B6));
        hashSet.add(Integer.valueOf(pqb.I6));
        hashSet.add(Integer.valueOf(pqb.L6));
        hashSet.add(Integer.valueOf(pqb.d7));
        hashSet.add(Integer.valueOf(pqb.i6));
        hashSet.add(Integer.valueOf(pqb.t8));
        hashSet.add(Integer.valueOf(pqb.A8));
        hashSet.add(Integer.valueOf(pqb.s8));
        hashSet.add(Integer.valueOf(pqb.d6));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        long j = this.f;
        long j2 = this.h;
        String p = dr7.p(j, j2, false);
        this.simpleActionBar.setActionBarMenuOnItemClick(new cx8(this, p));
        kqb kqbVar = this.e;
        l82 l82Var = new l82(context, null, false, kqbVar);
        this.w = l82Var;
        l82Var.setOccupyStatusBar(!gl.P1());
        if (j < 0) {
            if (j2 != 0) {
                TLRPC.TL_forumTopic f = getMessagesController().h4.f(-j, j2);
                pp4.q(this.w.getAvatarImageView(), f, false, true, kqbVar);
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
                this.simpleActionBar.setTitle(uv2.m(0, X1.first_name, X1.last_name));
            }
        }
        vna vnaVar = this.simpleActionBar;
        if (this.n) {
            vnaVar.setSubtitle(sc6.M0(2131747614, null));
            this.simpleActionBar.u(sc6.M0(2131745666, null));
        } else {
            vnaVar.setSubtitle(sc6.M0(2131751641, null));
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        l99 l99Var = new l99(context, null);
        this.b = l99Var;
        l99Var.u1();
        this.b.setSectionsDrawBackground(true);
        frameLayout.addView(this.b, que.c(-1.0f, -1));
        l99 l99Var2 = this.b;
        dx8 dx8Var = new dx8(this, context);
        this.c = dx8Var;
        l99Var2.setAdapter(dx8Var);
        this.b.setItemAnimator(null);
        this.b.setLayoutAnimation(null);
        this.b.setLayoutManager(new zr((byte) 14));
        this.b.setOnItemClickListener(new ir((ap7) this, context, (Object) p, (byte) 3));
        this.a = frameLayout;
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.f0) {
            try {
                this.c.f();
            } catch (Exception unused) {
            }
        }
    }

    @Override
    public final l99 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final kqb getResourceProvider() {
        return this.e;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        ka2 ka2Var = new ka2(this, (byte) 7);
        arrayList.add(new prb(this.b, 0, new Class[]{lnb.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, pqb.M6));
        arrayList.add(new prb(this.b, 0, new Class[]{lnb.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, pqb.N6));
        arrayList.add(new prb(this.b, 0, new Class[]{ldc.class}, new String[]{"statusColor"}, (Drawable[]) null, ka2Var, pqb.y6));
        arrayList.add(new prb(this.b, 0, new Class[]{ldc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, ka2Var, pqb.n6));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void k0(String str) {
        this.c0 = true;
        SharedPreferences.Editor edit = ce7.s1(this.currentAccount).X3.edit();
        SharedPreferences.Editor putBoolean = edit.putBoolean("custom_" + str, false);
        putBoolean.remove("notify2_" + str).apply();
        finishFragment();
        ex8 ex8Var = this.s;
        if (ex8Var != null) {
            ex8Var.l();
        }
    }

    public final void l0(int i, int i2, String str) {
        SharedPreferences.Editor edit = ce7.s1(this.currentAccount).X3.edit();
        SharedPreferences.Editor putInt = edit.putInt("smart_max_count_" + str, i);
        putInt.putInt("smart_delay_" + str, i2).apply();
        dx8 dx8Var = this.c;
        if (dx8Var != null) {
            dx8Var.g(this.J);
        }
    }

    public final void m0(Context context, String str, View view, int i) {
        String str2;
        int w0;
        int w02;
        int w03;
        int w04;
        int w05;
        String str3;
        if (view.isEnabled()) {
            int i2 = this.Y;
            kqb kqbVar = this.e;
            Parcelable parcelable = null;
            if (i == i2) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kqbVar, context);
                String M0 = sc6.M0(2131745821, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = sc6.M0(2131745822, null);
                alertDialog$Builder.j(sc6.M0(2131745837, null), new ax8(this, str));
                alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                showDialog(hdVar);
                TextView textView = (TextView) hdVar.c(-1);
                if (textView != null) {
                    nrb.X(textView, pqb.q7, null);
                }
            } else if (i == this.H) {
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", this.f);
                bundle.putLong("topic_id", this.h);
                presentFragment(new vr7(bundle, kqbVar));
            } else if (i == this.S) {
                try {
                    Intent intent = new Intent("android.intent.action.RINGTONE_PICKER");
                    intent.putExtra("android.intent.extra.ringtone.TYPE", 1);
                    intent.putExtra("android.intent.extra.ringtone.SHOW_DEFAULT", true);
                    intent.putExtra("android.intent.extra.ringtone.SHOW_SILENT", true);
                    intent.putExtra("android.intent.extra.ringtone.DEFAULT_URI", RingtoneManager.getDefaultUri(1));
                    SharedPreferences sharedPreferences = ce7.s1(this.currentAccount).X3;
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
                    yc4.g(e, true);
                }
            } else if (i == this.I) {
                Activity parentActivity = getParentActivity();
                Runnable runnable = new Runnable(this) {
                    public final fx8 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r2;
                        fx8 fx8Var = this.b;
                        switch (b) {
                            case 0:
                                dx8 dx8Var = fx8Var.c;
                                if (dx8Var != null) {
                                    dx8Var.g(fx8Var.I);
                                    return;
                                }
                                return;
                            case 1:
                                dx8 dx8Var2 = fx8Var.c;
                                if (dx8Var2 != null) {
                                    dx8Var2.g(fx8Var.T);
                                    return;
                                }
                                return;
                            case 2:
                                dx8 dx8Var3 = fx8Var.c;
                                if (dx8Var3 != null) {
                                    dx8Var3.g(fx8Var.K);
                                    return;
                                }
                                return;
                            default:
                                dx8 dx8Var4 = fx8Var.c;
                                if (dx8Var4 != null) {
                                    dx8Var4.g(fx8Var.W);
                                    return;
                                }
                                return;
                        }
                    }
                };
                Pattern pattern = ij.a;
                long j = this.f;
                if (j != 0) {
                    str3 = uv6.n(j, "vibrate_");
                } else {
                    str3 = "vibrate_messages";
                }
                showDialog(ij.V(parentActivity, j, this.h, str3, runnable, this.e));
            } else {
                int i3 = 2;
                if (i == this.F) {
                    lnb lnbVar = (lnb) view;
                    boolean z = !lnbVar.e.h;
                    this.r = z;
                    lnbVar.setChecked(z);
                    int childCount = this.b.getChildCount();
                    ArrayList arrayList = new ArrayList();
                    for (int i4 = 0; i4 < childCount; i4++) {
                        v89 v89Var = (v89) this.b.U(this.b.getChildAt(i4));
                        int i5 = v89Var.f;
                        View view2 = v89Var.a;
                        int b = v89Var.b();
                        if (b != this.F && b != this.Y) {
                            if (i5 != 0) {
                                if (i5 != 1) {
                                    if (i5 != 2) {
                                        if (i5 != 3) {
                                            if (i5 != 4) {
                                                if (i5 == 7 && b == this.G) {
                                                    ((lnb) view2).e(arrayList, this.r);
                                                }
                                            } else {
                                                ((q49) view2).b(arrayList, this.r);
                                            }
                                        } else {
                                            ((nnb) view2).a(arrayList, this.r);
                                        }
                                    } else {
                                        ((xnb) view2).c(arrayList, this.r);
                                    }
                                } else {
                                    ((gpb) view2).a(arrayList, this.r);
                                }
                            } else {
                                ((kg5) view2).a(arrayList, this.r);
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
                        this.d.addListener(new la8(this, (byte) 22));
                        this.d.setDuration(150L);
                        this.d.start();
                    }
                } else if (i == this.G) {
                    lnb lnbVar2 = (lnb) view;
                    Switch r3 = lnbVar2.e;
                    ce7.s1(this.currentAccount).X3.edit().putBoolean(b00.i("content_preview_", str), !r3.h).apply();
                    lnbVar2.setChecked(!r3.h);
                } else if (i == this.T) {
                    showDialog(ij.V(getParentActivity(), this.f, this.h, b00.i("calls_vibrate_", str), new Runnable(this) {
                        public final fx8 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r2;
                            fx8 fx8Var = this.b;
                            switch (b2) {
                                case 0:
                                    dx8 dx8Var = fx8Var.c;
                                    if (dx8Var != null) {
                                        dx8Var.g(fx8Var.I);
                                        return;
                                    }
                                    return;
                                case 1:
                                    dx8 dx8Var2 = fx8Var.c;
                                    if (dx8Var2 != null) {
                                        dx8Var2.g(fx8Var.T);
                                        return;
                                    }
                                    return;
                                case 2:
                                    dx8 dx8Var3 = fx8Var.c;
                                    if (dx8Var3 != null) {
                                        dx8Var3.g(fx8Var.K);
                                        return;
                                    }
                                    return;
                                default:
                                    dx8 dx8Var4 = fx8Var.c;
                                    if (dx8Var4 != null) {
                                        dx8Var4.g(fx8Var.W);
                                        return;
                                    }
                                    return;
                            }
                        }
                    }, this.e));
                } else if (i == this.K) {
                    showDialog(ij.F(getParentActivity(), this.f, this.h, -1, new Runnable(this) {
                        public final fx8 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r2;
                            fx8 fx8Var = this.b;
                            switch (b2) {
                                case 0:
                                    dx8 dx8Var = fx8Var.c;
                                    if (dx8Var != null) {
                                        dx8Var.g(fx8Var.I);
                                        return;
                                    }
                                    return;
                                case 1:
                                    dx8 dx8Var2 = fx8Var.c;
                                    if (dx8Var2 != null) {
                                        dx8Var2.g(fx8Var.T);
                                        return;
                                    }
                                    return;
                                case 2:
                                    dx8 dx8Var3 = fx8Var.c;
                                    if (dx8Var3 != null) {
                                        dx8Var3.g(fx8Var.K);
                                        return;
                                    }
                                    return;
                                default:
                                    dx8 dx8Var4 = fx8Var.c;
                                    if (dx8Var4 != null) {
                                        dx8Var4.g(fx8Var.W);
                                        return;
                                    }
                                    return;
                            }
                        }
                    }, this.e));
                } else if (i == this.J) {
                    if (getParentActivity() != null) {
                        SharedPreferences sharedPreferences2 = ce7.s1(this.currentAccount).X3;
                        int g = uv6.g("smart_max_count_", str, sharedPreferences2, 2);
                        int g2 = uv6.g("smart_delay_", str, sharedPreferences2, 180);
                        if (g != 0) {
                            i3 = g;
                        }
                        Activity parentActivity2 = getParentActivity();
                        ax8 ax8Var = new ax8(this, str);
                        Pattern pattern2 = ij.a;
                        if (parentActivity2 != null) {
                            int i6 = pqb.j5;
                            if (kqbVar != null) {
                                w0 = kqbVar.f(i6);
                                w02 = kqbVar.f(pqb.h5);
                                kqbVar.f(pqb.Aj);
                                kqbVar.f(pqb.Ej);
                                kqbVar.f(pqb.E8);
                                kqbVar.f(pqb.G8);
                                kqbVar.f(pqb.i6);
                                w03 = kqbVar.f(pqb.Ji);
                                w04 = kqbVar.f(pqb.Fi);
                                w05 = kqbVar.f(pqb.Hi);
                            } else {
                                w0 = pqb.w0(null, i6, false);
                                w02 = pqb.w0(null, pqb.h5, false);
                                pqb.w0(null, pqb.Aj, false);
                                pqb.w0(null, pqb.Ej, false);
                                pqb.w0(null, pqb.E8, false);
                                pqb.w0(null, pqb.G8, false);
                                pqb.w0(null, pqb.i6, false);
                                w03 = pqb.w0(null, pqb.Ji, false);
                                w04 = pqb.w0(null, pqb.Fi, false);
                                w05 = pqb.w0(null, pqb.Hi, false);
                            }
                            int i7 = w04;
                            int i8 = w05;
                            wbd wbdVar = new wbd(parentActivity2, kqbVar);
                            ((nx0) wbdVar.b).w0 = false;
                            cs7 cs7Var = new cs7(parentActivity2, kqbVar);
                            cs7Var.setMinValue(0);
                            cs7Var.setMaxValue(10);
                            cs7Var.setTextColor(w0);
                            cs7Var.setValue(i3 - 1);
                            cs7Var.setWrapSelectorWheel(false);
                            cs7Var.setFormatter(new e((byte) 28));
                            cs7 cs7Var2 = new cs7(parentActivity2, kqbVar);
                            cs7Var2.setMinValue(0);
                            cs7Var2.setMaxValue(10);
                            cs7Var2.setTextColor(w0);
                            cs7Var2.setValue((g2 / 60) - 1);
                            cs7Var2.setWrapSelectorWheel(false);
                            cs7Var2.setFormatter(new e((byte) 29));
                            cs7 cs7Var3 = new cs7(parentActivity2, kqbVar);
                            cs7Var3.setMinValue(0);
                            cs7Var3.setMaxValue(0);
                            cs7Var3.setTextColor(w0);
                            cs7Var3.setValue(0);
                            cs7Var3.setWrapSelectorWheel(false);
                            cs7Var3.setFormatter(new ag((byte) 0));
                            zh zhVar = new zh(parentActivity2, cs7Var, cs7Var2, cs7Var3, (byte) 5);
                            zhVar.setOrientation(1);
                            FrameLayout frameLayout = new FrameLayout(parentActivity2);
                            zhVar.addView(frameLayout, que.t(-1, -2, 51, 22, 0, 0, 4));
                            TextView textView2 = new TextView(parentActivity2);
                            textView2.setText(sc6.M0(2131747840, null));
                            textView2.setTextColor(w0);
                            ks2.t(textView2, 1, 20.0f);
                            frameLayout.addView(textView2, que.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                            textView2.setOnTouchListener(new p8((byte) 5));
                            LinearLayout linearLayout = new LinearLayout(parentActivity2);
                            linearLayout.setOrientation(0);
                            linearLayout.setWeightSum(1.0f);
                            zhVar.addView(linearLayout, que.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                            wb wbVar = new wb(parentActivity2, (byte) 5);
                            linearLayout.addView(cs7Var, que.l(0.4f, 0, 270));
                            linearLayout.addView(cs7Var3, que.p(0, -2, 0.2f, 16));
                            linearLayout.addView(cs7Var2, que.l(0.4f, 0, 270));
                            wbVar.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
                            wbVar.setGravity(17);
                            wbVar.setTextColor(w03);
                            wbVar.setTextSize(1, 14.0f);
                            wbVar.setTypeface(gl.o());
                            int M = gl.M(8.0f);
                            wbVar.setBackgroundDrawable(pqb.i0(M, M, M, M, i7, i8, i8));
                            wbVar.setText(sc6.M0(2131753851, null));
                            zhVar.addView(wbVar, que.t(-1, 48, 83, 16, 15, 16, 16));
                            ag agVar = new ag((byte) 18);
                            cs7Var.setOnValueChangedListener(agVar);
                            cs7Var2.setOnValueChangedListener(agVar);
                            wbVar.setOnClickListener(new bg(cs7Var, cs7Var2, ax8Var, wbdVar, (byte) 0));
                            nx0 nx0Var = (nx0) wbdVar.b;
                            nx0Var.O = zhVar;
                            nx0Var.show();
                            nx0Var.s0(w02);
                            nx0Var.K(w02);
                        }
                    }
                } else if (i == this.W) {
                    if (getParentActivity() != null) {
                        showDialog(ij.t(getParentActivity(), this.f, this.h, -1, new Runnable(this) {
                            public final fx8 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b2 = r2;
                                fx8 fx8Var = this.b;
                                switch (b2) {
                                    case 0:
                                        dx8 dx8Var = fx8Var.c;
                                        if (dx8Var != null) {
                                            dx8Var.g(fx8Var.I);
                                            return;
                                        }
                                        return;
                                    case 1:
                                        dx8 dx8Var2 = fx8Var.c;
                                        if (dx8Var2 != null) {
                                            dx8Var2.g(fx8Var.T);
                                            return;
                                        }
                                        return;
                                    case 2:
                                        dx8 dx8Var3 = fx8Var.c;
                                        if (dx8Var3 != null) {
                                            dx8Var3.g(fx8Var.K);
                                            return;
                                        }
                                        return;
                                    default:
                                        dx8 dx8Var4 = fx8Var.c;
                                        if (dx8Var4 != null) {
                                            dx8Var4.g(fx8Var.W);
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, this.e));
                    }
                } else if (i == this.N) {
                    ce7.s1(this.currentAccount).X3.edit().putInt("popup_" + str, 1).apply();
                    ((q49) view).a(true, true);
                    View findViewWithTag = this.b.findViewWithTag(2);
                    if (findViewWithTag != null) {
                        ((q49) findViewWithTag).a(false, true);
                    }
                } else if (i == this.O) {
                    ce7.s1(this.currentAccount).X3.edit().putInt("popup_" + str, 2).apply();
                    ((q49) view).a(true, true);
                    View findViewWithTag2 = this.b.findViewWithTag(1);
                    if (findViewWithTag2 != null) {
                        ((q49) findViewWithTag2).a(false, true);
                    }
                } else if (i == this.Q) {
                    lnb lnbVar3 = (lnb) view;
                    boolean z2 = lnbVar3.e.h;
                    boolean z3 = !z2;
                    lnbVar3.setChecked(z3);
                    SharedPreferences.Editor edit = ce7.s1(this.currentAccount).X3.edit();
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
                        str = sc6.M0(2131751556, null);
                    } else {
                        str = ringtone.getTitle(getParentActivity());
                    }
                } else if (uri.equals(Settings.System.DEFAULT_NOTIFICATION_URI)) {
                    str = sc6.M0(2131745000, null);
                } else {
                    str = ringtone.getTitle(getParentActivity());
                }
                ringtone.stop();
            }
            SharedPreferences.Editor edit = ce7.s1(this.currentAccount).X3.edit();
            String p = dr7.p(this.f, this.h, false);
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
            dx8 dx8Var = this.c;
            if (dx8Var != null) {
                if (i == 13) {
                    i3 = this.S;
                } else {
                    i3 = this.H;
                }
                dx8Var.g(i3);
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fx8.onFragmentCreate():boolean");
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (!this.c0) {
            String p = dr7.p(this.f, this.h, false);
            SharedPreferences.Editor edit = ce7.s1(this.currentAccount).X3.edit();
            edit.putBoolean("custom_" + p, true).apply();
        }
        ep7.f(this.currentAccount).n(this, ep7.f0);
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
            yc4.g(e, true);
        }
    }

    @Override
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        gl.C2(this.w.e);
        if (!this.n) {
            this.a.addView(this.w.e, que.e(42, 42, 53));
        }
        gl.w3(this.w.e, 0, ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() - gl.M(42.0f)) / 2) + this.mSystemInsets.b, gl.M(6.0f), 0);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
