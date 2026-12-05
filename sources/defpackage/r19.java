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
public final class r19 extends e implements nt7 {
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
    public td9 b;
    public boolean b0;
    public p19 c;
    public boolean c0;
    public AnimatorSet d;
    public final hvb e;
    public final long f;
    public final long h;
    public final boolean n;
    public boolean r;
    public q19 s;
    public t92 w;
    public int x;
    public int y;

    public r19(Bundle bundle, hvb hvbVar) {
        super(bundle);
        this.e = hvbVar;
        this.f = bundle.getLong("dialog_id");
        this.h = bundle.getLong("topic_id");
        this.n = bundle.getBoolean("exception", false);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(lvb.U7));
        hashSet.add(Integer.valueOf(lvb.T7));
        hashSet.add(Integer.valueOf(lvb.S7));
        hashSet.add(Integer.valueOf(lvb.R7));
        hashSet.add(Integer.valueOf(lvb.Q7));
        hashSet.add(Integer.valueOf(lvb.P7));
        hashSet.add(Integer.valueOf(lvb.O7));
        hashSet.add(Integer.valueOf(lvb.J7));
        hashSet.add(Integer.valueOf(lvb.G6));
        hashSet.add(Integer.valueOf(lvb.z6));
        hashSet.add(Integer.valueOf(lvb.h7));
        hashSet.add(Integer.valueOf(lvb.g7));
        hashSet.add(Integer.valueOf(lvb.B6));
        hashSet.add(Integer.valueOf(lvb.I6));
        hashSet.add(Integer.valueOf(lvb.L6));
        hashSet.add(Integer.valueOf(lvb.d7));
        hashSet.add(Integer.valueOf(lvb.i6));
        hashSet.add(Integer.valueOf(lvb.t8));
        hashSet.add(Integer.valueOf(lvb.A8));
        hashSet.add(Integer.valueOf(lvb.s8));
        hashSet.add(Integer.valueOf(lvb.d6));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        long j = this.f;
        long j2 = this.h;
        String p = qv7.p(j, j2, false);
        this.simpleActionBar.setActionBarMenuOnItemClick(new o19(this, p));
        hvb hvbVar = this.e;
        t92 t92Var = new t92(context, null, false, hvbVar);
        this.w = t92Var;
        t92Var.setOccupyStatusBar(!pl.Q1());
        if (j < 0) {
            if (j2 != 0) {
                TLRPC.TL_forumTopic f = getMessagesController().j4.f(-j, j2);
                tr4.q(this.w.getAvatarImageView(), f, false, true, hvbVar);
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
                this.simpleActionBar.setTitle(ix2.m(0, X1.first_name, X1.last_name));
            }
        }
        nsa nsaVar = this.simpleActionBar;
        if (this.n) {
            nsaVar.setSubtitle(ag6.M0(2131747569, null));
            this.simpleActionBar.C(1, ag6.M0(2131745618, null), null, null);
        } else {
            nsaVar.setSubtitle(ag6.M0(2131751641, null));
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        td9 td9Var = new td9(context, null);
        this.b = td9Var;
        td9Var.x1();
        this.b.setSectionsDrawBackground(true);
        frameLayout.addView(this.b, j0f.c(-1.0f, -1));
        td9 td9Var2 = this.b;
        p19 p19Var = new p19(this, context);
        this.c = p19Var;
        td9Var2.setAdapter(p19Var);
        this.b.setItemAnimator(null);
        this.b.setLayoutAnimation(null);
        this.b.setLayoutManager(new ms((byte) 14));
        this.b.setOnItemClickListener(new vr((nt7) this, context, (Object) p, (byte) 3));
        this.a = frameLayout;
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rt7.h0) {
            try {
                this.c.f();
            } catch (Exception unused) {
            }
        }
    }

    @Override
    public final td9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final hvb getResourceProvider() {
        return this.e;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        sb2 sb2Var = new sb2(this, (byte) 7);
        arrayList.add(new lwb(this.b, 0, new Class[]{hsb.class}, new String[]{"checkBox"}, (Drawable[]) null, (kwb) null, lvb.M6));
        arrayList.add(new lwb(this.b, 0, new Class[]{hsb.class}, new String[]{"checkBox"}, (Drawable[]) null, (kwb) null, lvb.N6));
        arrayList.add(new lwb(this.b, 0, new Class[]{jic.class}, new String[]{"statusColor"}, (Drawable[]) null, sb2Var, lvb.y6));
        arrayList.add(new lwb(this.b, 0, new Class[]{jic.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, sb2Var, lvb.n6));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void m0(String str) {
        this.c0 = true;
        SharedPreferences.Editor edit = kh7.s1(this.currentAccount).Z3.edit();
        SharedPreferences.Editor putBoolean = edit.putBoolean("custom_" + str, false);
        putBoolean.remove("notify2_" + str).apply();
        finishFragment();
        q19 q19Var = this.s;
        if (q19Var != null) {
            q19Var.d();
        }
    }

    public final void n0(int i, int i2, String str) {
        SharedPreferences.Editor edit = kh7.s1(this.currentAccount).Z3.edit();
        SharedPreferences.Editor putInt = edit.putInt("smart_max_count_" + str, i);
        putInt.putInt("smart_delay_" + str, i2).apply();
        p19 p19Var = this.c;
        if (p19Var != null) {
            p19Var.g(this.J);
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
            hvb hvbVar = this.e;
            Parcelable parcelable = null;
            if (i == i2) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, hvbVar, context);
                String M0 = ag6.M0(2131745773, null);
                qd qdVar = alertDialog$Builder.a;
                qdVar.S = M0;
                qdVar.U = ag6.M0(2131745774, null);
                alertDialog$Builder.j(ag6.M0(2131745789, null), new m19(this, str));
                alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                showDialog(qdVar);
                TextView textView = (TextView) qdVar.c(-1);
                if (textView != null) {
                    jwb.X(textView, lvb.q7, null);
                }
            } else if (i == this.H) {
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", this.f);
                bundle.putLong("topic_id", this.h);
                presentFragment(new iw7(bundle, hvbVar));
            } else if (i == this.S) {
                try {
                    Intent intent = new Intent("android.intent.action.RINGTONE_PICKER");
                    intent.putExtra("android.intent.extra.ringtone.TYPE", 1);
                    intent.putExtra("android.intent.extra.ringtone.SHOW_DEFAULT", true);
                    intent.putExtra("android.intent.extra.ringtone.SHOW_SILENT", true);
                    intent.putExtra("android.intent.extra.ringtone.DEFAULT_URI", RingtoneManager.getDefaultUri(1));
                    SharedPreferences sharedPreferences = kh7.s1(this.currentAccount).Z3;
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
                    ef4.g(e, true);
                }
            } else if (i == this.I) {
                Activity parentActivity = getParentActivity();
                Runnable runnable = new Runnable(this) {
                    public final r19 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r2;
                        r19 r19Var = this.b;
                        switch (b) {
                            case 0:
                                p19 p19Var = r19Var.c;
                                if (p19Var != null) {
                                    p19Var.g(r19Var.I);
                                    return;
                                }
                                return;
                            case 1:
                                p19 p19Var2 = r19Var.c;
                                if (p19Var2 != null) {
                                    p19Var2.g(r19Var.T);
                                    return;
                                }
                                return;
                            case 2:
                                p19 p19Var3 = r19Var.c;
                                if (p19Var3 != null) {
                                    p19Var3.g(r19Var.K);
                                    return;
                                }
                                return;
                            default:
                                p19 p19Var4 = r19Var.c;
                                if (p19Var4 != null) {
                                    p19Var4.g(r19Var.W);
                                    return;
                                }
                                return;
                        }
                    }
                };
                Pattern pattern = rj.a;
                long j = this.f;
                if (j != 0) {
                    str3 = wx6.n(j, "vibrate_");
                } else {
                    str3 = "vibrate_messages";
                }
                showDialog(rj.V(parentActivity, j, this.h, str3, runnable, this.e));
            } else {
                int i3 = 2;
                if (i == this.F) {
                    hsb hsbVar = (hsb) view;
                    boolean z = !hsbVar.e.h;
                    this.r = z;
                    hsbVar.setChecked(z);
                    int childCount = this.b.getChildCount();
                    ArrayList arrayList = new ArrayList();
                    for (int i4 = 0; i4 < childCount; i4++) {
                        dd9 dd9Var = (dd9) this.b.U(this.b.getChildAt(i4));
                        int i5 = dd9Var.f;
                        View view2 = dd9Var.a;
                        int b = dd9Var.b();
                        if (b != this.F && b != this.Y) {
                            if (i5 != 0) {
                                if (i5 != 1) {
                                    if (i5 != 2) {
                                        if (i5 != 3) {
                                            if (i5 != 4) {
                                                if (i5 == 7 && b == this.G) {
                                                    ((hsb) view2).e(arrayList, this.r);
                                                }
                                            } else {
                                                ((b99) view2).b(arrayList, this.r);
                                            }
                                        } else {
                                            ((jsb) view2).a(arrayList, this.r);
                                        }
                                    } else {
                                        ((tsb) view2).c(arrayList, this.r);
                                    }
                                } else {
                                    ((bub) view2).a(arrayList, this.r);
                                }
                            } else {
                                ((pj5) view2).a(arrayList, this.r);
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
                        this.d.addListener(new e58(this, (byte) 28));
                        this.d.setDuration(150L);
                        this.d.start();
                    }
                } else if (i == this.G) {
                    hsb hsbVar2 = (hsb) view;
                    Switch r3 = hsbVar2.e;
                    kh7.s1(this.currentAccount).Z3.edit().putBoolean(a10.i("content_preview_", str), !r3.h).apply();
                    hsbVar2.setChecked(!r3.h);
                } else if (i == this.T) {
                    showDialog(rj.V(getParentActivity(), this.f, this.h, a10.i("calls_vibrate_", str), new Runnable(this) {
                        public final r19 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r2;
                            r19 r19Var = this.b;
                            switch (b2) {
                                case 0:
                                    p19 p19Var = r19Var.c;
                                    if (p19Var != null) {
                                        p19Var.g(r19Var.I);
                                        return;
                                    }
                                    return;
                                case 1:
                                    p19 p19Var2 = r19Var.c;
                                    if (p19Var2 != null) {
                                        p19Var2.g(r19Var.T);
                                        return;
                                    }
                                    return;
                                case 2:
                                    p19 p19Var3 = r19Var.c;
                                    if (p19Var3 != null) {
                                        p19Var3.g(r19Var.K);
                                        return;
                                    }
                                    return;
                                default:
                                    p19 p19Var4 = r19Var.c;
                                    if (p19Var4 != null) {
                                        p19Var4.g(r19Var.W);
                                        return;
                                    }
                                    return;
                            }
                        }
                    }, this.e));
                } else if (i == this.K) {
                    showDialog(rj.F(getParentActivity(), this.f, this.h, -1, new Runnable(this) {
                        public final r19 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r2;
                            r19 r19Var = this.b;
                            switch (b2) {
                                case 0:
                                    p19 p19Var = r19Var.c;
                                    if (p19Var != null) {
                                        p19Var.g(r19Var.I);
                                        return;
                                    }
                                    return;
                                case 1:
                                    p19 p19Var2 = r19Var.c;
                                    if (p19Var2 != null) {
                                        p19Var2.g(r19Var.T);
                                        return;
                                    }
                                    return;
                                case 2:
                                    p19 p19Var3 = r19Var.c;
                                    if (p19Var3 != null) {
                                        p19Var3.g(r19Var.K);
                                        return;
                                    }
                                    return;
                                default:
                                    p19 p19Var4 = r19Var.c;
                                    if (p19Var4 != null) {
                                        p19Var4.g(r19Var.W);
                                        return;
                                    }
                                    return;
                            }
                        }
                    }, this.e));
                } else if (i == this.J) {
                    if (getParentActivity() != null) {
                        SharedPreferences sharedPreferences2 = kh7.s1(this.currentAccount).Z3;
                        int g = wx6.g("smart_max_count_", str, sharedPreferences2, 2);
                        int g2 = wx6.g("smart_delay_", str, sharedPreferences2, 180);
                        if (g != 0) {
                            i3 = g;
                        }
                        Activity parentActivity2 = getParentActivity();
                        m19 m19Var = new m19(this, str);
                        Pattern pattern2 = rj.a;
                        if (parentActivity2 != null) {
                            int i6 = lvb.j5;
                            if (hvbVar != null) {
                                w0 = hvbVar.g(i6);
                                w02 = hvbVar.g(lvb.h5);
                                hvbVar.g(lvb.Aj);
                                hvbVar.g(lvb.Ej);
                                hvbVar.g(lvb.E8);
                                hvbVar.g(lvb.G8);
                                hvbVar.g(lvb.i6);
                                w03 = hvbVar.g(lvb.Ji);
                                w04 = hvbVar.g(lvb.Fi);
                                w05 = hvbVar.g(lvb.Hi);
                            } else {
                                w0 = lvb.w0(null, i6, false);
                                w02 = lvb.w0(null, lvb.h5, false);
                                lvb.w0(null, lvb.Aj, false);
                                lvb.w0(null, lvb.Ej, false);
                                lvb.w0(null, lvb.E8, false);
                                lvb.w0(null, lvb.G8, false);
                                lvb.w0(null, lvb.i6, false);
                                w03 = lvb.w0(null, lvb.Ji, false);
                                w04 = lvb.w0(null, lvb.Fi, false);
                                w05 = lvb.w0(null, lvb.Hi, false);
                            }
                            int i7 = w04;
                            int i8 = w05;
                            ghd ghdVar = new ghd(parentActivity2, hvbVar);
                            ((ly0) ghdVar.a).u0 = false;
                            pw7 pw7Var = new pw7(parentActivity2, hvbVar);
                            pw7Var.setMinValue(0);
                            pw7Var.setMaxValue(10);
                            pw7Var.setTextColor(w0);
                            pw7Var.setValue(i3 - 1);
                            pw7Var.setWrapSelectorWheel(false);
                            pw7Var.setFormatter(new e((byte) 28));
                            pw7 pw7Var2 = new pw7(parentActivity2, hvbVar);
                            pw7Var2.setMinValue(0);
                            pw7Var2.setMaxValue(10);
                            pw7Var2.setTextColor(w0);
                            pw7Var2.setValue((g2 / 60) - 1);
                            pw7Var2.setWrapSelectorWheel(false);
                            pw7Var2.setFormatter(new e((byte) 29));
                            pw7 pw7Var3 = new pw7(parentActivity2, hvbVar);
                            pw7Var3.setMinValue(0);
                            pw7Var3.setMaxValue(0);
                            pw7Var3.setTextColor(w0);
                            pw7Var3.setValue(0);
                            pw7Var3.setWrapSelectorWheel(false);
                            pw7Var3.setFormatter(new jg((byte) 0));
                            ii iiVar = new ii(parentActivity2, pw7Var, pw7Var2, pw7Var3, (byte) 5);
                            iiVar.setOrientation(1);
                            FrameLayout frameLayout = new FrameLayout(parentActivity2);
                            iiVar.addView(frameLayout, j0f.t(-1, -2, 51, 22, 0, 0, 4));
                            TextView textView2 = new TextView(parentActivity2);
                            textView2.setText(ag6.M0(2131747795, null));
                            textView2.setTextColor(w0);
                            zt2.s(textView2, 1, 20.0f);
                            frameLayout.addView(textView2, j0f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                            textView2.setOnTouchListener(new q8((byte) 5));
                            LinearLayout linearLayout = new LinearLayout(parentActivity2);
                            linearLayout.setOrientation(0);
                            linearLayout.setWeightSum(1.0f);
                            iiVar.addView(linearLayout, j0f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                            xb xbVar = new xb(parentActivity2, (byte) 5);
                            linearLayout.addView(pw7Var, j0f.l(0.4f, 0, 270));
                            linearLayout.addView(pw7Var3, j0f.p(0, -2, 0.2f, 16));
                            linearLayout.addView(pw7Var2, j0f.l(0.4f, 0, 270));
                            xbVar.setPadding(pl.M(34.0f), 0, pl.M(34.0f), 0);
                            xbVar.setGravity(17);
                            xbVar.setTextColor(w03);
                            xbVar.setTextSize(1, 14.0f);
                            xbVar.setTypeface(pl.o());
                            int M = pl.M(8.0f);
                            xbVar.setBackgroundDrawable(lvb.i0(M, M, M, M, i7, i8, i8));
                            xbVar.setText(ag6.M0(2131753851, null));
                            iiVar.addView(xbVar, j0f.t(-1, 48, 83, 16, 15, 16, 16));
                            jg jgVar = new jg((byte) 18);
                            pw7Var.setOnValueChangedListener(jgVar);
                            pw7Var2.setOnValueChangedListener(jgVar);
                            xbVar.setOnClickListener(new kg(pw7Var, pw7Var2, m19Var, ghdVar, (byte) 0));
                            ly0 ly0Var = (ly0) ghdVar.a;
                            ly0Var.N = iiVar;
                            ly0Var.show();
                            ly0Var.o0(w02);
                            ly0Var.G(w02);
                        }
                    }
                } else if (i == this.W) {
                    if (getParentActivity() != null) {
                        showDialog(rj.t(getParentActivity(), this.f, this.h, -1, new Runnable(this) {
                            public final r19 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b2 = r2;
                                r19 r19Var = this.b;
                                switch (b2) {
                                    case 0:
                                        p19 p19Var = r19Var.c;
                                        if (p19Var != null) {
                                            p19Var.g(r19Var.I);
                                            return;
                                        }
                                        return;
                                    case 1:
                                        p19 p19Var2 = r19Var.c;
                                        if (p19Var2 != null) {
                                            p19Var2.g(r19Var.T);
                                            return;
                                        }
                                        return;
                                    case 2:
                                        p19 p19Var3 = r19Var.c;
                                        if (p19Var3 != null) {
                                            p19Var3.g(r19Var.K);
                                            return;
                                        }
                                        return;
                                    default:
                                        p19 p19Var4 = r19Var.c;
                                        if (p19Var4 != null) {
                                            p19Var4.g(r19Var.W);
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, this.e));
                    }
                } else if (i == this.N) {
                    kh7.s1(this.currentAccount).Z3.edit().putInt("popup_" + str, 1).apply();
                    ((b99) view).a(true, true);
                    View findViewWithTag = this.b.findViewWithTag(2);
                    if (findViewWithTag != null) {
                        ((b99) findViewWithTag).a(false, true);
                    }
                } else if (i == this.O) {
                    kh7.s1(this.currentAccount).Z3.edit().putInt("popup_" + str, 2).apply();
                    ((b99) view).a(true, true);
                    View findViewWithTag2 = this.b.findViewWithTag(1);
                    if (findViewWithTag2 != null) {
                        ((b99) findViewWithTag2).a(false, true);
                    }
                } else if (i == this.Q) {
                    hsb hsbVar3 = (hsb) view;
                    boolean z2 = hsbVar3.e.h;
                    boolean z3 = !z2;
                    hsbVar3.setChecked(z3);
                    SharedPreferences.Editor edit = kh7.s1(this.currentAccount).Z3.edit();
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
                        str = ag6.M0(2131751556, null);
                    } else {
                        str = ringtone.getTitle(getParentActivity());
                    }
                } else if (uri.equals(Settings.System.DEFAULT_NOTIFICATION_URI)) {
                    str = ag6.M0(2131744952, null);
                } else {
                    str = ringtone.getTitle(getParentActivity());
                }
                ringtone.stop();
            }
            SharedPreferences.Editor edit = kh7.s1(this.currentAccount).Z3.edit();
            String p = qv7.p(this.f, this.h, false);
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
            p19 p19Var = this.c;
            if (p19Var != null) {
                if (i == 13) {
                    i3 = this.S;
                } else {
                    i3 = this.H;
                }
                p19Var.g(i3);
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r19.onFragmentCreate():boolean");
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (!this.c0) {
            String p = qv7.p(this.f, this.h, false);
            SharedPreferences.Editor edit = kh7.s1(this.currentAccount).Z3.edit();
            edit.putBoolean("custom_" + p, true).apply();
        }
        rt7.f(this.currentAccount).n(this, rt7.h0);
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        super.onInsets(i, i2, i3, i4);
        pl.x3(this.w.e, 0, ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() - pl.M(42.0f)) / 2) + this.mSystemInsets.b, pl.M(6.0f), 0);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        pl.D2(this.w.e);
        if (!this.n) {
            this.a.addView(this.w.e, j0f.e(42, 42, 53));
        }
        pl.x3(this.w.e, 0, ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() - pl.M(42.0f)) / 2) + this.mSystemInsets.b, pl.M(6.0f), 0);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
