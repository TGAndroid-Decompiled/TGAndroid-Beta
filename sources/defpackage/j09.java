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
public final class j09 extends e implements as7 {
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
    public mc9 b;
    public boolean b0;
    public h09 c;
    public boolean c0;
    public AnimatorSet d;
    public final stb e;
    public final long f;
    public final long h;
    public final boolean n;
    public boolean r;
    public i09 s;
    public t92 w;
    public int x;
    public int y;

    public j09(Bundle bundle, stb stbVar) {
        super(bundle);
        this.e = stbVar;
        this.f = bundle.getLong("dialog_id");
        this.h = bundle.getLong("topic_id");
        this.n = bundle.getBoolean("exception", false);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xtb.U7));
        hashSet.add(Integer.valueOf(xtb.T7));
        hashSet.add(Integer.valueOf(xtb.S7));
        hashSet.add(Integer.valueOf(xtb.R7));
        hashSet.add(Integer.valueOf(xtb.Q7));
        hashSet.add(Integer.valueOf(xtb.P7));
        hashSet.add(Integer.valueOf(xtb.O7));
        hashSet.add(Integer.valueOf(xtb.J7));
        hashSet.add(Integer.valueOf(xtb.G6));
        hashSet.add(Integer.valueOf(xtb.z6));
        hashSet.add(Integer.valueOf(xtb.h7));
        hashSet.add(Integer.valueOf(xtb.g7));
        hashSet.add(Integer.valueOf(xtb.B6));
        hashSet.add(Integer.valueOf(xtb.I6));
        hashSet.add(Integer.valueOf(xtb.L6));
        hashSet.add(Integer.valueOf(xtb.d7));
        hashSet.add(Integer.valueOf(xtb.i6));
        hashSet.add(Integer.valueOf(xtb.t8));
        hashSet.add(Integer.valueOf(xtb.A8));
        hashSet.add(Integer.valueOf(xtb.s8));
        hashSet.add(Integer.valueOf(xtb.d6));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        long j = this.f;
        long j2 = this.h;
        String p = fu7.p(j, j2, false);
        this.simpleActionBar.setActionBarMenuOnItemClick(new g09(this, p));
        stb stbVar = this.e;
        t92 t92Var = new t92(context, null, false, stbVar);
        this.w = t92Var;
        t92Var.setOccupyStatusBar(!ol.P1());
        if (j < 0) {
            if (j2 != 0) {
                TLRPC.TL_forumTopic f = getMessagesController().h4.f(-j, j2);
                kr4.q(this.w.getAvatarImageView(), f, false, true, stbVar);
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
                this.simpleActionBar.setTitle(ix2.m(0, X1.first_name, X1.last_name));
            }
        }
        bra braVar = this.simpleActionBar;
        if (this.n) {
            braVar.setSubtitle(pf6.M0(2131747609, null));
            this.simpleActionBar.B(1, pf6.M0(2131745661, null), null, null);
        } else {
            braVar.setSubtitle(pf6.M0(2131751641, null));
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        mc9 mc9Var = new mc9(context, null);
        this.b = mc9Var;
        mc9Var.y1();
        this.b.setSectionsDrawBackground(true);
        frameLayout.addView(this.b, tye.c(-1.0f, -1));
        mc9 mc9Var2 = this.b;
        h09 h09Var = new h09(this, context);
        this.c = h09Var;
        mc9Var2.setAdapter(h09Var);
        this.b.setItemAnimator(null);
        this.b.setLayoutAnimation(null);
        this.b.setLayoutManager(new ls((byte) 14));
        this.b.setOnItemClickListener(new ur((as7) this, context, (Object) p, (byte) 3));
        this.a = frameLayout;
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.f0) {
            try {
                this.c.f();
            } catch (Exception unused) {
            }
        }
    }

    @Override
    public final mc9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final stb getResourceProvider() {
        return this.e;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        sb2 sb2Var = new sb2(this, (byte) 7);
        arrayList.add(new xub(this.b, 0, new Class[]{uqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (wub) null, xtb.M6));
        arrayList.add(new xub(this.b, 0, new Class[]{uqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (wub) null, xtb.N6));
        arrayList.add(new xub(this.b, 0, new Class[]{ugc.class}, new String[]{"statusColor"}, (Drawable[]) null, sb2Var, xtb.y6));
        arrayList.add(new xub(this.b, 0, new Class[]{ugc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, sb2Var, xtb.n6));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void m0(String str) {
        this.c0 = true;
        SharedPreferences.Editor edit = zg7.s1(this.currentAccount).X3.edit();
        SharedPreferences.Editor putBoolean = edit.putBoolean("custom_" + str, false);
        putBoolean.remove("notify2_" + str).apply();
        finishFragment();
        i09 i09Var = this.s;
        if (i09Var != null) {
            i09Var.f();
        }
    }

    public final void n0(int i, int i2, String str) {
        SharedPreferences.Editor edit = zg7.s1(this.currentAccount).X3.edit();
        SharedPreferences.Editor putInt = edit.putInt("smart_max_count_" + str, i);
        putInt.putInt("smart_delay_" + str, i2).apply();
        h09 h09Var = this.c;
        if (h09Var != null) {
            h09Var.g(this.J);
        }
    }

    public final void o0(Context context, String str, View view, int i) {
        String str2;
        int w0;
        int w02;
        int w03;
        int w04;
        int w05;
        String str3;
        if (view.isEnabled()) {
            int i2 = this.Y;
            stb stbVar = this.e;
            Parcelable parcelable = null;
            if (i == i2) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, context);
                String M0 = pf6.M0(2131745816, null);
                pd pdVar = alertDialog$Builder.a;
                pdVar.S = M0;
                pdVar.U = pf6.M0(2131745817, null);
                alertDialog$Builder.j(pf6.M0(2131745832, null), new e09(this, str));
                alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                showDialog(pdVar);
                TextView textView = (TextView) pdVar.c(-1);
                if (textView != null) {
                    vub.X(textView, xtb.q7, null);
                }
            } else if (i == this.H) {
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", this.f);
                bundle.putLong("topic_id", this.h);
                presentFragment(new yu7(bundle, stbVar));
            } else if (i == this.S) {
                try {
                    Intent intent = new Intent("android.intent.action.RINGTONE_PICKER");
                    intent.putExtra("android.intent.extra.ringtone.TYPE", 1);
                    intent.putExtra("android.intent.extra.ringtone.SHOW_DEFAULT", true);
                    intent.putExtra("android.intent.extra.ringtone.SHOW_SILENT", true);
                    intent.putExtra("android.intent.extra.ringtone.DEFAULT_URI", RingtoneManager.getDefaultUri(1));
                    SharedPreferences sharedPreferences = zg7.s1(this.currentAccount).X3;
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
                    ve4.g(e, true);
                }
            } else if (i == this.I) {
                Activity parentActivity = getParentActivity();
                Runnable runnable = new Runnable(this) {
                    public final j09 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r2;
                        j09 j09Var = this.b;
                        switch (b) {
                            case 0:
                                h09 h09Var = j09Var.c;
                                if (h09Var != null) {
                                    h09Var.g(j09Var.I);
                                    return;
                                }
                                return;
                            case 1:
                                h09 h09Var2 = j09Var.c;
                                if (h09Var2 != null) {
                                    h09Var2.g(j09Var.T);
                                    return;
                                }
                                return;
                            case 2:
                                h09 h09Var3 = j09Var.c;
                                if (h09Var3 != null) {
                                    h09Var3.g(j09Var.K);
                                    return;
                                }
                                return;
                            default:
                                h09 h09Var4 = j09Var.c;
                                if (h09Var4 != null) {
                                    h09Var4.g(j09Var.W);
                                    return;
                                }
                                return;
                        }
                    }
                };
                Pattern pattern = qj.a;
                long j = this.f;
                if (j != 0) {
                    str3 = ny6.n(j, "vibrate_");
                } else {
                    str3 = "vibrate_messages";
                }
                showDialog(qj.V(parentActivity, j, this.h, str3, runnable, this.e));
            } else {
                int i3 = 2;
                if (i == this.F) {
                    uqb uqbVar = (uqb) view;
                    boolean z = !uqbVar.e.h;
                    this.r = z;
                    uqbVar.setChecked(z);
                    int childCount = this.b.getChildCount();
                    ArrayList arrayList = new ArrayList();
                    for (int i4 = 0; i4 < childCount; i4++) {
                        wb9 wb9Var = (wb9) this.b.U(this.b.getChildAt(i4));
                        int i5 = wb9Var.f;
                        View view2 = wb9Var.a;
                        int b = wb9Var.b();
                        if (b != this.F && b != this.Y) {
                            if (i5 != 0) {
                                if (i5 != 1) {
                                    if (i5 != 2) {
                                        if (i5 != 3) {
                                            if (i5 != 4) {
                                                if (i5 == 7 && b == this.G) {
                                                    ((uqb) view2).e(arrayList, this.r);
                                                }
                                            } else {
                                                ((s79) view2).b(arrayList, this.r);
                                            }
                                        } else {
                                            ((wqb) view2).a(arrayList, this.r);
                                        }
                                    } else {
                                        ((grb) view2).c(arrayList, this.r);
                                    }
                                } else {
                                    ((osb) view2).a(arrayList, this.r);
                                }
                            } else {
                                ((gj5) view2).a(arrayList, this.r);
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
                        this.d.addListener(new kb8(this, (byte) 24));
                        this.d.setDuration(150L);
                        this.d.start();
                    }
                } else if (i == this.G) {
                    uqb uqbVar2 = (uqb) view;
                    Switch r3 = uqbVar2.e;
                    zg7.s1(this.currentAccount).X3.edit().putBoolean(z00.i("content_preview_", str), !r3.h).apply();
                    uqbVar2.setChecked(!r3.h);
                } else if (i == this.T) {
                    showDialog(qj.V(getParentActivity(), this.f, this.h, z00.i("calls_vibrate_", str), new Runnable(this) {
                        public final j09 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r2;
                            j09 j09Var = this.b;
                            switch (b2) {
                                case 0:
                                    h09 h09Var = j09Var.c;
                                    if (h09Var != null) {
                                        h09Var.g(j09Var.I);
                                        return;
                                    }
                                    return;
                                case 1:
                                    h09 h09Var2 = j09Var.c;
                                    if (h09Var2 != null) {
                                        h09Var2.g(j09Var.T);
                                        return;
                                    }
                                    return;
                                case 2:
                                    h09 h09Var3 = j09Var.c;
                                    if (h09Var3 != null) {
                                        h09Var3.g(j09Var.K);
                                        return;
                                    }
                                    return;
                                default:
                                    h09 h09Var4 = j09Var.c;
                                    if (h09Var4 != null) {
                                        h09Var4.g(j09Var.W);
                                        return;
                                    }
                                    return;
                            }
                        }
                    }, this.e));
                } else if (i == this.K) {
                    showDialog(qj.F(getParentActivity(), this.f, this.h, -1, new Runnable(this) {
                        public final j09 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r2;
                            j09 j09Var = this.b;
                            switch (b2) {
                                case 0:
                                    h09 h09Var = j09Var.c;
                                    if (h09Var != null) {
                                        h09Var.g(j09Var.I);
                                        return;
                                    }
                                    return;
                                case 1:
                                    h09 h09Var2 = j09Var.c;
                                    if (h09Var2 != null) {
                                        h09Var2.g(j09Var.T);
                                        return;
                                    }
                                    return;
                                case 2:
                                    h09 h09Var3 = j09Var.c;
                                    if (h09Var3 != null) {
                                        h09Var3.g(j09Var.K);
                                        return;
                                    }
                                    return;
                                default:
                                    h09 h09Var4 = j09Var.c;
                                    if (h09Var4 != null) {
                                        h09Var4.g(j09Var.W);
                                        return;
                                    }
                                    return;
                            }
                        }
                    }, this.e));
                } else if (i == this.J) {
                    if (getParentActivity() != null) {
                        SharedPreferences sharedPreferences2 = zg7.s1(this.currentAccount).X3;
                        int g = ny6.g("smart_max_count_", str, sharedPreferences2, 2);
                        int g2 = ny6.g("smart_delay_", str, sharedPreferences2, 180);
                        if (g != 0) {
                            i3 = g;
                        }
                        Activity parentActivity2 = getParentActivity();
                        e09 e09Var = new e09(this, str);
                        Pattern pattern2 = qj.a;
                        if (parentActivity2 != null) {
                            int i6 = xtb.j5;
                            if (stbVar != null) {
                                w0 = stbVar.g(i6);
                                w02 = stbVar.g(xtb.h5);
                                stbVar.g(xtb.Aj);
                                stbVar.g(xtb.Ej);
                                stbVar.g(xtb.E8);
                                stbVar.g(xtb.G8);
                                stbVar.g(xtb.i6);
                                w03 = stbVar.g(xtb.Ji);
                                w04 = stbVar.g(xtb.Fi);
                                w05 = stbVar.g(xtb.Hi);
                            } else {
                                w0 = xtb.w0(null, i6, false);
                                w02 = xtb.w0(null, xtb.h5, false);
                                xtb.w0(null, xtb.Aj, false);
                                xtb.w0(null, xtb.Ej, false);
                                xtb.w0(null, xtb.E8, false);
                                xtb.w0(null, xtb.G8, false);
                                xtb.w0(null, xtb.i6, false);
                                w03 = xtb.w0(null, xtb.Ji, false);
                                w04 = xtb.w0(null, xtb.Fi, false);
                                w05 = xtb.w0(null, xtb.Hi, false);
                            }
                            int i7 = w04;
                            int i8 = w05;
                            sfd sfdVar = new sfd(parentActivity2, stbVar);
                            ((ky0) sfdVar.a).u0 = false;
                            fv7 fv7Var = new fv7(parentActivity2, stbVar);
                            fv7Var.setMinValue(0);
                            fv7Var.setMaxValue(10);
                            fv7Var.setTextColor(w0);
                            fv7Var.setValue(i3 - 1);
                            fv7Var.setWrapSelectorWheel(false);
                            fv7Var.setFormatter(new e((byte) 28));
                            fv7 fv7Var2 = new fv7(parentActivity2, stbVar);
                            fv7Var2.setMinValue(0);
                            fv7Var2.setMaxValue(10);
                            fv7Var2.setTextColor(w0);
                            fv7Var2.setValue((g2 / 60) - 1);
                            fv7Var2.setWrapSelectorWheel(false);
                            fv7Var2.setFormatter(new e((byte) 29));
                            fv7 fv7Var3 = new fv7(parentActivity2, stbVar);
                            fv7Var3.setMinValue(0);
                            fv7Var3.setMaxValue(0);
                            fv7Var3.setTextColor(w0);
                            fv7Var3.setValue(0);
                            fv7Var3.setWrapSelectorWheel(false);
                            fv7Var3.setFormatter(new ig((byte) 0));
                            hi hiVar = new hi(parentActivity2, fv7Var, fv7Var2, fv7Var3, (byte) 5);
                            hiVar.setOrientation(1);
                            FrameLayout frameLayout = new FrameLayout(parentActivity2);
                            hiVar.addView(frameLayout, tye.t(-1, -2, 51, 22, 0, 0, 4));
                            TextView textView2 = new TextView(parentActivity2);
                            textView2.setText(pf6.M0(2131747835, null));
                            textView2.setTextColor(w0);
                            wt2.t(textView2, 1, 20.0f);
                            frameLayout.addView(textView2, tye.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                            textView2.setOnTouchListener(new p8((byte) 5));
                            LinearLayout linearLayout = new LinearLayout(parentActivity2);
                            linearLayout.setOrientation(0);
                            linearLayout.setWeightSum(1.0f);
                            hiVar.addView(linearLayout, tye.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                            xb xbVar = new xb(parentActivity2, (byte) 5);
                            linearLayout.addView(fv7Var, tye.l(0.4f, 0, 270));
                            linearLayout.addView(fv7Var3, tye.p(0, -2, 0.2f, 16));
                            linearLayout.addView(fv7Var2, tye.l(0.4f, 0, 270));
                            xbVar.setPadding(ol.M(34.0f), 0, ol.M(34.0f), 0);
                            xbVar.setGravity(17);
                            xbVar.setTextColor(w03);
                            xbVar.setTextSize(1, 14.0f);
                            xbVar.setTypeface(ol.o());
                            int M = ol.M(8.0f);
                            xbVar.setBackgroundDrawable(xtb.i0(M, M, M, M, i7, i8, i8));
                            xbVar.setText(pf6.M0(2131753851, null));
                            hiVar.addView(xbVar, tye.t(-1, 48, 83, 16, 15, 16, 16));
                            ig igVar = new ig((byte) 18);
                            fv7Var.setOnValueChangedListener(igVar);
                            fv7Var2.setOnValueChangedListener(igVar);
                            xbVar.setOnClickListener(new jg(fv7Var, fv7Var2, e09Var, sfdVar, (byte) 0));
                            ky0 ky0Var = (ky0) sfdVar.a;
                            ky0Var.N = hiVar;
                            ky0Var.show();
                            ky0Var.o0(w02);
                            ky0Var.H(w02);
                        }
                    }
                } else if (i == this.W) {
                    if (getParentActivity() != null) {
                        showDialog(qj.t(getParentActivity(), this.f, this.h, -1, new Runnable(this) {
                            public final j09 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b2 = r2;
                                j09 j09Var = this.b;
                                switch (b2) {
                                    case 0:
                                        h09 h09Var = j09Var.c;
                                        if (h09Var != null) {
                                            h09Var.g(j09Var.I);
                                            return;
                                        }
                                        return;
                                    case 1:
                                        h09 h09Var2 = j09Var.c;
                                        if (h09Var2 != null) {
                                            h09Var2.g(j09Var.T);
                                            return;
                                        }
                                        return;
                                    case 2:
                                        h09 h09Var3 = j09Var.c;
                                        if (h09Var3 != null) {
                                            h09Var3.g(j09Var.K);
                                            return;
                                        }
                                        return;
                                    default:
                                        h09 h09Var4 = j09Var.c;
                                        if (h09Var4 != null) {
                                            h09Var4.g(j09Var.W);
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, this.e));
                    }
                } else if (i == this.N) {
                    zg7.s1(this.currentAccount).X3.edit().putInt("popup_" + str, 1).apply();
                    ((s79) view).a(true, true);
                    View findViewWithTag = this.b.findViewWithTag(2);
                    if (findViewWithTag != null) {
                        ((s79) findViewWithTag).a(false, true);
                    }
                } else if (i == this.O) {
                    zg7.s1(this.currentAccount).X3.edit().putInt("popup_" + str, 2).apply();
                    ((s79) view).a(true, true);
                    View findViewWithTag2 = this.b.findViewWithTag(1);
                    if (findViewWithTag2 != null) {
                        ((s79) findViewWithTag2).a(false, true);
                    }
                } else if (i == this.Q) {
                    uqb uqbVar3 = (uqb) view;
                    boolean z2 = uqbVar3.e.h;
                    boolean z3 = !z2;
                    uqbVar3.setChecked(z3);
                    SharedPreferences.Editor edit = zg7.s1(this.currentAccount).X3.edit();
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
                        str = pf6.M0(2131751556, null);
                    } else {
                        str = ringtone.getTitle(getParentActivity());
                    }
                } else if (uri.equals(Settings.System.DEFAULT_NOTIFICATION_URI)) {
                    str = pf6.M0(2131744995, null);
                } else {
                    str = ringtone.getTitle(getParentActivity());
                }
                ringtone.stop();
            }
            SharedPreferences.Editor edit = zg7.s1(this.currentAccount).X3.edit();
            String p = fu7.p(this.f, this.h, false);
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
            h09 h09Var = this.c;
            if (h09Var != null) {
                if (i == 13) {
                    i3 = this.S;
                } else {
                    i3 = this.H;
                }
                h09Var.g(i3);
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j09.onFragmentCreate():boolean");
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (!this.c0) {
            String p = fu7.p(this.f, this.h, false);
            SharedPreferences.Editor edit = zg7.s1(this.currentAccount).X3.edit();
            edit.putBoolean("custom_" + p, true).apply();
        }
        es7.f(this.currentAccount).n(this, es7.f0);
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        super.onInsets(i, i2, i3, i4);
        ol.w3(this.w.e, 0, ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() - ol.M(42.0f)) / 2) + this.mSystemInsets.b, ol.M(6.0f), 0);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        ol.C2(this.w.e);
        if (!this.n) {
            this.a.addView(this.w.e, tye.e(42, 42, 53));
        }
        ol.w3(this.w.e, 0, ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() - ol.M(42.0f)) / 2) + this.mSystemInsets.b, ol.M(6.0f), 0);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
