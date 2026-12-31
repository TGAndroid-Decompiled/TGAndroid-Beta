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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.Switch;
public final class d09 extends e implements ss7 {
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
    public rb9 b;
    public int b0;
    public b09 c;
    public int c0;
    public AnimatorSet d;
    public int d0;
    public final wue e;
    public boolean e0;
    public final long f;
    public boolean f0;
    public final long h;
    public final boolean n;
    public boolean r;
    public c09 s;
    public o82 w;
    public int x;
    public int y;

    public d09(Bundle bundle, wue wueVar) {
        super(bundle);
        this.e = wueVar;
        this.f = bundle.getLong("dialog_id");
        this.h = bundle.getLong("topic_id");
        this.n = bundle.getBoolean("exception", false);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ave.O7));
        hashSet.add(Integer.valueOf(ave.N7));
        hashSet.add(Integer.valueOf(ave.M7));
        hashSet.add(Integer.valueOf(ave.L7));
        hashSet.add(Integer.valueOf(ave.K7));
        hashSet.add(Integer.valueOf(ave.J7));
        hashSet.add(Integer.valueOf(ave.I7));
        hashSet.add(Integer.valueOf(ave.D7));
        hashSet.add(Integer.valueOf(ave.A6));
        hashSet.add(Integer.valueOf(ave.t6));
        hashSet.add(Integer.valueOf(ave.b7));
        hashSet.add(Integer.valueOf(ave.a7));
        hashSet.add(Integer.valueOf(ave.v6));
        hashSet.add(Integer.valueOf(ave.C6));
        hashSet.add(Integer.valueOf(ave.F6));
        hashSet.add(Integer.valueOf(ave.X6));
        hashSet.add(Integer.valueOf(ave.c6));
        hashSet.add(Integer.valueOf(ave.n8));
        hashSet.add(Integer.valueOf(ave.u8));
        hashSet.add(Integer.valueOf(ave.m8));
        hashSet.add(Integer.valueOf(ave.X5));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        long j = this.f;
        long j2 = this.h;
        String r = vu7.r(j, j2, false);
        this.simpleActionBar.setActionBarMenuOnItemClick(new aa2(this, r, (byte) 3));
        wue wueVar = this.e;
        o82 o82Var = new o82(context, null, false, wueVar);
        this.w = o82Var;
        o82Var.setOccupyStatusBar(!pm.S1());
        if (j < 0) {
            if (j2 != 0) {
                fyb g = getMessagesController().m4.g(-j, j2);
                xq4.p(this.w.getAvatarImageView(), g, false, true, wueVar);
                this.simpleActionBar.setTitle(g.title);
            } else {
                iqb O0 = getMessagesController().O0(Long.valueOf(-j));
                this.w.setChatAvatar(O0);
                this.simpleActionBar.setTitle(O0.title);
            }
        } else {
            s8d b2 = getMessagesController().b2(Long.valueOf(j));
            if (b2 != null) {
                this.w.setUserAvatar(b2);
                this.simpleActionBar.setTitle(uv2.m(0, b2.first_name, b2.last_name));
            }
        }
        poa poaVar = this.simpleActionBar;
        if (this.n) {
            poaVar.setSubtitle(rf6.M0(2131747427, null));
            this.simpleActionBar.D(1, rf6.M0(2131745475, null), null, null);
        } else {
            poaVar.setSubtitle(rf6.M0(2131751607, null));
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        rb9 rb9Var = new rb9(context, null);
        this.b = rb9Var;
        rb9Var.z1();
        this.b.setSectionsDrawBackground(true);
        frameLayout.addView(this.b, g2i.c(-1.0f, -1));
        rb9 rb9Var2 = this.b;
        b09 b09Var = new b09(this, context);
        this.c = b09Var;
        rb9Var2.setAdapter(b09Var);
        this.b.setItemAnimator(null);
        this.b.setLayoutAnimation(null);
        this.b.setLayoutManager(new nt((byte) 14));
        this.b.setOnItemClickListener(new ws((ss7) this, context, (Object) r, (byte) 3));
        this.a = frameLayout;
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.h0) {
            try {
                this.c.f();
            } catch (Exception unused) {
            }
        }
    }

    @Override
    public final rb9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final wue getResourceProvider() {
        return this.e;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        ra2 ra2Var = new ra2(this, (byte) 7);
        arrayList.add(new dwe(this.b, 0, new Class[]{vre.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, ave.G6));
        arrayList.add(new dwe(this.b, 0, new Class[]{vre.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, ave.H6));
        arrayList.add(new dwe(this.b, 0, new Class[]{vhf.class}, new String[]{"statusColor"}, (Drawable[]) null, ra2Var, ave.s6));
        arrayList.add(new dwe(this.b, 0, new Class[]{vhf.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, ra2Var, ave.h6));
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
                        str = rf6.M0(2131751522, null);
                    } else {
                        str = ringtone.getTitle(getParentActivity());
                    }
                } else if (uri.equals(Settings.System.DEFAULT_NOTIFICATION_URI)) {
                    str = rf6.M0(2131744772, null);
                } else {
                    str = ringtone.getTitle(getParentActivity());
                }
                ringtone.stop();
            }
            SharedPreferences.Editor edit = gg7.w1(this.currentAccount).c4.edit();
            String r = vu7.r(this.f, this.h, false);
            if (i == 12) {
                if (str != null) {
                    edit.putString("sound_" + r, str);
                    edit.putString("sound_path_" + r, uri.toString());
                } else {
                    edit.putString("sound_" + r, "NoSound");
                    edit.putString("sound_path_" + r, "NoSound");
                }
                getNotificationsController().f(this.f, this.h);
            } else if (i == 13) {
                if (str != null) {
                    edit.putString("ringtone_" + r, str);
                    edit.putString("ringtone_path_" + r, uri.toString());
                } else {
                    edit.putString("ringtone_" + r, "NoSound");
                    edit.putString("ringtone_path_" + r, "NoSound");
                }
            }
            edit.apply();
            b09 b09Var = this.c;
            if (b09Var != null) {
                if (i == 13) {
                    i3 = this.V;
                } else {
                    i3 = this.K;
                }
                b09Var.g(i3);
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d09.onFragmentCreate():boolean");
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (!this.f0) {
            String r = vu7.r(this.f, this.h, false);
            SharedPreferences.Editor edit = gg7.w1(this.currentAccount).c4.edit();
            edit.putBoolean("custom_" + r, true).apply();
        }
        ws7.f(this.currentAccount).n(this, ws7.h0);
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        super.onInsets(i, i2, i3, i4);
        pm.A3(this.w.e, 0, ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() - pm.M(42.0f)) / 2) + this.mSystemInsets.b, pm.M(6.0f), 0);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        pm.F2(this.w.e);
        if (!this.n) {
            this.a.addView(this.w.e, g2i.e(42, 42, 53));
        }
        pm.A3(this.w.e, 0, ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() - pm.M(42.0f)) / 2) + this.mSystemInsets.b, pm.M(6.0f), 0);
    }

    public final void t0(String str) {
        this.f0 = true;
        SharedPreferences.Editor edit = gg7.w1(this.currentAccount).c4.edit();
        SharedPreferences.Editor putBoolean = edit.putBoolean("custom_" + str, false);
        putBoolean.remove("notify2_" + str).apply();
        finishFragment();
        c09 c09Var = this.s;
        if (c09Var != null) {
            c09Var.k();
        }
    }

    public final void u0(int i, int i2, String str) {
        SharedPreferences.Editor edit = gg7.w1(this.currentAccount).c4.edit();
        SharedPreferences.Editor putInt = edit.putInt("smart_max_count_" + str, i);
        putInt.putInt("smart_delay_" + str, i2).apply();
        b09 b09Var = this.c;
        if (b09Var != null) {
            b09Var.g(this.M);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(Context context, String str, View view, int i) {
        String str2;
        int v0;
        int v02;
        int v03;
        int v04;
        int v05;
        String str3;
        if (view.isEnabled()) {
            int i2 = this.b0;
            wue wueVar = this.e;
            Parcelable parcelable = null;
            if (i == i2) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar, context);
                String M0 = rf6.M0(2131745630, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                bfVar.X = rf6.M0(2131745631, null);
                alertDialog$Builder.j(rf6.M0(2131745646, null), new zz8(this, str));
                alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                showDialog(bfVar);
                TextView textView = (TextView) bfVar.d(-1);
                if (textView != null) {
                    bwe.X(textView, ave.k7, null);
                }
            } else if (i == this.K) {
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", this.f);
                bundle.putLong("topic_id", this.h);
                presentFragment(new ov7(bundle, wueVar));
            } else if (i == this.V) {
                try {
                    Intent intent = new Intent("android.intent.action.RINGTONE_PICKER");
                    intent.putExtra("android.intent.extra.ringtone.TYPE", 1);
                    intent.putExtra("android.intent.extra.ringtone.SHOW_DEFAULT", true);
                    intent.putExtra("android.intent.extra.ringtone.SHOW_SILENT", true);
                    intent.putExtra("android.intent.extra.ringtone.DEFAULT_URI", RingtoneManager.getDefaultUri(1));
                    SharedPreferences sharedPreferences = gg7.w1(this.currentAccount).c4;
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
                    qe4.g(e, true);
                }
            } else if (i == this.L) {
                Activity parentActivity = getParentActivity();
                Runnable runnable = new Runnable(this) {
                    public final d09 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r2;
                        d09 d09Var = this.b;
                        switch (b) {
                            case 0:
                                b09 b09Var = d09Var.c;
                                if (b09Var != null) {
                                    b09Var.g(d09Var.L);
                                    return;
                                }
                                return;
                            case 1:
                                b09 b09Var2 = d09Var.c;
                                if (b09Var2 != null) {
                                    b09Var2.g(d09Var.W);
                                    return;
                                }
                                return;
                            case 2:
                                b09 b09Var3 = d09Var.c;
                                if (b09Var3 != null) {
                                    b09Var3.g(d09Var.N);
                                    return;
                                }
                                return;
                            default:
                                b09 b09Var4 = d09Var.c;
                                if (b09Var4 != null) {
                                    b09Var4.g(d09Var.Z);
                                    return;
                                }
                                return;
                        }
                    }
                };
                Pattern pattern = sk.a;
                long j = this.f;
                if (j != 0) {
                    str3 = zo6.n(j, "vibrate_");
                } else {
                    str3 = "vibrate_messages";
                }
                showDialog(sk.V(parentActivity, j, this.h, str3, runnable, this.e));
            } else {
                int i3 = 2;
                if (i == this.I) {
                    vre vreVar = (vre) view;
                    boolean z = !vreVar.e.h;
                    this.r = z;
                    vreVar.setChecked(z);
                    int childCount = this.b.getChildCount();
                    ArrayList arrayList = new ArrayList();
                    for (int i4 = 0; i4 < childCount; i4++) {
                        bb9 bb9Var = (bb9) this.b.W(this.b.getChildAt(i4));
                        int i5 = bb9Var.f;
                        View view2 = bb9Var.a;
                        int b = bb9Var.b();
                        if (b != this.I && b != this.b0) {
                            if (i5 != 0) {
                                if (i5 != 1) {
                                    if (i5 != 2) {
                                        if (i5 != 3) {
                                            if (i5 != 4) {
                                                if (i5 == 7 && b == this.J) {
                                                    ((vre) view2).e(arrayList, this.r);
                                                }
                                            } else {
                                                ((h79) view2).b(arrayList, this.r);
                                            }
                                        } else {
                                            ((xre) view2).a(arrayList, this.r);
                                        }
                                    } else {
                                        ((hse) view2).c(arrayList, this.r);
                                    }
                                } else {
                                    ((pte) view2).a(arrayList, this.r);
                                }
                            } else {
                                ((xi5) view2).a(arrayList, this.r);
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
                        this.d.addListener(new bt8(this, (byte) 4));
                        this.d.setDuration(150L);
                        this.d.start();
                    }
                } else if (i == this.J) {
                    vre vreVar2 = (vre) view;
                    Switch r3 = vreVar2.e;
                    gg7.w1(this.currentAccount).c4.edit().putBoolean(c50.i("content_preview_", str), !r3.h).apply();
                    vreVar2.setChecked(!r3.h);
                } else if (i == this.W) {
                    showDialog(sk.V(getParentActivity(), this.f, this.h, c50.i("calls_vibrate_", str), new Runnable(this) {
                        public final d09 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r2;
                            d09 d09Var = this.b;
                            switch (b2) {
                                case 0:
                                    b09 b09Var = d09Var.c;
                                    if (b09Var != null) {
                                        b09Var.g(d09Var.L);
                                        return;
                                    }
                                    return;
                                case 1:
                                    b09 b09Var2 = d09Var.c;
                                    if (b09Var2 != null) {
                                        b09Var2.g(d09Var.W);
                                        return;
                                    }
                                    return;
                                case 2:
                                    b09 b09Var3 = d09Var.c;
                                    if (b09Var3 != null) {
                                        b09Var3.g(d09Var.N);
                                        return;
                                    }
                                    return;
                                default:
                                    b09 b09Var4 = d09Var.c;
                                    if (b09Var4 != null) {
                                        b09Var4.g(d09Var.Z);
                                        return;
                                    }
                                    return;
                            }
                        }
                    }, this.e));
                } else if (i == this.N) {
                    showDialog(sk.F(getParentActivity(), this.f, this.h, -1, new Runnable(this) {
                        public final d09 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r2;
                            d09 d09Var = this.b;
                            switch (b2) {
                                case 0:
                                    b09 b09Var = d09Var.c;
                                    if (b09Var != null) {
                                        b09Var.g(d09Var.L);
                                        return;
                                    }
                                    return;
                                case 1:
                                    b09 b09Var2 = d09Var.c;
                                    if (b09Var2 != null) {
                                        b09Var2.g(d09Var.W);
                                        return;
                                    }
                                    return;
                                case 2:
                                    b09 b09Var3 = d09Var.c;
                                    if (b09Var3 != null) {
                                        b09Var3.g(d09Var.N);
                                        return;
                                    }
                                    return;
                                default:
                                    b09 b09Var4 = d09Var.c;
                                    if (b09Var4 != null) {
                                        b09Var4.g(d09Var.Z);
                                        return;
                                    }
                                    return;
                            }
                        }
                    }, this.e));
                } else if (i == this.M) {
                    if (getParentActivity() != null) {
                        SharedPreferences sharedPreferences2 = gg7.w1(this.currentAccount).c4;
                        int i6 = zo6.i("smart_max_count_", str, sharedPreferences2, 2);
                        int i7 = zo6.i("smart_delay_", str, sharedPreferences2, 180);
                        if (i6 != 0) {
                            i3 = i6;
                        }
                        Activity parentActivity2 = getParentActivity();
                        zz8 zz8Var = new zz8(this, str);
                        Pattern pattern2 = sk.a;
                        if (parentActivity2 != null) {
                            int i8 = ave.d5;
                            if (wueVar != null) {
                                v0 = wueVar.f(i8);
                                v02 = wueVar.f(ave.b5);
                                wueVar.f(ave.sj);
                                wueVar.f(ave.wj);
                                wueVar.f(ave.y8);
                                wueVar.f(ave.A8);
                                wueVar.f(ave.c6);
                                v03 = wueVar.f(ave.Bi);
                                v04 = wueVar.f(ave.xi);
                                v05 = wueVar.f(ave.zi);
                            } else {
                                v0 = ave.v0(null, i8, false);
                                v02 = ave.v0(null, ave.b5, false);
                                ave.v0(null, ave.sj, false);
                                ave.v0(null, ave.wj, false);
                                ave.v0(null, ave.y8, false);
                                ave.v0(null, ave.A8, false);
                                ave.v0(null, ave.c6, false);
                                v03 = ave.v0(null, ave.Bi, false);
                                v04 = ave.v0(null, ave.xi, false);
                                v05 = ave.v0(null, ave.zi, false);
                            }
                            int i9 = v04;
                            int i10 = v05;
                            jt2 jt2Var = new jt2(parentActivity2, wueVar);
                            Object obj = jt2Var.b;
                            ((sy0) obj).x0 = false;
                            vv7 vv7Var = new vv7(parentActivity2, wueVar);
                            vv7Var.setMinValue(0);
                            vv7Var.setMaxValue(10);
                            vv7Var.setTextColor(v0);
                            vv7Var.setValue(i3 - 1);
                            vv7Var.setWrapSelectorWheel(false);
                            vv7Var.setFormatter(new aa3((byte) 29));
                            vv7 vv7Var2 = new vv7(parentActivity2, wueVar);
                            vv7Var2.setMinValue(0);
                            vv7Var2.setMaxValue(10);
                            vv7Var2.setTextColor(v0);
                            vv7Var2.setValue((i7 / 60) - 1);
                            vv7Var2.setWrapSelectorWheel(false);
                            vv7Var2.setFormatter(new uh((byte) 0));
                            vv7 vv7Var3 = new vv7(parentActivity2, wueVar);
                            vv7Var3.setMinValue(0);
                            vv7Var3.setMaxValue(0);
                            vv7Var3.setTextColor(v0);
                            vv7Var3.setValue(0);
                            vv7Var3.setWrapSelectorWheel(false);
                            vv7Var3.setFormatter(new uh((byte) 1));
                            nj njVar = new nj(parentActivity2, vv7Var, vv7Var2, vv7Var3, (byte) 5);
                            njVar.setOrientation(1);
                            FrameLayout frameLayout = new FrameLayout(parentActivity2);
                            njVar.addView(frameLayout, g2i.t(-1, -2, 51, 22, 0, 0, 4));
                            TextView textView2 = new TextView(parentActivity2);
                            textView2.setText(rf6.M0(2131747653, null));
                            textView2.setTextColor(v0);
                            os2.t(textView2, 1, 20.0f);
                            frameLayout.addView(textView2, g2i.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                            textView2.setOnTouchListener(new s8((byte) 5));
                            LinearLayout linearLayout = new LinearLayout(parentActivity2);
                            linearLayout.setOrientation(0);
                            linearLayout.setWeightSum(1.0f);
                            njVar.addView(linearLayout, g2i.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                            ac acVar = new ac(parentActivity2, (byte) 9);
                            linearLayout.addView(vv7Var, g2i.l(0.4f, 0, 270));
                            linearLayout.addView(vv7Var3, g2i.p(0, -2, 0.2f, 16));
                            linearLayout.addView(vv7Var2, g2i.l(0.4f, 0, 270));
                            acVar.setPadding(pm.M(34.0f), 0, pm.M(34.0f), 0);
                            acVar.setGravity(17);
                            acVar.setTextColor(v03);
                            acVar.setTextSize(1, 14.0f);
                            acVar.setTypeface(pm.o());
                            int M = pm.M(8.0f);
                            acVar.setBackgroundDrawable(ave.h0(M, M, M, M, i9, i10, i10));
                            acVar.setText(rf6.M0(2131753820, null));
                            njVar.addView(acVar, g2i.t(-1, 48, 83, 16, 15, 16, 16));
                            uh uhVar = new uh((byte) 19);
                            vv7Var.setOnValueChangedListener(uhVar);
                            vv7Var2.setOnValueChangedListener(uhVar);
                            acVar.setOnClickListener(new vh(vv7Var, vv7Var2, zz8Var, jt2Var, (byte) 0));
                            sy0 sy0Var = (sy0) obj;
                            sy0Var.Q = njVar;
                            sy0Var.show();
                            sy0Var.o0(v02);
                            sy0Var.E(v02);
                        }
                    }
                } else if (i == this.Z) {
                    if (getParentActivity() != null) {
                        showDialog(sk.t(getParentActivity(), this.f, this.h, -1, new Runnable(this) {
                            public final d09 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b2 = r2;
                                d09 d09Var = this.b;
                                switch (b2) {
                                    case 0:
                                        b09 b09Var = d09Var.c;
                                        if (b09Var != null) {
                                            b09Var.g(d09Var.L);
                                            return;
                                        }
                                        return;
                                    case 1:
                                        b09 b09Var2 = d09Var.c;
                                        if (b09Var2 != null) {
                                            b09Var2.g(d09Var.W);
                                            return;
                                        }
                                        return;
                                    case 2:
                                        b09 b09Var3 = d09Var.c;
                                        if (b09Var3 != null) {
                                            b09Var3.g(d09Var.N);
                                            return;
                                        }
                                        return;
                                    default:
                                        b09 b09Var4 = d09Var.c;
                                        if (b09Var4 != null) {
                                            b09Var4.g(d09Var.Z);
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, this.e));
                    }
                } else if (i == this.Q) {
                    gg7.w1(this.currentAccount).c4.edit().putInt("popup_" + str, 1).apply();
                    ((h79) view).a(true, true);
                    View findViewWithTag = this.b.findViewWithTag(2);
                    if (findViewWithTag != null) {
                        ((h79) findViewWithTag).a(false, true);
                    }
                } else if (i == this.R) {
                    gg7.w1(this.currentAccount).c4.edit().putInt("popup_" + str, 2).apply();
                    ((h79) view).a(true, true);
                    View findViewWithTag2 = this.b.findViewWithTag(1);
                    if (findViewWithTag2 != null) {
                        ((h79) findViewWithTag2).a(false, true);
                    }
                } else if (i == this.T) {
                    vre vreVar3 = (vre) view;
                    boolean z2 = vreVar3.e.h;
                    boolean z3 = !z2;
                    vreVar3.setChecked(z3);
                    SharedPreferences.Editor edit = gg7.w1(this.currentAccount).c4.edit();
                    if (this.e0 && !z2) {
                        edit.remove("stories_" + str);
                    } else {
                        edit.putBoolean("stories_" + str, z3);
                    }
                    edit.apply();
                    getNotificationsController().g0(this.f, this.h, true);
                }
            }
        }
    }
}
