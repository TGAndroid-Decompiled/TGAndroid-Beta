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
public final class nc9 extends e implements a38 {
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
    public oo9 b;
    public int b0;
    public lc9 c;
    public int c0;
    public AnimatorSet d;
    public int d0;
    public final krd e;
    public boolean e0;
    public final long f;
    public boolean f0;
    public final long h;
    public final boolean n;
    public boolean r;
    public mc9 s;
    public wb2 w;
    public int x;
    public int y;

    public nc9(Bundle bundle, krd krdVar) {
        super(bundle);
        this.e = krdVar;
        this.f = bundle.getLong("dialog_id");
        this.h = bundle.getLong("topic_id");
        this.n = bundle.getBoolean("exception", false);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ord.O7));
        hashSet.add(Integer.valueOf(ord.N7));
        hashSet.add(Integer.valueOf(ord.M7));
        hashSet.add(Integer.valueOf(ord.L7));
        hashSet.add(Integer.valueOf(ord.K7));
        hashSet.add(Integer.valueOf(ord.J7));
        hashSet.add(Integer.valueOf(ord.I7));
        hashSet.add(Integer.valueOf(ord.D7));
        hashSet.add(Integer.valueOf(ord.A6));
        hashSet.add(Integer.valueOf(ord.t6));
        hashSet.add(Integer.valueOf(ord.b7));
        hashSet.add(Integer.valueOf(ord.a7));
        hashSet.add(Integer.valueOf(ord.v6));
        hashSet.add(Integer.valueOf(ord.C6));
        hashSet.add(Integer.valueOf(ord.F6));
        hashSet.add(Integer.valueOf(ord.X6));
        hashSet.add(Integer.valueOf(ord.c6));
        hashSet.add(Integer.valueOf(ord.n8));
        hashSet.add(Integer.valueOf(ord.u8));
        hashSet.add(Integer.valueOf(ord.m8));
        hashSet.add(Integer.valueOf(ord.X5));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        long j = this.f;
        long j2 = this.h;
        String p = c58.p(j, j2, false);
        this.simpleActionBar.setActionBarMenuOnItemClick(new kc9(this, p));
        krd krdVar = this.e;
        wb2 wb2Var = new wb2(context, null, false, krdVar);
        this.w = wb2Var;
        wb2Var.setOccupyStatusBar(!an.S1());
        if (j < 0) {
            if (j2 != 0) {
                TLRPC.TL_forumTopic g = getMessagesController().m4.g(-j, j2);
                jx4.p(this.w.getAvatarImageView(), g, false, true, krdVar);
                this.simpleActionBar.setTitle(g.title);
            } else {
                TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(-j));
                this.w.setChatAvatar(O0);
                this.simpleActionBar.setTitle(O0.title);
            }
        } else {
            TLRPC.User b2 = getMessagesController().b2(Long.valueOf(j));
            if (b2 != null) {
                this.w.setUserAvatar(b2);
                this.simpleActionBar.setTitle(b03.m(0, b2.first_name, b2.last_name));
            }
        }
        n4b n4bVar = this.simpleActionBar;
        if (this.n) {
            n4bVar.setSubtitle(qo6.M0(2131747460, null));
            this.simpleActionBar.D(1, qo6.M0(2131745508, null), null, null);
        } else {
            n4bVar.setSubtitle(qo6.M0(2131751607, null));
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        oo9 oo9Var = new oo9(context, null);
        this.b = oo9Var;
        oo9Var.z1();
        this.b.setSectionsDrawBackground(true);
        frameLayout.addView(this.b, tzg.c(-1.0f, -1));
        oo9 oo9Var2 = this.b;
        lc9 lc9Var = new lc9(this, context);
        this.c = lc9Var;
        oo9Var2.setAdapter(lc9Var);
        this.b.setItemAnimator(null);
        this.b.setLayoutAnimation(null);
        this.b.setLayoutManager(new yt((byte) 14));
        this.b.setOnItemClickListener(new ht((a38) this, context, (Object) p, (byte) 3));
        this.a = frameLayout;
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.h0) {
            try {
                this.c.f();
            } catch (Exception unused) {
            }
        }
    }

    @Override
    public final oo9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final krd getResourceProvider() {
        return this.e;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        be2 be2Var = new be2(this, (byte) 7);
        arrayList.add(new ssd(this.b, 0, new Class[]{lod.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, ord.G6));
        arrayList.add(new ssd(this.b, 0, new Class[]{lod.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, ord.H6));
        arrayList.add(new ssd(this.b, 0, new Class[]{ife.class}, new String[]{"statusColor"}, (Drawable[]) null, be2Var, ord.s6));
        arrayList.add(new ssd(this.b, 0, new Class[]{ife.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, be2Var, ord.h6));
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
                        str = qo6.M0(2131751522, null);
                    } else {
                        str = ringtone.getTitle(getParentActivity());
                    }
                } else if (uri.equals(Settings.System.DEFAULT_NOTIFICATION_URI)) {
                    str = qo6.M0(2131744807, null);
                } else {
                    str = ringtone.getTitle(getParentActivity());
                }
                ringtone.stop();
            }
            SharedPreferences.Editor edit = kq7.w1(this.currentAccount).c4.edit();
            String p = c58.p(this.f, this.h, false);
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
            lc9 lc9Var = this.c;
            if (lc9Var != null) {
                if (i == 13) {
                    i3 = this.V;
                } else {
                    i3 = this.K;
                }
                lc9Var.g(i3);
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nc9.onFragmentCreate():boolean");
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (!this.f0) {
            String p = c58.p(this.f, this.h, false);
            SharedPreferences.Editor edit = kq7.w1(this.currentAccount).c4.edit();
            edit.putBoolean("custom_" + p, true).apply();
        }
        e38.f(this.currentAccount).n(this, e38.h0);
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        super.onInsets(i, i2, i3, i4);
        an.A3(this.w.e, 0, ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() - an.M(42.0f)) / 2) + this.mSystemInsets.b, an.M(6.0f), 0);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        an.F2(this.w.e);
        if (!this.n) {
            this.a.addView(this.w.e, tzg.e(42, 42, 53));
        }
        an.A3(this.w.e, 0, ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() - an.M(42.0f)) / 2) + this.mSystemInsets.b, an.M(6.0f), 0);
    }

    public final void u0(String str) {
        this.f0 = true;
        SharedPreferences.Editor edit = kq7.w1(this.currentAccount).c4.edit();
        SharedPreferences.Editor putBoolean = edit.putBoolean("custom_" + str, false);
        putBoolean.remove("notify2_" + str).apply();
        finishFragment();
        mc9 mc9Var = this.s;
        if (mc9Var != null) {
            mc9Var.m();
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(int i, int i2, String str) {
        SharedPreferences.Editor edit = kq7.w1(this.currentAccount).c4.edit();
        SharedPreferences.Editor putInt = edit.putInt("smart_max_count_" + str, i);
        putInt.putInt("smart_delay_" + str, i2).apply();
        lc9 lc9Var = this.c;
        if (lc9Var != null) {
            lc9Var.g(this.M);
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
            krd krdVar = this.e;
            Parcelable parcelable = null;
            if (i == i2) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar, context);
                String M0 = qo6.M0(2131745663, null);
                df dfVar = alertDialog$Builder.a;
                dfVar.V = M0;
                dfVar.X = qo6.M0(2131745664, null);
                alertDialog$Builder.j(qo6.M0(2131745679, null), new ic9(this, str));
                alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                showDialog(dfVar);
                TextView textView = (TextView) dfVar.d(-1);
                if (textView != null) {
                    qsd.X(textView, ord.k7, null);
                }
            } else if (i == this.K) {
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", this.f);
                bundle.putLong("topic_id", this.h);
                presentFragment(new v58(bundle, krdVar));
            } else if (i == this.V) {
                try {
                    Intent intent = new Intent("android.intent.action.RINGTONE_PICKER");
                    intent.putExtra("android.intent.extra.ringtone.TYPE", 1);
                    intent.putExtra("android.intent.extra.ringtone.SHOW_DEFAULT", true);
                    intent.putExtra("android.intent.extra.ringtone.SHOW_SILENT", true);
                    intent.putExtra("android.intent.extra.ringtone.DEFAULT_URI", RingtoneManager.getDefaultUri(1));
                    SharedPreferences sharedPreferences = kq7.w1(this.currentAccount).c4;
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
                    mk4.g(e, true);
                }
            } else if (i == this.L) {
                Activity parentActivity = getParentActivity();
                Runnable runnable = new Runnable(this) {
                    public final nc9 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r2;
                        nc9 nc9Var = this.b;
                        switch (b) {
                            case 0:
                                lc9 lc9Var = nc9Var.c;
                                if (lc9Var != null) {
                                    lc9Var.g(nc9Var.L);
                                    return;
                                }
                                return;
                            case 1:
                                lc9 lc9Var2 = nc9Var.c;
                                if (lc9Var2 != null) {
                                    lc9Var2.g(nc9Var.W);
                                    return;
                                }
                                return;
                            case 2:
                                lc9 lc9Var3 = nc9Var.c;
                                if (lc9Var3 != null) {
                                    lc9Var3.g(nc9Var.N);
                                    return;
                                }
                                return;
                            default:
                                lc9 lc9Var4 = nc9Var.c;
                                if (lc9Var4 != null) {
                                    lc9Var4.g(nc9Var.Z);
                                    return;
                                }
                                return;
                        }
                    }
                };
                Pattern pattern = dl.a;
                long j = this.f;
                if (j != 0) {
                    str3 = qz6.m(j, "vibrate_");
                } else {
                    str3 = "vibrate_messages";
                }
                showDialog(dl.V(parentActivity, j, this.h, str3, runnable, this.e));
            } else {
                int i3 = 2;
                if (i == this.I) {
                    lod lodVar = (lod) view;
                    boolean z = !lodVar.e.h;
                    this.r = z;
                    lodVar.setChecked(z);
                    int childCount = this.b.getChildCount();
                    ArrayList arrayList = new ArrayList();
                    for (int i4 = 0; i4 < childCount; i4++) {
                        yn9 yn9Var = (yn9) this.b.W(this.b.getChildAt(i4));
                        int i5 = yn9Var.f;
                        View view2 = yn9Var.a;
                        int b = yn9Var.b();
                        if (b != this.I && b != this.b0) {
                            if (i5 != 0) {
                                if (i5 != 1) {
                                    if (i5 != 2) {
                                        if (i5 != 3) {
                                            if (i5 != 4) {
                                                if (i5 == 7 && b == this.J) {
                                                    ((lod) view2).e(arrayList, this.r);
                                                }
                                            } else {
                                                ((xj9) view2).b(arrayList, this.r);
                                            }
                                        } else {
                                            ((nod) view2).a(arrayList, this.r);
                                        }
                                    } else {
                                        ((xod) view2).c(arrayList, this.r);
                                    }
                                } else {
                                    ((fqd) view2).a(arrayList, this.r);
                                }
                            } else {
                                ((or5) view2).a(arrayList, this.r);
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
                        this.d.addListener(new e59(this, (byte) 3));
                        this.d.setDuration(150L);
                        this.d.start();
                    }
                } else if (i == this.J) {
                    lod lodVar2 = (lod) view;
                    Switch r3 = lodVar2.e;
                    kq7.w1(this.currentAccount).c4.edit().putBoolean(w50.i("content_preview_", str), !r3.h).apply();
                    lodVar2.setChecked(!r3.h);
                } else if (i == this.W) {
                    showDialog(dl.V(getParentActivity(), this.f, this.h, w50.i("calls_vibrate_", str), new Runnable(this) {
                        public final nc9 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r2;
                            nc9 nc9Var = this.b;
                            switch (b2) {
                                case 0:
                                    lc9 lc9Var = nc9Var.c;
                                    if (lc9Var != null) {
                                        lc9Var.g(nc9Var.L);
                                        return;
                                    }
                                    return;
                                case 1:
                                    lc9 lc9Var2 = nc9Var.c;
                                    if (lc9Var2 != null) {
                                        lc9Var2.g(nc9Var.W);
                                        return;
                                    }
                                    return;
                                case 2:
                                    lc9 lc9Var3 = nc9Var.c;
                                    if (lc9Var3 != null) {
                                        lc9Var3.g(nc9Var.N);
                                        return;
                                    }
                                    return;
                                default:
                                    lc9 lc9Var4 = nc9Var.c;
                                    if (lc9Var4 != null) {
                                        lc9Var4.g(nc9Var.Z);
                                        return;
                                    }
                                    return;
                            }
                        }
                    }, this.e));
                } else if (i == this.N) {
                    showDialog(dl.F(getParentActivity(), this.f, this.h, -1, new Runnable(this) {
                        public final nc9 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r2;
                            nc9 nc9Var = this.b;
                            switch (b2) {
                                case 0:
                                    lc9 lc9Var = nc9Var.c;
                                    if (lc9Var != null) {
                                        lc9Var.g(nc9Var.L);
                                        return;
                                    }
                                    return;
                                case 1:
                                    lc9 lc9Var2 = nc9Var.c;
                                    if (lc9Var2 != null) {
                                        lc9Var2.g(nc9Var.W);
                                        return;
                                    }
                                    return;
                                case 2:
                                    lc9 lc9Var3 = nc9Var.c;
                                    if (lc9Var3 != null) {
                                        lc9Var3.g(nc9Var.N);
                                        return;
                                    }
                                    return;
                                default:
                                    lc9 lc9Var4 = nc9Var.c;
                                    if (lc9Var4 != null) {
                                        lc9Var4.g(nc9Var.Z);
                                        return;
                                    }
                                    return;
                            }
                        }
                    }, this.e));
                } else if (i == this.M) {
                    if (getParentActivity() != null) {
                        SharedPreferences sharedPreferences2 = kq7.w1(this.currentAccount).c4;
                        int g = qz6.g("smart_max_count_", str, sharedPreferences2, 2);
                        int g2 = qz6.g("smart_delay_", str, sharedPreferences2, 180);
                        if (g != 0) {
                            i3 = g;
                        }
                        Activity parentActivity2 = getParentActivity();
                        ic9 ic9Var = new ic9(this, str);
                        Pattern pattern2 = dl.a;
                        if (parentActivity2 != null) {
                            int i6 = ord.d5;
                            if (krdVar != null) {
                                v0 = krdVar.f(i6);
                                v02 = krdVar.f(ord.b5);
                                krdVar.f(ord.sj);
                                krdVar.f(ord.wj);
                                krdVar.f(ord.y8);
                                krdVar.f(ord.A8);
                                krdVar.f(ord.c6);
                                v03 = krdVar.f(ord.Bi);
                                v04 = krdVar.f(ord.xi);
                                v05 = krdVar.f(ord.zi);
                            } else {
                                v0 = ord.v0(null, i6, false);
                                v02 = ord.v0(null, ord.b5, false);
                                ord.v0(null, ord.sj, false);
                                ord.v0(null, ord.wj, false);
                                ord.v0(null, ord.y8, false);
                                ord.v0(null, ord.A8, false);
                                ord.v0(null, ord.c6, false);
                                v03 = ord.v0(null, ord.Bi, false);
                                v04 = ord.v0(null, ord.xi, false);
                                v05 = ord.v0(null, ord.zi, false);
                            }
                            int i7 = v04;
                            int i8 = v05;
                            mgf mgfVar = new mgf(parentActivity2, krdVar);
                            Object obj = mgfVar.b;
                            ((d01) obj).x0 = false;
                            c68 c68Var = new c68(parentActivity2, krdVar);
                            c68Var.setMinValue(0);
                            c68Var.setMaxValue(10);
                            c68Var.setTextColor(v0);
                            c68Var.setValue(i3 - 1);
                            c68Var.setWrapSelectorWheel(false);
                            c68Var.setFormatter(new le3((byte) 29));
                            c68 c68Var2 = new c68(parentActivity2, krdVar);
                            c68Var2.setMinValue(0);
                            c68Var2.setMaxValue(10);
                            c68Var2.setTextColor(v0);
                            c68Var2.setValue((g2 / 60) - 1);
                            c68Var2.setWrapSelectorWheel(false);
                            c68Var2.setFormatter(new vh((byte) 0));
                            c68 c68Var3 = new c68(parentActivity2, krdVar);
                            c68Var3.setMinValue(0);
                            c68Var3.setMaxValue(0);
                            c68Var3.setTextColor(v0);
                            c68Var3.setValue(0);
                            c68Var3.setWrapSelectorWheel(false);
                            c68Var3.setFormatter(new vh((byte) 1));
                            uj ujVar = new uj(parentActivity2, c68Var, c68Var2, c68Var3, (byte) 5);
                            ujVar.setOrientation(1);
                            FrameLayout frameLayout = new FrameLayout(parentActivity2);
                            ujVar.addView(frameLayout, tzg.t(-1, -2, 51, 22, 0, 0, 4));
                            TextView textView2 = new TextView(parentActivity2);
                            textView2.setText(qo6.M0(2131747686, null));
                            textView2.setTextColor(v0);
                            sw2.t(textView2, 1, 20.0f);
                            frameLayout.addView(textView2, tzg.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                            textView2.setOnTouchListener(new s8((byte) 5));
                            LinearLayout linearLayout = new LinearLayout(parentActivity2);
                            linearLayout.setOrientation(0);
                            linearLayout.setWeightSum(1.0f);
                            ujVar.addView(linearLayout, tzg.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                            ac acVar = new ac(parentActivity2, (byte) 5);
                            linearLayout.addView(c68Var, tzg.l(0.4f, 0, 270));
                            linearLayout.addView(c68Var3, tzg.p(0, -2, 0.2f, 16));
                            linearLayout.addView(c68Var2, tzg.l(0.4f, 0, 270));
                            acVar.setPadding(an.M(34.0f), 0, an.M(34.0f), 0);
                            acVar.setGravity(17);
                            acVar.setTextColor(v03);
                            acVar.setTextSize(1, 14.0f);
                            acVar.setTypeface(an.o());
                            int M = an.M(8.0f);
                            acVar.setBackgroundDrawable(ord.h0(M, M, M, M, i7, i8, i8));
                            acVar.setText(qo6.M0(2131753820, null));
                            ujVar.addView(acVar, tzg.t(-1, 48, 83, 16, 15, 16, 16));
                            vh vhVar = new vh((byte) 19);
                            c68Var.setOnValueChangedListener(vhVar);
                            c68Var2.setOnValueChangedListener(vhVar);
                            acVar.setOnClickListener(new wh(c68Var, c68Var2, ic9Var, mgfVar, (byte) 0));
                            d01 d01Var = (d01) obj;
                            d01Var.Q = ujVar;
                            d01Var.show();
                            d01Var.p0(v02);
                            d01Var.E(v02);
                        }
                    }
                } else if (i == this.Z) {
                    if (getParentActivity() != null) {
                        showDialog(dl.t(getParentActivity(), this.f, this.h, -1, new Runnable(this) {
                            public final nc9 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b2 = r2;
                                nc9 nc9Var = this.b;
                                switch (b2) {
                                    case 0:
                                        lc9 lc9Var = nc9Var.c;
                                        if (lc9Var != null) {
                                            lc9Var.g(nc9Var.L);
                                            return;
                                        }
                                        return;
                                    case 1:
                                        lc9 lc9Var2 = nc9Var.c;
                                        if (lc9Var2 != null) {
                                            lc9Var2.g(nc9Var.W);
                                            return;
                                        }
                                        return;
                                    case 2:
                                        lc9 lc9Var3 = nc9Var.c;
                                        if (lc9Var3 != null) {
                                            lc9Var3.g(nc9Var.N);
                                            return;
                                        }
                                        return;
                                    default:
                                        lc9 lc9Var4 = nc9Var.c;
                                        if (lc9Var4 != null) {
                                            lc9Var4.g(nc9Var.Z);
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, this.e));
                    }
                } else if (i == this.Q) {
                    kq7.w1(this.currentAccount).c4.edit().putInt("popup_" + str, 1).apply();
                    ((xj9) view).a(true, true);
                    View findViewWithTag = this.b.findViewWithTag(2);
                    if (findViewWithTag != null) {
                        ((xj9) findViewWithTag).a(false, true);
                    }
                } else if (i == this.R) {
                    kq7.w1(this.currentAccount).c4.edit().putInt("popup_" + str, 2).apply();
                    ((xj9) view).a(true, true);
                    View findViewWithTag2 = this.b.findViewWithTag(1);
                    if (findViewWithTag2 != null) {
                        ((xj9) findViewWithTag2).a(false, true);
                    }
                } else if (i == this.T) {
                    lod lodVar3 = (lod) view;
                    boolean z2 = lodVar3.e.h;
                    boolean z3 = !z2;
                    lodVar3.setChecked(z3);
                    SharedPreferences.Editor edit = kq7.w1(this.currentAccount).c4.edit();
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
