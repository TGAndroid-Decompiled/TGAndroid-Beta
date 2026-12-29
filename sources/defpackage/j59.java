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
public final class j59 extends e implements ax7 {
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
    public ch9 b;
    public int b0;
    public h59 c;
    public int c0;
    public AnimatorSet d;
    public int d0;
    public final ule e;
    public boolean e0;
    public final long f;
    public boolean f0;
    public final long h;
    public final boolean n;
    public boolean r;
    public i59 s;
    public v92 w;
    public int x;
    public int y;

    public j59(Bundle bundle, ule uleVar) {
        super(bundle);
        this.e = uleVar;
        this.f = bundle.getLong("dialog_id");
        this.h = bundle.getLong("topic_id");
        this.n = bundle.getBoolean("exception", false);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(yle.O7));
        hashSet.add(Integer.valueOf(yle.N7));
        hashSet.add(Integer.valueOf(yle.M7));
        hashSet.add(Integer.valueOf(yle.L7));
        hashSet.add(Integer.valueOf(yle.K7));
        hashSet.add(Integer.valueOf(yle.J7));
        hashSet.add(Integer.valueOf(yle.I7));
        hashSet.add(Integer.valueOf(yle.D7));
        hashSet.add(Integer.valueOf(yle.A6));
        hashSet.add(Integer.valueOf(yle.t6));
        hashSet.add(Integer.valueOf(yle.b7));
        hashSet.add(Integer.valueOf(yle.a7));
        hashSet.add(Integer.valueOf(yle.v6));
        hashSet.add(Integer.valueOf(yle.C6));
        hashSet.add(Integer.valueOf(yle.F6));
        hashSet.add(Integer.valueOf(yle.X6));
        hashSet.add(Integer.valueOf(yle.c6));
        hashSet.add(Integer.valueOf(yle.n8));
        hashSet.add(Integer.valueOf(yle.u8));
        hashSet.add(Integer.valueOf(yle.m8));
        hashSet.add(Integer.valueOf(yle.X5));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        long j = this.f;
        long j2 = this.h;
        String p = dz7.p(j, j2, false);
        this.simpleActionBar.setActionBarMenuOnItemClick(new hb2(this, p, (byte) 2));
        ule uleVar = this.e;
        v92 v92Var = new v92(context, null, false, uleVar);
        this.w = v92Var;
        v92Var.setOccupyStatusBar(!nm.S1());
        if (j < 0) {
            if (j2 != 0) {
                TLRPC.TL_forumTopic g = getMessagesController().m4.g(-j, j2);
                lt4.p(this.w.getAvatarImageView(), g, false, true, uleVar);
                this.simpleActionBar.setTitle(g.title);
            } else {
                bxb O0 = getMessagesController().O0(Long.valueOf(-j));
                this.w.setChatAvatar(O0);
                this.simpleActionBar.setTitle(O0.title);
            }
        } else {
            k2d b2 = getMessagesController().b2(Long.valueOf(j));
            if (b2 != null) {
                this.w.setUserAvatar(b2);
                this.simpleActionBar.setTitle(jx2.m(0, b2.first_name, b2.last_name));
            }
        }
        gva gvaVar = this.simpleActionBar;
        if (this.n) {
            gvaVar.setSubtitle(fj6.M0(2131747427, null));
            this.simpleActionBar.D(1, fj6.M0(2131745475, null), null, null);
        } else {
            gvaVar.setSubtitle(fj6.M0(2131751607, null));
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ch9 ch9Var = new ch9(context, null);
        this.b = ch9Var;
        ch9Var.z1();
        this.b.setSectionsDrawBackground(true);
        frameLayout.addView(this.b, euh.c(-1.0f, -1));
        ch9 ch9Var2 = this.b;
        h59 h59Var = new h59(this, context);
        this.c = h59Var;
        ch9Var2.setAdapter(h59Var);
        this.b.setItemAnimator(null);
        this.b.setLayoutAnimation(null);
        this.b.setLayoutManager(new lt((byte) 14));
        this.b.setOnItemClickListener(new us((ax7) this, context, (Object) p, (byte) 3));
        this.a = frameLayout;
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.h0) {
            try {
                this.c.f();
            } catch (Exception unused) {
            }
        }
    }

    @Override
    public final ch9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ule getResourceProvider() {
        return this.e;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        zb2 zb2Var = new zb2(this, (byte) 7);
        arrayList.add(new cne(this.b, 0, new Class[]{tie.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, yle.G6));
        arrayList.add(new cne(this.b, 0, new Class[]{tie.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, yle.H6));
        arrayList.add(new cne(this.b, 0, new Class[]{p9f.class}, new String[]{"statusColor"}, (Drawable[]) null, zb2Var, yle.s6));
        arrayList.add(new cne(this.b, 0, new Class[]{p9f.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, zb2Var, yle.h6));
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
                        str = fj6.M0(2131751522, null);
                    } else {
                        str = ringtone.getTitle(getParentActivity());
                    }
                } else if (uri.equals(Settings.System.DEFAULT_NOTIFICATION_URI)) {
                    str = fj6.M0(2131744774, null);
                } else {
                    str = ringtone.getTitle(getParentActivity());
                }
                ringtone.stop();
            }
            SharedPreferences.Editor edit = mk7.w1(this.currentAccount).c4.edit();
            String p = dz7.p(this.f, this.h, false);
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
            h59 h59Var = this.c;
            if (h59Var != null) {
                if (i == 13) {
                    i3 = this.V;
                } else {
                    i3 = this.K;
                }
                h59Var.g(i3);
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j59.onFragmentCreate():boolean");
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (!this.f0) {
            String p = dz7.p(this.f, this.h, false);
            SharedPreferences.Editor edit = mk7.w1(this.currentAccount).c4.edit();
            edit.putBoolean("custom_" + p, true).apply();
        }
        ex7.f(this.currentAccount).n(this, ex7.h0);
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
            ug4.g(e, true);
        }
    }

    @Override
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        nm.F2(this.w.e);
        if (!this.n) {
            this.a.addView(this.w.e, euh.e(42, 42, 53));
        }
        nm.A3(this.w.e, 0, ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() - nm.M(42.0f)) / 2) + this.mSystemInsets.b, nm.M(6.0f), 0);
    }

    public final void u0(String str) {
        this.f0 = true;
        SharedPreferences.Editor edit = mk7.w1(this.currentAccount).c4.edit();
        SharedPreferences.Editor putBoolean = edit.putBoolean("custom_" + str, false);
        putBoolean.remove("notify2_" + str).apply();
        finishFragment();
        i59 i59Var = this.s;
        if (i59Var != null) {
            i59Var.k();
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(int i, int i2, String str) {
        SharedPreferences.Editor edit = mk7.w1(this.currentAccount).c4.edit();
        SharedPreferences.Editor putInt = edit.putInt("smart_max_count_" + str, i);
        putInt.putInt("smart_delay_" + str, i2).apply();
        h59 h59Var = this.c;
        if (h59Var != null) {
            h59Var.g(this.M);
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
            ule uleVar = this.e;
            Parcelable parcelable = null;
            if (i == i2) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar, context);
                String M0 = fj6.M0(2131745630, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                zeVar.X = fj6.M0(2131745631, null);
                alertDialog$Builder.j(fj6.M0(2131745646, null), new f59(this, str));
                alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                showDialog(zeVar);
                TextView textView = (TextView) zeVar.d(-1);
                if (textView != null) {
                    ane.X(textView, yle.k7, null);
                }
            } else if (i == this.K) {
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", this.f);
                bundle.putLong("topic_id", this.h);
                presentFragment(new vz7(bundle, uleVar));
            } else if (i == this.V) {
                try {
                    Intent intent = new Intent("android.intent.action.RINGTONE_PICKER");
                    intent.putExtra("android.intent.extra.ringtone.TYPE", 1);
                    intent.putExtra("android.intent.extra.ringtone.SHOW_DEFAULT", true);
                    intent.putExtra("android.intent.extra.ringtone.SHOW_SILENT", true);
                    intent.putExtra("android.intent.extra.ringtone.DEFAULT_URI", RingtoneManager.getDefaultUri(1));
                    SharedPreferences sharedPreferences = mk7.w1(this.currentAccount).c4;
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
                    ug4.g(e, true);
                }
            } else if (i == this.L) {
                Activity parentActivity = getParentActivity();
                Runnable runnable = new Runnable(this) {
                    public final j59 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r2;
                        j59 j59Var = this.b;
                        switch (b) {
                            case 0:
                                h59 h59Var = j59Var.c;
                                if (h59Var != null) {
                                    h59Var.g(j59Var.L);
                                    return;
                                }
                                return;
                            case 1:
                                h59 h59Var2 = j59Var.c;
                                if (h59Var2 != null) {
                                    h59Var2.g(j59Var.W);
                                    return;
                                }
                                return;
                            case 2:
                                h59 h59Var3 = j59Var.c;
                                if (h59Var3 != null) {
                                    h59Var3.g(j59Var.N);
                                    return;
                                }
                                return;
                            default:
                                h59 h59Var4 = j59Var.c;
                                if (h59Var4 != null) {
                                    h59Var4.g(j59Var.Z);
                                    return;
                                }
                                return;
                        }
                    }
                };
                Pattern pattern = qk.a;
                long j = this.f;
                if (j != 0) {
                    str3 = zt6.n(j, "vibrate_");
                } else {
                    str3 = "vibrate_messages";
                }
                showDialog(qk.V(parentActivity, j, this.h, str3, runnable, this.e));
            } else {
                int i3 = 2;
                if (i == this.I) {
                    tie tieVar = (tie) view;
                    boolean z = !tieVar.e.h;
                    this.r = z;
                    tieVar.setChecked(z);
                    int childCount = this.b.getChildCount();
                    ArrayList arrayList = new ArrayList();
                    for (int i4 = 0; i4 < childCount; i4++) {
                        mg9 mg9Var = (mg9) this.b.W(this.b.getChildAt(i4));
                        int i5 = mg9Var.f;
                        View view2 = mg9Var.a;
                        int b = mg9Var.b();
                        if (b != this.I && b != this.b0) {
                            if (i5 != 0) {
                                if (i5 != 1) {
                                    if (i5 != 2) {
                                        if (i5 != 3) {
                                            if (i5 != 4) {
                                                if (i5 == 7 && b == this.J) {
                                                    ((tie) view2).e(arrayList, this.r);
                                                }
                                            } else {
                                                ((pc9) view2).b(arrayList, this.r);
                                            }
                                        } else {
                                            ((vie) view2).a(arrayList, this.r);
                                        }
                                    } else {
                                        ((fje) view2).c(arrayList, this.r);
                                    }
                                } else {
                                    ((nke) view2).a(arrayList, this.r);
                                }
                            } else {
                                ((bm5) view2).a(arrayList, this.r);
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
                        this.d.addListener(new by8(this, (byte) 4));
                        this.d.setDuration(150L);
                        this.d.start();
                    }
                } else if (i == this.J) {
                    tie tieVar2 = (tie) view;
                    Switch r3 = tieVar2.e;
                    mk7.w1(this.currentAccount).c4.edit().putBoolean(h50.i("content_preview_", str), !r3.h).apply();
                    tieVar2.setChecked(!r3.h);
                } else if (i == this.W) {
                    showDialog(qk.V(getParentActivity(), this.f, this.h, h50.i("calls_vibrate_", str), new Runnable(this) {
                        public final j59 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r2;
                            j59 j59Var = this.b;
                            switch (b2) {
                                case 0:
                                    h59 h59Var = j59Var.c;
                                    if (h59Var != null) {
                                        h59Var.g(j59Var.L);
                                        return;
                                    }
                                    return;
                                case 1:
                                    h59 h59Var2 = j59Var.c;
                                    if (h59Var2 != null) {
                                        h59Var2.g(j59Var.W);
                                        return;
                                    }
                                    return;
                                case 2:
                                    h59 h59Var3 = j59Var.c;
                                    if (h59Var3 != null) {
                                        h59Var3.g(j59Var.N);
                                        return;
                                    }
                                    return;
                                default:
                                    h59 h59Var4 = j59Var.c;
                                    if (h59Var4 != null) {
                                        h59Var4.g(j59Var.Z);
                                        return;
                                    }
                                    return;
                            }
                        }
                    }, this.e));
                } else if (i == this.N) {
                    showDialog(qk.F(getParentActivity(), this.f, this.h, -1, new Runnable(this) {
                        public final j59 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r2;
                            j59 j59Var = this.b;
                            switch (b2) {
                                case 0:
                                    h59 h59Var = j59Var.c;
                                    if (h59Var != null) {
                                        h59Var.g(j59Var.L);
                                        return;
                                    }
                                    return;
                                case 1:
                                    h59 h59Var2 = j59Var.c;
                                    if (h59Var2 != null) {
                                        h59Var2.g(j59Var.W);
                                        return;
                                    }
                                    return;
                                case 2:
                                    h59 h59Var3 = j59Var.c;
                                    if (h59Var3 != null) {
                                        h59Var3.g(j59Var.N);
                                        return;
                                    }
                                    return;
                                default:
                                    h59 h59Var4 = j59Var.c;
                                    if (h59Var4 != null) {
                                        h59Var4.g(j59Var.Z);
                                        return;
                                    }
                                    return;
                            }
                        }
                    }, this.e));
                } else if (i == this.M) {
                    if (getParentActivity() != null) {
                        SharedPreferences sharedPreferences2 = mk7.w1(this.currentAccount).c4;
                        int h = zt6.h("smart_max_count_", str, sharedPreferences2, 2);
                        int h2 = zt6.h("smart_delay_", str, sharedPreferences2, 180);
                        if (h != 0) {
                            i3 = h;
                        }
                        Activity parentActivity2 = getParentActivity();
                        f59 f59Var = new f59(this, str);
                        Pattern pattern2 = qk.a;
                        if (parentActivity2 != null) {
                            int i6 = yle.d5;
                            if (uleVar != null) {
                                v0 = uleVar.f(i6);
                                v02 = uleVar.f(yle.b5);
                                uleVar.f(yle.sj);
                                uleVar.f(yle.wj);
                                uleVar.f(yle.y8);
                                uleVar.f(yle.A8);
                                uleVar.f(yle.c6);
                                v03 = uleVar.f(yle.Bi);
                                v04 = uleVar.f(yle.xi);
                                v05 = uleVar.f(yle.zi);
                            } else {
                                v0 = yle.v0(null, i6, false);
                                v02 = yle.v0(null, yle.b5, false);
                                yle.v0(null, yle.sj, false);
                                yle.v0(null, yle.wj, false);
                                yle.v0(null, yle.y8, false);
                                yle.v0(null, yle.A8, false);
                                yle.v0(null, yle.c6, false);
                                v03 = yle.v0(null, yle.Bi, false);
                                v04 = yle.v0(null, yle.xi, false);
                                v05 = yle.v0(null, yle.zi, false);
                            }
                            int i7 = v04;
                            int i8 = v05;
                            j75 j75Var = new j75(parentActivity2, uleVar);
                            ((dz0) j75Var.b).x0 = false;
                            c08 c08Var = new c08(parentActivity2, uleVar);
                            c08Var.setMinValue(0);
                            c08Var.setMaxValue(10);
                            c08Var.setTextColor(v0);
                            c08Var.setValue(i3 - 1);
                            c08Var.setWrapSelectorWheel(false);
                            c08Var.setFormatter(new pb3((byte) 29));
                            c08 c08Var2 = new c08(parentActivity2, uleVar);
                            c08Var2.setMinValue(0);
                            c08Var2.setMaxValue(10);
                            c08Var2.setTextColor(v0);
                            c08Var2.setValue((h2 / 60) - 1);
                            c08Var2.setWrapSelectorWheel(false);
                            c08Var2.setFormatter(new sh((byte) 0));
                            c08 c08Var3 = new c08(parentActivity2, uleVar);
                            c08Var3.setMinValue(0);
                            c08Var3.setMaxValue(0);
                            c08Var3.setTextColor(v0);
                            c08Var3.setValue(0);
                            c08Var3.setWrapSelectorWheel(false);
                            c08Var3.setFormatter(new sh((byte) 1));
                            lj ljVar = new lj(parentActivity2, c08Var, c08Var2, c08Var3, (byte) 5);
                            ljVar.setOrientation(1);
                            FrameLayout frameLayout = new FrameLayout(parentActivity2);
                            ljVar.addView(frameLayout, euh.t(-1, -2, 51, 22, 0, 0, 4));
                            TextView textView2 = new TextView(parentActivity2);
                            textView2.setText(fj6.M0(2131747653, null));
                            textView2.setTextColor(v0);
                            eu2.t(textView2, 1, 20.0f);
                            frameLayout.addView(textView2, euh.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                            textView2.setOnTouchListener(new q8((byte) 5));
                            LinearLayout linearLayout = new LinearLayout(parentActivity2);
                            linearLayout.setOrientation(0);
                            linearLayout.setWeightSum(1.0f);
                            ljVar.addView(linearLayout, euh.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                            yb ybVar = new yb(parentActivity2, (byte) 9);
                            linearLayout.addView(c08Var, euh.l(0.4f, 0, 270));
                            linearLayout.addView(c08Var3, euh.p(0, -2, 0.2f, 16));
                            linearLayout.addView(c08Var2, euh.l(0.4f, 0, 270));
                            ybVar.setPadding(nm.M(34.0f), 0, nm.M(34.0f), 0);
                            ybVar.setGravity(17);
                            ybVar.setTextColor(v03);
                            ybVar.setTextSize(1, 14.0f);
                            ybVar.setTypeface(nm.o());
                            int M = nm.M(8.0f);
                            ybVar.setBackgroundDrawable(yle.h0(M, M, M, M, i7, i8, i8));
                            ybVar.setText(fj6.M0(2131753820, null));
                            ljVar.addView(ybVar, euh.t(-1, 48, 83, 16, 15, 16, 16));
                            sh shVar = new sh((byte) 19);
                            c08Var.setOnValueChangedListener(shVar);
                            c08Var2.setOnValueChangedListener(shVar);
                            ybVar.setOnClickListener(new th(c08Var, c08Var2, f59Var, j75Var, (byte) 0));
                            dz0 dz0Var = (dz0) j75Var.b;
                            dz0Var.Q = ljVar;
                            dz0Var.show();
                            dz0Var.p0(v02);
                            dz0Var.E(v02);
                        }
                    }
                } else if (i == this.Z) {
                    if (getParentActivity() != null) {
                        showDialog(qk.t(getParentActivity(), this.f, this.h, -1, new Runnable(this) {
                            public final j59 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b2 = r2;
                                j59 j59Var = this.b;
                                switch (b2) {
                                    case 0:
                                        h59 h59Var = j59Var.c;
                                        if (h59Var != null) {
                                            h59Var.g(j59Var.L);
                                            return;
                                        }
                                        return;
                                    case 1:
                                        h59 h59Var2 = j59Var.c;
                                        if (h59Var2 != null) {
                                            h59Var2.g(j59Var.W);
                                            return;
                                        }
                                        return;
                                    case 2:
                                        h59 h59Var3 = j59Var.c;
                                        if (h59Var3 != null) {
                                            h59Var3.g(j59Var.N);
                                            return;
                                        }
                                        return;
                                    default:
                                        h59 h59Var4 = j59Var.c;
                                        if (h59Var4 != null) {
                                            h59Var4.g(j59Var.Z);
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, this.e));
                    }
                } else if (i == this.Q) {
                    mk7.w1(this.currentAccount).c4.edit().putInt("popup_" + str, 1).apply();
                    ((pc9) view).a(true, true);
                    View findViewWithTag = this.b.findViewWithTag(2);
                    if (findViewWithTag != null) {
                        ((pc9) findViewWithTag).a(false, true);
                    }
                } else if (i == this.R) {
                    mk7.w1(this.currentAccount).c4.edit().putInt("popup_" + str, 2).apply();
                    ((pc9) view).a(true, true);
                    View findViewWithTag2 = this.b.findViewWithTag(1);
                    if (findViewWithTag2 != null) {
                        ((pc9) findViewWithTag2).a(false, true);
                    }
                } else if (i == this.T) {
                    tie tieVar3 = (tie) view;
                    boolean z2 = tieVar3.e.h;
                    boolean z3 = !z2;
                    tieVar3.setChecked(z3);
                    SharedPreferences.Editor edit = mk7.w1(this.currentAccount).c4.edit();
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
