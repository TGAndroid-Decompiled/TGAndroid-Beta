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
public final class rc9 extends e implements f38 {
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
    public uo9 b;
    public int b0;
    public pc9 c;
    public int c0;
    public AnimatorSet d;
    public int d0;
    public final h8c e;
    public boolean e0;
    public final long f;
    public boolean f0;
    public final long h;
    public final boolean n;
    public boolean r;
    public qc9 s;
    public ec2 w;
    public int x;
    public int y;

    public rc9(Bundle bundle, h8c h8cVar) {
        super(bundle);
        this.e = h8cVar;
        this.f = bundle.getLong("dialog_id");
        this.h = bundle.getLong("topic_id");
        this.n = bundle.getBoolean("exception", false);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(l8c.O7));
        hashSet.add(Integer.valueOf(l8c.N7));
        hashSet.add(Integer.valueOf(l8c.M7));
        hashSet.add(Integer.valueOf(l8c.L7));
        hashSet.add(Integer.valueOf(l8c.K7));
        hashSet.add(Integer.valueOf(l8c.J7));
        hashSet.add(Integer.valueOf(l8c.I7));
        hashSet.add(Integer.valueOf(l8c.D7));
        hashSet.add(Integer.valueOf(l8c.A6));
        hashSet.add(Integer.valueOf(l8c.t6));
        hashSet.add(Integer.valueOf(l8c.b7));
        hashSet.add(Integer.valueOf(l8c.a7));
        hashSet.add(Integer.valueOf(l8c.v6));
        hashSet.add(Integer.valueOf(l8c.C6));
        hashSet.add(Integer.valueOf(l8c.F6));
        hashSet.add(Integer.valueOf(l8c.X6));
        hashSet.add(Integer.valueOf(l8c.c6));
        hashSet.add(Integer.valueOf(l8c.n8));
        hashSet.add(Integer.valueOf(l8c.u8));
        hashSet.add(Integer.valueOf(l8c.m8));
        hashSet.add(Integer.valueOf(l8c.X5));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        long j = this.f;
        long j2 = this.h;
        String p = h58.p(j, j2, false);
        this.simpleActionBar.setActionBarMenuOnItemClick(new oc9(this, p));
        h8c h8cVar = this.e;
        ec2 ec2Var = new ec2(context, null, false, h8cVar);
        this.w = ec2Var;
        ec2Var.setOccupyStatusBar(!cn.S1());
        if (j < 0) {
            if (j2 != 0) {
                TLRPC.TL_forumTopic g = getMessagesController().m4.g(-j, j2);
                px4.p(this.w.getAvatarImageView(), g, false, true, h8cVar);
                this.simpleActionBar.setTitle(g.title);
            } else {
                TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(-j));
                this.w.setChatAvatar(N0);
                this.simpleActionBar.setTitle(N0.title);
            }
        } else {
            TLRPC.User a2 = getMessagesController().a2(Long.valueOf(j));
            if (a2 != null) {
                this.w.setUserAvatar(a2);
                this.simpleActionBar.setTitle(j03.m(0, a2.first_name, a2.last_name));
            }
        }
        v4b v4bVar = this.simpleActionBar;
        if (this.n) {
            v4bVar.setSubtitle(xo6.M0(2131747457, null));
            this.simpleActionBar.D(1, xo6.M0(2131745505, null), null, null);
        } else {
            v4bVar.setSubtitle(xo6.M0(2131751607, null));
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        uo9 uo9Var = new uo9(context, null);
        this.b = uo9Var;
        uo9Var.z1();
        this.b.setSectionsDrawBackground(true);
        frameLayout.addView(this.b, mgf.c(-1.0f, -1));
        uo9 uo9Var2 = this.b;
        pc9 pc9Var = new pc9(this, context);
        this.c = pc9Var;
        uo9Var2.setAdapter(pc9Var);
        this.b.setItemAnimator(null);
        this.b.setLayoutAnimation(null);
        this.b.setLayoutManager(new au((byte) 14));
        this.b.setOnItemClickListener(new kt((f38) this, context, (Object) p, (byte) 3));
        this.a = frameLayout;
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.h0) {
            try {
                this.c.f();
            } catch (Exception unused) {
            }
        }
    }

    @Override
    public final uo9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final h8c getResourceProvider() {
        return this.e;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        je2 je2Var = new je2(this, (byte) 7);
        arrayList.add(new p9c(this.b, 0, new Class[]{g5c.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, l8c.G6));
        arrayList.add(new p9c(this.b, 0, new Class[]{g5c.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, l8c.H6));
        arrayList.add(new p9c(this.b, 0, new Class[]{dwc.class}, new String[]{"statusColor"}, (Drawable[]) null, je2Var, l8c.s6));
        arrayList.add(new p9c(this.b, 0, new Class[]{dwc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, je2Var, l8c.h6));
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
                        str = xo6.M0(2131751522, null);
                    } else {
                        str = ringtone.getTitle(getParentActivity());
                    }
                } else if (uri.equals(Settings.System.DEFAULT_NOTIFICATION_URI)) {
                    str = xo6.M0(2131744804, null);
                } else {
                    str = ringtone.getTitle(getParentActivity());
                }
                ringtone.stop();
            }
            SharedPreferences.Editor edit = pq7.v1(this.currentAccount).c4.edit();
            String p = h58.p(this.f, this.h, false);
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
            pc9 pc9Var = this.c;
            if (pc9Var != null) {
                if (i == 13) {
                    i3 = this.V;
                } else {
                    i3 = this.K;
                }
                pc9Var.g(i3);
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rc9.onFragmentCreate():boolean");
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (!this.f0) {
            String p = h58.p(this.f, this.h, false);
            SharedPreferences.Editor edit = pq7.v1(this.currentAccount).c4.edit();
            edit.putBoolean("custom_" + p, true).apply();
        }
        j38.f(this.currentAccount).n(this, j38.h0);
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        super.onInsets(i, i2, i3, i4);
        cn.z3(this.w.e, 0, ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() - cn.M(42.0f)) / 2) + this.mSystemInsets.b, cn.M(6.0f), 0);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        cn.F2(this.w.e);
        if (!this.n) {
            this.a.addView(this.w.e, mgf.e(42, 42, 53));
        }
        cn.z3(this.w.e, 0, ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() - cn.M(42.0f)) / 2) + this.mSystemInsets.b, cn.M(6.0f), 0);
    }

    public final void t0(String str) {
        this.f0 = true;
        SharedPreferences.Editor edit = pq7.v1(this.currentAccount).c4.edit();
        SharedPreferences.Editor putBoolean = edit.putBoolean("custom_" + str, false);
        putBoolean.remove("notify2_" + str).apply();
        finishFragment();
        qc9 qc9Var = this.s;
        if (qc9Var != null) {
            qc9Var.i();
        }
    }

    public final void u0(int i, int i2, String str) {
        SharedPreferences.Editor edit = pq7.v1(this.currentAccount).c4.edit();
        SharedPreferences.Editor putInt = edit.putInt("smart_max_count_" + str, i);
        putInt.putInt("smart_delay_" + str, i2).apply();
        pc9 pc9Var = this.c;
        if (pc9Var != null) {
            pc9Var.g(this.M);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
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
            h8c h8cVar = this.e;
            Parcelable parcelable = null;
            if (i == i2) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, context);
                String M0 = xo6.M0(2131745660, null);
                ef efVar = alertDialog$Builder.a;
                efVar.V = M0;
                efVar.X = xo6.M0(2131745661, null);
                alertDialog$Builder.j(xo6.M0(2131745676, null), new mc9(this, str));
                alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                showDialog(efVar);
                TextView textView = (TextView) efVar.d(-1);
                if (textView != null) {
                    n9c.X(textView, l8c.k7, null);
                }
            } else if (i == this.K) {
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", this.f);
                bundle.putLong("topic_id", this.h);
                presentFragment(new a68(bundle, h8cVar));
            } else if (i == this.V) {
                try {
                    Intent intent = new Intent("android.intent.action.RINGTONE_PICKER");
                    intent.putExtra("android.intent.extra.ringtone.TYPE", 1);
                    intent.putExtra("android.intent.extra.ringtone.SHOW_DEFAULT", true);
                    intent.putExtra("android.intent.extra.ringtone.SHOW_SILENT", true);
                    intent.putExtra("android.intent.extra.ringtone.DEFAULT_URI", RingtoneManager.getDefaultUri(1));
                    SharedPreferences sharedPreferences = pq7.v1(this.currentAccount).c4;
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
                    tk4.g(e, true);
                }
            } else if (i == this.L) {
                Activity parentActivity = getParentActivity();
                Runnable runnable = new Runnable(this) {
                    public final rc9 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r2;
                        rc9 rc9Var = this.b;
                        switch (b) {
                            case 0:
                                pc9 pc9Var = rc9Var.c;
                                if (pc9Var != null) {
                                    pc9Var.g(rc9Var.L);
                                    return;
                                }
                                return;
                            case 1:
                                pc9 pc9Var2 = rc9Var.c;
                                if (pc9Var2 != null) {
                                    pc9Var2.g(rc9Var.W);
                                    return;
                                }
                                return;
                            case 2:
                                pc9 pc9Var3 = rc9Var.c;
                                if (pc9Var3 != null) {
                                    pc9Var3.g(rc9Var.N);
                                    return;
                                }
                                return;
                            default:
                                pc9 pc9Var4 = rc9Var.c;
                                if (pc9Var4 != null) {
                                    pc9Var4.g(rc9Var.Z);
                                    return;
                                }
                                return;
                        }
                    }
                };
                Pattern pattern = el.a;
                long j = this.f;
                if (j != 0) {
                    str3 = yz6.l(j, "vibrate_");
                } else {
                    str3 = "vibrate_messages";
                }
                showDialog(el.V(parentActivity, j, this.h, str3, runnable, this.e));
            } else {
                int i3 = 2;
                if (i == this.I) {
                    g5c g5cVar = (g5c) view;
                    boolean z = !g5cVar.e.h;
                    this.r = z;
                    g5cVar.setChecked(z);
                    int childCount = this.b.getChildCount();
                    ArrayList arrayList = new ArrayList();
                    for (int i4 = 0; i4 < childCount; i4++) {
                        eo9 eo9Var = (eo9) this.b.W(this.b.getChildAt(i4));
                        int i5 = eo9Var.f;
                        View view2 = eo9Var.a;
                        int b = eo9Var.b();
                        if (b != this.I && b != this.b0) {
                            if (i5 != 0) {
                                if (i5 != 1) {
                                    if (i5 != 2) {
                                        if (i5 != 3) {
                                            if (i5 != 4) {
                                                if (i5 == 7 && b == this.J) {
                                                    ((g5c) view2).e(arrayList, this.r);
                                                }
                                            } else {
                                                ((ck9) view2).b(arrayList, this.r);
                                            }
                                        } else {
                                            ((i5c) view2).a(arrayList, this.r);
                                        }
                                    } else {
                                        ((s5c) view2).c(arrayList, this.r);
                                    }
                                } else {
                                    ((b7c) view2).a(arrayList, this.r);
                                }
                            } else {
                                ((xr5) view2).a(arrayList, this.r);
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
                        this.d.addListener(new j59(this, (byte) 3));
                        this.d.setDuration(150L);
                        this.d.start();
                    }
                } else if (i == this.J) {
                    g5c g5cVar2 = (g5c) view;
                    Switch r3 = g5cVar2.e;
                    pq7.v1(this.currentAccount).c4.edit().putBoolean(y50.i("content_preview_", str), !r3.h).apply();
                    g5cVar2.setChecked(!r3.h);
                } else if (i == this.W) {
                    showDialog(el.V(getParentActivity(), this.f, this.h, y50.i("calls_vibrate_", str), new Runnable(this) {
                        public final rc9 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r2;
                            rc9 rc9Var = this.b;
                            switch (b2) {
                                case 0:
                                    pc9 pc9Var = rc9Var.c;
                                    if (pc9Var != null) {
                                        pc9Var.g(rc9Var.L);
                                        return;
                                    }
                                    return;
                                case 1:
                                    pc9 pc9Var2 = rc9Var.c;
                                    if (pc9Var2 != null) {
                                        pc9Var2.g(rc9Var.W);
                                        return;
                                    }
                                    return;
                                case 2:
                                    pc9 pc9Var3 = rc9Var.c;
                                    if (pc9Var3 != null) {
                                        pc9Var3.g(rc9Var.N);
                                        return;
                                    }
                                    return;
                                default:
                                    pc9 pc9Var4 = rc9Var.c;
                                    if (pc9Var4 != null) {
                                        pc9Var4.g(rc9Var.Z);
                                        return;
                                    }
                                    return;
                            }
                        }
                    }, this.e));
                } else if (i == this.N) {
                    showDialog(el.F(getParentActivity(), this.f, this.h, -1, new Runnable(this) {
                        public final rc9 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r2;
                            rc9 rc9Var = this.b;
                            switch (b2) {
                                case 0:
                                    pc9 pc9Var = rc9Var.c;
                                    if (pc9Var != null) {
                                        pc9Var.g(rc9Var.L);
                                        return;
                                    }
                                    return;
                                case 1:
                                    pc9 pc9Var2 = rc9Var.c;
                                    if (pc9Var2 != null) {
                                        pc9Var2.g(rc9Var.W);
                                        return;
                                    }
                                    return;
                                case 2:
                                    pc9 pc9Var3 = rc9Var.c;
                                    if (pc9Var3 != null) {
                                        pc9Var3.g(rc9Var.N);
                                        return;
                                    }
                                    return;
                                default:
                                    pc9 pc9Var4 = rc9Var.c;
                                    if (pc9Var4 != null) {
                                        pc9Var4.g(rc9Var.Z);
                                        return;
                                    }
                                    return;
                            }
                        }
                    }, this.e));
                } else if (i == this.M) {
                    if (getParentActivity() != null) {
                        SharedPreferences sharedPreferences2 = pq7.v1(this.currentAccount).c4;
                        int f = yz6.f("smart_max_count_", str, sharedPreferences2, 2);
                        int f2 = yz6.f("smart_delay_", str, sharedPreferences2, 180);
                        if (f != 0) {
                            i3 = f;
                        }
                        Activity parentActivity2 = getParentActivity();
                        mc9 mc9Var = new mc9(this, str);
                        Pattern pattern2 = el.a;
                        if (parentActivity2 != null) {
                            int i6 = l8c.d5;
                            if (h8cVar != null) {
                                v0 = h8cVar.f(i6);
                                v02 = h8cVar.f(l8c.b5);
                                h8cVar.f(l8c.sj);
                                h8cVar.f(l8c.wj);
                                h8cVar.f(l8c.y8);
                                h8cVar.f(l8c.A8);
                                h8cVar.f(l8c.c6);
                                v03 = h8cVar.f(l8c.Bi);
                                v04 = h8cVar.f(l8c.xi);
                                v05 = h8cVar.f(l8c.zi);
                            } else {
                                v0 = l8c.v0(null, i6, false);
                                v02 = l8c.v0(null, l8c.b5, false);
                                l8c.v0(null, l8c.sj, false);
                                l8c.v0(null, l8c.wj, false);
                                l8c.v0(null, l8c.y8, false);
                                l8c.v0(null, l8c.A8, false);
                                l8c.v0(null, l8c.c6, false);
                                v03 = l8c.v0(null, l8c.Bi, false);
                                v04 = l8c.v0(null, l8c.xi, false);
                                v05 = l8c.v0(null, l8c.zi, false);
                            }
                            int i7 = v04;
                            int i8 = v05;
                            fxd fxdVar = new fxd(parentActivity2, h8cVar);
                            Object obj = fxdVar.b;
                            ((i01) obj).x0 = false;
                            h68 h68Var = new h68(parentActivity2, h8cVar);
                            h68Var.setMinValue(0);
                            h68Var.setMaxValue(10);
                            h68Var.setTextColor(v0);
                            h68Var.setValue(i3 - 1);
                            h68Var.setWrapSelectorWheel(false);
                            h68Var.setFormatter(new te3((byte) 29));
                            h68 h68Var2 = new h68(parentActivity2, h8cVar);
                            h68Var2.setMinValue(0);
                            h68Var2.setMaxValue(10);
                            h68Var2.setTextColor(v0);
                            h68Var2.setValue((f2 / 60) - 1);
                            h68Var2.setWrapSelectorWheel(false);
                            h68Var2.setFormatter(new wh((byte) 0));
                            h68 h68Var3 = new h68(parentActivity2, h8cVar);
                            h68Var3.setMinValue(0);
                            h68Var3.setMaxValue(0);
                            h68Var3.setTextColor(v0);
                            h68Var3.setValue(0);
                            h68Var3.setWrapSelectorWheel(false);
                            h68Var3.setFormatter(new wh((byte) 1));
                            vj vjVar = new vj(parentActivity2, h68Var, h68Var2, h68Var3, (byte) 5);
                            vjVar.setOrientation(1);
                            FrameLayout frameLayout = new FrameLayout(parentActivity2);
                            vjVar.addView(frameLayout, mgf.t(-1, -2, 51, 22, 0, 0, 4));
                            TextView textView2 = new TextView(parentActivity2);
                            textView2.setText(xo6.M0(2131747683, null));
                            textView2.setTextColor(v0);
                            ax2.t(textView2, 1, 20.0f);
                            frameLayout.addView(textView2, mgf.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                            textView2.setOnTouchListener(new s8((byte) 5));
                            LinearLayout linearLayout = new LinearLayout(parentActivity2);
                            linearLayout.setOrientation(0);
                            linearLayout.setWeightSum(1.0f);
                            vjVar.addView(linearLayout, mgf.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                            ac acVar = new ac(parentActivity2, (byte) 5);
                            linearLayout.addView(h68Var, mgf.l(0.4f, 0, 270));
                            linearLayout.addView(h68Var3, mgf.p(0, -2, 0.2f, 16));
                            linearLayout.addView(h68Var2, mgf.l(0.4f, 0, 270));
                            acVar.setPadding(cn.M(34.0f), 0, cn.M(34.0f), 0);
                            acVar.setGravity(17);
                            acVar.setTextColor(v03);
                            acVar.setTextSize(1, 14.0f);
                            acVar.setTypeface(cn.o());
                            int M = cn.M(8.0f);
                            acVar.setBackgroundDrawable(l8c.h0(M, M, M, M, i7, i8, i8));
                            acVar.setText(xo6.M0(2131753820, null));
                            vjVar.addView(acVar, mgf.t(-1, 48, 83, 16, 15, 16, 16));
                            wh whVar = new wh((byte) 19);
                            h68Var.setOnValueChangedListener(whVar);
                            h68Var2.setOnValueChangedListener(whVar);
                            acVar.setOnClickListener(new xh(h68Var, h68Var2, mc9Var, fxdVar, (byte) 0));
                            i01 i01Var = (i01) obj;
                            i01Var.Q = vjVar;
                            i01Var.show();
                            i01Var.o0(v02);
                            i01Var.F(v02);
                        }
                    }
                } else if (i == this.Z) {
                    if (getParentActivity() != null) {
                        showDialog(el.t(getParentActivity(), this.f, this.h, -1, new Runnable(this) {
                            public final rc9 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b2 = r2;
                                rc9 rc9Var = this.b;
                                switch (b2) {
                                    case 0:
                                        pc9 pc9Var = rc9Var.c;
                                        if (pc9Var != null) {
                                            pc9Var.g(rc9Var.L);
                                            return;
                                        }
                                        return;
                                    case 1:
                                        pc9 pc9Var2 = rc9Var.c;
                                        if (pc9Var2 != null) {
                                            pc9Var2.g(rc9Var.W);
                                            return;
                                        }
                                        return;
                                    case 2:
                                        pc9 pc9Var3 = rc9Var.c;
                                        if (pc9Var3 != null) {
                                            pc9Var3.g(rc9Var.N);
                                            return;
                                        }
                                        return;
                                    default:
                                        pc9 pc9Var4 = rc9Var.c;
                                        if (pc9Var4 != null) {
                                            pc9Var4.g(rc9Var.Z);
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, this.e));
                    }
                } else if (i == this.Q) {
                    pq7.v1(this.currentAccount).c4.edit().putInt("popup_" + str, 1).apply();
                    ((ck9) view).a(true, true);
                    View findViewWithTag = this.b.findViewWithTag(2);
                    if (findViewWithTag != null) {
                        ((ck9) findViewWithTag).a(false, true);
                    }
                } else if (i == this.R) {
                    pq7.v1(this.currentAccount).c4.edit().putInt("popup_" + str, 2).apply();
                    ((ck9) view).a(true, true);
                    View findViewWithTag2 = this.b.findViewWithTag(1);
                    if (findViewWithTag2 != null) {
                        ((ck9) findViewWithTag2).a(false, true);
                    }
                } else if (i == this.T) {
                    g5c g5cVar3 = (g5c) view;
                    boolean z2 = g5cVar3.e.h;
                    boolean z3 = !z2;
                    g5cVar3.setChecked(z3);
                    SharedPreferences.Editor edit = pq7.v1(this.currentAccount).c4.edit();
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
