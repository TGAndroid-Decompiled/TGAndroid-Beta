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
public final class b69 extends e implements tw7 {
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
    public bi9 b;
    public boolean b0;
    public z59 c;
    public boolean c0;
    public AnimatorSet d;
    public final k0c e;
    public final long f;
    public final long h;
    public final boolean n;
    public boolean r;
    public a69 s;
    public z92 w;
    public int x;
    public int y;

    public b69(Bundle bundle, k0c k0cVar) {
        super(bundle);
        this.e = k0cVar;
        this.f = bundle.getLong("dialog_id");
        this.h = bundle.getLong("topic_id");
        this.n = bundle.getBoolean("exception", false);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(p0c.O7));
        hashSet.add(Integer.valueOf(p0c.N7));
        hashSet.add(Integer.valueOf(p0c.M7));
        hashSet.add(Integer.valueOf(p0c.L7));
        hashSet.add(Integer.valueOf(p0c.K7));
        hashSet.add(Integer.valueOf(p0c.J7));
        hashSet.add(Integer.valueOf(p0c.I7));
        hashSet.add(Integer.valueOf(p0c.D7));
        hashSet.add(Integer.valueOf(p0c.A6));
        hashSet.add(Integer.valueOf(p0c.t6));
        hashSet.add(Integer.valueOf(p0c.b7));
        hashSet.add(Integer.valueOf(p0c.a7));
        hashSet.add(Integer.valueOf(p0c.v6));
        hashSet.add(Integer.valueOf(p0c.C6));
        hashSet.add(Integer.valueOf(p0c.F6));
        hashSet.add(Integer.valueOf(p0c.X6));
        hashSet.add(Integer.valueOf(p0c.c6));
        hashSet.add(Integer.valueOf(p0c.n8));
        hashSet.add(Integer.valueOf(p0c.u8));
        hashSet.add(Integer.valueOf(p0c.m8));
        hashSet.add(Integer.valueOf(p0c.X5));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231248);
        long j = this.f;
        long j2 = this.h;
        String p = vy7.p(j, j2, false);
        this.simpleActionBar.setActionBarMenuOnItemClick(new y59(this, p));
        k0c k0cVar = this.e;
        z92 z92Var = new z92(context, null, false, k0cVar);
        this.w = z92Var;
        z92Var.setOccupyStatusBar(!bm.S1());
        if (j < 0) {
            if (j2 != 0) {
                TLRPC.TL_forumTopic g = getMessagesController().j4.g(-j, j2);
                ps4.p(this.w.getAvatarImageView(), g, false, true, k0cVar);
                this.simpleActionBar.setTitle(g.title);
            } else {
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j));
                this.w.setChatAvatar(M0);
                this.simpleActionBar.setTitle(M0.title);
            }
        } else {
            TLRPC.User Z1 = getMessagesController().Z1(Long.valueOf(j));
            if (Z1 != null) {
                this.w.setUserAvatar(Z1);
                this.simpleActionBar.setTitle(yx2.m(0, Z1.first_name, Z1.last_name));
            }
        }
        dxa dxaVar = this.simpleActionBar;
        if (this.n) {
            dxaVar.setSubtitle(wi6.M0(2131747488, null));
            this.simpleActionBar.C(1, wi6.M0(2131745536, null), null, null);
        } else {
            dxaVar.setSubtitle(wi6.M0(2131751640, null));
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        bi9 bi9Var = new bi9(context, null);
        this.b = bi9Var;
        bi9Var.z1();
        this.b.setSectionsDrawBackground(true);
        frameLayout.addView(this.b, n6f.c(-1.0f, -1));
        bi9 bi9Var2 = this.b;
        z59 z59Var = new z59(this, context);
        this.c = z59Var;
        bi9Var2.setAdapter(z59Var);
        this.b.setItemAnimator(null);
        this.b.setLayoutAnimation(null);
        this.b.setLayoutManager(new ys((byte) 14));
        this.b.setOnItemClickListener(new is((tw7) this, context, (Object) p, (byte) 3));
        this.a = frameLayout;
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.h0) {
            try {
                this.c.f();
            } catch (Exception unused) {
            }
        }
    }

    @Override
    public final bi9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final k0c getResourceProvider() {
        return this.e;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        ec2 ec2Var = new ec2(this, (byte) 7);
        arrayList.add(new t1c(this.b, 0, new Class[]{kxb.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, p0c.G6));
        arrayList.add(new t1c(this.b, 0, new Class[]{kxb.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, p0c.H6));
        arrayList.add(new t1c(this.b, 0, new Class[]{vnc.class}, new String[]{"statusColor"}, (Drawable[]) null, ec2Var, p0c.s6));
        arrayList.add(new t1c(this.b, 0, new Class[]{vnc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, ec2Var, p0c.h6));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void m0(String str) {
        this.c0 = true;
        SharedPreferences.Editor edit = pk7.u1(this.currentAccount).Z3.edit();
        SharedPreferences.Editor putBoolean = edit.putBoolean("custom_" + str, false);
        putBoolean.remove("notify2_" + str).apply();
        finishFragment();
        a69 a69Var = this.s;
        if (a69Var != null) {
            a69Var.h();
        }
    }

    public final void n0(int i, int i2, String str) {
        SharedPreferences.Editor edit = pk7.u1(this.currentAccount).Z3.edit();
        SharedPreferences.Editor putInt = edit.putInt("smart_max_count_" + str, i);
        putInt.putInt("smart_delay_" + str, i2).apply();
        z59 z59Var = this.c;
        if (z59Var != null) {
            z59Var.g(this.J);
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
                        str = wi6.M0(2131751555, null);
                    } else {
                        str = ringtone.getTitle(getParentActivity());
                    }
                } else if (uri.equals(Settings.System.DEFAULT_NOTIFICATION_URI)) {
                    str = wi6.M0(2131744835, null);
                } else {
                    str = ringtone.getTitle(getParentActivity());
                }
                ringtone.stop();
            }
            SharedPreferences.Editor edit = pk7.u1(this.currentAccount).Z3.edit();
            String p = vy7.p(this.f, this.h, false);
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
            z59 z59Var = this.c;
            if (z59Var != null) {
                if (i == 13) {
                    i3 = this.S;
                } else {
                    i3 = this.H;
                }
                z59Var.g(i3);
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b69.onFragmentCreate():boolean");
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (!this.c0) {
            String p = vy7.p(this.f, this.h, false);
            SharedPreferences.Editor edit = pk7.u1(this.currentAccount).Z3.edit();
            edit.putBoolean("custom_" + p, true).apply();
        }
        xw7.f(this.currentAccount).n(this, xw7.h0);
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        super.onInsets(i, i2, i3, i4);
        bm.z3(this.w.e, 0, ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() - bm.M(42.0f)) / 2) + this.mSystemInsets.b, bm.M(6.0f), 0);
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
        bm.F2(this.w.e);
        if (!this.n) {
            this.a.addView(this.w.e, n6f.e(42, 42, 53));
        }
        bm.z3(this.w.e, 0, ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() - bm.M(42.0f)) / 2) + this.mSystemInsets.b, bm.M(6.0f), 0);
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
            k0c k0cVar = this.e;
            Parcelable parcelable = null;
            if (i == i2) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, k0cVar, context);
                String M0 = wi6.M0(2131745691, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = wi6.M0(2131745692, null);
                alertDialog$Builder.j(wi6.M0(2131745707, null), new w59(this, str));
                alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                showDialog(deVar);
                TextView textView = (TextView) deVar.d(-1);
                if (textView != null) {
                    r1c.X(textView, p0c.k7, null);
                }
            } else if (i == this.H) {
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", this.f);
                bundle.putLong("topic_id", this.h);
                presentFragment(new nz7(bundle, k0cVar));
            } else if (i == this.S) {
                try {
                    Intent intent = new Intent("android.intent.action.RINGTONE_PICKER");
                    intent.putExtra("android.intent.extra.ringtone.TYPE", 1);
                    intent.putExtra("android.intent.extra.ringtone.SHOW_DEFAULT", true);
                    intent.putExtra("android.intent.extra.ringtone.SHOW_SILENT", true);
                    intent.putExtra("android.intent.extra.ringtone.DEFAULT_URI", RingtoneManager.getDefaultUri(1));
                    SharedPreferences sharedPreferences = pk7.u1(this.currentAccount).Z3;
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
                    public final b69 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r2;
                        b69 b69Var = this.b;
                        switch (b) {
                            case 0:
                                z59 z59Var = b69Var.c;
                                if (z59Var != null) {
                                    z59Var.g(b69Var.I);
                                    return;
                                }
                                return;
                            case 1:
                                z59 z59Var2 = b69Var.c;
                                if (z59Var2 != null) {
                                    z59Var2.g(b69Var.T);
                                    return;
                                }
                                return;
                            case 2:
                                z59 z59Var3 = b69Var.c;
                                if (z59Var3 != null) {
                                    z59Var3.g(b69Var.K);
                                    return;
                                }
                                return;
                            default:
                                z59 z59Var4 = b69Var.c;
                                if (z59Var4 != null) {
                                    z59Var4.g(b69Var.W);
                                    return;
                                }
                                return;
                        }
                    }
                };
                Pattern pattern = dk.a;
                long j = this.f;
                if (j != 0) {
                    str3 = j47.n(j, "vibrate_");
                } else {
                    str3 = "vibrate_messages";
                }
                showDialog(dk.V(parentActivity, j, this.h, str3, runnable, this.e));
            } else {
                int i3 = 2;
                if (i == this.F) {
                    kxb kxbVar = (kxb) view;
                    boolean z = !kxbVar.e.h;
                    this.r = z;
                    kxbVar.setChecked(z);
                    int childCount = this.b.getChildCount();
                    ArrayList arrayList = new ArrayList();
                    for (int i4 = 0; i4 < childCount; i4++) {
                        lh9 lh9Var = (lh9) this.b.W(this.b.getChildAt(i4));
                        int i5 = lh9Var.f;
                        View view2 = lh9Var.a;
                        int b = lh9Var.b();
                        if (b != this.F && b != this.Y) {
                            if (i5 != 0) {
                                if (i5 != 1) {
                                    if (i5 != 2) {
                                        if (i5 != 3) {
                                            if (i5 != 4) {
                                                if (i5 == 7 && b == this.G) {
                                                    ((kxb) view2).e(arrayList, this.r);
                                                }
                                            } else {
                                                ((jd9) view2).b(arrayList, this.r);
                                            }
                                        } else {
                                            ((mxb) view2).a(arrayList, this.r);
                                        }
                                    } else {
                                        ((wxb) view2).c(arrayList, this.r);
                                    }
                                } else {
                                    ((fzb) view2).a(arrayList, this.r);
                                }
                            } else {
                                ((jm5) view2).a(arrayList, this.r);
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
                        this.d.addListener(new o29(this, (byte) 1));
                        this.d.setDuration(150L);
                        this.d.start();
                    }
                } else if (i == this.G) {
                    kxb kxbVar2 = (kxb) view;
                    Switch r3 = kxbVar2.e;
                    pk7.u1(this.currentAccount).Z3.edit().putBoolean(o40.j("content_preview_", str), !r3.h).apply();
                    kxbVar2.setChecked(!r3.h);
                } else if (i == this.T) {
                    showDialog(dk.V(getParentActivity(), this.f, this.h, o40.j("calls_vibrate_", str), new Runnable(this) {
                        public final b69 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r2;
                            b69 b69Var = this.b;
                            switch (b2) {
                                case 0:
                                    z59 z59Var = b69Var.c;
                                    if (z59Var != null) {
                                        z59Var.g(b69Var.I);
                                        return;
                                    }
                                    return;
                                case 1:
                                    z59 z59Var2 = b69Var.c;
                                    if (z59Var2 != null) {
                                        z59Var2.g(b69Var.T);
                                        return;
                                    }
                                    return;
                                case 2:
                                    z59 z59Var3 = b69Var.c;
                                    if (z59Var3 != null) {
                                        z59Var3.g(b69Var.K);
                                        return;
                                    }
                                    return;
                                default:
                                    z59 z59Var4 = b69Var.c;
                                    if (z59Var4 != null) {
                                        z59Var4.g(b69Var.W);
                                        return;
                                    }
                                    return;
                            }
                        }
                    }, this.e));
                } else if (i == this.K) {
                    showDialog(dk.F(getParentActivity(), this.f, this.h, -1, new Runnable(this) {
                        public final b69 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r2;
                            b69 b69Var = this.b;
                            switch (b2) {
                                case 0:
                                    z59 z59Var = b69Var.c;
                                    if (z59Var != null) {
                                        z59Var.g(b69Var.I);
                                        return;
                                    }
                                    return;
                                case 1:
                                    z59 z59Var2 = b69Var.c;
                                    if (z59Var2 != null) {
                                        z59Var2.g(b69Var.T);
                                        return;
                                    }
                                    return;
                                case 2:
                                    z59 z59Var3 = b69Var.c;
                                    if (z59Var3 != null) {
                                        z59Var3.g(b69Var.K);
                                        return;
                                    }
                                    return;
                                default:
                                    z59 z59Var4 = b69Var.c;
                                    if (z59Var4 != null) {
                                        z59Var4.g(b69Var.W);
                                        return;
                                    }
                                    return;
                            }
                        }
                    }, this.e));
                } else if (i == this.J) {
                    if (getParentActivity() != null) {
                        SharedPreferences sharedPreferences2 = pk7.u1(this.currentAccount).Z3;
                        int g = j47.g("smart_max_count_", str, sharedPreferences2, 2);
                        int g2 = j47.g("smart_delay_", str, sharedPreferences2, 180);
                        if (g != 0) {
                            i3 = g;
                        }
                        Activity parentActivity2 = getParentActivity();
                        w59 w59Var = new w59(this, str);
                        Pattern pattern2 = dk.a;
                        if (parentActivity2 != null) {
                            int i6 = p0c.d5;
                            if (k0cVar != null) {
                                v0 = k0cVar.f(i6);
                                v02 = k0cVar.f(p0c.b5);
                                k0cVar.f(p0c.sj);
                                k0cVar.f(p0c.wj);
                                k0cVar.f(p0c.y8);
                                k0cVar.f(p0c.A8);
                                k0cVar.f(p0c.c6);
                                v03 = k0cVar.f(p0c.Bi);
                                v04 = k0cVar.f(p0c.xi);
                                v05 = k0cVar.f(p0c.zi);
                            } else {
                                v0 = p0c.v0(null, i6, false);
                                v02 = p0c.v0(null, p0c.b5, false);
                                p0c.v0(null, p0c.sj, false);
                                p0c.v0(null, p0c.wj, false);
                                p0c.v0(null, p0c.y8, false);
                                p0c.v0(null, p0c.A8, false);
                                p0c.v0(null, p0c.c6, false);
                                v03 = p0c.v0(null, p0c.Bi, false);
                                v04 = p0c.v0(null, p0c.xi, false);
                                v05 = p0c.v0(null, p0c.zi, false);
                            }
                            int i7 = v04;
                            int i8 = v05;
                            mnd mndVar = new mnd(parentActivity2, k0cVar);
                            Object obj = mndVar.b;
                            ((ry0) obj).u0 = false;
                            uz7 uz7Var = new uz7(parentActivity2, k0cVar);
                            uz7Var.setMinValue(0);
                            uz7Var.setMaxValue(10);
                            uz7Var.setTextColor(v0);
                            uz7Var.setValue(i3 - 1);
                            uz7Var.setWrapSelectorWheel(false);
                            uz7Var.setFormatter(new e((byte) 28));
                            uz7 uz7Var2 = new uz7(parentActivity2, k0cVar);
                            uz7Var2.setMinValue(0);
                            uz7Var2.setMaxValue(10);
                            uz7Var2.setTextColor(v0);
                            uz7Var2.setValue((g2 / 60) - 1);
                            uz7Var2.setWrapSelectorWheel(false);
                            uz7Var2.setFormatter(new e((byte) 29));
                            uz7 uz7Var3 = new uz7(parentActivity2, k0cVar);
                            uz7Var3.setMinValue(0);
                            uz7Var3.setMaxValue(0);
                            uz7Var3.setTextColor(v0);
                            uz7Var3.setValue(0);
                            uz7Var3.setWrapSelectorWheel(false);
                            uz7Var3.setFormatter(new vg((byte) 0));
                            ui uiVar = new ui(parentActivity2, uz7Var, uz7Var2, uz7Var3, (byte) 5);
                            uiVar.setOrientation(1);
                            FrameLayout frameLayout = new FrameLayout(parentActivity2);
                            uiVar.addView(frameLayout, n6f.t(-1, -2, 51, 22, 0, 0, 4));
                            TextView textView2 = new TextView(parentActivity2);
                            textView2.setText(wi6.M0(2131747714, null));
                            textView2.setTextColor(v0);
                            xu2.r(textView2, 1, 20.0f);
                            frameLayout.addView(textView2, n6f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                            textView2.setOnTouchListener(new s8((byte) 5));
                            LinearLayout linearLayout = new LinearLayout(parentActivity2);
                            linearLayout.setOrientation(0);
                            linearLayout.setWeightSum(1.0f);
                            uiVar.addView(linearLayout, n6f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                            ac acVar = new ac(parentActivity2, (byte) 5);
                            linearLayout.addView(uz7Var, n6f.l(0.4f, 0, 270));
                            linearLayout.addView(uz7Var3, n6f.p(0, -2, 0.2f, 16));
                            linearLayout.addView(uz7Var2, n6f.l(0.4f, 0, 270));
                            acVar.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
                            acVar.setGravity(17);
                            acVar.setTextColor(v03);
                            acVar.setTextSize(1, 14.0f);
                            acVar.setTypeface(bm.o());
                            int M = bm.M(8.0f);
                            acVar.setBackgroundDrawable(p0c.h0(M, M, M, M, i7, i8, i8));
                            acVar.setText(wi6.M0(2131753852, null));
                            uiVar.addView(acVar, n6f.t(-1, 48, 83, 16, 15, 16, 16));
                            vg vgVar = new vg((byte) 18);
                            uz7Var.setOnValueChangedListener(vgVar);
                            uz7Var2.setOnValueChangedListener(vgVar);
                            acVar.setOnClickListener(new wg(uz7Var, uz7Var2, w59Var, mndVar, (byte) 0));
                            ry0 ry0Var = (ry0) obj;
                            ry0Var.N = uiVar;
                            ry0Var.show();
                            ry0Var.p0(v02);
                            ry0Var.G(v02);
                        }
                    }
                } else if (i == this.W) {
                    if (getParentActivity() != null) {
                        showDialog(dk.t(getParentActivity(), this.f, this.h, -1, new Runnable(this) {
                            public final b69 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b2 = r2;
                                b69 b69Var = this.b;
                                switch (b2) {
                                    case 0:
                                        z59 z59Var = b69Var.c;
                                        if (z59Var != null) {
                                            z59Var.g(b69Var.I);
                                            return;
                                        }
                                        return;
                                    case 1:
                                        z59 z59Var2 = b69Var.c;
                                        if (z59Var2 != null) {
                                            z59Var2.g(b69Var.T);
                                            return;
                                        }
                                        return;
                                    case 2:
                                        z59 z59Var3 = b69Var.c;
                                        if (z59Var3 != null) {
                                            z59Var3.g(b69Var.K);
                                            return;
                                        }
                                        return;
                                    default:
                                        z59 z59Var4 = b69Var.c;
                                        if (z59Var4 != null) {
                                            z59Var4.g(b69Var.W);
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, this.e));
                    }
                } else if (i == this.N) {
                    pk7.u1(this.currentAccount).Z3.edit().putInt("popup_" + str, 1).apply();
                    ((jd9) view).a(true, true);
                    View findViewWithTag = this.b.findViewWithTag(2);
                    if (findViewWithTag != null) {
                        ((jd9) findViewWithTag).a(false, true);
                    }
                } else if (i == this.O) {
                    pk7.u1(this.currentAccount).Z3.edit().putInt("popup_" + str, 2).apply();
                    ((jd9) view).a(true, true);
                    View findViewWithTag2 = this.b.findViewWithTag(1);
                    if (findViewWithTag2 != null) {
                        ((jd9) findViewWithTag2).a(false, true);
                    }
                } else if (i == this.Q) {
                    kxb kxbVar3 = (kxb) view;
                    boolean z2 = kxbVar3.e.h;
                    boolean z3 = !z2;
                    kxbVar3.setChecked(z3);
                    SharedPreferences.Editor edit = pk7.u1(this.currentAccount).Z3.edit();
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
