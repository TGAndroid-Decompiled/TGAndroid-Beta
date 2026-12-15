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
public final class f49 extends e implements ov7 {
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
    public eg9 b;
    public boolean b0;
    public d49 c;
    public boolean c0;
    public AnimatorSet d;
    public final ayb e;
    public final long f;
    public final long h;
    public final boolean n;
    public boolean r;
    public e49 s;
    public aa2 w;
    public int x;
    public int y;

    public f49(Bundle bundle, ayb aybVar) {
        super(bundle);
        this.e = aybVar;
        this.f = bundle.getLong("dialog_id");
        this.h = bundle.getLong("topic_id");
        this.n = bundle.getBoolean("exception", false);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(eyb.O7));
        hashSet.add(Integer.valueOf(eyb.N7));
        hashSet.add(Integer.valueOf(eyb.M7));
        hashSet.add(Integer.valueOf(eyb.L7));
        hashSet.add(Integer.valueOf(eyb.K7));
        hashSet.add(Integer.valueOf(eyb.J7));
        hashSet.add(Integer.valueOf(eyb.I7));
        hashSet.add(Integer.valueOf(eyb.D7));
        hashSet.add(Integer.valueOf(eyb.A6));
        hashSet.add(Integer.valueOf(eyb.t6));
        hashSet.add(Integer.valueOf(eyb.b7));
        hashSet.add(Integer.valueOf(eyb.a7));
        hashSet.add(Integer.valueOf(eyb.v6));
        hashSet.add(Integer.valueOf(eyb.C6));
        hashSet.add(Integer.valueOf(eyb.F6));
        hashSet.add(Integer.valueOf(eyb.X6));
        hashSet.add(Integer.valueOf(eyb.c6));
        hashSet.add(Integer.valueOf(eyb.n8));
        hashSet.add(Integer.valueOf(eyb.u8));
        hashSet.add(Integer.valueOf(eyb.m8));
        hashSet.add(Integer.valueOf(eyb.X5));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        long j = this.f;
        long j2 = this.h;
        String p = qx7.p(j, j2, false);
        this.simpleActionBar.setActionBarMenuOnItemClick(new c49(this, p));
        ayb aybVar = this.e;
        aa2 aa2Var = new aa2(context, null, false, aybVar);
        this.w = aa2Var;
        aa2Var.setOccupyStatusBar(!bm.R1());
        if (j < 0) {
            if (j2 != 0) {
                TLRPC.TL_forumTopic f = getMessagesController().j4.f(-j, j2);
                ps4.p(this.w.getAvatarImageView(), f, false, true, aybVar);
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
                this.simpleActionBar.setTitle(by2.m(0, X1.first_name, X1.last_name));
            }
        }
        cva cvaVar = this.simpleActionBar;
        if (this.n) {
            cvaVar.setSubtitle(ii6.M0(2131747537, null));
            this.simpleActionBar.C(1, ii6.M0(2131745586, null), null, null);
        } else {
            cvaVar.setSubtitle(ii6.M0(2131751643, null));
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        eg9 eg9Var = new eg9(context, null);
        this.b = eg9Var;
        eg9Var.y1();
        this.b.setSectionsDrawBackground(true);
        frameLayout.addView(this.b, j3f.c(-1.0f, -1));
        eg9 eg9Var2 = this.b;
        d49 d49Var = new d49(this, context);
        this.c = d49Var;
        eg9Var2.setAdapter(d49Var);
        this.b.setItemAnimator(null);
        this.b.setLayoutAnimation(null);
        this.b.setLayoutManager(new ys((byte) 14));
        this.b.setOnItemClickListener(new is((ov7) this, context, (Object) p, (byte) 3));
        this.a = frameLayout;
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == sv7.h0) {
            try {
                this.c.f();
            } catch (Exception unused) {
            }
        }
    }

    @Override
    public final eg9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ayb getResourceProvider() {
        return this.e;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        fc2 fc2Var = new fc2(this, (byte) 7);
        arrayList.add(new izb(this.b, 0, new Class[]{cvb.class}, new String[]{"checkBox"}, (Drawable[]) null, (hzb) null, eyb.G6));
        arrayList.add(new izb(this.b, 0, new Class[]{cvb.class}, new String[]{"checkBox"}, (Drawable[]) null, (hzb) null, eyb.H6));
        arrayList.add(new izb(this.b, 0, new Class[]{blc.class}, new String[]{"statusColor"}, (Drawable[]) null, fc2Var, eyb.s6));
        arrayList.add(new izb(this.b, 0, new Class[]{blc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, fc2Var, eyb.h6));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void n0(String str) {
        this.c0 = true;
        SharedPreferences.Editor edit = mj7.s1(this.currentAccount).Z3.edit();
        SharedPreferences.Editor putBoolean = edit.putBoolean("custom_" + str, false);
        putBoolean.remove("notify2_" + str).apply();
        finishFragment();
        e49 e49Var = this.s;
        if (e49Var != null) {
            e49Var.f();
        }
    }

    public final void o0(int i, int i2, String str) {
        SharedPreferences.Editor edit = mj7.s1(this.currentAccount).Z3.edit();
        SharedPreferences.Editor putInt = edit.putInt("smart_max_count_" + str, i);
        putInt.putInt("smart_delay_" + str, i2).apply();
        d49 d49Var = this.c;
        if (d49Var != null) {
            d49Var.g(this.J);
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
                        str = ii6.M0(2131751558, null);
                    } else {
                        str = ringtone.getTitle(getParentActivity());
                    }
                } else if (uri.equals(Settings.System.DEFAULT_NOTIFICATION_URI)) {
                    str = ii6.M0(2131744914, null);
                } else {
                    str = ringtone.getTitle(getParentActivity());
                }
                ringtone.stop();
            }
            SharedPreferences.Editor edit = mj7.s1(this.currentAccount).Z3.edit();
            String p = qx7.p(this.f, this.h, false);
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
            d49 d49Var = this.c;
            if (d49Var != null) {
                if (i == 13) {
                    i3 = this.S;
                } else {
                    i3 = this.H;
                }
                d49Var.g(i3);
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f49.onFragmentCreate():boolean");
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (!this.c0) {
            String p = qx7.p(this.f, this.h, false);
            SharedPreferences.Editor edit = mj7.s1(this.currentAccount).Z3.edit();
            edit.putBoolean("custom_" + p, true).apply();
        }
        sv7.f(this.currentAccount).n(this, sv7.h0);
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        super.onInsets(i, i2, i3, i4);
        bm.y3(this.w.e, 0, ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() - bm.M(42.0f)) / 2) + this.mSystemInsets.b, bm.M(6.0f), 0);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        bm.E2(this.w.e);
        if (!this.n) {
            this.a.addView(this.w.e, j3f.e(42, 42, 53));
        }
        bm.y3(this.w.e, 0, ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() - bm.M(42.0f)) / 2) + this.mSystemInsets.b, bm.M(6.0f), 0);
    }

    public final void p0(Context context, String str, View view, int i) {
        String str2;
        int v0;
        int v02;
        int v03;
        int v04;
        int v05;
        String str3;
        if (view.isEnabled()) {
            int i2 = this.Y;
            ayb aybVar = this.e;
            Parcelable parcelable = null;
            if (i == i2) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aybVar, context);
                String M0 = ii6.M0(2131745741, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = ii6.M0(2131745742, null);
                alertDialog$Builder.j(ii6.M0(2131745757, null), new a49(this, str));
                alertDialog$Builder.g(ii6.M0(2131752564, null), null);
                showDialog(deVar);
                TextView textView = (TextView) deVar.d(-1);
                if (textView != null) {
                    gzb.X(textView, eyb.k7, null);
                }
            } else if (i == this.H) {
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", this.f);
                bundle.putLong("topic_id", this.h);
                presentFragment(new iy7(bundle, aybVar));
            } else if (i == this.S) {
                try {
                    Intent intent = new Intent("android.intent.action.RINGTONE_PICKER");
                    intent.putExtra("android.intent.extra.ringtone.TYPE", 1);
                    intent.putExtra("android.intent.extra.ringtone.SHOW_DEFAULT", true);
                    intent.putExtra("android.intent.extra.ringtone.SHOW_SILENT", true);
                    intent.putExtra("android.intent.extra.ringtone.DEFAULT_URI", RingtoneManager.getDefaultUri(1));
                    SharedPreferences sharedPreferences = mj7.s1(this.currentAccount).Z3;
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
                    cg4.g(e, true);
                }
            } else if (i == this.I) {
                Activity parentActivity = getParentActivity();
                Runnable runnable = new Runnable(this) {
                    public final f49 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r2;
                        f49 f49Var = this.b;
                        switch (b) {
                            case 0:
                                d49 d49Var = f49Var.c;
                                if (d49Var != null) {
                                    d49Var.g(f49Var.I);
                                    return;
                                }
                                return;
                            case 1:
                                d49 d49Var2 = f49Var.c;
                                if (d49Var2 != null) {
                                    d49Var2.g(f49Var.T);
                                    return;
                                }
                                return;
                            case 2:
                                d49 d49Var3 = f49Var.c;
                                if (d49Var3 != null) {
                                    d49Var3.g(f49Var.K);
                                    return;
                                }
                                return;
                            default:
                                d49 d49Var4 = f49Var.c;
                                if (d49Var4 != null) {
                                    d49Var4.g(f49Var.W);
                                    return;
                                }
                                return;
                        }
                    }
                };
                Pattern pattern = dk.a;
                long j = this.f;
                if (j != 0) {
                    str3 = e37.n(j, "vibrate_");
                } else {
                    str3 = "vibrate_messages";
                }
                showDialog(dk.V(parentActivity, j, this.h, str3, runnable, this.e));
            } else {
                int i3 = 2;
                if (i == this.F) {
                    cvb cvbVar = (cvb) view;
                    boolean z = !cvbVar.e.h;
                    this.r = z;
                    cvbVar.setChecked(z);
                    int childCount = this.b.getChildCount();
                    ArrayList arrayList = new ArrayList();
                    for (int i4 = 0; i4 < childCount; i4++) {
                        of9 of9Var = (of9) this.b.V(this.b.getChildAt(i4));
                        int i5 = of9Var.f;
                        View view2 = of9Var.a;
                        int b = of9Var.b();
                        if (b != this.F && b != this.Y) {
                            if (i5 != 0) {
                                if (i5 != 1) {
                                    if (i5 != 2) {
                                        if (i5 != 3) {
                                            if (i5 != 4) {
                                                if (i5 == 7 && b == this.G) {
                                                    ((cvb) view2).e(arrayList, this.r);
                                                }
                                            } else {
                                                ((lb9) view2).b(arrayList, this.r);
                                            }
                                        } else {
                                            ((evb) view2).a(arrayList, this.r);
                                        }
                                    } else {
                                        ((ovb) view2).c(arrayList, this.r);
                                    }
                                } else {
                                    ((wwb) view2).a(arrayList, this.r);
                                }
                            } else {
                                ((wl5) view2).a(arrayList, this.r);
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
                        this.d.addListener(new a19(this, (byte) 1));
                        this.d.setDuration(150L);
                        this.d.start();
                    }
                } else if (i == this.G) {
                    cvb cvbVar2 = (cvb) view;
                    Switch r3 = cvbVar2.e;
                    mj7.s1(this.currentAccount).Z3.edit().putBoolean(o40.j("content_preview_", str), !r3.h).apply();
                    cvbVar2.setChecked(!r3.h);
                } else if (i == this.T) {
                    showDialog(dk.V(getParentActivity(), this.f, this.h, o40.j("calls_vibrate_", str), new Runnable(this) {
                        public final f49 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r2;
                            f49 f49Var = this.b;
                            switch (b2) {
                                case 0:
                                    d49 d49Var = f49Var.c;
                                    if (d49Var != null) {
                                        d49Var.g(f49Var.I);
                                        return;
                                    }
                                    return;
                                case 1:
                                    d49 d49Var2 = f49Var.c;
                                    if (d49Var2 != null) {
                                        d49Var2.g(f49Var.T);
                                        return;
                                    }
                                    return;
                                case 2:
                                    d49 d49Var3 = f49Var.c;
                                    if (d49Var3 != null) {
                                        d49Var3.g(f49Var.K);
                                        return;
                                    }
                                    return;
                                default:
                                    d49 d49Var4 = f49Var.c;
                                    if (d49Var4 != null) {
                                        d49Var4.g(f49Var.W);
                                        return;
                                    }
                                    return;
                            }
                        }
                    }, this.e));
                } else if (i == this.K) {
                    showDialog(dk.F(getParentActivity(), this.f, this.h, -1, new Runnable(this) {
                        public final f49 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r2;
                            f49 f49Var = this.b;
                            switch (b2) {
                                case 0:
                                    d49 d49Var = f49Var.c;
                                    if (d49Var != null) {
                                        d49Var.g(f49Var.I);
                                        return;
                                    }
                                    return;
                                case 1:
                                    d49 d49Var2 = f49Var.c;
                                    if (d49Var2 != null) {
                                        d49Var2.g(f49Var.T);
                                        return;
                                    }
                                    return;
                                case 2:
                                    d49 d49Var3 = f49Var.c;
                                    if (d49Var3 != null) {
                                        d49Var3.g(f49Var.K);
                                        return;
                                    }
                                    return;
                                default:
                                    d49 d49Var4 = f49Var.c;
                                    if (d49Var4 != null) {
                                        d49Var4.g(f49Var.W);
                                        return;
                                    }
                                    return;
                            }
                        }
                    }, this.e));
                } else if (i == this.J) {
                    if (getParentActivity() != null) {
                        SharedPreferences sharedPreferences2 = mj7.s1(this.currentAccount).Z3;
                        int g = e37.g("smart_max_count_", str, sharedPreferences2, 2);
                        int g2 = e37.g("smart_delay_", str, sharedPreferences2, 180);
                        if (g != 0) {
                            i3 = g;
                        }
                        Activity parentActivity2 = getParentActivity();
                        a49 a49Var = new a49(this, str);
                        Pattern pattern2 = dk.a;
                        if (parentActivity2 != null) {
                            int i6 = eyb.d5;
                            if (aybVar != null) {
                                v0 = aybVar.f(i6);
                                v02 = aybVar.f(eyb.b5);
                                aybVar.f(eyb.sj);
                                aybVar.f(eyb.wj);
                                aybVar.f(eyb.y8);
                                aybVar.f(eyb.A8);
                                aybVar.f(eyb.c6);
                                v03 = aybVar.f(eyb.Bi);
                                v04 = aybVar.f(eyb.xi);
                                v05 = aybVar.f(eyb.zi);
                            } else {
                                v0 = eyb.v0(null, i6, false);
                                v02 = eyb.v0(null, eyb.b5, false);
                                eyb.v0(null, eyb.sj, false);
                                eyb.v0(null, eyb.wj, false);
                                eyb.v0(null, eyb.y8, false);
                                eyb.v0(null, eyb.A8, false);
                                eyb.v0(null, eyb.c6, false);
                                v03 = eyb.v0(null, eyb.Bi, false);
                                v04 = eyb.v0(null, eyb.xi, false);
                                v05 = eyb.v0(null, eyb.zi, false);
                            }
                            int i7 = v04;
                            int i8 = v05;
                            ckd ckdVar = new ckd(parentActivity2, aybVar);
                            Object obj = ckdVar.a;
                            ((vy0) obj).u0 = false;
                            py7 py7Var = new py7(parentActivity2, aybVar);
                            py7Var.setMinValue(0);
                            py7Var.setMaxValue(10);
                            py7Var.setTextColor(v0);
                            py7Var.setValue(i3 - 1);
                            py7Var.setWrapSelectorWheel(false);
                            py7Var.setFormatter(new e((byte) 28));
                            py7 py7Var2 = new py7(parentActivity2, aybVar);
                            py7Var2.setMinValue(0);
                            py7Var2.setMaxValue(10);
                            py7Var2.setTextColor(v0);
                            py7Var2.setValue((g2 / 60) - 1);
                            py7Var2.setWrapSelectorWheel(false);
                            py7Var2.setFormatter(new e((byte) 29));
                            py7 py7Var3 = new py7(parentActivity2, aybVar);
                            py7Var3.setMinValue(0);
                            py7Var3.setMaxValue(0);
                            py7Var3.setTextColor(v0);
                            py7Var3.setValue(0);
                            py7Var3.setWrapSelectorWheel(false);
                            py7Var3.setFormatter(new vg((byte) 0));
                            ui uiVar = new ui(parentActivity2, py7Var, py7Var2, py7Var3, (byte) 5);
                            uiVar.setOrientation(1);
                            FrameLayout frameLayout = new FrameLayout(parentActivity2);
                            uiVar.addView(frameLayout, j3f.t(-1, -2, 51, 22, 0, 0, 4));
                            TextView textView2 = new TextView(parentActivity2);
                            textView2.setText(ii6.M0(2131747763, null));
                            textView2.setTextColor(v0);
                            zu2.r(textView2, 1, 20.0f);
                            frameLayout.addView(textView2, j3f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                            textView2.setOnTouchListener(new s8((byte) 5));
                            LinearLayout linearLayout = new LinearLayout(parentActivity2);
                            linearLayout.setOrientation(0);
                            linearLayout.setWeightSum(1.0f);
                            uiVar.addView(linearLayout, j3f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                            ac acVar = new ac(parentActivity2, (byte) 5);
                            linearLayout.addView(py7Var, j3f.l(0.4f, 0, 270));
                            linearLayout.addView(py7Var3, j3f.p(0, -2, 0.2f, 16));
                            linearLayout.addView(py7Var2, j3f.l(0.4f, 0, 270));
                            acVar.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
                            acVar.setGravity(17);
                            acVar.setTextColor(v03);
                            acVar.setTextSize(1, 14.0f);
                            acVar.setTypeface(bm.o());
                            int M = bm.M(8.0f);
                            acVar.setBackgroundDrawable(eyb.g0(M, M, M, M, i7, i8, i8));
                            acVar.setText(ii6.M0(2131753852, null));
                            uiVar.addView(acVar, j3f.t(-1, 48, 83, 16, 15, 16, 16));
                            vg vgVar = new vg((byte) 18);
                            py7Var.setOnValueChangedListener(vgVar);
                            py7Var2.setOnValueChangedListener(vgVar);
                            acVar.setOnClickListener(new wg(py7Var, py7Var2, a49Var, ckdVar, (byte) 0));
                            vy0 vy0Var = (vy0) obj;
                            vy0Var.N = uiVar;
                            vy0Var.show();
                            vy0Var.o0(v02);
                            vy0Var.H(v02);
                        }
                    }
                } else if (i == this.W) {
                    if (getParentActivity() != null) {
                        showDialog(dk.t(getParentActivity(), this.f, this.h, -1, new Runnable(this) {
                            public final f49 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b2 = r2;
                                f49 f49Var = this.b;
                                switch (b2) {
                                    case 0:
                                        d49 d49Var = f49Var.c;
                                        if (d49Var != null) {
                                            d49Var.g(f49Var.I);
                                            return;
                                        }
                                        return;
                                    case 1:
                                        d49 d49Var2 = f49Var.c;
                                        if (d49Var2 != null) {
                                            d49Var2.g(f49Var.T);
                                            return;
                                        }
                                        return;
                                    case 2:
                                        d49 d49Var3 = f49Var.c;
                                        if (d49Var3 != null) {
                                            d49Var3.g(f49Var.K);
                                            return;
                                        }
                                        return;
                                    default:
                                        d49 d49Var4 = f49Var.c;
                                        if (d49Var4 != null) {
                                            d49Var4.g(f49Var.W);
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, this.e));
                    }
                } else if (i == this.N) {
                    mj7.s1(this.currentAccount).Z3.edit().putInt("popup_" + str, 1).apply();
                    ((lb9) view).a(true, true);
                    View findViewWithTag = this.b.findViewWithTag(2);
                    if (findViewWithTag != null) {
                        ((lb9) findViewWithTag).a(false, true);
                    }
                } else if (i == this.O) {
                    mj7.s1(this.currentAccount).Z3.edit().putInt("popup_" + str, 2).apply();
                    ((lb9) view).a(true, true);
                    View findViewWithTag2 = this.b.findViewWithTag(1);
                    if (findViewWithTag2 != null) {
                        ((lb9) findViewWithTag2).a(false, true);
                    }
                } else if (i == this.Q) {
                    cvb cvbVar3 = (cvb) view;
                    boolean z2 = cvbVar3.e.h;
                    boolean z3 = !z2;
                    cvbVar3.setChecked(z3);
                    SharedPreferences.Editor edit = mj7.s1(this.currentAccount).Z3.edit();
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
    public final boolean useSimpleActionBar() {
        return true;
    }
}
