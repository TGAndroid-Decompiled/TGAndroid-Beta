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
public final class b49 extends e implements kv7 {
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
    public ag9 b;
    public boolean b0;
    public z39 c;
    public boolean c0;
    public AnimatorSet d;
    public final rxb e;
    public final long f;
    public final long h;
    public final boolean n;
    public boolean r;
    public a49 s;
    public aa2 w;
    public int x;
    public int y;

    public b49(Bundle bundle, rxb rxbVar) {
        super(bundle);
        this.e = rxbVar;
        this.f = bundle.getLong("dialog_id");
        this.h = bundle.getLong("topic_id");
        this.n = bundle.getBoolean("exception", false);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(vxb.O7));
        hashSet.add(Integer.valueOf(vxb.N7));
        hashSet.add(Integer.valueOf(vxb.M7));
        hashSet.add(Integer.valueOf(vxb.L7));
        hashSet.add(Integer.valueOf(vxb.K7));
        hashSet.add(Integer.valueOf(vxb.J7));
        hashSet.add(Integer.valueOf(vxb.I7));
        hashSet.add(Integer.valueOf(vxb.D7));
        hashSet.add(Integer.valueOf(vxb.A6));
        hashSet.add(Integer.valueOf(vxb.t6));
        hashSet.add(Integer.valueOf(vxb.b7));
        hashSet.add(Integer.valueOf(vxb.a7));
        hashSet.add(Integer.valueOf(vxb.v6));
        hashSet.add(Integer.valueOf(vxb.C6));
        hashSet.add(Integer.valueOf(vxb.F6));
        hashSet.add(Integer.valueOf(vxb.X6));
        hashSet.add(Integer.valueOf(vxb.c6));
        hashSet.add(Integer.valueOf(vxb.n8));
        hashSet.add(Integer.valueOf(vxb.u8));
        hashSet.add(Integer.valueOf(vxb.m8));
        hashSet.add(Integer.valueOf(vxb.X5));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        long j = this.f;
        long j2 = this.h;
        String p = mx7.p(j, j2, false);
        this.simpleActionBar.setActionBarMenuOnItemClick(new y39(this, p));
        rxb rxbVar = this.e;
        aa2 aa2Var = new aa2(context, null, false, rxbVar);
        this.w = aa2Var;
        aa2Var.setOccupyStatusBar(!bm.R1());
        if (j < 0) {
            if (j2 != 0) {
                TLRPC.TL_forumTopic f = getMessagesController().j4.f(-j, j2);
                ms4.p(this.w.getAvatarImageView(), f, false, true, rxbVar);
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
        yua yuaVar = this.simpleActionBar;
        if (this.n) {
            yuaVar.setSubtitle(fi6.M0(2131747537, null));
            this.simpleActionBar.C(1, fi6.M0(2131745586, null), null, null);
        } else {
            yuaVar.setSubtitle(fi6.M0(2131751643, null));
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ag9 ag9Var = new ag9(context, null);
        this.b = ag9Var;
        ag9Var.y1();
        this.b.setSectionsDrawBackground(true);
        frameLayout.addView(this.b, x2f.c(-1.0f, -1));
        ag9 ag9Var2 = this.b;
        z39 z39Var = new z39(this, context);
        this.c = z39Var;
        ag9Var2.setAdapter(z39Var);
        this.b.setItemAnimator(null);
        this.b.setLayoutAnimation(null);
        this.b.setLayoutManager(new ys((byte) 14));
        this.b.setOnItemClickListener(new is((kv7) this, context, (Object) p, (byte) 3));
        this.a = frameLayout;
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ov7.h0) {
            try {
                this.c.f();
            } catch (Exception unused) {
            }
        }
    }

    @Override
    public final ag9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final rxb getResourceProvider() {
        return this.e;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        fc2 fc2Var = new fc2(this, (byte) 7);
        arrayList.add(new zyb(this.b, 0, new Class[]{tub.class}, new String[]{"checkBox"}, (Drawable[]) null, (yyb) null, vxb.G6));
        arrayList.add(new zyb(this.b, 0, new Class[]{tub.class}, new String[]{"checkBox"}, (Drawable[]) null, (yyb) null, vxb.H6));
        arrayList.add(new zyb(this.b, 0, new Class[]{skc.class}, new String[]{"statusColor"}, (Drawable[]) null, fc2Var, vxb.s6));
        arrayList.add(new zyb(this.b, 0, new Class[]{skc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, fc2Var, vxb.h6));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void n0(String str) {
        this.c0 = true;
        SharedPreferences.Editor edit = ij7.s1(this.currentAccount).Z3.edit();
        SharedPreferences.Editor putBoolean = edit.putBoolean("custom_" + str, false);
        putBoolean.remove("notify2_" + str).apply();
        finishFragment();
        a49 a49Var = this.s;
        if (a49Var != null) {
            a49Var.f();
        }
    }

    public final void o0(int i, int i2, String str) {
        SharedPreferences.Editor edit = ij7.s1(this.currentAccount).Z3.edit();
        SharedPreferences.Editor putInt = edit.putInt("smart_max_count_" + str, i);
        putInt.putInt("smart_delay_" + str, i2).apply();
        z39 z39Var = this.c;
        if (z39Var != null) {
            z39Var.g(this.J);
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
                        str = fi6.M0(2131751558, null);
                    } else {
                        str = ringtone.getTitle(getParentActivity());
                    }
                } else if (uri.equals(Settings.System.DEFAULT_NOTIFICATION_URI)) {
                    str = fi6.M0(2131744914, null);
                } else {
                    str = ringtone.getTitle(getParentActivity());
                }
                ringtone.stop();
            }
            SharedPreferences.Editor edit = ij7.s1(this.currentAccount).Z3.edit();
            String p = mx7.p(this.f, this.h, false);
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
            z39 z39Var = this.c;
            if (z39Var != null) {
                if (i == 13) {
                    i3 = this.S;
                } else {
                    i3 = this.H;
                }
                z39Var.g(i3);
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b49.onFragmentCreate():boolean");
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (!this.c0) {
            String p = mx7.p(this.f, this.h, false);
            SharedPreferences.Editor edit = ij7.s1(this.currentAccount).Z3.edit();
            edit.putBoolean("custom_" + p, true).apply();
        }
        ov7.f(this.currentAccount).n(this, ov7.h0);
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
            zf4.g(e, true);
        }
    }

    @Override
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        bm.E2(this.w.e);
        if (!this.n) {
            this.a.addView(this.w.e, x2f.e(42, 42, 53));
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
            rxb rxbVar = this.e;
            Parcelable parcelable = null;
            if (i == i2) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rxbVar, context);
                String M0 = fi6.M0(2131745741, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = fi6.M0(2131745742, null);
                alertDialog$Builder.j(fi6.M0(2131745757, null), new w39(this, str));
                alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                showDialog(deVar);
                TextView textView = (TextView) deVar.d(-1);
                if (textView != null) {
                    xyb.X(textView, vxb.k7, null);
                }
            } else if (i == this.H) {
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", this.f);
                bundle.putLong("topic_id", this.h);
                presentFragment(new ey7(bundle, rxbVar));
            } else if (i == this.S) {
                try {
                    Intent intent = new Intent("android.intent.action.RINGTONE_PICKER");
                    intent.putExtra("android.intent.extra.ringtone.TYPE", 1);
                    intent.putExtra("android.intent.extra.ringtone.SHOW_DEFAULT", true);
                    intent.putExtra("android.intent.extra.ringtone.SHOW_SILENT", true);
                    intent.putExtra("android.intent.extra.ringtone.DEFAULT_URI", RingtoneManager.getDefaultUri(1));
                    SharedPreferences sharedPreferences = ij7.s1(this.currentAccount).Z3;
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
                    zf4.g(e, true);
                }
            } else if (i == this.I) {
                Activity parentActivity = getParentActivity();
                Runnable runnable = new Runnable(this) {
                    public final b49 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r2;
                        b49 b49Var = this.b;
                        switch (b) {
                            case 0:
                                z39 z39Var = b49Var.c;
                                if (z39Var != null) {
                                    z39Var.g(b49Var.I);
                                    return;
                                }
                                return;
                            case 1:
                                z39 z39Var2 = b49Var.c;
                                if (z39Var2 != null) {
                                    z39Var2.g(b49Var.T);
                                    return;
                                }
                                return;
                            case 2:
                                z39 z39Var3 = b49Var.c;
                                if (z39Var3 != null) {
                                    z39Var3.g(b49Var.K);
                                    return;
                                }
                                return;
                            default:
                                z39 z39Var4 = b49Var.c;
                                if (z39Var4 != null) {
                                    z39Var4.g(b49Var.W);
                                    return;
                                }
                                return;
                        }
                    }
                };
                Pattern pattern = dk.a;
                long j = this.f;
                if (j != 0) {
                    str3 = a37.n(j, "vibrate_");
                } else {
                    str3 = "vibrate_messages";
                }
                showDialog(dk.V(parentActivity, j, this.h, str3, runnable, this.e));
            } else {
                int i3 = 2;
                if (i == this.F) {
                    tub tubVar = (tub) view;
                    boolean z = !tubVar.e.h;
                    this.r = z;
                    tubVar.setChecked(z);
                    int childCount = this.b.getChildCount();
                    ArrayList arrayList = new ArrayList();
                    for (int i4 = 0; i4 < childCount; i4++) {
                        kf9 kf9Var = (kf9) this.b.V(this.b.getChildAt(i4));
                        int i5 = kf9Var.f;
                        View view2 = kf9Var.a;
                        int b = kf9Var.b();
                        if (b != this.F && b != this.Y) {
                            if (i5 != 0) {
                                if (i5 != 1) {
                                    if (i5 != 2) {
                                        if (i5 != 3) {
                                            if (i5 != 4) {
                                                if (i5 == 7 && b == this.G) {
                                                    ((tub) view2).e(arrayList, this.r);
                                                }
                                            } else {
                                                ((hb9) view2).b(arrayList, this.r);
                                            }
                                        } else {
                                            ((vub) view2).a(arrayList, this.r);
                                        }
                                    } else {
                                        ((fvb) view2).c(arrayList, this.r);
                                    }
                                } else {
                                    ((nwb) view2).a(arrayList, this.r);
                                }
                            } else {
                                ((tl5) view2).a(arrayList, this.r);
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
                        this.d.addListener(new w09(this, (byte) 1));
                        this.d.setDuration(150L);
                        this.d.start();
                    }
                } else if (i == this.G) {
                    tub tubVar2 = (tub) view;
                    Switch r3 = tubVar2.e;
                    ij7.s1(this.currentAccount).Z3.edit().putBoolean(o40.j("content_preview_", str), !r3.h).apply();
                    tubVar2.setChecked(!r3.h);
                } else if (i == this.T) {
                    showDialog(dk.V(getParentActivity(), this.f, this.h, o40.j("calls_vibrate_", str), new Runnable(this) {
                        public final b49 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r2;
                            b49 b49Var = this.b;
                            switch (b2) {
                                case 0:
                                    z39 z39Var = b49Var.c;
                                    if (z39Var != null) {
                                        z39Var.g(b49Var.I);
                                        return;
                                    }
                                    return;
                                case 1:
                                    z39 z39Var2 = b49Var.c;
                                    if (z39Var2 != null) {
                                        z39Var2.g(b49Var.T);
                                        return;
                                    }
                                    return;
                                case 2:
                                    z39 z39Var3 = b49Var.c;
                                    if (z39Var3 != null) {
                                        z39Var3.g(b49Var.K);
                                        return;
                                    }
                                    return;
                                default:
                                    z39 z39Var4 = b49Var.c;
                                    if (z39Var4 != null) {
                                        z39Var4.g(b49Var.W);
                                        return;
                                    }
                                    return;
                            }
                        }
                    }, this.e));
                } else if (i == this.K) {
                    showDialog(dk.F(getParentActivity(), this.f, this.h, -1, new Runnable(this) {
                        public final b49 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r2;
                            b49 b49Var = this.b;
                            switch (b2) {
                                case 0:
                                    z39 z39Var = b49Var.c;
                                    if (z39Var != null) {
                                        z39Var.g(b49Var.I);
                                        return;
                                    }
                                    return;
                                case 1:
                                    z39 z39Var2 = b49Var.c;
                                    if (z39Var2 != null) {
                                        z39Var2.g(b49Var.T);
                                        return;
                                    }
                                    return;
                                case 2:
                                    z39 z39Var3 = b49Var.c;
                                    if (z39Var3 != null) {
                                        z39Var3.g(b49Var.K);
                                        return;
                                    }
                                    return;
                                default:
                                    z39 z39Var4 = b49Var.c;
                                    if (z39Var4 != null) {
                                        z39Var4.g(b49Var.W);
                                        return;
                                    }
                                    return;
                            }
                        }
                    }, this.e));
                } else if (i == this.J) {
                    if (getParentActivity() != null) {
                        SharedPreferences sharedPreferences2 = ij7.s1(this.currentAccount).Z3;
                        int g = a37.g("smart_max_count_", str, sharedPreferences2, 2);
                        int g2 = a37.g("smart_delay_", str, sharedPreferences2, 180);
                        if (g != 0) {
                            i3 = g;
                        }
                        Activity parentActivity2 = getParentActivity();
                        w39 w39Var = new w39(this, str);
                        Pattern pattern2 = dk.a;
                        if (parentActivity2 != null) {
                            int i6 = vxb.d5;
                            if (rxbVar != null) {
                                v0 = rxbVar.f(i6);
                                v02 = rxbVar.f(vxb.b5);
                                rxbVar.f(vxb.sj);
                                rxbVar.f(vxb.wj);
                                rxbVar.f(vxb.y8);
                                rxbVar.f(vxb.A8);
                                rxbVar.f(vxb.c6);
                                v03 = rxbVar.f(vxb.Bi);
                                v04 = rxbVar.f(vxb.xi);
                                v05 = rxbVar.f(vxb.zi);
                            } else {
                                v0 = vxb.v0(null, i6, false);
                                v02 = vxb.v0(null, vxb.b5, false);
                                vxb.v0(null, vxb.sj, false);
                                vxb.v0(null, vxb.wj, false);
                                vxb.v0(null, vxb.y8, false);
                                vxb.v0(null, vxb.A8, false);
                                vxb.v0(null, vxb.c6, false);
                                v03 = vxb.v0(null, vxb.Bi, false);
                                v04 = vxb.v0(null, vxb.xi, false);
                                v05 = vxb.v0(null, vxb.zi, false);
                            }
                            int i7 = v04;
                            int i8 = v05;
                            rjd rjdVar = new rjd(parentActivity2, rxbVar);
                            Object obj = rjdVar.a;
                            ((vy0) obj).u0 = false;
                            ly7 ly7Var = new ly7(parentActivity2, rxbVar);
                            ly7Var.setMinValue(0);
                            ly7Var.setMaxValue(10);
                            ly7Var.setTextColor(v0);
                            ly7Var.setValue(i3 - 1);
                            ly7Var.setWrapSelectorWheel(false);
                            ly7Var.setFormatter(new e((byte) 28));
                            ly7 ly7Var2 = new ly7(parentActivity2, rxbVar);
                            ly7Var2.setMinValue(0);
                            ly7Var2.setMaxValue(10);
                            ly7Var2.setTextColor(v0);
                            ly7Var2.setValue((g2 / 60) - 1);
                            ly7Var2.setWrapSelectorWheel(false);
                            ly7Var2.setFormatter(new e((byte) 29));
                            ly7 ly7Var3 = new ly7(parentActivity2, rxbVar);
                            ly7Var3.setMinValue(0);
                            ly7Var3.setMaxValue(0);
                            ly7Var3.setTextColor(v0);
                            ly7Var3.setValue(0);
                            ly7Var3.setWrapSelectorWheel(false);
                            ly7Var3.setFormatter(new vg((byte) 0));
                            ui uiVar = new ui(parentActivity2, ly7Var, ly7Var2, ly7Var3, (byte) 5);
                            uiVar.setOrientation(1);
                            FrameLayout frameLayout = new FrameLayout(parentActivity2);
                            uiVar.addView(frameLayout, x2f.t(-1, -2, 51, 22, 0, 0, 4));
                            TextView textView2 = new TextView(parentActivity2);
                            textView2.setText(fi6.M0(2131747763, null));
                            textView2.setTextColor(v0);
                            zu2.r(textView2, 1, 20.0f);
                            frameLayout.addView(textView2, x2f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                            textView2.setOnTouchListener(new s8((byte) 5));
                            LinearLayout linearLayout = new LinearLayout(parentActivity2);
                            linearLayout.setOrientation(0);
                            linearLayout.setWeightSum(1.0f);
                            uiVar.addView(linearLayout, x2f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                            ac acVar = new ac(parentActivity2, (byte) 5);
                            linearLayout.addView(ly7Var, x2f.l(0.4f, 0, 270));
                            linearLayout.addView(ly7Var3, x2f.p(0, -2, 0.2f, 16));
                            linearLayout.addView(ly7Var2, x2f.l(0.4f, 0, 270));
                            acVar.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
                            acVar.setGravity(17);
                            acVar.setTextColor(v03);
                            acVar.setTextSize(1, 14.0f);
                            acVar.setTypeface(bm.o());
                            int M = bm.M(8.0f);
                            acVar.setBackgroundDrawable(vxb.g0(M, M, M, M, i7, i8, i8));
                            acVar.setText(fi6.M0(2131753852, null));
                            uiVar.addView(acVar, x2f.t(-1, 48, 83, 16, 15, 16, 16));
                            vg vgVar = new vg((byte) 18);
                            ly7Var.setOnValueChangedListener(vgVar);
                            ly7Var2.setOnValueChangedListener(vgVar);
                            acVar.setOnClickListener(new wg(ly7Var, ly7Var2, w39Var, rjdVar, (byte) 0));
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
                            public final b49 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b2 = r2;
                                b49 b49Var = this.b;
                                switch (b2) {
                                    case 0:
                                        z39 z39Var = b49Var.c;
                                        if (z39Var != null) {
                                            z39Var.g(b49Var.I);
                                            return;
                                        }
                                        return;
                                    case 1:
                                        z39 z39Var2 = b49Var.c;
                                        if (z39Var2 != null) {
                                            z39Var2.g(b49Var.T);
                                            return;
                                        }
                                        return;
                                    case 2:
                                        z39 z39Var3 = b49Var.c;
                                        if (z39Var3 != null) {
                                            z39Var3.g(b49Var.K);
                                            return;
                                        }
                                        return;
                                    default:
                                        z39 z39Var4 = b49Var.c;
                                        if (z39Var4 != null) {
                                            z39Var4.g(b49Var.W);
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, this.e));
                    }
                } else if (i == this.N) {
                    ij7.s1(this.currentAccount).Z3.edit().putInt("popup_" + str, 1).apply();
                    ((hb9) view).a(true, true);
                    View findViewWithTag = this.b.findViewWithTag(2);
                    if (findViewWithTag != null) {
                        ((hb9) findViewWithTag).a(false, true);
                    }
                } else if (i == this.O) {
                    ij7.s1(this.currentAccount).Z3.edit().putInt("popup_" + str, 2).apply();
                    ((hb9) view).a(true, true);
                    View findViewWithTag2 = this.b.findViewWithTag(1);
                    if (findViewWithTag2 != null) {
                        ((hb9) findViewWithTag2).a(false, true);
                    }
                } else if (i == this.Q) {
                    tub tubVar3 = (tub) view;
                    boolean z2 = tubVar3.e.h;
                    boolean z3 = !z2;
                    tubVar3.setChecked(z3);
                    SharedPreferences.Editor edit = ij7.s1(this.currentAccount).Z3.edit();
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
