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
public final class h49 extends e implements qv7 {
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
    public gg9 b;
    public boolean b0;
    public f49 c;
    public boolean c0;
    public AnimatorSet d;
    public final cyb e;
    public final long f;
    public final long h;
    public final boolean n;
    public boolean r;
    public g49 s;
    public aa2 w;
    public int x;
    public int y;

    public h49(Bundle bundle, cyb cybVar) {
        super(bundle);
        this.e = cybVar;
        this.f = bundle.getLong("dialog_id");
        this.h = bundle.getLong("topic_id");
        this.n = bundle.getBoolean("exception", false);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(gyb.O7));
        hashSet.add(Integer.valueOf(gyb.N7));
        hashSet.add(Integer.valueOf(gyb.M7));
        hashSet.add(Integer.valueOf(gyb.L7));
        hashSet.add(Integer.valueOf(gyb.K7));
        hashSet.add(Integer.valueOf(gyb.J7));
        hashSet.add(Integer.valueOf(gyb.I7));
        hashSet.add(Integer.valueOf(gyb.D7));
        hashSet.add(Integer.valueOf(gyb.A6));
        hashSet.add(Integer.valueOf(gyb.t6));
        hashSet.add(Integer.valueOf(gyb.b7));
        hashSet.add(Integer.valueOf(gyb.a7));
        hashSet.add(Integer.valueOf(gyb.v6));
        hashSet.add(Integer.valueOf(gyb.C6));
        hashSet.add(Integer.valueOf(gyb.F6));
        hashSet.add(Integer.valueOf(gyb.X6));
        hashSet.add(Integer.valueOf(gyb.c6));
        hashSet.add(Integer.valueOf(gyb.n8));
        hashSet.add(Integer.valueOf(gyb.u8));
        hashSet.add(Integer.valueOf(gyb.m8));
        hashSet.add(Integer.valueOf(gyb.X5));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        long j = this.f;
        long j2 = this.h;
        String p = sx7.p(j, j2, false);
        this.simpleActionBar.setActionBarMenuOnItemClick(new e49(this, p));
        cyb cybVar = this.e;
        aa2 aa2Var = new aa2(context, null, false, cybVar);
        this.w = aa2Var;
        aa2Var.setOccupyStatusBar(!bm.R1());
        if (j < 0) {
            if (j2 != 0) {
                TLRPC.TL_forumTopic f = getMessagesController().j4.f(-j, j2);
                ps4.p(this.w.getAvatarImageView(), f, false, true, cybVar);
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
        eva evaVar = this.simpleActionBar;
        if (this.n) {
            evaVar.setSubtitle(ki6.M0(2131747537, null));
            this.simpleActionBar.C(1, ki6.M0(2131745586, null), null, null);
        } else {
            evaVar.setSubtitle(ki6.M0(2131751643, null));
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        gg9 gg9Var = new gg9(context, null);
        this.b = gg9Var;
        gg9Var.y1();
        this.b.setSectionsDrawBackground(true);
        frameLayout.addView(this.b, l3f.c(-1.0f, -1));
        gg9 gg9Var2 = this.b;
        f49 f49Var = new f49(this, context);
        this.c = f49Var;
        gg9Var2.setAdapter(f49Var);
        this.b.setItemAnimator(null);
        this.b.setLayoutAnimation(null);
        this.b.setLayoutManager(new ys((byte) 14));
        this.b.setOnItemClickListener(new is((qv7) this, context, (Object) p, (byte) 3));
        this.a = frameLayout;
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == uv7.h0) {
            try {
                this.c.f();
            } catch (Exception unused) {
            }
        }
    }

    @Override
    public final gg9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final cyb getResourceProvider() {
        return this.e;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        fc2 fc2Var = new fc2(this, (byte) 7);
        arrayList.add(new kzb(this.b, 0, new Class[]{evb.class}, new String[]{"checkBox"}, (Drawable[]) null, (jzb) null, gyb.G6));
        arrayList.add(new kzb(this.b, 0, new Class[]{evb.class}, new String[]{"checkBox"}, (Drawable[]) null, (jzb) null, gyb.H6));
        arrayList.add(new kzb(this.b, 0, new Class[]{dlc.class}, new String[]{"statusColor"}, (Drawable[]) null, fc2Var, gyb.s6));
        arrayList.add(new kzb(this.b, 0, new Class[]{dlc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, fc2Var, gyb.h6));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void n0(String str) {
        this.c0 = true;
        SharedPreferences.Editor edit = oj7.s1(this.currentAccount).Z3.edit();
        SharedPreferences.Editor putBoolean = edit.putBoolean("custom_" + str, false);
        putBoolean.remove("notify2_" + str).apply();
        finishFragment();
        g49 g49Var = this.s;
        if (g49Var != null) {
            g49Var.f();
        }
    }

    public final void o0(int i, int i2, String str) {
        SharedPreferences.Editor edit = oj7.s1(this.currentAccount).Z3.edit();
        SharedPreferences.Editor putInt = edit.putInt("smart_max_count_" + str, i);
        putInt.putInt("smart_delay_" + str, i2).apply();
        f49 f49Var = this.c;
        if (f49Var != null) {
            f49Var.g(this.J);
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
                        str = ki6.M0(2131751558, null);
                    } else {
                        str = ringtone.getTitle(getParentActivity());
                    }
                } else if (uri.equals(Settings.System.DEFAULT_NOTIFICATION_URI)) {
                    str = ki6.M0(2131744914, null);
                } else {
                    str = ringtone.getTitle(getParentActivity());
                }
                ringtone.stop();
            }
            SharedPreferences.Editor edit = oj7.s1(this.currentAccount).Z3.edit();
            String p = sx7.p(this.f, this.h, false);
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
            f49 f49Var = this.c;
            if (f49Var != null) {
                if (i == 13) {
                    i3 = this.S;
                } else {
                    i3 = this.H;
                }
                f49Var.g(i3);
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h49.onFragmentCreate():boolean");
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (!this.c0) {
            String p = sx7.p(this.f, this.h, false);
            SharedPreferences.Editor edit = oj7.s1(this.currentAccount).Z3.edit();
            edit.putBoolean("custom_" + p, true).apply();
        }
        uv7.f(this.currentAccount).n(this, uv7.h0);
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
            this.a.addView(this.w.e, l3f.e(42, 42, 53));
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
            cyb cybVar = this.e;
            Parcelable parcelable = null;
            if (i == i2) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, cybVar, context);
                String M0 = ki6.M0(2131745741, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = ki6.M0(2131745742, null);
                alertDialog$Builder.j(ki6.M0(2131745757, null), new c49(this, str));
                alertDialog$Builder.g(ki6.M0(2131752564, null), null);
                showDialog(deVar);
                TextView textView = (TextView) deVar.d(-1);
                if (textView != null) {
                    izb.X(textView, gyb.k7, null);
                }
            } else if (i == this.H) {
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", this.f);
                bundle.putLong("topic_id", this.h);
                presentFragment(new ky7(bundle, cybVar));
            } else if (i == this.S) {
                try {
                    Intent intent = new Intent("android.intent.action.RINGTONE_PICKER");
                    intent.putExtra("android.intent.extra.ringtone.TYPE", 1);
                    intent.putExtra("android.intent.extra.ringtone.SHOW_DEFAULT", true);
                    intent.putExtra("android.intent.extra.ringtone.SHOW_SILENT", true);
                    intent.putExtra("android.intent.extra.ringtone.DEFAULT_URI", RingtoneManager.getDefaultUri(1));
                    SharedPreferences sharedPreferences = oj7.s1(this.currentAccount).Z3;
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
                    public final h49 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r2;
                        h49 h49Var = this.b;
                        switch (b) {
                            case 0:
                                f49 f49Var = h49Var.c;
                                if (f49Var != null) {
                                    f49Var.g(h49Var.I);
                                    return;
                                }
                                return;
                            case 1:
                                f49 f49Var2 = h49Var.c;
                                if (f49Var2 != null) {
                                    f49Var2.g(h49Var.T);
                                    return;
                                }
                                return;
                            case 2:
                                f49 f49Var3 = h49Var.c;
                                if (f49Var3 != null) {
                                    f49Var3.g(h49Var.K);
                                    return;
                                }
                                return;
                            default:
                                f49 f49Var4 = h49Var.c;
                                if (f49Var4 != null) {
                                    f49Var4.g(h49Var.W);
                                    return;
                                }
                                return;
                        }
                    }
                };
                Pattern pattern = dk.a;
                long j = this.f;
                if (j != 0) {
                    str3 = g37.n(j, "vibrate_");
                } else {
                    str3 = "vibrate_messages";
                }
                showDialog(dk.V(parentActivity, j, this.h, str3, runnable, this.e));
            } else {
                int i3 = 2;
                if (i == this.F) {
                    evb evbVar = (evb) view;
                    boolean z = !evbVar.e.h;
                    this.r = z;
                    evbVar.setChecked(z);
                    int childCount = this.b.getChildCount();
                    ArrayList arrayList = new ArrayList();
                    for (int i4 = 0; i4 < childCount; i4++) {
                        qf9 qf9Var = (qf9) this.b.V(this.b.getChildAt(i4));
                        int i5 = qf9Var.f;
                        View view2 = qf9Var.a;
                        int b = qf9Var.b();
                        if (b != this.F && b != this.Y) {
                            if (i5 != 0) {
                                if (i5 != 1) {
                                    if (i5 != 2) {
                                        if (i5 != 3) {
                                            if (i5 != 4) {
                                                if (i5 == 7 && b == this.G) {
                                                    ((evb) view2).e(arrayList, this.r);
                                                }
                                            } else {
                                                ((nb9) view2).b(arrayList, this.r);
                                            }
                                        } else {
                                            ((gvb) view2).a(arrayList, this.r);
                                        }
                                    } else {
                                        ((qvb) view2).c(arrayList, this.r);
                                    }
                                } else {
                                    ((ywb) view2).a(arrayList, this.r);
                                }
                            } else {
                                ((yl5) view2).a(arrayList, this.r);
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
                        this.d.addListener(new c19(this, (byte) 1));
                        this.d.setDuration(150L);
                        this.d.start();
                    }
                } else if (i == this.G) {
                    evb evbVar2 = (evb) view;
                    Switch r3 = evbVar2.e;
                    oj7.s1(this.currentAccount).Z3.edit().putBoolean(o40.j("content_preview_", str), !r3.h).apply();
                    evbVar2.setChecked(!r3.h);
                } else if (i == this.T) {
                    showDialog(dk.V(getParentActivity(), this.f, this.h, o40.j("calls_vibrate_", str), new Runnable(this) {
                        public final h49 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r2;
                            h49 h49Var = this.b;
                            switch (b2) {
                                case 0:
                                    f49 f49Var = h49Var.c;
                                    if (f49Var != null) {
                                        f49Var.g(h49Var.I);
                                        return;
                                    }
                                    return;
                                case 1:
                                    f49 f49Var2 = h49Var.c;
                                    if (f49Var2 != null) {
                                        f49Var2.g(h49Var.T);
                                        return;
                                    }
                                    return;
                                case 2:
                                    f49 f49Var3 = h49Var.c;
                                    if (f49Var3 != null) {
                                        f49Var3.g(h49Var.K);
                                        return;
                                    }
                                    return;
                                default:
                                    f49 f49Var4 = h49Var.c;
                                    if (f49Var4 != null) {
                                        f49Var4.g(h49Var.W);
                                        return;
                                    }
                                    return;
                            }
                        }
                    }, this.e));
                } else if (i == this.K) {
                    showDialog(dk.F(getParentActivity(), this.f, this.h, -1, new Runnable(this) {
                        public final h49 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r2;
                            h49 h49Var = this.b;
                            switch (b2) {
                                case 0:
                                    f49 f49Var = h49Var.c;
                                    if (f49Var != null) {
                                        f49Var.g(h49Var.I);
                                        return;
                                    }
                                    return;
                                case 1:
                                    f49 f49Var2 = h49Var.c;
                                    if (f49Var2 != null) {
                                        f49Var2.g(h49Var.T);
                                        return;
                                    }
                                    return;
                                case 2:
                                    f49 f49Var3 = h49Var.c;
                                    if (f49Var3 != null) {
                                        f49Var3.g(h49Var.K);
                                        return;
                                    }
                                    return;
                                default:
                                    f49 f49Var4 = h49Var.c;
                                    if (f49Var4 != null) {
                                        f49Var4.g(h49Var.W);
                                        return;
                                    }
                                    return;
                            }
                        }
                    }, this.e));
                } else if (i == this.J) {
                    if (getParentActivity() != null) {
                        SharedPreferences sharedPreferences2 = oj7.s1(this.currentAccount).Z3;
                        int g = g37.g("smart_max_count_", str, sharedPreferences2, 2);
                        int g2 = g37.g("smart_delay_", str, sharedPreferences2, 180);
                        if (g != 0) {
                            i3 = g;
                        }
                        Activity parentActivity2 = getParentActivity();
                        c49 c49Var = new c49(this, str);
                        Pattern pattern2 = dk.a;
                        if (parentActivity2 != null) {
                            int i6 = gyb.d5;
                            if (cybVar != null) {
                                v0 = cybVar.f(i6);
                                v02 = cybVar.f(gyb.b5);
                                cybVar.f(gyb.sj);
                                cybVar.f(gyb.wj);
                                cybVar.f(gyb.y8);
                                cybVar.f(gyb.A8);
                                cybVar.f(gyb.c6);
                                v03 = cybVar.f(gyb.Bi);
                                v04 = cybVar.f(gyb.xi);
                                v05 = cybVar.f(gyb.zi);
                            } else {
                                v0 = gyb.v0(null, i6, false);
                                v02 = gyb.v0(null, gyb.b5, false);
                                gyb.v0(null, gyb.sj, false);
                                gyb.v0(null, gyb.wj, false);
                                gyb.v0(null, gyb.y8, false);
                                gyb.v0(null, gyb.A8, false);
                                gyb.v0(null, gyb.c6, false);
                                v03 = gyb.v0(null, gyb.Bi, false);
                                v04 = gyb.v0(null, gyb.xi, false);
                                v05 = gyb.v0(null, gyb.zi, false);
                            }
                            int i7 = v04;
                            int i8 = v05;
                            ekd ekdVar = new ekd(parentActivity2, cybVar);
                            Object obj = ekdVar.a;
                            ((vy0) obj).u0 = false;
                            ry7 ry7Var = new ry7(parentActivity2, cybVar);
                            ry7Var.setMinValue(0);
                            ry7Var.setMaxValue(10);
                            ry7Var.setTextColor(v0);
                            ry7Var.setValue(i3 - 1);
                            ry7Var.setWrapSelectorWheel(false);
                            ry7Var.setFormatter(new e((byte) 28));
                            ry7 ry7Var2 = new ry7(parentActivity2, cybVar);
                            ry7Var2.setMinValue(0);
                            ry7Var2.setMaxValue(10);
                            ry7Var2.setTextColor(v0);
                            ry7Var2.setValue((g2 / 60) - 1);
                            ry7Var2.setWrapSelectorWheel(false);
                            ry7Var2.setFormatter(new e((byte) 29));
                            ry7 ry7Var3 = new ry7(parentActivity2, cybVar);
                            ry7Var3.setMinValue(0);
                            ry7Var3.setMaxValue(0);
                            ry7Var3.setTextColor(v0);
                            ry7Var3.setValue(0);
                            ry7Var3.setWrapSelectorWheel(false);
                            ry7Var3.setFormatter(new vg((byte) 0));
                            ui uiVar = new ui(parentActivity2, ry7Var, ry7Var2, ry7Var3, (byte) 5);
                            uiVar.setOrientation(1);
                            FrameLayout frameLayout = new FrameLayout(parentActivity2);
                            uiVar.addView(frameLayout, l3f.t(-1, -2, 51, 22, 0, 0, 4));
                            TextView textView2 = new TextView(parentActivity2);
                            textView2.setText(ki6.M0(2131747763, null));
                            textView2.setTextColor(v0);
                            zu2.r(textView2, 1, 20.0f);
                            frameLayout.addView(textView2, l3f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                            textView2.setOnTouchListener(new s8((byte) 5));
                            LinearLayout linearLayout = new LinearLayout(parentActivity2);
                            linearLayout.setOrientation(0);
                            linearLayout.setWeightSum(1.0f);
                            uiVar.addView(linearLayout, l3f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                            ac acVar = new ac(parentActivity2, (byte) 5);
                            linearLayout.addView(ry7Var, l3f.l(0.4f, 0, 270));
                            linearLayout.addView(ry7Var3, l3f.p(0, -2, 0.2f, 16));
                            linearLayout.addView(ry7Var2, l3f.l(0.4f, 0, 270));
                            acVar.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
                            acVar.setGravity(17);
                            acVar.setTextColor(v03);
                            acVar.setTextSize(1, 14.0f);
                            acVar.setTypeface(bm.o());
                            int M = bm.M(8.0f);
                            acVar.setBackgroundDrawable(gyb.g0(M, M, M, M, i7, i8, i8));
                            acVar.setText(ki6.M0(2131753852, null));
                            uiVar.addView(acVar, l3f.t(-1, 48, 83, 16, 15, 16, 16));
                            vg vgVar = new vg((byte) 18);
                            ry7Var.setOnValueChangedListener(vgVar);
                            ry7Var2.setOnValueChangedListener(vgVar);
                            acVar.setOnClickListener(new wg(ry7Var, ry7Var2, c49Var, ekdVar, (byte) 0));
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
                            public final h49 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b2 = r2;
                                h49 h49Var = this.b;
                                switch (b2) {
                                    case 0:
                                        f49 f49Var = h49Var.c;
                                        if (f49Var != null) {
                                            f49Var.g(h49Var.I);
                                            return;
                                        }
                                        return;
                                    case 1:
                                        f49 f49Var2 = h49Var.c;
                                        if (f49Var2 != null) {
                                            f49Var2.g(h49Var.T);
                                            return;
                                        }
                                        return;
                                    case 2:
                                        f49 f49Var3 = h49Var.c;
                                        if (f49Var3 != null) {
                                            f49Var3.g(h49Var.K);
                                            return;
                                        }
                                        return;
                                    default:
                                        f49 f49Var4 = h49Var.c;
                                        if (f49Var4 != null) {
                                            f49Var4.g(h49Var.W);
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, this.e));
                    }
                } else if (i == this.N) {
                    oj7.s1(this.currentAccount).Z3.edit().putInt("popup_" + str, 1).apply();
                    ((nb9) view).a(true, true);
                    View findViewWithTag = this.b.findViewWithTag(2);
                    if (findViewWithTag != null) {
                        ((nb9) findViewWithTag).a(false, true);
                    }
                } else if (i == this.O) {
                    oj7.s1(this.currentAccount).Z3.edit().putInt("popup_" + str, 2).apply();
                    ((nb9) view).a(true, true);
                    View findViewWithTag2 = this.b.findViewWithTag(1);
                    if (findViewWithTag2 != null) {
                        ((nb9) findViewWithTag2).a(false, true);
                    }
                } else if (i == this.Q) {
                    evb evbVar3 = (evb) view;
                    boolean z2 = evbVar3.e.h;
                    boolean z3 = !z2;
                    evbVar3.setChecked(z3);
                    SharedPreferences.Editor edit = oj7.s1(this.currentAccount).Z3.edit();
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
