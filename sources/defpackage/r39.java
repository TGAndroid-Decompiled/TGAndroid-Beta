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
public final class r39 extends e implements uv7 {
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
    public kf9 b;
    public int b0;
    public p39 c;
    public int c0;
    public AnimatorSet d;
    public int d0;
    public final wie e;
    public boolean e0;
    public final long f;
    public boolean f0;
    public final long h;
    public final boolean n;
    public boolean r;
    public q39 s;
    public u92 w;
    public int x;
    public int y;

    public r39(Bundle bundle, wie wieVar) {
        super(bundle);
        this.e = wieVar;
        this.f = bundle.getLong("dialog_id");
        this.h = bundle.getLong("topic_id");
        this.n = bundle.getBoolean("exception", false);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(aje.O7));
        hashSet.add(Integer.valueOf(aje.N7));
        hashSet.add(Integer.valueOf(aje.M7));
        hashSet.add(Integer.valueOf(aje.L7));
        hashSet.add(Integer.valueOf(aje.K7));
        hashSet.add(Integer.valueOf(aje.J7));
        hashSet.add(Integer.valueOf(aje.I7));
        hashSet.add(Integer.valueOf(aje.D7));
        hashSet.add(Integer.valueOf(aje.A6));
        hashSet.add(Integer.valueOf(aje.t6));
        hashSet.add(Integer.valueOf(aje.b7));
        hashSet.add(Integer.valueOf(aje.a7));
        hashSet.add(Integer.valueOf(aje.v6));
        hashSet.add(Integer.valueOf(aje.C6));
        hashSet.add(Integer.valueOf(aje.F6));
        hashSet.add(Integer.valueOf(aje.X6));
        hashSet.add(Integer.valueOf(aje.c6));
        hashSet.add(Integer.valueOf(aje.n8));
        hashSet.add(Integer.valueOf(aje.u8));
        hashSet.add(Integer.valueOf(aje.m8));
        hashSet.add(Integer.valueOf(aje.X5));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        long j = this.f;
        long j2 = this.h;
        String p = xx7.p(j, j2, false);
        this.simpleActionBar.setActionBarMenuOnItemClick(new gb2(this, p, (byte) 2));
        wie wieVar = this.e;
        u92 u92Var = new u92(context, null, false, wieVar);
        this.w = u92Var;
        u92Var.setOccupyStatusBar(!nm.S1());
        if (j < 0) {
            if (j2 != 0) {
                TLRPC.TL_forumTopic g = getMessagesController().m4.g(-j, j2);
                kt4.p(this.w.getAvatarImageView(), g, false, true, wieVar);
                this.simpleActionBar.setTitle(g.title);
            } else {
                tub O0 = getMessagesController().O0(Long.valueOf(-j));
                this.w.setChatAvatar(O0);
                this.simpleActionBar.setTitle(O0.title);
            }
        } else {
            qzc b2 = getMessagesController().b2(Long.valueOf(j));
            if (b2 != null) {
                this.w.setUserAvatar(b2);
                this.simpleActionBar.setTitle(hx2.m(0, b2.first_name, b2.last_name));
            }
        }
        mta mtaVar = this.simpleActionBar;
        if (this.n) {
            mtaVar.setSubtitle(ki6.M0(2131747460, null));
            this.simpleActionBar.D(1, ki6.M0(2131745508, null), null, null);
        } else {
            mtaVar.setSubtitle(ki6.M0(2131751607, null));
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        kf9 kf9Var = new kf9(context, null);
        this.b = kf9Var;
        kf9Var.z1();
        this.b.setSectionsDrawBackground(true);
        frameLayout.addView(this.b, nqh.c(-1.0f, -1));
        kf9 kf9Var2 = this.b;
        p39 p39Var = new p39(this, context);
        this.c = p39Var;
        kf9Var2.setAdapter(p39Var);
        this.b.setItemAnimator(null);
        this.b.setLayoutAnimation(null);
        this.b.setLayoutManager(new lt((byte) 14));
        this.b.setOnItemClickListener(new us((uv7) this, context, (Object) p, (byte) 3));
        this.a = frameLayout;
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.h0) {
            try {
                this.c.f();
            } catch (Exception unused) {
            }
        }
    }

    @Override
    public final kf9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final wie getResourceProvider() {
        return this.e;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        yb2 yb2Var = new yb2(this, (byte) 7);
        arrayList.add(new eke(this.b, 0, new Class[]{xfe.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, aje.G6));
        arrayList.add(new eke(this.b, 0, new Class[]{xfe.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, aje.H6));
        arrayList.add(new eke(this.b, 0, new Class[]{x5f.class}, new String[]{"statusColor"}, (Drawable[]) null, yb2Var, aje.s6));
        arrayList.add(new eke(this.b, 0, new Class[]{x5f.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, yb2Var, aje.h6));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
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
                        str = ki6.M0(2131751522, null);
                    } else {
                        str = ringtone.getTitle(getParentActivity());
                    }
                } else if (uri.equals(Settings.System.DEFAULT_NOTIFICATION_URI)) {
                    str = ki6.M0(2131744807, null);
                } else {
                    str = ringtone.getTitle(getParentActivity());
                }
                ringtone.stop();
            }
            SharedPreferences.Editor edit = gj7.w1(this.currentAccount).c4.edit();
            String p = xx7.p(this.f, this.h, false);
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
            p39 p39Var = this.c;
            if (p39Var != null) {
                if (i == 13) {
                    i3 = this.V;
                } else {
                    i3 = this.K;
                }
                p39Var.g(i3);
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r39.onFragmentCreate():boolean");
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (!this.f0) {
            String p = xx7.p(this.f, this.h, false);
            SharedPreferences.Editor edit = gj7.w1(this.currentAccount).c4.edit();
            edit.putBoolean("custom_" + p, true).apply();
        }
        yv7.f(this.currentAccount).n(this, yv7.h0);
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        super.onInsets(i, i2, i3, i4);
        nm.A3(this.w.e, 0, ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() - nm.M(42.0f)) / 2) + this.mSystemInsets.b, nm.M(6.0f), 0);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        nm.F2(this.w.e);
        if (!this.n) {
            this.a.addView(this.w.e, nqh.e(42, 42, 53));
        }
        nm.A3(this.w.e, 0, ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() - nm.M(42.0f)) / 2) + this.mSystemInsets.b, nm.M(6.0f), 0);
    }

    public final void u0(String str) {
        this.f0 = true;
        SharedPreferences.Editor edit = gj7.w1(this.currentAccount).c4.edit();
        SharedPreferences.Editor putBoolean = edit.putBoolean("custom_" + str, false);
        putBoolean.remove("notify2_" + str).apply();
        finishFragment();
        q39 q39Var = this.s;
        if (q39Var != null) {
            q39Var.k();
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(int i, int i2, String str) {
        SharedPreferences.Editor edit = gj7.w1(this.currentAccount).c4.edit();
        SharedPreferences.Editor putInt = edit.putInt("smart_max_count_" + str, i);
        putInt.putInt("smart_delay_" + str, i2).apply();
        p39 p39Var = this.c;
        if (p39Var != null) {
            p39Var.g(this.M);
        }
    }

    public final void w0(Context context, String str, View view, int i) {
        String str2;
        int v0;
        int v02;
        int v03;
        int v04;
        int v05;
        String str3;
        if (view.isEnabled()) {
            int i2 = this.b0;
            wie wieVar = this.e;
            Parcelable parcelable = null;
            if (i == i2) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wieVar, context);
                String M0 = ki6.M0(2131745663, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                zeVar.X = ki6.M0(2131745664, null);
                alertDialog$Builder.j(ki6.M0(2131745679, null), new n39(this, str));
                alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                showDialog(zeVar);
                TextView textView = (TextView) zeVar.d(-1);
                if (textView != null) {
                    cke.X(textView, aje.k7, null);
                }
            } else if (i == this.K) {
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", this.f);
                bundle.putLong("topic_id", this.h);
                presentFragment(new py7(bundle, wieVar));
            } else if (i == this.V) {
                try {
                    Intent intent = new Intent("android.intent.action.RINGTONE_PICKER");
                    intent.putExtra("android.intent.extra.ringtone.TYPE", 1);
                    intent.putExtra("android.intent.extra.ringtone.SHOW_DEFAULT", true);
                    intent.putExtra("android.intent.extra.ringtone.SHOW_SILENT", true);
                    intent.putExtra("android.intent.extra.ringtone.DEFAULT_URI", RingtoneManager.getDefaultUri(1));
                    SharedPreferences sharedPreferences = gj7.w1(this.currentAccount).c4;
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
                    tg4.g(e, true);
                }
            } else if (i == this.L) {
                Activity parentActivity = getParentActivity();
                Runnable runnable = new Runnable(this) {
                    public final r39 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r2;
                        r39 r39Var = this.b;
                        switch (b) {
                            case 0:
                                p39 p39Var = r39Var.c;
                                if (p39Var != null) {
                                    p39Var.g(r39Var.L);
                                    return;
                                }
                                return;
                            case 1:
                                p39 p39Var2 = r39Var.c;
                                if (p39Var2 != null) {
                                    p39Var2.g(r39Var.W);
                                    return;
                                }
                                return;
                            case 2:
                                p39 p39Var3 = r39Var.c;
                                if (p39Var3 != null) {
                                    p39Var3.g(r39Var.N);
                                    return;
                                }
                                return;
                            default:
                                p39 p39Var4 = r39Var.c;
                                if (p39Var4 != null) {
                                    p39Var4.g(r39Var.Z);
                                    return;
                                }
                                return;
                        }
                    }
                };
                Pattern pattern = qk.a;
                long j = this.f;
                if (j != 0) {
                    str3 = ss6.n(j, "vibrate_");
                } else {
                    str3 = "vibrate_messages";
                }
                showDialog(qk.V(parentActivity, j, this.h, str3, runnable, this.e));
            } else {
                int i3 = 2;
                if (i == this.I) {
                    xfe xfeVar = (xfe) view;
                    boolean z = !xfeVar.e.h;
                    this.r = z;
                    xfeVar.setChecked(z);
                    int childCount = this.b.getChildCount();
                    ArrayList arrayList = new ArrayList();
                    for (int i4 = 0; i4 < childCount; i4++) {
                        ue9 ue9Var = (ue9) this.b.W(this.b.getChildAt(i4));
                        int i5 = ue9Var.f;
                        View view2 = ue9Var.a;
                        int b = ue9Var.b();
                        if (b != this.I && b != this.b0) {
                            if (i5 != 0) {
                                if (i5 != 1) {
                                    if (i5 != 2) {
                                        if (i5 != 3) {
                                            if (i5 != 4) {
                                                if (i5 == 7 && b == this.J) {
                                                    ((xfe) view2).e(arrayList, this.r);
                                                }
                                            } else {
                                                ((wa9) view2).b(arrayList, this.r);
                                            }
                                        } else {
                                            ((zfe) view2).a(arrayList, this.r);
                                        }
                                    } else {
                                        ((jge) view2).c(arrayList, this.r);
                                    }
                                } else {
                                    ((rhe) view2).a(arrayList, this.r);
                                }
                            } else {
                                ((zl5) view2).a(arrayList, this.r);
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
                        this.d.addListener(new kw8(this, (byte) 4));
                        this.d.setDuration(150L);
                        this.d.start();
                    }
                } else if (i == this.J) {
                    xfe xfeVar2 = (xfe) view;
                    Switch r3 = xfeVar2.e;
                    gj7.w1(this.currentAccount).c4.edit().putBoolean(h50.i("content_preview_", str), !r3.h).apply();
                    xfeVar2.setChecked(!r3.h);
                } else if (i == this.W) {
                    showDialog(qk.V(getParentActivity(), this.f, this.h, h50.i("calls_vibrate_", str), new Runnable(this) {
                        public final r39 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r2;
                            r39 r39Var = this.b;
                            switch (b2) {
                                case 0:
                                    p39 p39Var = r39Var.c;
                                    if (p39Var != null) {
                                        p39Var.g(r39Var.L);
                                        return;
                                    }
                                    return;
                                case 1:
                                    p39 p39Var2 = r39Var.c;
                                    if (p39Var2 != null) {
                                        p39Var2.g(r39Var.W);
                                        return;
                                    }
                                    return;
                                case 2:
                                    p39 p39Var3 = r39Var.c;
                                    if (p39Var3 != null) {
                                        p39Var3.g(r39Var.N);
                                        return;
                                    }
                                    return;
                                default:
                                    p39 p39Var4 = r39Var.c;
                                    if (p39Var4 != null) {
                                        p39Var4.g(r39Var.Z);
                                        return;
                                    }
                                    return;
                            }
                        }
                    }, this.e));
                } else if (i == this.N) {
                    showDialog(qk.F(getParentActivity(), this.f, this.h, -1, new Runnable(this) {
                        public final r39 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r2;
                            r39 r39Var = this.b;
                            switch (b2) {
                                case 0:
                                    p39 p39Var = r39Var.c;
                                    if (p39Var != null) {
                                        p39Var.g(r39Var.L);
                                        return;
                                    }
                                    return;
                                case 1:
                                    p39 p39Var2 = r39Var.c;
                                    if (p39Var2 != null) {
                                        p39Var2.g(r39Var.W);
                                        return;
                                    }
                                    return;
                                case 2:
                                    p39 p39Var3 = r39Var.c;
                                    if (p39Var3 != null) {
                                        p39Var3.g(r39Var.N);
                                        return;
                                    }
                                    return;
                                default:
                                    p39 p39Var4 = r39Var.c;
                                    if (p39Var4 != null) {
                                        p39Var4.g(r39Var.Z);
                                        return;
                                    }
                                    return;
                            }
                        }
                    }, this.e));
                } else if (i == this.M) {
                    if (getParentActivity() != null) {
                        SharedPreferences sharedPreferences2 = gj7.w1(this.currentAccount).c4;
                        int h = ss6.h("smart_max_count_", str, sharedPreferences2, 2);
                        int h2 = ss6.h("smart_delay_", str, sharedPreferences2, 180);
                        if (h != 0) {
                            i3 = h;
                        }
                        Activity parentActivity2 = getParentActivity();
                        n39 n39Var = new n39(this, str);
                        Pattern pattern2 = qk.a;
                        if (parentActivity2 != null) {
                            int i6 = aje.d5;
                            if (wieVar != null) {
                                v0 = wieVar.f(i6);
                                v02 = wieVar.f(aje.b5);
                                wieVar.f(aje.sj);
                                wieVar.f(aje.wj);
                                wieVar.f(aje.y8);
                                wieVar.f(aje.A8);
                                wieVar.f(aje.c6);
                                v03 = wieVar.f(aje.Bi);
                                v04 = wieVar.f(aje.xi);
                                v05 = wieVar.f(aje.zi);
                            } else {
                                v0 = aje.v0(null, i6, false);
                                v02 = aje.v0(null, aje.b5, false);
                                aje.v0(null, aje.sj, false);
                                aje.v0(null, aje.wj, false);
                                aje.v0(null, aje.y8, false);
                                aje.v0(null, aje.A8, false);
                                aje.v0(null, aje.c6, false);
                                v03 = aje.v0(null, aje.Bi, false);
                                v04 = aje.v0(null, aje.xi, false);
                                v05 = aje.v0(null, aje.zi, false);
                            }
                            int i7 = v04;
                            int i8 = v05;
                            i75 i75Var = new i75(parentActivity2, wieVar);
                            ((dz0) i75Var.b).x0 = false;
                            wy7 wy7Var = new wy7(parentActivity2, wieVar);
                            wy7Var.setMinValue(0);
                            wy7Var.setMaxValue(10);
                            wy7Var.setTextColor(v0);
                            wy7Var.setValue(i3 - 1);
                            wy7Var.setWrapSelectorWheel(false);
                            wy7Var.setFormatter(new ob3((byte) 29));
                            wy7 wy7Var2 = new wy7(parentActivity2, wieVar);
                            wy7Var2.setMinValue(0);
                            wy7Var2.setMaxValue(10);
                            wy7Var2.setTextColor(v0);
                            wy7Var2.setValue((h2 / 60) - 1);
                            wy7Var2.setWrapSelectorWheel(false);
                            wy7Var2.setFormatter(new sh((byte) 0));
                            wy7 wy7Var3 = new wy7(parentActivity2, wieVar);
                            wy7Var3.setMinValue(0);
                            wy7Var3.setMaxValue(0);
                            wy7Var3.setTextColor(v0);
                            wy7Var3.setValue(0);
                            wy7Var3.setWrapSelectorWheel(false);
                            wy7Var3.setFormatter(new sh((byte) 1));
                            lj ljVar = new lj(parentActivity2, wy7Var, wy7Var2, wy7Var3, (byte) 5);
                            ljVar.setOrientation(1);
                            FrameLayout frameLayout = new FrameLayout(parentActivity2);
                            ljVar.addView(frameLayout, nqh.t(-1, -2, 51, 22, 0, 0, 4));
                            TextView textView2 = new TextView(parentActivity2);
                            textView2.setText(ki6.M0(2131747686, null));
                            textView2.setTextColor(v0);
                            du2.t(textView2, 1, 20.0f);
                            frameLayout.addView(textView2, nqh.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                            textView2.setOnTouchListener(new q8((byte) 5));
                            LinearLayout linearLayout = new LinearLayout(parentActivity2);
                            linearLayout.setOrientation(0);
                            linearLayout.setWeightSum(1.0f);
                            ljVar.addView(linearLayout, nqh.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                            yb ybVar = new yb(parentActivity2, (byte) 9);
                            linearLayout.addView(wy7Var, nqh.l(0.4f, 0, 270));
                            linearLayout.addView(wy7Var3, nqh.p(0, -2, 0.2f, 16));
                            linearLayout.addView(wy7Var2, nqh.l(0.4f, 0, 270));
                            ybVar.setPadding(nm.M(34.0f), 0, nm.M(34.0f), 0);
                            ybVar.setGravity(17);
                            ybVar.setTextColor(v03);
                            ybVar.setTextSize(1, 14.0f);
                            ybVar.setTypeface(nm.o());
                            int M = nm.M(8.0f);
                            ybVar.setBackgroundDrawable(aje.h0(M, M, M, M, i7, i8, i8));
                            ybVar.setText(ki6.M0(2131753820, null));
                            ljVar.addView(ybVar, nqh.t(-1, 48, 83, 16, 15, 16, 16));
                            sh shVar = new sh((byte) 19);
                            wy7Var.setOnValueChangedListener(shVar);
                            wy7Var2.setOnValueChangedListener(shVar);
                            ybVar.setOnClickListener(new th(wy7Var, wy7Var2, n39Var, i75Var, (byte) 0));
                            dz0 dz0Var = (dz0) i75Var.b;
                            dz0Var.Q = ljVar;
                            dz0Var.show();
                            dz0Var.p0(v02);
                            dz0Var.E(v02);
                        }
                    }
                } else if (i == this.Z) {
                    if (getParentActivity() != null) {
                        showDialog(qk.t(getParentActivity(), this.f, this.h, -1, new Runnable(this) {
                            public final r39 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b2 = r2;
                                r39 r39Var = this.b;
                                switch (b2) {
                                    case 0:
                                        p39 p39Var = r39Var.c;
                                        if (p39Var != null) {
                                            p39Var.g(r39Var.L);
                                            return;
                                        }
                                        return;
                                    case 1:
                                        p39 p39Var2 = r39Var.c;
                                        if (p39Var2 != null) {
                                            p39Var2.g(r39Var.W);
                                            return;
                                        }
                                        return;
                                    case 2:
                                        p39 p39Var3 = r39Var.c;
                                        if (p39Var3 != null) {
                                            p39Var3.g(r39Var.N);
                                            return;
                                        }
                                        return;
                                    default:
                                        p39 p39Var4 = r39Var.c;
                                        if (p39Var4 != null) {
                                            p39Var4.g(r39Var.Z);
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, this.e));
                    }
                } else if (i == this.Q) {
                    gj7.w1(this.currentAccount).c4.edit().putInt("popup_" + str, 1).apply();
                    ((wa9) view).a(true, true);
                    View findViewWithTag = this.b.findViewWithTag(2);
                    if (findViewWithTag != null) {
                        ((wa9) findViewWithTag).a(false, true);
                    }
                } else if (i == this.R) {
                    gj7.w1(this.currentAccount).c4.edit().putInt("popup_" + str, 2).apply();
                    ((wa9) view).a(true, true);
                    View findViewWithTag2 = this.b.findViewWithTag(1);
                    if (findViewWithTag2 != null) {
                        ((wa9) findViewWithTag2).a(false, true);
                    }
                } else if (i == this.T) {
                    xfe xfeVar3 = (xfe) view;
                    boolean z2 = xfeVar3.e.h;
                    boolean z3 = !z2;
                    xfeVar3.setChecked(z3);
                    SharedPreferences.Editor edit = gj7.w1(this.currentAccount).c4.edit();
                    if (this.e0 && !z2) {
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
}
