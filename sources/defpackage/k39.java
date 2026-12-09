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
public final class k39 extends e implements zu7 {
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
    public hf9 b;
    public boolean b0;
    public i39 c;
    public boolean c0;
    public AnimatorSet d;
    public final iwb e;
    public final long f;
    public final long h;
    public final boolean n;
    public boolean r;
    public j39 s;
    public ca2 w;
    public int x;
    public int y;

    public k39(Bundle bundle, iwb iwbVar) {
        super(bundle);
        this.e = iwbVar;
        this.f = bundle.getLong("dialog_id");
        this.h = bundle.getLong("topic_id");
        this.n = bundle.getBoolean("exception", false);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(nwb.U7));
        hashSet.add(Integer.valueOf(nwb.T7));
        hashSet.add(Integer.valueOf(nwb.S7));
        hashSet.add(Integer.valueOf(nwb.R7));
        hashSet.add(Integer.valueOf(nwb.Q7));
        hashSet.add(Integer.valueOf(nwb.P7));
        hashSet.add(Integer.valueOf(nwb.O7));
        hashSet.add(Integer.valueOf(nwb.J7));
        hashSet.add(Integer.valueOf(nwb.G6));
        hashSet.add(Integer.valueOf(nwb.z6));
        hashSet.add(Integer.valueOf(nwb.h7));
        hashSet.add(Integer.valueOf(nwb.g7));
        hashSet.add(Integer.valueOf(nwb.B6));
        hashSet.add(Integer.valueOf(nwb.I6));
        hashSet.add(Integer.valueOf(nwb.L6));
        hashSet.add(Integer.valueOf(nwb.d7));
        hashSet.add(Integer.valueOf(nwb.i6));
        hashSet.add(Integer.valueOf(nwb.t8));
        hashSet.add(Integer.valueOf(nwb.A8));
        hashSet.add(Integer.valueOf(nwb.s8));
        hashSet.add(Integer.valueOf(nwb.d6));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        long j = this.f;
        long j2 = this.h;
        String p = cx7.p(j, j2, false);
        this.simpleActionBar.setActionBarMenuOnItemClick(new g39(this, p));
        iwb iwbVar = this.e;
        ca2 ca2Var = new ca2(context, null, false, iwbVar);
        this.w = ca2Var;
        ca2Var.setOccupyStatusBar(!bm.R1());
        if (j < 0) {
            if (j2 != 0) {
                TLRPC.TL_forumTopic f = getMessagesController().j4.f(-j, j2);
                bs4.q(this.w.getAvatarImageView(), f, false, true, iwbVar);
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
                this.simpleActionBar.setTitle(sx2.m(0, X1.first_name, X1.last_name));
            }
        }
        xta xtaVar = this.simpleActionBar;
        if (this.n) {
            xtaVar.setSubtitle(kh6.M0(2131747561, null));
            this.simpleActionBar.C(1, kh6.M0(2131745610, null), null, null);
        } else {
            xtaVar.setSubtitle(kh6.M0(2131751642, null));
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        hf9 hf9Var = new hf9(context, null);
        this.b = hf9Var;
        hf9Var.y1();
        this.b.setSectionsDrawBackground(true);
        frameLayout.addView(this.b, k1f.c(-1.0f, -1));
        hf9 hf9Var2 = this.b;
        i39 i39Var = new i39(this, context);
        this.c = i39Var;
        hf9Var2.setAdapter(i39Var);
        this.b.setItemAnimator(null);
        this.b.setLayoutAnimation(null);
        this.b.setLayoutManager(new xs((byte) 14));
        this.b.setOnItemClickListener(new hs((zu7) this, context, (Object) p, (byte) 3));
        this.a = frameLayout;
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == dv7.h0) {
            try {
                this.c.f();
            } catch (Exception unused) {
            }
        }
    }

    @Override
    public final hf9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final iwb getResourceProvider() {
        return this.e;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        cc2 cc2Var = new cc2(this, (byte) 7);
        arrayList.add(new nxb(this.b, 0, new Class[]{ktb.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, nwb.M6));
        arrayList.add(new nxb(this.b, 0, new Class[]{ktb.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, nwb.N6));
        arrayList.add(new nxb(this.b, 0, new Class[]{jjc.class}, new String[]{"statusColor"}, (Drawable[]) null, cc2Var, nwb.y6));
        arrayList.add(new nxb(this.b, 0, new Class[]{jjc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, cc2Var, nwb.n6));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void m0(String str) {
        this.c0 = true;
        SharedPreferences.Editor edit = xi7.s1(this.currentAccount).Z3.edit();
        SharedPreferences.Editor putBoolean = edit.putBoolean("custom_" + str, false);
        putBoolean.remove("notify2_" + str).apply();
        finishFragment();
        j39 j39Var = this.s;
        if (j39Var != null) {
            j39Var.k();
        }
    }

    public final void n0(int i, int i2, String str) {
        SharedPreferences.Editor edit = xi7.s1(this.currentAccount).Z3.edit();
        SharedPreferences.Editor putInt = edit.putInt("smart_max_count_" + str, i);
        putInt.putInt("smart_delay_" + str, i2).apply();
        i39 i39Var = this.c;
        if (i39Var != null) {
            i39Var.g(this.J);
        }
    }

    public final void o0(Context context, String str, View view, int i) {
        String str2;
        int x0;
        int x02;
        int x03;
        int x04;
        int x05;
        String str3;
        if (view.isEnabled()) {
            int i2 = this.Y;
            iwb iwbVar = this.e;
            Parcelable parcelable = null;
            if (i == i2) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, iwbVar, context);
                String M0 = kh6.M0(2131745765, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = kh6.M0(2131745766, null);
                alertDialog$Builder.j(kh6.M0(2131745781, null), new e39(this, str));
                alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                showDialog(deVar);
                TextView textView = (TextView) deVar.d(-1);
                if (textView != null) {
                    lxb.X(textView, nwb.q7, null);
                }
            } else if (i == this.H) {
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", this.f);
                bundle.putLong("topic_id", this.h);
                presentFragment(new ux7(bundle, iwbVar));
            } else if (i == this.S) {
                try {
                    Intent intent = new Intent("android.intent.action.RINGTONE_PICKER");
                    intent.putExtra("android.intent.extra.ringtone.TYPE", 1);
                    intent.putExtra("android.intent.extra.ringtone.SHOW_DEFAULT", true);
                    intent.putExtra("android.intent.extra.ringtone.SHOW_SILENT", true);
                    intent.putExtra("android.intent.extra.ringtone.DEFAULT_URI", RingtoneManager.getDefaultUri(1));
                    SharedPreferences sharedPreferences = xi7.s1(this.currentAccount).Z3;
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
                    mf4.g(e, true);
                }
            } else if (i == this.I) {
                Activity parentActivity = getParentActivity();
                Runnable runnable = new Runnable(this) {
                    public final k39 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r2;
                        k39 k39Var = this.b;
                        switch (b) {
                            case 0:
                                i39 i39Var = k39Var.c;
                                if (i39Var != null) {
                                    i39Var.g(k39Var.I);
                                    return;
                                }
                                return;
                            case 1:
                                i39 i39Var2 = k39Var.c;
                                if (i39Var2 != null) {
                                    i39Var2.g(k39Var.T);
                                    return;
                                }
                                return;
                            case 2:
                                i39 i39Var3 = k39Var.c;
                                if (i39Var3 != null) {
                                    i39Var3.g(k39Var.K);
                                    return;
                                }
                                return;
                            default:
                                i39 i39Var4 = k39Var.c;
                                if (i39Var4 != null) {
                                    i39Var4.g(k39Var.W);
                                    return;
                                }
                                return;
                        }
                    }
                };
                Pattern pattern = dk.a;
                long j = this.f;
                if (j != 0) {
                    str3 = j07.n(j, "vibrate_");
                } else {
                    str3 = "vibrate_messages";
                }
                showDialog(dk.V(parentActivity, j, this.h, str3, runnable, this.e));
            } else {
                int i3 = 2;
                if (i == this.F) {
                    ktb ktbVar = (ktb) view;
                    boolean z = !ktbVar.e.h;
                    this.r = z;
                    ktbVar.setChecked(z);
                    int childCount = this.b.getChildCount();
                    ArrayList arrayList = new ArrayList();
                    for (int i4 = 0; i4 < childCount; i4++) {
                        re9 re9Var = (re9) this.b.U(this.b.getChildAt(i4));
                        int i5 = re9Var.f;
                        View view2 = re9Var.a;
                        int b = re9Var.b();
                        if (b != this.F && b != this.Y) {
                            if (i5 != 0) {
                                if (i5 != 1) {
                                    if (i5 != 2) {
                                        if (i5 != 3) {
                                            if (i5 != 4) {
                                                if (i5 == 7 && b == this.G) {
                                                    ((ktb) view2).e(arrayList, this.r);
                                                }
                                            } else {
                                                ((pa9) view2).b(arrayList, this.r);
                                            }
                                        } else {
                                            ((mtb) view2).a(arrayList, this.r);
                                        }
                                    } else {
                                        ((wtb) view2).c(arrayList, this.r);
                                    }
                                } else {
                                    ((evb) view2).a(arrayList, this.r);
                                }
                            } else {
                                ((zk5) view2).a(arrayList, this.r);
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
                        this.d.addListener(new h39(this, (byte) 0));
                        this.d.setDuration(150L);
                        this.d.start();
                    }
                } else if (i == this.G) {
                    ktb ktbVar2 = (ktb) view;
                    Switch r3 = ktbVar2.e;
                    xi7.s1(this.currentAccount).Z3.edit().putBoolean(k10.i("content_preview_", str), !r3.h).apply();
                    ktbVar2.setChecked(!r3.h);
                } else if (i == this.T) {
                    showDialog(dk.V(getParentActivity(), this.f, this.h, k10.i("calls_vibrate_", str), new Runnable(this) {
                        public final k39 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r2;
                            k39 k39Var = this.b;
                            switch (b2) {
                                case 0:
                                    i39 i39Var = k39Var.c;
                                    if (i39Var != null) {
                                        i39Var.g(k39Var.I);
                                        return;
                                    }
                                    return;
                                case 1:
                                    i39 i39Var2 = k39Var.c;
                                    if (i39Var2 != null) {
                                        i39Var2.g(k39Var.T);
                                        return;
                                    }
                                    return;
                                case 2:
                                    i39 i39Var3 = k39Var.c;
                                    if (i39Var3 != null) {
                                        i39Var3.g(k39Var.K);
                                        return;
                                    }
                                    return;
                                default:
                                    i39 i39Var4 = k39Var.c;
                                    if (i39Var4 != null) {
                                        i39Var4.g(k39Var.W);
                                        return;
                                    }
                                    return;
                            }
                        }
                    }, this.e));
                } else if (i == this.K) {
                    showDialog(dk.F(getParentActivity(), this.f, this.h, -1, new Runnable(this) {
                        public final k39 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r2;
                            k39 k39Var = this.b;
                            switch (b2) {
                                case 0:
                                    i39 i39Var = k39Var.c;
                                    if (i39Var != null) {
                                        i39Var.g(k39Var.I);
                                        return;
                                    }
                                    return;
                                case 1:
                                    i39 i39Var2 = k39Var.c;
                                    if (i39Var2 != null) {
                                        i39Var2.g(k39Var.T);
                                        return;
                                    }
                                    return;
                                case 2:
                                    i39 i39Var3 = k39Var.c;
                                    if (i39Var3 != null) {
                                        i39Var3.g(k39Var.K);
                                        return;
                                    }
                                    return;
                                default:
                                    i39 i39Var4 = k39Var.c;
                                    if (i39Var4 != null) {
                                        i39Var4.g(k39Var.W);
                                        return;
                                    }
                                    return;
                            }
                        }
                    }, this.e));
                } else if (i == this.J) {
                    if (getParentActivity() != null) {
                        SharedPreferences sharedPreferences2 = xi7.s1(this.currentAccount).Z3;
                        int g = j07.g("smart_max_count_", str, sharedPreferences2, 2);
                        int g2 = j07.g("smart_delay_", str, sharedPreferences2, 180);
                        if (g != 0) {
                            i3 = g;
                        }
                        Activity parentActivity2 = getParentActivity();
                        e39 e39Var = new e39(this, str);
                        Pattern pattern2 = dk.a;
                        if (parentActivity2 != null) {
                            int i6 = nwb.j5;
                            if (iwbVar != null) {
                                x0 = iwbVar.g(i6);
                                x02 = iwbVar.g(nwb.h5);
                                iwbVar.g(nwb.yj);
                                iwbVar.g(nwb.Cj);
                                iwbVar.g(nwb.E8);
                                iwbVar.g(nwb.G8);
                                iwbVar.g(nwb.i6);
                                x03 = iwbVar.g(nwb.Hi);
                                x04 = iwbVar.g(nwb.Di);
                                x05 = iwbVar.g(nwb.Fi);
                            } else {
                                x0 = nwb.x0(null, i6, false);
                                x02 = nwb.x0(null, nwb.h5, false);
                                nwb.x0(null, nwb.yj, false);
                                nwb.x0(null, nwb.Cj, false);
                                nwb.x0(null, nwb.E8, false);
                                nwb.x0(null, nwb.G8, false);
                                nwb.x0(null, nwb.i6, false);
                                x03 = nwb.x0(null, nwb.Hi, false);
                                x04 = nwb.x0(null, nwb.Di, false);
                                x05 = nwb.x0(null, nwb.Fi, false);
                            }
                            int i7 = x04;
                            int i8 = x05;
                            oo6 oo6Var = new oo6(parentActivity2, iwbVar);
                            ((vy0) oo6Var.a).u0 = false;
                            by7 by7Var = new by7(parentActivity2, iwbVar);
                            by7Var.setMinValue(0);
                            by7Var.setMaxValue(10);
                            by7Var.setTextColor(x0);
                            by7Var.setValue(i3 - 1);
                            by7Var.setWrapSelectorWheel(false);
                            by7Var.setFormatter(new e((byte) 28));
                            by7 by7Var2 = new by7(parentActivity2, iwbVar);
                            by7Var2.setMinValue(0);
                            by7Var2.setMaxValue(10);
                            by7Var2.setTextColor(x0);
                            by7Var2.setValue((g2 / 60) - 1);
                            by7Var2.setWrapSelectorWheel(false);
                            by7Var2.setFormatter(new Object());
                            by7 by7Var3 = new by7(parentActivity2, iwbVar);
                            by7Var3.setMinValue(0);
                            by7Var3.setMaxValue(0);
                            by7Var3.setTextColor(x0);
                            by7Var3.setValue(0);
                            by7Var3.setWrapSelectorWheel(false);
                            by7Var3.setFormatter(new vg((byte) 0));
                            ui uiVar = new ui(parentActivity2, by7Var, by7Var2, by7Var3, (byte) 5);
                            uiVar.setOrientation(1);
                            FrameLayout frameLayout = new FrameLayout(parentActivity2);
                            uiVar.addView(frameLayout, k1f.t(-1, -2, 51, 22, 0, 0, 4));
                            TextView textView2 = new TextView(parentActivity2);
                            textView2.setText(kh6.M0(2131747787, null));
                            textView2.setTextColor(x0);
                            lu2.s(textView2, 1, 20.0f);
                            frameLayout.addView(textView2, k1f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                            textView2.setOnTouchListener(new r8((byte) 5));
                            LinearLayout linearLayout = new LinearLayout(parentActivity2);
                            linearLayout.setOrientation(0);
                            linearLayout.setWeightSum(1.0f);
                            uiVar.addView(linearLayout, k1f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                            ac acVar = new ac(parentActivity2, (byte) 5);
                            linearLayout.addView(by7Var, k1f.l(0.4f, 0, 270));
                            linearLayout.addView(by7Var3, k1f.p(0, -2, 0.2f, 16));
                            linearLayout.addView(by7Var2, k1f.l(0.4f, 0, 270));
                            acVar.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
                            acVar.setGravity(17);
                            acVar.setTextColor(x03);
                            acVar.setTextSize(1, 14.0f);
                            acVar.setTypeface(bm.o());
                            int M = bm.M(8.0f);
                            acVar.setBackgroundDrawable(nwb.i0(M, M, M, M, i7, i8, i8));
                            acVar.setText(kh6.M0(2131753851, null));
                            uiVar.addView(acVar, k1f.t(-1, 48, 83, 16, 15, 16, 16));
                            vg vgVar = new vg((byte) 18);
                            by7Var.setOnValueChangedListener(vgVar);
                            by7Var2.setOnValueChangedListener(vgVar);
                            acVar.setOnClickListener(new wg(by7Var, by7Var2, e39Var, oo6Var, (byte) 0));
                            vy0 vy0Var = (vy0) oo6Var.a;
                            vy0Var.N = uiVar;
                            vy0Var.show();
                            vy0Var.o0(x02);
                            vy0Var.H(x02);
                        }
                    }
                } else if (i == this.W) {
                    if (getParentActivity() != null) {
                        showDialog(dk.t(getParentActivity(), this.f, this.h, -1, new Runnable(this) {
                            public final k39 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b2 = r2;
                                k39 k39Var = this.b;
                                switch (b2) {
                                    case 0:
                                        i39 i39Var = k39Var.c;
                                        if (i39Var != null) {
                                            i39Var.g(k39Var.I);
                                            return;
                                        }
                                        return;
                                    case 1:
                                        i39 i39Var2 = k39Var.c;
                                        if (i39Var2 != null) {
                                            i39Var2.g(k39Var.T);
                                            return;
                                        }
                                        return;
                                    case 2:
                                        i39 i39Var3 = k39Var.c;
                                        if (i39Var3 != null) {
                                            i39Var3.g(k39Var.K);
                                            return;
                                        }
                                        return;
                                    default:
                                        i39 i39Var4 = k39Var.c;
                                        if (i39Var4 != null) {
                                            i39Var4.g(k39Var.W);
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, this.e));
                    }
                } else if (i == this.N) {
                    xi7.s1(this.currentAccount).Z3.edit().putInt("popup_" + str, 1).apply();
                    ((pa9) view).a(true, true);
                    View findViewWithTag = this.b.findViewWithTag(2);
                    if (findViewWithTag != null) {
                        ((pa9) findViewWithTag).a(false, true);
                    }
                } else if (i == this.O) {
                    xi7.s1(this.currentAccount).Z3.edit().putInt("popup_" + str, 2).apply();
                    ((pa9) view).a(true, true);
                    View findViewWithTag2 = this.b.findViewWithTag(1);
                    if (findViewWithTag2 != null) {
                        ((pa9) findViewWithTag2).a(false, true);
                    }
                } else if (i == this.Q) {
                    ktb ktbVar3 = (ktb) view;
                    boolean z2 = ktbVar3.e.h;
                    boolean z3 = !z2;
                    ktbVar3.setChecked(z3);
                    SharedPreferences.Editor edit = xi7.s1(this.currentAccount).Z3.edit();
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
                        str = kh6.M0(2131751557, null);
                    } else {
                        str = ringtone.getTitle(getParentActivity());
                    }
                } else if (uri.equals(Settings.System.DEFAULT_NOTIFICATION_URI)) {
                    str = kh6.M0(2131744944, null);
                } else {
                    str = ringtone.getTitle(getParentActivity());
                }
                ringtone.stop();
            }
            SharedPreferences.Editor edit = xi7.s1(this.currentAccount).Z3.edit();
            String p = cx7.p(this.f, this.h, false);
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
            i39 i39Var = this.c;
            if (i39Var != null) {
                if (i == 13) {
                    i3 = this.S;
                } else {
                    i3 = this.H;
                }
                i39Var.g(i3);
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k39.onFragmentCreate():boolean");
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (!this.c0) {
            String p = cx7.p(this.f, this.h, false);
            SharedPreferences.Editor edit = xi7.s1(this.currentAccount).Z3.edit();
            edit.putBoolean("custom_" + p, true).apply();
        }
        dv7.f(this.currentAccount).n(this, dv7.h0);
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
            mf4.g(e, true);
        }
    }

    @Override
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        bm.E2(this.w.e);
        if (!this.n) {
            this.a.addView(this.w.e, k1f.e(42, 42, 53));
        }
        bm.y3(this.w.e, 0, ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() - bm.M(42.0f)) / 2) + this.mSystemInsets.b, bm.M(6.0f), 0);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
