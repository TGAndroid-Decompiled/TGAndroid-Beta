package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.app.DatePickerDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.Collection;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.Components.UndoView;
public final class vg1 extends e implements ss7 {
    public static int U0 = 10;
    public static final int[] V0 = {ws7.V, ws7.r, ws7.s, ws7.C, ws7.I0};
    public String A0;
    public bm6 B0;
    public final ep C0;
    public final HashMap D0;
    public HashMap E0;
    public boolean F0;
    public final mg1 G0;
    public vz6 H;
    public og1 H0;
    public tg1 I;
    public final ArrayList I0;
    public TextView J;
    public final bm6 J0;
    public dv1 K;
    public kg1 K0;
    public FrameLayout L;
    public int L0;
    public o82 M;
    public gg1 M0;
    public LinearLayout N;
    public hc2 N0;
    public ImageView O;
    public int O0;
    public ac P;
    public final ug1 P0;
    public wl1 Q;
    public long Q0;
    public t7 R;
    public int R0;
    public long S;
    public int S0;
    public boolean T;
    public final RectF T0;
    public boolean U;
    public AnimatorSet V;
    public boolean W;
    public final int[] X;
    public boolean Y;
    public boolean Z;
    public final l45 a;
    public kz1 a0;
    public final en0 b;
    public ng1 b0;
    public final en0 c;
    public z77 c0;
    public final ts3 d;
    public TLRPC.ChannelParticipant d0;
    public final int e;
    public FrameLayout e0;
    public final iqb f;
    public ImageView f0;
    public kpa g0;
    public final ArrayList h;
    public ke h0;
    public ny i0;
    public TextureView j0;
    private Path k0;
    public int l0;
    public int m0;
    public FrameLayout n;
    public boolean n0;
    public boolean o0;
    public final bm6 p0;
    public final bm6 q0;
    public View r;
    public final HashMap r0;
    public RadialProgressView s;
    public final ArrayList s0;
    public final ArrayList t0;
    public final HashSet u0;
    public boolean v0;
    public pv w;
    public boolean w0;
    public UndoView x;
    public boolean x0;
    public nt y;
    public ArrayList y0;
    public wpb z0;

    public vg1(iqb iqbVar) {
        super(null);
        int M;
        int M2;
        this.h = new ArrayList();
        this.X = new int[]{2};
        this.l0 = -1;
        this.m0 = 0;
        this.n0 = true;
        this.o0 = false;
        this.p0 = new bm6();
        this.q0 = new bm6();
        this.r0 = new HashMap();
        this.s0 = new ArrayList();
        this.t0 = new ArrayList();
        this.u0 = new HashSet();
        this.z0 = null;
        this.A0 = "";
        this.C0 = new ep(V0);
        this.D0 = new HashMap();
        this.G0 = new mg1(this);
        this.I0 = new ArrayList();
        this.J0 = new bm6();
        this.L0 = Integer.MAX_VALUE;
        this.P0 = new ug1(this);
        this.R0 = -1;
        this.T0 = new RectF();
        j35 j35Var = this.glassEngine;
        j35Var.a = new dg1(this);
        ?? obj = new Object();
        this.a = obj;
        en0 en0Var = new en0(obj, obj, obj);
        this.b = en0Var;
        en0Var.j = j35Var;
        if (Build.VERSION.SDK_INT >= 31 && oia.f()) {
            ts3 ts3Var = new ts3(false);
            this.d = ts3Var;
            this.glassEngine.a(ts3Var);
            k45 k45Var = new k45(obj);
            k45Var.d = ts3Var;
            k45Var.e = -3;
            k45Var.f = obj;
            if (a3i.e(262144)) {
                k45 k45Var2 = new k45(obj);
                k45Var2.d = ts3Var;
                k45Var2.e = -2;
                k45Var2.f = obj;
                en0 en0Var2 = new en0(k45Var2, k45Var2, k45Var2);
                this.c = en0Var2;
                en0Var2.j = this.glassEngine;
                if (a3i.e(262144)) {
                    M2 = pm.M(8.0f);
                } else {
                    M2 = pm.M(48.0f);
                }
                en0Var2.d = M2;
                en0Var2.e = M2;
                en0Var2.k = true;
                this.e = 0;
            } else {
                en0 en0Var3 = new en0(k45Var, k45Var, k45Var);
                this.c = en0Var3;
                en0Var3.j = this.glassEngine;
                if (a3i.e(262144)) {
                    M = pm.M(8.0f);
                } else {
                    M = pm.M(48.0f);
                }
                en0Var3.d = M;
                en0Var3.e = M;
                this.e = pm.M(48.0f);
            }
        } else {
            this.d = null;
            this.e = 0;
            en0 en0Var4 = new en0(obj, obj, obj);
            this.c = en0Var4;
            en0Var4.j = this.glassEngine;
        }
        this.f = iqbVar;
    }

    public static a D0(vg1 vg1Var) {
        return vg1Var.actionBar;
    }

    public static a E0(vg1 vg1Var) {
        return vg1Var.actionBar;
    }

    public static a F0(vg1 vg1Var) {
        return vg1Var.actionBar;
    }

    public static hx8 X0(CharSequence charSequence) {
        fn2[] fn2VarArr;
        if (charSequence instanceof Spannable) {
            for (fn2 fn2Var : (fn2[]) ((Spannable) charSequence).getSpans(0, charSequence.length(), fn2.class)) {
                if (fn2Var != null) {
                    Drawable drawable = fn2Var.c;
                    if (drawable instanceof hx8) {
                        return (hx8) drawable;
                    }
                }
            }
            return null;
        }
        return null;
    }

    public static int j0(vg1 vg1Var) {
        return vg1Var.currentAccount;
    }

    public static int k0(vg1 vg1Var) {
        return vg1Var.currentAccount;
    }

    public static int l0(vg1 vg1Var) {
        return vg1Var.currentAccount;
    }

    public static void l1(int i, z77 z77Var) {
        if (z77Var == null) {
            return;
        }
        if (i <= 0) {
            TLRPC.ReplyMarkup replyMarkup = z77Var.k.reply_markup;
            if (replyMarkup instanceof TLRPC.TL_replyInlineMarkup) {
                ((TLRPC.TL_replyInlineMarkup) replyMarkup).rows.clear();
            }
            TLRPC.ReplyMarkup replyMarkup2 = z77Var.k.reply_markup;
            if (replyMarkup2 instanceof TLRPC.TL_replyKeyboardMarkup) {
                ((TLRPC.TL_replyKeyboardMarkup) replyMarkup2).rows.clear();
            }
        } else {
            TLRPC.TL_replyInlineMarkup tL_replyInlineMarkup = new TLRPC.TL_replyInlineMarkup();
            z77Var.k.reply_markup = tL_replyInlineMarkup;
            TL_keyboard.TL_keyboardInlineButtonRow tL_keyboardInlineButtonRow = new TL_keyboard.TL_keyboardInlineButtonRow();
            tL_replyInlineMarkup.rows.add(tL_keyboardInlineButtonRow);
            TL_keyboard.TL_keyboardInlineButton tL_keyboardInlineButton = new TL_keyboard.TL_keyboardInlineButton();
            tL_keyboardInlineButton.text = rf6.G(i, "EventLogExpandMore", new Object[0]);
            tL_keyboardInlineButtonRow.buttons.add(tL_keyboardInlineButton);
        }
        z77Var.y5();
    }

    public static int m0(vg1 vg1Var) {
        return vg1Var.classGuid;
    }

    public static int n0(vg1 vg1Var) {
        return vg1Var.currentAccount;
    }

    public static CharSequence n1(SpannableStringBuilder spannableStringBuilder) {
        int t = pm.t(spannableStringBuilder, "\n\n");
        if (t >= 0 && Build.VERSION.SDK_INT >= 29) {
            yu1.p();
            spannableStringBuilder.setSpan(yu1.g(pm.M(8.0f)), t + 1, t + 2, 33);
        }
        return spannableStringBuilder;
    }

    public static int o0(vg1 vg1Var) {
        return vg1Var.currentAccount;
    }

    public static int p0(vg1 vg1Var) {
        return vg1Var.currentAccount;
    }

    public static int q0(vg1 vg1Var) {
        return vg1Var.currentAccount;
    }

    public static int s0(vg1 vg1Var) {
        return vg1Var.currentAccount;
    }

    public static int t0(vg1 vg1Var) {
        return vg1Var.currentAccount;
    }

    public static int u0(vg1 vg1Var) {
        return vg1Var.currentAccount;
    }

    public static int v0(vg1 vg1Var) {
        return vg1Var.currentAccount;
    }

    public static int w0(vg1 vg1Var) {
        return vg1Var.classGuid;
    }

    public final z77 Q0(long j, long j2, ArrayList arrayList, boolean z, boolean z2) {
        z77 z77Var;
        z77 z77Var2;
        String str;
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.t0;
            z77Var = null;
            if (i < arrayList2.size()) {
                z77Var2 = (z77) arrayList2.get(i);
                if (z77Var2 != null && z77Var2.U == na2.b && z77Var2.J0 == j) {
                    break;
                }
                i++;
            } else {
                z77Var2 = null;
                break;
            }
        }
        if (z77Var2 == null) {
            fac facVar = new fac();
            facVar.dialog_id = -this.f.id;
            facVar.id = -1;
            try {
                facVar.date = ((z77) arrayList.get(0)).k.date;
            } catch (Exception e) {
                qe4.g(e, true);
            }
            z77Var2 = new z77(this.currentAccount, facVar, false, false);
        }
        s8d b2 = getMessagesController().b2(Long.valueOf(j2));
        z77Var2.U = na2.b;
        if (z2 && arrayList.size() > 1) {
            z77Var2.J0 = j;
        } else {
            z77Var2.J0 = -1L;
        }
        String join = TextUtils.join(", ", Collection.EL.stream(arrayList).map(new q10((byte) 2)).distinct().map(new fg1(this, (byte) 0)).filter(new rf((byte) 2)).limit(4L).toArray());
        if (z2) {
            str = "EventLogDeletedMultipleMessagesToExpand";
        } else {
            str = "EventLogDeletedMultipleMessages";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(z77.T5(rf6.G(arrayList.size(), str, join), "un1", b2));
        if (z2 && arrayList.size() > 1) {
            hx8 X0 = X0(z77Var2.v);
            int i2 = 2131750958;
            if (X0 == null) {
                if (z) {
                    i2 = 2131750959;
                }
                X0 = new hx8(rf6.M0(i2, null));
                Typeface o = pm.o();
                wo woVar = X0.a;
                woVar.x(o);
                woVar.w(pm.M(10.0f));
                if (X0.c != -1) {
                    X0.c = -1;
                    X0.invalidateSelf();
                }
                X0.a(503316480);
            } else {
                wo woVar2 = X0.a;
                if (z) {
                    i2 = 2131750959;
                }
                woVar2.t(rf6.M0(i2, null), false, true);
            }
            X0.setBounds(0, 0, X0.getIntrinsicWidth(), pm.M(17.33f));
            spannableStringBuilder.append((CharSequence) " S");
            spannableStringBuilder.setSpan(new fn2(0, X0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        z77Var2.v = spannableStringBuilder;
        if (arrayList.size() > 0) {
            z77Var = (z77) c50.g(1, arrayList);
        }
        if (z77Var != null) {
            long j3 = z77Var.T;
            bm6 bm6Var = this.J0;
            if (!bm6Var.d(j3)) {
                long j4 = z77Var.T;
                int i3 = U0;
                U0 = i3 + 1;
                bm6Var.k(j4, Integer.valueOf(i3));
            }
            z77Var2.m1 = ((Integer) bm6Var.f(z77Var.T)).intValue();
        }
        return z77Var2;
    }

    public final void R0(android.os.Bundle r6, long r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vg1.R0(android.os.Bundle, long):void");
    }

    public final void S0(z77 z77Var) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = rf6.M0(2131689472, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        alertDialog$Builder.j(rf6.M0(2131747363, null), null);
        if (z77Var.D == 3) {
            bfVar.X = rf6.M0(2131747714, null);
        } else {
            bfVar.X = rf6.a0(null, null, 2131747741, z77Var.I0().mime_type);
        }
        showDialog(bfVar);
    }

    public final void T0(boolean z) {
        int abs;
        nt ntVar = this.y;
        if (ntVar != null && !this.n0) {
            int K0 = ntVar.K0();
            int i = 1;
            if (K0 == -1) {
                abs = 0;
            } else {
                abs = Math.abs(this.y.M0() - K0) + 1;
            }
            if (abs > 0) {
                this.I.getClass();
                if (z) {
                    i = 4;
                }
                if (K0 <= i && !this.w0 && !this.v0) {
                    f1(false);
                }
            }
        }
    }

    public final boolean U0(android.view.View r29, float r30, float r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vg1.U0(android.view.View, float, float):boolean");
    }

    public final TextureView V0(boolean z) {
        if (this.parentLayout == null) {
            return null;
        }
        if (this.h0 == null) {
            ke keVar = new ke((byte) 8, getParentActivity(), this);
            this.h0 = keVar;
            keVar.setOutlineProvider(new jk((byte) 2));
            this.h0.setClipToOutline(true);
            this.h0.setWillNotDraw(false);
            this.h0.setVisibility(4);
            ny nyVar = new ny(getParentActivity());
            this.i0 = nyVar;
            nyVar.setBackgroundColor(0);
            if (z) {
                this.h0.addView(this.i0, g2i.c(-1.0f, -1));
            }
            TextureView textureView = new TextureView(getParentActivity());
            this.j0 = textureView;
            textureView.setOpaque(false);
            this.i0.addView(this.j0, g2i.c(-1.0f, -1));
        }
        if (this.h0.getParent() == null) {
            ng1 ng1Var = this.b0;
            ke keVar2 = this.h0;
            int i = pm.u;
            ng1Var.addView(keVar2, 1, new FrameLayout.LayoutParams(i, i));
        }
        this.h0.setVisibility(4);
        this.i0.setDrawingReady(false);
        return this.j0;
    }

    public final void W0() {
        long j;
        z77 z77Var;
        long j2;
        ArrayList arrayList;
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        int i2;
        snb snbVar;
        snb snbVar2;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        this.I0.clear();
        int i3 = 0;
        while (true) {
            ArrayList arrayList4 = this.s0;
            if (i3 < arrayList4.size()) {
                z77 z77Var2 = (z77) arrayList4.get(i3);
                if (z77Var2 != null && (snbVar2 = z77Var2.L1) != null && (snbVar2.action instanceof nob)) {
                    j = snbVar2.user_id;
                } else {
                    j = 0;
                }
                if (z77Var2.m1 <= 0) {
                    int i4 = U0;
                    U0 = i4 + 1;
                    z77Var2.m1 = i4;
                }
                int i5 = i3 + 1;
                if (i5 < arrayList4.size()) {
                    z77Var = (z77) arrayList4.get(i5);
                } else {
                    z77Var = null;
                }
                if (z77Var != null && (snbVar = z77Var.L1) != null && (snbVar.action instanceof nob)) {
                    j2 = snbVar.user_id;
                } else {
                    j2 = 0;
                }
                if (j != 0) {
                    arrayList3.add(z77Var2);
                } else {
                    arrayList2.add(z77Var2);
                }
                if (j != j2 && !arrayList3.isEmpty()) {
                    TLRPC.ReplyMarkup replyMarkup = z77Var2.k.reply_markup;
                    if ((replyMarkup instanceof TLRPC.TL_replyInlineMarkup) && !((TLRPC.TL_replyInlineMarkup) replyMarkup).rows.isEmpty()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    int size = arrayList2.size();
                    ArrayList arrayList5 = new ArrayList();
                    for (int size2 = arrayList3.size() - 1; size2 >= 0 && ((z77) arrayList3.get(size2)).U == na2.b; size2--) {
                        arrayList5.add((z77) arrayList3.remove(size2));
                    }
                    if (!arrayList3.isEmpty()) {
                        z77 z77Var3 = (z77) c50.g(1, arrayList3);
                        if (TextUtils.isEmpty(this.A0) && arrayList3.size() > 3) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        Long valueOf = Long.valueOf(z77Var3.T);
                        HashSet hashSet = this.u0;
                        if (!hashSet.contains(valueOf) && z2) {
                            l1(arrayList3.size() - 1, z77Var3);
                            arrayList2.add(z77Var3);
                        } else {
                            for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                                l1(0, (z77) arrayList3.get(i6));
                            }
                            arrayList2.addAll(arrayList3);
                        }
                        TLRPC.ReplyMarkup replyMarkup2 = z77Var3.k.reply_markup;
                        if ((replyMarkup2 instanceof TLRPC.TL_replyInlineMarkup) && !((TLRPC.TL_replyInlineMarkup) replyMarkup2).rows.isEmpty()) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (z != z3) {
                            z77Var3.M1 = true;
                            tg1 tg1Var = this.I;
                            if (z) {
                                i = arrayList3.size() - 1;
                            } else {
                                i = 0;
                            }
                            tg1Var.g(i + size);
                            tg1 tg1Var2 = this.I;
                            if (z) {
                                i2 = arrayList3.size() - 1;
                            } else {
                                i2 = 0;
                            }
                            tg1Var2.g(size + i2 + 1);
                        }
                        long j3 = z77Var2.T;
                        arrayList = arrayList3;
                        arrayList2.add(Q0(j3, z77Var2.L1.user_id, arrayList3, hashSet.contains(Long.valueOf(j3)), z2));
                    } else {
                        arrayList = arrayList3;
                    }
                    if (!arrayList5.isEmpty()) {
                        z77 z77Var4 = (z77) c50.g(1, arrayList5);
                        arrayList2.addAll(arrayList5);
                        arrayList2.add(Q0(z77Var4.T, z77Var4.L1.user_id, arrayList5, true, false));
                    }
                    arrayList.clear();
                } else {
                    arrayList = arrayList3;
                }
                i3 = i5;
                arrayList3 = arrayList;
            } else {
                ArrayList arrayList6 = this.t0;
                arrayList6.clear();
                arrayList6.addAll(arrayList2);
                return;
            }
        }
    }

    public final void Y0(boolean z) {
        if (this.Q.getTag() != null && !this.T) {
            if (!this.W || this.U) {
                this.Q.setTag(null);
                if (z) {
                    AnimatorSet animatorSet = new AnimatorSet();
                    this.V = animatorSet;
                    animatorSet.setDuration(150L);
                    this.V.playTogether(ObjectAnimator.ofFloat(this.Q, "alpha", 0.0f));
                    this.V.addListener(new hz0(this, (byte) 5));
                    this.V.setStartDelay(500L);
                    this.V.start();
                    return;
                }
                AnimatorSet animatorSet2 = this.V;
                if (animatorSet2 != null) {
                    animatorSet2.cancel();
                    this.V = null;
                }
                this.Q.setAlpha(0.0f);
            }
        }
    }

    public final void Z0(int i) {
        ts3 ts3Var;
        if (Build.VERSION.SDK_INT >= 31 && (ts3Var = this.d) != null) {
            if (o3h.a(i, 4)) {
                t35 e = this.glassEngine.e();
                e.b(this.w.getY(), this.b0.getWidth(), this.w.getY() + this.w.getHeight());
                ts3Var.h(e);
            }
            ng1 ng1Var = this.b0;
            Objects.requireNonNull(ng1Var);
            ts3Var.e(new xc0(ng1Var, (byte) 3), this.b0.getWidth(), this.b0.getHeight());
        }
    }

    public final void a1(int r21, java.util.ArrayList r22, java.lang.Integer r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vg1.a1(int, java.util.ArrayList, java.lang.Integer):void");
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ave.qj));
        hashSet.add(Integer.valueOf(ave.pj));
        hashSet.add(Integer.valueOf(ave.oj));
        hashSet.add(Integer.valueOf(ave.qf));
        hashSet.add(Integer.valueOf(ave.pf));
        hashSet.add(Integer.valueOf(ave.Ac));
        hashSet.add(Integer.valueOf(ave.bf));
        hashSet.add(Integer.valueOf(ave.Cc));
        hashSet.add(Integer.valueOf(ave.Bc));
        hashSet.add(Integer.valueOf(ave.df));
        hashSet.add(Integer.valueOf(ave.cf));
        hashSet.add(Integer.valueOf(ave.gd));
        hashSet.add(Integer.valueOf(ave.Ue));
        hashSet.add(Integer.valueOf(ave.fd));
        hashSet.add(Integer.valueOf(ave.Te));
        hashSet.add(Integer.valueOf(ave.Bb));
        hashSet.add(Integer.valueOf(ave.zc));
        hashSet.add(Integer.valueOf(ave.Ab));
        hashSet.add(Integer.valueOf(ave.yc));
        hashSet.add(Integer.valueOf(ave.Lb));
        hashSet.add(Integer.valueOf(ave.Fd));
        hashSet.add(Integer.valueOf(ave.ve));
        hashSet.add(Integer.valueOf(ave.wc));
        hashSet.add(Integer.valueOf(ave.ue));
        hashSet.add(Integer.valueOf(ave.vc));
        hashSet.add(Integer.valueOf(ave.te));
        hashSet.add(Integer.valueOf(ave.uc));
        hashSet.add(Integer.valueOf(ave.se));
        hashSet.add(Integer.valueOf(ave.tc));
        hashSet.add(Integer.valueOf(ave.re));
        hashSet.add(Integer.valueOf(ave.sc));
        hashSet.add(Integer.valueOf(ave.qe));
        hashSet.add(Integer.valueOf(ave.rc));
        hashSet.add(Integer.valueOf(ave.pe));
        hashSet.add(Integer.valueOf(ave.qc));
        hashSet.add(Integer.valueOf(ave.oe));
        hashSet.add(Integer.valueOf(ave.pc));
        hashSet.add(Integer.valueOf(ave.ne));
        hashSet.add(Integer.valueOf(ave.oc));
        hashSet.add(Integer.valueOf(ave.me));
        hashSet.add(Integer.valueOf(ave.nc));
        hashSet.add(Integer.valueOf(ave.le));
        hashSet.add(Integer.valueOf(ave.mc));
        hashSet.add(Integer.valueOf(ave.ke));
        hashSet.add(Integer.valueOf(ave.lc));
        hashSet.add(Integer.valueOf(ave.je));
        hashSet.add(Integer.valueOf(ave.kc));
        hashSet.add(Integer.valueOf(ave.ge));
        hashSet.add(Integer.valueOf(ave.ie));
        hashSet.add(Integer.valueOf(ave.he));
        hashSet.add(Integer.valueOf(ave.fe));
        hashSet.add(Integer.valueOf(ave.gc));
        hashSet.add(Integer.valueOf(ave.ee));
        hashSet.add(Integer.valueOf(ave.fc));
        hashSet.add(Integer.valueOf(ave.de));
        hashSet.add(Integer.valueOf(ave.ec));
        hashSet.add(Integer.valueOf(ave.ce));
        hashSet.add(Integer.valueOf(ave.Wb));
        hashSet.add(Integer.valueOf(ave.ae));
        hashSet.add(Integer.valueOf(ave.Yb));
        hashSet.add(Integer.valueOf(ave.Zd));
        hashSet.add(Integer.valueOf(ave.dc));
        hashSet.add(Integer.valueOf(ave.Yd));
        hashSet.add(Integer.valueOf(ave.Vd));
        hashSet.add(Integer.valueOf(ave.cc));
        hashSet.add(Integer.valueOf(ave.Ud));
        hashSet.add(Integer.valueOf(ave.bc));
        hashSet.add(Integer.valueOf(ave.Td));
        hashSet.add(Integer.valueOf(ave.Sd));
        hashSet.add(Integer.valueOf(ave.Sb));
        hashSet.add(Integer.valueOf(ave.Od));
        hashSet.add(Integer.valueOf(ave.Rb));
        hashSet.add(Integer.valueOf(ave.Nd));
        hashSet.add(Integer.valueOf(ave.Md));
        hashSet.add(Integer.valueOf(ave.Qb));
        hashSet.add(Integer.valueOf(ave.Ld));
        hashSet.add(Integer.valueOf(ave.Pb));
        hashSet.add(Integer.valueOf(ave.Kd));
        hashSet.add(Integer.valueOf(ave.Ob));
        hashSet.add(Integer.valueOf(ave.Jd));
        hashSet.add(Integer.valueOf(ave.Id));
        hashSet.add(Integer.valueOf(ave.Gd));
        hashSet.add(Integer.valueOf(ave.Cd));
        hashSet.add(Integer.valueOf(ave.Kb));
        hashSet.add(Integer.valueOf(ave.Bd));
        hashSet.add(Integer.valueOf(ave.Jb));
        hashSet.add(Integer.valueOf(ave.zd));
        hashSet.add(Integer.valueOf(ave.yd));
        hashSet.add(Integer.valueOf(ave.xd));
        hashSet.add(Integer.valueOf(ave.wd));
        hashSet.add(Integer.valueOf(ave.Ib));
        hashSet.add(Integer.valueOf(ave.vd));
        hashSet.add(Integer.valueOf(ave.ud));
        hashSet.add(Integer.valueOf(ave.td));
        hashSet.add(Integer.valueOf(ave.rd));
        hashSet.add(Integer.valueOf(ave.qd));
        hashSet.add(Integer.valueOf(ave.ka));
        hashSet.add(Integer.valueOf(ave.l7));
        hashSet.add(Integer.valueOf(ave.tb));
        hashSet.add(Integer.valueOf(ave.pd));
        hashSet.add(Integer.valueOf(ave.od));
        hashSet.add(Integer.valueOf(ave.Hb));
        hashSet.add(Integer.valueOf(ave.Gb));
        hashSet.add(Integer.valueOf(ave.nd));
        hashSet.add(Integer.valueOf(ave.md));
        hashSet.add(Integer.valueOf(ave.ld));
        hashSet.add(Integer.valueOf(ave.Fb));
        hashSet.add(Integer.valueOf(ave.Eb));
        hashSet.add(Integer.valueOf(ave.kd));
        hashSet.add(Integer.valueOf(ave.jd));
        hashSet.add(Integer.valueOf(ave.id));
        hashSet.add(Integer.valueOf(ave.Db));
        hashSet.add(Integer.valueOf(ave.Cb));
        hashSet.add(Integer.valueOf(ave.dd));
        hashSet.add(Integer.valueOf(ave.xb));
        hashSet.add(Integer.valueOf(ave.wb));
        hashSet.add(Integer.valueOf(ave.vb));
        hashSet.add(Integer.valueOf(ave.ub));
        hashSet.add(Integer.valueOf(ave.Sc));
        hashSet.add(Integer.valueOf(ave.Rc));
        hashSet.add(Integer.valueOf(ave.Qc));
        hashSet.add(Integer.valueOf(ave.Pc));
        hashSet.add(Integer.valueOf(ave.Xc));
        hashSet.add(Integer.valueOf(ave.Wc));
        hashSet.add(Integer.valueOf(ave.Vc));
        hashSet.add(Integer.valueOf(ave.Uc));
        hashSet.add(Integer.valueOf(ave.mb));
        hashSet.add(Integer.valueOf(ave.qb));
        hashSet.add(Integer.valueOf(ave.pb));
        hashSet.add(Integer.valueOf(ave.ob));
        hashSet.add(Integer.valueOf(ave.lb));
        hashSet.add(Integer.valueOf(ave.nb));
        hashSet.add(Integer.valueOf(ave.na));
        hashSet.add(Integer.valueOf(ave.Oc));
        hashSet.add(Integer.valueOf(ave.la));
        hashSet.add(Integer.valueOf(ave.i8));
        hashSet.add(Integer.valueOf(ave.h8));
        hashSet.add(Integer.valueOf(ave.g8));
        hashSet.add(Integer.valueOf(ave.f8));
        hashSet.add(Integer.valueOf(ave.e8));
        hashSet.add(Integer.valueOf(ave.d8));
        hashSet.add(Integer.valueOf(ave.c8));
        hashSet.add(Integer.valueOf(ave.O7));
        hashSet.add(Integer.valueOf(ave.N7));
        hashSet.add(Integer.valueOf(ave.M7));
        hashSet.add(Integer.valueOf(ave.L7));
        hashSet.add(Integer.valueOf(ave.K7));
        hashSet.add(Integer.valueOf(ave.J7));
        hashSet.add(Integer.valueOf(ave.I7));
        hashSet.add(Integer.valueOf(ave.D7));
        hashSet.add(Integer.valueOf(ave.n8));
        hashSet.add(Integer.valueOf(ave.v8));
        hashSet.add(Integer.valueOf(ave.p8));
        hashSet.add(Integer.valueOf(ave.m8));
    }

    public final void b1(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, View view, float f, float f2) {
        int i;
        boolean z;
        boolean z2;
        ArrayList arrayList4 = arrayList;
        if (!arrayList4.isEmpty() && getParentActivity() != null) {
            int i2 = 0;
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232595, 0, getResourceProvider(), getParentActivity());
            actionBarPopupWindow$ActionBarPopupWindowLayout.setMinimumWidth(pm.M(200.0f));
            Rect rect = new Rect();
            getParentActivity().getResources().getDrawable(2131232595).mutate().getPadding(rect);
            bwe.h(ave.A8, getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                if (arrayList4.get(i3) == null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(new l8(getParentActivity(), getResourceProvider()), g2i.o(-1, 8));
                } else {
                    Activity parentActivity = getParentActivity();
                    if (i3 == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (i3 == size - 1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    c8 c8Var = new c8(0, getResourceProvider(), parentActivity, z, z2);
                    c8Var.setMinimumWidth(pm.M(200.0f));
                    c8Var.k((CharSequence) arrayList2.get(i3), ((Integer) arrayList3.get(i3)).intValue(), null);
                    if (((Integer) arrayList4.get(i3)).intValue() == 35) {
                        c8Var.d(getThemedColor(ave.k7), getThemedColor(ave.j7));
                    }
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                    c8Var.setOnClickListener(new ch(this, i3, arrayList4, (Integer) arrayList4.get(i3), (byte) 1));
                }
                i3++;
                arrayList4 = arrayList;
            }
            jg1 jg1Var = new jg1(this, this.b0.getContext(), (byte) 0);
            jg1Var.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, g2i.u(-2.0f, -2.0f, 3, 0.0f, 0.0f, 0.0f, 0.0f));
            jg1Var.setPopupWindowLayout(actionBarPopupWindow$ActionBarPopupWindowLayout);
            kg1 kg1Var = new kg1(this, jg1Var);
            this.K0 = kg1Var;
            kg1Var.e = true;
            kg1Var.c = (short) 220;
            kg1Var.setOutsideTouchable(true);
            this.K0.setClippingEnabled(true);
            this.K0.setAnimationStyle(2131755192);
            this.K0.setFocusable(true);
            jg1Var.measure(View.MeasureSpec.makeMeasureSpec(pm.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(pm.M(1000.0f), Integer.MIN_VALUE));
            this.K0.setInputMethodMode(2);
            this.K0.setSoftInputMode(48);
            this.K0.getContentView().setFocusableInTouchMode(true);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
            int left = (((view.getLeft() + ((int) f)) - jg1Var.getMeasuredWidth()) + rect.left) - pm.M(28.0f);
            if (left < pm.M(6.0f)) {
                left = pm.M(6.0f);
            } else if (left > (this.w.getMeasuredWidth() - pm.M(6.0f)) - jg1Var.getMeasuredWidth()) {
                left = (this.w.getMeasuredWidth() - pm.M(6.0f)) - jg1Var.getMeasuredWidth();
            }
            if (pm.S1()) {
                int[] iArr = new int[2];
                this.fragmentView.getLocationInWindow(iArr);
                left += iArr[0];
            }
            int height = this.b0.getHeight();
            int M = pm.M(48.0f) + jg1Var.getMeasuredHeight();
            int J = this.b0.J();
            if (J > pm.M(20.0f)) {
                height += J;
            }
            if (M < height) {
                i = (int) (this.w.getY() + view.getTop() + f2);
                if ((M - rect.top) - rect.bottom > pm.M(240.0f)) {
                    i += pm.M(240.0f) - M;
                }
                if (i < this.w.getY() + pm.M(24.0f)) {
                    i = (int) (this.w.getY() + pm.M(24.0f));
                } else {
                    int i4 = height - M;
                    if (i > i4 - pm.M(8.0f)) {
                        i = i4 - pm.M(8.0f);
                    }
                }
            } else {
                if (!this.inBubbleMode) {
                    i2 = pm.m;
                }
                i = i2;
            }
            jg1Var.setMaxHeight(height - i);
            this.K0.showAtLocation(this.w, 51, left, i);
            this.K0.b();
        }
    }

    public final void c1(jxb jxbVar, TLObject tLObject) {
        lqb P0;
        if (jxbVar == null) {
            ihd ihdVar = (ihd) tLObject;
            getMessagesController().o4(ihdVar.users, false);
            getMessagesController().h4(ihdVar.chats, false);
            this.y0 = ihdVar.participants;
            iqb iqbVar = this.f;
            if (iqbVar != null && (P0 = getMessagesController().P0(iqbVar.id)) != null && P0.antispam) {
                TLRPC.ChannelParticipant channelParticipant = new TLRPC.ChannelParticipant();
                channelParticipant.user_id = getMessagesController().R3;
                channelParticipant.peer = getMessagesController().C1(channelParticipant.user_id);
                long j = getMessagesController().R3;
                if (getMessagesController().b2(Long.valueOf(j)) == null) {
                    one oneVar = new one();
                    ?? tLObject2 = new TLObject();
                    tLObject2.user_id = j;
                    oneVar.id.add(tLObject2);
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(oneVar, new cg1(this, (byte) 1));
                }
                this.y0.add(0, channelParticipant);
            }
            Dialog dialog = this.visibleDialog;
            if (dialog instanceof mb) {
                ((mb) dialog).V0(this.y0);
            }
        }
    }

    @Override
    public final View createView(Context context) {
        ArrayList arrayList = this.h;
        if (arrayList.isEmpty()) {
            for (int i = 0; i < 8; i++) {
                arrayList.add(new hc2(context, this.currentAccount));
            }
        }
        this.Y = false;
        this.hasOwnBackground = true;
        ave.H(context, false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setCastShadows(false);
        this.actionBar.setBackground(null);
        this.actionBar.setOccupyStatusBar(!pm.S1());
        this.actionBar.setBackButtonDrawable(new ze0(false));
        this.actionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 21));
        o82 o82Var = new o82(context, null, false, null);
        this.M = o82Var;
        ts1 ts1Var = o82Var.h;
        if (ts1Var != null) {
            ts1Var.setTextSizePx(pm.M(17.5f));
        }
        ts1 ts1Var2 = o82Var.r;
        if (ts1Var2 != null) {
            ts1Var2.setTextSizePx(pm.M(13.5f));
        }
        o82Var.p0 = true;
        this.M.setOccupyStatusBar(!pm.S1());
        this.actionBar.addView(this.M, 0, g2i.d(-2, -1.0f, 51, 54.0f, 0.0f, 52.0f, 0.0f));
        t7 a = this.actionBar.y().a(0, 2131232517);
        a.O();
        a.L = new n30(this, (byte) 1);
        this.R = a;
        a.setSearchFieldHint(rf6.M0(2131745365, null));
        this.R.setSearchPaddingStart(7);
        this.M.setEnabled(false);
        o82 o82Var2 = this.M;
        iqb iqbVar = this.f;
        o82Var2.setTitle(iqbVar.title);
        this.M.setSubtitle(rf6.M0(2131750997, null));
        this.M.setChatAvatar(iqbVar);
        ng1 ng1Var = new ng1(this, context);
        this.fragmentView = ng1Var;
        this.b0 = ng1Var;
        ng1Var.setOccupyStatusBar(!pm.S1());
        this.b0.O(ave.q0());
        a aVar = this.actionBar;
        kn0 p = u3h.p(this.resourceProvider);
        en0 en0Var = this.c;
        aVar.U(en0Var, p, false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.L = frameLayout;
        frameLayout.setVisibility(4);
        this.b0.addView(this.L, g2i.e(-1, -2, 17));
        this.L.setOnTouchListener(new s8((byte) 22));
        LinearLayout linearLayout = new LinearLayout(context);
        this.N = linearLayout;
        linearLayout.setOrientation(1);
        ImageView imageView = new ImageView(context);
        this.O = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        this.O.setImageResource(2131231621);
        this.O.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        this.O.setVisibility(8);
        this.N.addView(this.O, g2i.t(54, 54, 17, 16, 20, 16, -4));
        this.P = new ac(context, (byte) 18);
        this.N.setBackground(ave.f0(pm.M(12.0f), this.P, this.b0, null));
        this.P.setTextSize(1, 14.0f);
        this.P.setGravity(17);
        ac acVar = this.P;
        int i2 = ave.Tc;
        bwe.X(acVar, i2, null);
        this.P.setPadding(pm.M(8.0f), pm.M(5.0f), pm.M(8.0f), pm.M(5.0f));
        this.N.addView(this.P, g2i.t(-2, -2, 17, 0, 0, 0, 0));
        this.L.addView(this.N, g2i.d(-2, -2.0f, 17, 20.0f, 0.0f, 20.0f, 0.0f));
        pv pvVar = new pv((byte) 5, context, this);
        this.w = pvVar;
        pvVar.setOnItemClickListener(new tm6(this, (byte) 14));
        this.w.setTag(1);
        this.w.setVerticalScrollBarEnabled(true);
        pv pvVar2 = this.w;
        tg1 tg1Var = new tg1(this, context);
        this.I = tg1Var;
        pvVar2.setAdapter(tg1Var);
        this.w.setClipToPadding(false);
        pv pvVar3 = this.w;
        int i3 = pm.m;
        int i4 = this.e;
        pvVar3.setPadding(0, pm.M(4.0f) + a.getCurrentActionBarHeight() + i3 + i4, 0, pm.M(60.0f) + i4 + pm.n);
        pv pvVar4 = this.w;
        og1 og1Var = new og1(this, this.w, this.resourceProvider);
        this.H0 = og1Var;
        pvVar4.setItemAnimator(og1Var);
        this.H0.Q = true;
        this.w.setLayoutAnimation(null);
        nt ntVar = new nt(this);
        this.y = ntVar;
        ntVar.i1(1);
        this.y.k1(true);
        this.w.setLayoutManager(this.y);
        vz6 vz6Var = new vz6(this.w, this.y);
        this.H = vz6Var;
        vz6Var.h = new dg1(this);
        vz6Var.i = this.P0;
        this.b0.addView(this.w, g2i.c(-1.0f, -1));
        this.w.setOnScrollListener(new x(this));
        this.glassEngine.b(this.w);
        int i5 = this.l0;
        if (i5 != -1) {
            this.y.g1(i5, this.m0);
            this.l0 = -1;
        }
        kz1 kz1Var = new kz1(context);
        this.a0 = kz1Var;
        kz1Var.setup(this.b);
        this.a0.setFadeZoneTop(pm.M(2.0f) + a.getCurrentActionBarHeight() + pm.m);
        this.a0.setFadeHeightTop(pm.M(60.0f));
        this.a0.setFadeZoneBottom(pm.M(7.0f) + pm.M(44.0f) + pm.M(9.0f) + pm.n);
        this.a0.setFadeHeightBottom(pm.M(60.0f));
        this.b0.addView(this.a0, g2i.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.n = frameLayout2;
        frameLayout2.setVisibility(4);
        this.b0.addView(this.n, g2i.e(-1, -1, 51));
        View view = new View(context);
        this.r = view;
        view.setBackground(ave.f0(pm.M(18.0f), this.r, this.b0, null));
        this.n.addView(this.r, g2i.e(36, 36, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.s = radialProgressView;
        radialProgressView.setSize(pm.M(28.0f));
        this.s.setProgressColor(ave.v0(null, i2, false));
        this.n.addView(this.s, g2i.e(32, 32, 17));
        wl1 wl1Var = new wl1(context);
        this.Q = wl1Var;
        wl1Var.setAlpha(0.0f);
        this.Q.setImportantForAccessibility(2);
        this.b0.addView(this.Q, g2i.d(-2, -2.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        this.b0.addView(this.actionBar);
        wue wueVar = this.resourceProvider;
        dv1 dv1Var = new dv1(context, wueVar, u3h.b(wueVar), en0Var);
        this.K = dv1Var;
        dv1Var.setTotalVisibilityFactor(1.0f);
        this.K.setTranslationY(-pm.n);
        this.K.c(4, true, false);
        dv1 dv1Var2 = this.K;
        cn0 c = dv1Var2.n.c(dv1Var2, null, false);
        c.q(dv1Var2.r);
        qp8.s(c, pm.M(22.0f), 6.0f);
        dv1Var2.w = c;
        this.b0.addView(this.K, g2i.d(-1, 56.0f, 80, 54.0f, 0.0f, 0.0f, 3.0f));
        TextView textView = new TextView(context);
        this.J = textView;
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final vg1 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                vg1 vg1Var = this.b;
                switch (b) {
                    case 0:
                        if (vg1Var.getParentActivity() != null) {
                            mb mbVar = new mb(vg1Var, vg1Var.z0, vg1Var.B0, vg1Var.f.megagroup);
                            mbVar.V0(vg1Var.y0);
                            mbVar.a2 = new dg1(vg1Var);
                            vg1Var.showDialog(mbVar);
                            return;
                        }
                        return;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vg1Var.getParentActivity());
                        boolean z = vg1Var.f.megagroup;
                        bf bfVar = alertDialog$Builder.a;
                        if (z) {
                            bfVar.X = pm.X2(rf6.M0(2131750900, null));
                        } else {
                            bfVar.X = pm.X2(rf6.M0(2131750899, null));
                        }
                        alertDialog$Builder.j(rf6.M0(2131747363, null), null);
                        bfVar.V = rf6.M0(2131750898, null);
                        vg1Var.showDialog(bfVar);
                        return;
                    default:
                        if (vg1Var.getParentActivity() != null) {
                            pm.x1(vg1Var.R.getSearchField());
                            vg1Var.showDialog((sy0) sk.o(vg1Var.getParentActivity(), new bg1(vg1Var, (byte) 0), null).b);
                            return;
                        }
                        return;
                }
            }
        });
        this.J.setTextSize(1, 15.0f);
        this.J.setTypeface(pm.o());
        bwe.X(this.J, ave.mf, null);
        this.J.setText(rf6.M0(2131745512, null));
        this.J.setPadding(pm.M(24.0f), 0, pm.M(24.0f), 0);
        this.K.getContainer().addView(this.J, g2i.e(-2, -2, 17));
        this.K.f.add(this.J);
        this.K.d(false);
        this.K.b[4] = new View.OnClickListener(this) {
            public final vg1 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                vg1 vg1Var = this.b;
                switch (b) {
                    case 0:
                        if (vg1Var.getParentActivity() != null) {
                            mb mbVar = new mb(vg1Var, vg1Var.z0, vg1Var.B0, vg1Var.f.megagroup);
                            mbVar.V0(vg1Var.y0);
                            mbVar.a2 = new dg1(vg1Var);
                            vg1Var.showDialog(mbVar);
                            return;
                        }
                        return;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vg1Var.getParentActivity());
                        boolean z = vg1Var.f.megagroup;
                        bf bfVar = alertDialog$Builder.a;
                        if (z) {
                            bfVar.X = pm.X2(rf6.M0(2131750900, null));
                        } else {
                            bfVar.X = pm.X2(rf6.M0(2131750899, null));
                        }
                        alertDialog$Builder.j(rf6.M0(2131747363, null), null);
                        bfVar.V = rf6.M0(2131750898, null);
                        vg1Var.showDialog(bfVar);
                        return;
                    default:
                        if (vg1Var.getParentActivity() != null) {
                            pm.x1(vg1Var.R.getSearchField());
                            vg1Var.showDialog((sy0) sk.o(vg1Var.getParentActivity(), new bg1(vg1Var, (byte) 0), null).b);
                            return;
                        }
                        return;
                }
            }
        };
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.e0 = frameLayout3;
        frameLayout3.setWillNotDraw(false);
        this.e0.setVisibility(4);
        this.e0.setFocusable(true);
        this.e0.setFocusableInTouchMode(true);
        this.e0.setClickable(true);
        this.e0.setPadding(0, pm.M(3.0f), 0, 0);
        this.b0.addView(this.e0, g2i.e(-1, 51, 80));
        ImageView imageView2 = new ImageView(context);
        this.f0 = imageView2;
        imageView2.setScaleType(scaleType);
        this.f0.setImageResource(2131232091);
        bwe.s(this.f0, ave.jf, null, PorterDuff.Mode.MULTIPLY);
        this.e0.addView(this.f0, g2i.e(48, 48, 53));
        this.f0.setOnClickListener(new View.OnClickListener(this) {
            public final vg1 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                vg1 vg1Var = this.b;
                switch (b) {
                    case 0:
                        if (vg1Var.getParentActivity() != null) {
                            mb mbVar = new mb(vg1Var, vg1Var.z0, vg1Var.B0, vg1Var.f.megagroup);
                            mbVar.V0(vg1Var.y0);
                            mbVar.a2 = new dg1(vg1Var);
                            vg1Var.showDialog(mbVar);
                            return;
                        }
                        return;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vg1Var.getParentActivity());
                        boolean z = vg1Var.f.megagroup;
                        bf bfVar = alertDialog$Builder.a;
                        if (z) {
                            bfVar.X = pm.X2(rf6.M0(2131750900, null));
                        } else {
                            bfVar.X = pm.X2(rf6.M0(2131750899, null));
                        }
                        alertDialog$Builder.j(rf6.M0(2131747363, null), null);
                        bfVar.V = rf6.M0(2131750898, null);
                        vg1Var.showDialog(bfVar);
                        return;
                    default:
                        if (vg1Var.getParentActivity() != null) {
                            pm.x1(vg1Var.R.getSearchField());
                            vg1Var.showDialog((sy0) sk.o(vg1Var.getParentActivity(), new bg1(vg1Var, (byte) 0), null).b);
                            return;
                        }
                        return;
                }
            }
        });
        kpa kpaVar = new kpa(context);
        this.g0 = kpaVar;
        bwe.W(kpaVar, ave.kf, null);
        this.g0.setTextSize(15);
        this.g0.setTypeface(pm.o());
        this.e0.addView(this.g0, g2i.d(-1, -2.0f, 19, 108.0f, 0.0f, 0.0f, 0.0f));
        this.I.D(true);
        if (this.w0 && this.s0.isEmpty()) {
            pm.Y3(this.n, true, 0.3f, true, true);
            this.w.setEmptyView(null);
        } else {
            pm.Y3(this.n, false, 0.3f, true, true);
            this.w.setEmptyView(this.L);
        }
        pv pvVar5 = this.w;
        pvVar5.a2 = true;
        pvVar5.b2 = true;
        UndoView undoView = new UndoView(context);
        this.x = undoView;
        undoView.setAdditionalTranslationY(pm.M(51.0f));
        this.b0.addView(this.x, g2i.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        o1();
        return this.fragmentView;
    }

    public final void d1(fhd fhdVar) {
        fac facVar;
        ihc ihcVar;
        z77 z77Var;
        int i = 0;
        this.H0.N = false;
        i1(false);
        gg7.w1(this.currentAccount).o4(fhdVar.users, false);
        gg7.w1(this.currentAccount).h4(fhdVar.chats, false);
        ArrayList arrayList = this.s0;
        boolean z = false;
        for (int i2 = 0; i2 < fhdVar.events.size(); i2++) {
            snb snbVar = fhdVar.events.get(i2);
            long j = snbVar.id;
            bm6 bm6Var = this.p0;
            if (bm6Var.h(j) < 0) {
                tnb tnbVar = snbVar.action;
                if (tnbVar instanceof dpb) {
                    dpb dpbVar = (dpb) tnbVar;
                    if ((dpbVar.prev_participant instanceof TLRPC.TL_channelParticipantCreator) && !(dpbVar.new_participant instanceof TLRPC.TL_channelParticipantCreator)) {
                    }
                }
                this.S = Math.min(this.S, snbVar.id);
                z77 z77Var2 = new z77(this.currentAccount, snbVar, arrayList, this.r0, this.f, this.X, false);
                if (z77Var2.U != na2.y) {
                    bm6Var.k(snbVar.id, z77Var2);
                }
                z = true;
            }
        }
        arrayList.size();
        ArrayList arrayList2 = new ArrayList();
        for (int size = arrayList.size(); size < arrayList.size(); size++) {
            z77 z77Var3 = (z77) arrayList.get(size);
            if (z77Var3 != null && z77Var3.U != na2.a && z77Var3.Q1() >= 0) {
                this.q0.k(z77Var3.Q1(), z77Var3);
            }
            if (z77Var3 != null && (facVar = z77Var3.k) != null && (ihcVar = facVar.reply_to) != null) {
                if (ihcVar.reply_to_peer_id == null) {
                    int i3 = 0;
                    while (true) {
                        if (i3 < arrayList.size()) {
                            if (size != i3) {
                                z77Var = (z77) arrayList.get(i3);
                                if (z77Var.U != na2.b && z77Var.Q1() == ihcVar.reply_to_msg_id) {
                                    break;
                                }
                            }
                            i3++;
                        } else {
                            z77Var = null;
                            break;
                        }
                    }
                    if (z77Var != null) {
                        z77Var3.C = z77Var;
                    }
                }
                arrayList2.add(z77Var3);
            }
        }
        if (!arrayList2.isEmpty()) {
            cw6.e0(this.currentAccount).a1(arrayList2, -this.f.id, 0, 0L, new gg1(this, (byte) 0), getClassGuid(), null);
        }
        W0();
        this.w0 = false;
        if (!z) {
            this.v0 = true;
        }
        pm.Y3(this.n, false, 0.3f, true, true);
        this.w.setEmptyView(this.L);
        tg1 tg1Var = this.I;
        if (tg1Var != null) {
            tg1Var.f();
        }
        t7 t7Var = this.R;
        if (t7Var != null) {
            if (this.t0.isEmpty() && TextUtils.isEmpty(this.A0)) {
                i = 8;
            }
            t7Var.setVisibility(i);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        hc2 hc2Var;
        z77 messageObject;
        hc2 hc2Var2;
        z77 messageObject2;
        hc2 hc2Var3;
        z77 messageObject3;
        boolean z;
        if (i == ws7.r4) {
            pv pvVar = this.w;
            if (pvVar != null) {
                pvVar.n1();
                return;
            }
            return;
        }
        if (i == ws7.j2) {
            if (((z77) objArr[0]).u4()) {
                MediaController.x().o0(V0(true), this.i0, this.h0, true);
                int childCount = this.w.getChildCount();
                int i3 = 0;
                while (true) {
                    if (i3 < childCount) {
                        View childAt = this.w.getChildAt(i3);
                        if (childAt instanceof hc2) {
                            hc2 hc2Var4 = (hc2) childAt;
                            z77 messageObject4 = hc2Var4.getMessageObject();
                            if (this.h0 != null && messageObject4.u4() && MediaController.x().H(messageObject4)) {
                                ImageReceiver photoImage = hc2Var4.getPhotoImage();
                                this.h0.setTranslationX(photoImage.O0);
                                this.h0.setTranslationY(hc2Var4.getTop() + this.fragmentView.getPaddingTop() + photoImage.P0);
                                this.fragmentView.invalidate();
                                this.h0.invalidate();
                                z = true;
                                break;
                            }
                        }
                        i3++;
                    } else {
                        z = false;
                        break;
                    }
                }
                if (this.h0 != null) {
                    z77 z77Var = MediaController.x().y0;
                    if (!z) {
                        this.h0.setTranslationY((-pm.u) - 100);
                        this.fragmentView.invalidate();
                        if (z77Var != null && z77Var.u4() && (this.Z || MediaController.x().L0 != null)) {
                            MediaController.x().i0(false);
                        }
                    } else {
                        MediaController.x().i0(true);
                    }
                }
            }
            pv pvVar2 = this.w;
            if (pvVar2 != null) {
                int childCount2 = pvVar2.getChildCount();
                for (int i4 = 0; i4 < childCount2; i4++) {
                    View childAt2 = this.w.getChildAt(i4);
                    if ((childAt2 instanceof hc2) && (messageObject3 = (hc2Var3 = (hc2) childAt2).getMessageObject()) != null) {
                        if (!z77.f5(messageObject3.k) && !messageObject3.W3()) {
                            if (messageObject3.u4()) {
                                hc2Var3.o0(null, false);
                                if (!MediaController.x().H(messageObject3) && messageObject3.b0 != 0.0f) {
                                    messageObject3.V5();
                                    hc2Var3.invalidate();
                                }
                            }
                        } else {
                            hc2Var3.m4(false, true, false);
                        }
                    }
                }
            }
        } else if (i != ws7.h2 && i != ws7.i2) {
            if (i == ws7.g2) {
                Integer num = (Integer) objArr[0];
                pv pvVar3 = this.w;
                if (pvVar3 != null) {
                    int childCount3 = pvVar3.getChildCount();
                    for (int i5 = 0; i5 < childCount3; i5++) {
                        View childAt3 = this.w.getChildAt(i5);
                        if ((childAt3 instanceof hc2) && (messageObject2 = (hc2Var2 = (hc2) childAt3).getMessageObject()) != null && messageObject2.j1() == num.intValue()) {
                            z77 z77Var2 = MediaController.x().y0;
                            if (z77Var2 != null) {
                                messageObject2.b0 = z77Var2.b0;
                                messageObject2.i0 = z77Var2.i0;
                                messageObject2.j0 = z77Var2.j0;
                                hc2Var2.s4();
                                return;
                            }
                            return;
                        }
                    }
                }
            } else if (i == ws7.I4 && this.fragmentView != null) {
                this.b0.O(ave.q0());
                this.r.invalidate();
                ac acVar = this.P;
                if (acVar != null) {
                    acVar.invalidate();
                }
                this.w.n1();
            }
        } else {
            pv pvVar4 = this.w;
            if (pvVar4 != null) {
                int childCount4 = pvVar4.getChildCount();
                for (int i6 = 0; i6 < childCount4; i6++) {
                    View childAt4 = this.w.getChildAt(i6);
                    if ((childAt4 instanceof hc2) && (messageObject = (hc2Var = (hc2) childAt4).getMessageObject()) != null) {
                        if (!z77.f5(messageObject.k) && !messageObject.W3()) {
                            if (messageObject.u4() && !MediaController.x().H(messageObject)) {
                                hc2Var.o0(null, true);
                            }
                        } else {
                            hc2Var.m4(false, true, false);
                        }
                    }
                }
            }
        }
    }

    @Override
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    public final void e1(fhd fhdVar) {
        snb snbVar;
        this.x0 = false;
        this.H0.N = false;
        i1(false);
        gg7.w1(this.currentAccount).o4(fhdVar.users, false);
        gg7.w1(this.currentAccount).h4(fhdVar.chats, false);
        ArrayList arrayList = new ArrayList();
        HashMap hashMap = new HashMap();
        boolean z = false;
        for (int i = 0; i < fhdVar.events.size(); i++) {
            snb snbVar2 = fhdVar.events.get(i);
            long j = snbVar2.id;
            bm6 bm6Var = this.p0;
            if (bm6Var.h(j) < 0) {
                tnb tnbVar = snbVar2.action;
                if (tnbVar instanceof dpb) {
                    dpb dpbVar = (dpb) tnbVar;
                    if ((dpbVar.prev_participant instanceof TLRPC.TL_channelParticipantCreator) && !(dpbVar.new_participant instanceof TLRPC.TL_channelParticipantCreator)) {
                    }
                }
                this.S = Math.min(this.S, snbVar2.id);
                z77 z77Var = new z77(this.currentAccount, snbVar2, arrayList, hashMap, this.f, this.X, false);
                if (z77Var.U != na2.y && (((snbVar = z77Var.L1) == null || !(snbVar.action instanceof nob)) && !bm6Var.d(snbVar2.id))) {
                    this.s0.add(0, z77Var);
                    bm6Var.k(snbVar2.id, z77Var);
                    z = true;
                }
            }
        }
        if (this.I != null && z) {
            W0();
            this.I.f();
        }
    }

    public final void f1(boolean z) {
        tg1 tg1Var;
        if (!this.w0) {
            ArrayList arrayList = this.s0;
            if (z) {
                this.S = Long.MAX_VALUE;
                FrameLayout frameLayout = this.n;
                if (frameLayout != null) {
                    pm.Y3(frameLayout, true, 0.3f, true, true);
                    this.L.setVisibility(4);
                    this.w.setEmptyView(null);
                }
                this.p0.b();
                arrayList.clear();
                this.r0.clear();
                W0();
            }
            this.w0 = true;
            o2e o2eVar = new o2e();
            o2eVar.channel = gg7.k1(this.f);
            o2eVar.q = this.A0;
            o2eVar.limit = 50;
            if (!z && !arrayList.isEmpty()) {
                o2eVar.max_id = this.S;
            } else {
                o2eVar.max_id = 0L;
            }
            o2eVar.min_id = 0L;
            wpb wpbVar = this.z0;
            if (wpbVar != null) {
                o2eVar.events_filter = wpbVar;
            }
            if (this.B0 != null) {
                o2eVar.flags |= 2;
                for (int i = 0; i < this.B0.m(); i++) {
                    o2eVar.admins.add(gg7.w1(this.currentAccount).u1((s8d) this.B0.n(i)));
                }
            }
            o1();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(o2eVar, new cg1(this, (byte) 3));
            if (z && (tg1Var = this.I) != null) {
                tg1Var.f();
            }
        }
    }

    public final void g1() {
        if (this.w != null && !this.s0.isEmpty()) {
            this.y.g1(this.t0.size() - 1, (-100000) - this.w.getPaddingTop());
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new dwe(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.ye));
        arrayList.add(new dwe(this.actionBar, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.A8));
        arrayList.add(new dwe(this.actionBar, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.y8));
        arrayList.add(new dwe(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.z8));
        arrayList.add(new dwe(this.M.getTitleTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.u8));
        arrayList.add(new dwe(this.w, 0, new Class[]{hc2.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.Mb));
        arrayList.add(new dwe(this.w, 0, new Class[]{hc2.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.Hd));
        arrayList.add(new dwe(this.w, 0, new Class[]{hc2.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.Nb));
        arrayList.add(new dwe(this.w, 0, new Class[]{hc2.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.Pd));
        arrayList.add(new dwe(this.w, 0, new Class[]{hc2.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.Tb));
        arrayList.add(new dwe(this.w, 0, new Class[]{hc2.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.Qd));
        arrayList.add(new dwe(this.w, 0, new Class[]{hc2.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.Ub));
        arrayList.add(new dwe(this.w, 0, new Class[]{hc2.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.hc));
        arrayList.add(new dwe(this.w, 0, new Class[]{hc2.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.jc));
        arrayList.add(new dwe(this.w, 0, new Class[]{hc2.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.ic));
        arrayList.add(new dwe(this.w, 0, new Class[]{hc2.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.af));
        arrayList.add(new dwe(this.w, 131072, new Class[]{if2.class}, new String[]{"backgroundLayout"}, (Drawable[]) null, (cwe) null, ave.rf));
        View view = this.r;
        int i = ave.Wc;
        arrayList.add(new dwe(view, 536870912, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i));
        arrayList.add(new dwe(this.P, 536870912, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i));
        return arrayList;
    }

    public final void h1() {
        if (this.x0) {
            return;
        }
        this.x0 = true;
        o2e o2eVar = new o2e();
        o2eVar.channel = gg7.k1(this.f);
        o2eVar.q = this.A0;
        o2eVar.limit = 10;
        o2eVar.max_id = 0L;
        o2eVar.min_id = 0L;
        wpb wpbVar = this.z0;
        if (wpbVar != null) {
            o2eVar.events_filter = wpbVar;
        }
        if (this.B0 != null) {
            o2eVar.flags |= 2;
            for (int i = 0; i < this.B0.m(); i++) {
                o2eVar.admins.add(gg7.w1(this.currentAccount).u1((s8d) this.B0.n(i)));
            }
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(o2eVar, new cg1(this, (byte) 0));
    }

    public final void i1(boolean z) {
        int i;
        long j;
        pv pvVar = this.w;
        if (pvVar != null && this.y != null && pvVar.getChildCount() > 0) {
            if (z) {
                i = Integer.MAX_VALUE;
            } else {
                i = Integer.MIN_VALUE;
            }
            hc2 hc2Var = null;
            int i2 = -1;
            for (int i3 = 0; i3 < this.w.getChildCount(); i3++) {
                View childAt = this.w.getChildAt(i3);
                this.w.getClass();
                int U = RecyclerView.U(childAt);
                if (U >= 0) {
                    int top = childAt.getTop();
                    if (z) {
                        if (top >= i) {
                        }
                        i = childAt.getTop();
                        hc2Var = childAt;
                        i2 = U;
                    } else {
                        if (top <= i) {
                        }
                        i = childAt.getTop();
                        hc2Var = childAt;
                        i2 = U;
                    }
                }
            }
            if (hc2Var != null) {
                if (hc2Var instanceof hc2) {
                    j = hc2Var.getMessageObject().T;
                } else if (hc2Var instanceof wl1) {
                    j = hc2Var.getMessageObject().T;
                } else {
                    j = 0;
                }
                this.Q0 = j;
                this.R0 = i2;
                this.S0 = (this.w.getMeasuredHeight() - hc2Var.getBottom()) - this.w.getPaddingBottom();
            }
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final int j1(z77 z77Var) {
        hc2 hc2Var = this.N0;
        if (hc2Var != null) {
            hc2Var.we = 0;
            hc2Var.xe = null;
        }
        return 0;
    }

    public final void k1(defpackage.z77 r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vg1.k1(z77):void");
    }

    public final void m1(smd smdVar, HashMap hashMap) {
        gg7 messagesController = getMessagesController();
        iqb iqbVar = this.f;
        lqb P0 = messagesController.P0(iqbVar.id);
        qw5 qw5Var = new qw5(this.b0.getContext(), smdVar.invite, P0, hashMap, this, P0.id, false, gd2.T(iqbVar));
        qw5Var.c2 = new jt2(this, (byte) 17);
        qw5Var.show();
    }

    public final void o1() {
        if (this.P == null) {
            return;
        }
        if (!TextUtils.isEmpty(this.A0)) {
            this.O.setVisibility(8);
            this.P.setPadding(pm.M(8.0f), pm.M(3.0f), pm.M(8.0f), pm.M(3.0f));
            this.P.setText(pm.X2(rf6.M0(2131747737, null)));
        } else if (this.B0 == null && this.z0 == null) {
            this.O.setVisibility(0);
            this.P.setPadding(pm.M(16.0f), pm.M(16.0f), pm.M(16.0f), pm.M(16.0f));
            boolean z = this.f.megagroup;
            ac acVar = this.P;
            if (z) {
                SpannableStringBuilder X2 = pm.X2(rf6.M0(2131750935, null));
                n1(X2);
                acVar.setText(X2);
                return;
            }
            SpannableStringBuilder X22 = pm.X2(rf6.M0(2131750934, null));
            n1(X22);
            acVar.setText(X22);
        } else {
            this.O.setVisibility(8);
            this.P.setPadding(pm.M(8.0f), pm.M(3.0f), pm.M(8.0f), pm.M(3.0f));
            this.P.setText(pm.X2(rf6.M0(2131747736, null)));
        }
    }

    @Override
    public final void onBecomeFullyHidden() {
        UndoView undoView = this.x;
        if (undoView != null) {
            undoView.d(true, 0);
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        Dialog dialog = this.visibleDialog;
        if (dialog instanceof DatePickerDialog) {
            dialog.dismiss();
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        ws7.e().b(this, ws7.r4);
        ws7.f(this.currentAccount).b(this, ws7.j2);
        ws7.f(this.currentAccount).b(this, ws7.i2);
        ws7.f(this.currentAccount).b(this, ws7.h2);
        ws7.f(this.currentAccount).b(this, ws7.g2);
        ws7.e().b(this, ws7.I4);
        f1(true);
        ?? tLMethod = new TLMethod();
        tLMethod.channel = gg7.k1(this.f);
        tLMethod.filter = new dqb((byte) 0);
        tLMethod.offset = 0;
        tLMethod.limit = 200;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new cg1(this, (byte) 4)), this.classGuid);
        setBulletinDelegate(new k00((byte) 3));
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ws7.e().n(this, ws7.r4);
        ws7.f(this.currentAccount).n(this, ws7.j2);
        ws7.f(this.currentAccount).n(this, ws7.i2);
        ws7.f(this.currentAccount).n(this, ws7.h2);
        ws7.f(this.currentAccount).n(this, ws7.g2);
        ws7.e().n(this, ws7.I4);
        this.C0.e();
    }

    @Override
    public final void onPause() {
        super.onPause();
        ng1 ng1Var = this.b0;
        if (ng1Var != null) {
            w4g w4gVar = ng1Var.w;
            if (w4gVar != null) {
                w4gVar.b(false);
            }
            ng1Var.J = true;
        }
        UndoView undoView = this.x;
        if (undoView != null) {
            undoView.d(true, 0);
        }
        this.n0 = true;
        this.o0 = true;
        gk4 gk4Var = gk4.h;
        if (gk4Var != null && gk4Var.b) {
            gk4 u = gk4.u();
            if (u.b) {
                int i = yd0.J;
                ((pd0) u.e).b(false);
            }
        }
    }

    @Override
    public final void onRemoveFromParent() {
        MediaController.x().o0(this.j0, null, null, false);
        super.onRemoveFromParent();
    }

    @Override
    public final void onResume() {
        super.onResume();
        System.currentTimeMillis();
        ng1 ng1Var = this.b0;
        if (ng1Var != null) {
            w4g w4gVar = ng1Var.w;
            if (w4gVar != null) {
                w4gVar.b(true);
            }
            ng1Var.J = false;
        }
        this.n0 = false;
        T0(false);
        if (this.o0) {
            this.o0 = false;
            tg1 tg1Var = this.I;
            if (tg1Var != null) {
                tg1Var.f();
            }
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            RadialProgressView radialProgressView = this.s;
            if (radialProgressView != null) {
                radialProgressView.setProgressColor(ave.v0(null, ave.Tc, false));
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            this.C0.e();
        }
    }

    @Override
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        if (z) {
            this.C0.d();
        }
    }

    public final void p1() {
        wl1 wl1Var;
        z77 messageObject;
        int i;
        pv pvVar = this.w;
        if (pvVar == null) {
            return;
        }
        int childCount = pvVar.getChildCount();
        int measuredHeight = this.w.getMeasuredHeight();
        int i2 = Integer.MAX_VALUE;
        boolean z = false;
        int i3 = Integer.MAX_VALUE;
        boolean z2 = false;
        hc2 hc2Var = null;
        View view = null;
        View view2 = null;
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = this.w.getChildAt(i4);
            if (childAt instanceof oc2) {
                oc2 oc2Var = (oc2) childAt;
                float y = (childAt.getY() + this.actionBar.getMeasuredHeight()) - this.b0.getBackgroundTranslationY();
                int backgroundSizeY = this.b0.getBackgroundSizeY();
                oc2Var.f = y;
                oc2Var.h = backgroundSizeY;
            } else if (childAt instanceof hc2) {
                hc2 hc2Var2 = (hc2) childAt;
                int top = hc2Var2.getTop();
                hc2Var2.getBottom();
                if (top >= 0) {
                    i = 0;
                } else {
                    i = -top;
                }
                int measuredHeight2 = hc2Var2.getMeasuredHeight();
                if (measuredHeight2 > measuredHeight) {
                    measuredHeight2 = i + measuredHeight;
                }
                hc2Var2.X3(i, measuredHeight2 - i, (this.b0.getHeightWithKeyboard() - pm.M(48.0f)) - this.w.getTop(), 0.0f, (childAt.getY() + this.actionBar.getMeasuredHeight()) - this.b0.getBackgroundTranslationY(), this.b0.getMeasuredWidth(), this.b0.getBackgroundSizeY(), 0, 0, 0);
                z77 messageObject2 = hc2Var2.getMessageObject();
                if (this.h0 != null && messageObject2.u4() && MediaController.x().H(messageObject2)) {
                    ImageReceiver photoImage = hc2Var2.getPhotoImage();
                    this.h0.setTranslationX(photoImage.O0);
                    this.h0.setTranslationY(this.fragmentView.getPaddingTop() + top + photoImage.P0);
                    this.fragmentView.invalidate();
                    this.h0.invalidate();
                    z2 = true;
                }
            } else if (childAt instanceof wl1) {
                wl1 wl1Var2 = (wl1) childAt;
                wl1Var2.f0((childAt.getY() + this.actionBar.getMeasuredHeight()) - this.b0.getBackgroundTranslationY(), this.b0.getBackgroundSizeY());
                if (wl1Var2.U()) {
                    wl1Var2.invalidate();
                }
            }
            if (childAt.getBottom() > this.w.getPaddingTop()) {
                int bottom = childAt.getBottom();
                if (bottom < i2) {
                    if ((childAt instanceof hc2) || (childAt instanceof wl1)) {
                        hc2Var = childAt;
                    }
                    i2 = bottom;
                    view2 = childAt;
                }
                og1 og1Var = this.H0;
                if ((og1Var == null || (!og1Var.a0(childAt) && !this.H0.Z(childAt))) && (childAt instanceof wl1) && ((wl1) childAt).getMessageObject().l0) {
                    if (childAt.getAlpha() != 1.0f) {
                        childAt.setAlpha(1.0f);
                    }
                    if (bottom < i3) {
                        i3 = bottom;
                        view = childAt;
                    }
                }
            }
        }
        ke keVar = this.h0;
        if (keVar != null) {
            if (!z2) {
                keVar.setTranslationY((-pm.u) - 100);
                this.fragmentView.invalidate();
                z77 z77Var = MediaController.x().y0;
                if (z77Var != null && z77Var.u4() && this.Z) {
                    MediaController.x().i0(false);
                }
            } else {
                MediaController.x().i0(true);
            }
        }
        if (hc2Var != null) {
            if (hc2Var instanceof hc2) {
                messageObject = hc2Var.getMessageObject();
            } else {
                messageObject = ((wl1) hc2Var).getMessageObject();
            }
            this.Q.b0(messageObject.k.date, false, true);
        }
        this.T = false;
        if (!(view2 instanceof hc2) && !(view2 instanceof wl1)) {
            z = true;
        }
        this.U = z;
        if (view != null) {
            if (view.getTop() <= this.w.getPaddingTop() && !this.U) {
                if (view.getAlpha() != 0.0f) {
                    view.setAlpha(0.0f);
                }
                AnimatorSet animatorSet = this.V;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    this.V = null;
                }
                if (this.Q.getTag() == null) {
                    this.Q.setTag(1);
                }
                if (this.Q.getAlpha() != 1.0f) {
                    this.Q.setAlpha(1.0f);
                }
                this.T = true;
            } else {
                if (view.getAlpha() != 1.0f) {
                    view.setAlpha(1.0f);
                }
                Y0(!this.U);
            }
            int bottom2 = view.getBottom() - this.w.getPaddingTop();
            if (bottom2 > this.Q.getMeasuredHeight() && bottom2 < (this.Q.getMeasuredHeight() << 1)) {
                this.Q.setTranslationY(((-wl1Var.getMeasuredHeight()) << 1) + bottom2);
                return;
            }
            this.Q.setTranslationY(0.0f);
            return;
        }
        Y0(true);
        this.Q.setTranslationY(0.0f);
    }

    public final void q1() {
        boolean z;
        pv pvVar = this.w;
        if (pvVar != null) {
            int childCount = pvVar.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.w.getChildAt(i);
                boolean z2 = true;
                if (childAt instanceof hc2) {
                    hc2 hc2Var = (hc2) childAt;
                    z77 messageObject = hc2Var.getMessageObject();
                    if (messageObject != null) {
                        if (!this.actionBar.D()) {
                            hc2Var.setDrawSelectionBackground(false);
                            hc2Var.B3(false, true);
                            hc2Var.D3(false, false, true);
                        }
                        if (this.L0 != Integer.MAX_VALUE && messageObject.Q1() == this.L0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        hc2Var.setHighlighted(z);
                        if (this.L0 != Integer.MAX_VALUE) {
                            gg1 gg1Var = this.M0;
                            if (gg1Var != null) {
                                pm.r(gg1Var);
                            }
                            gg1 gg1Var2 = new gg1(this, (byte) 1);
                            this.M0 = gg1Var2;
                            pm.i3(gg1Var2, 1000L);
                        }
                        if (!TextUtils.isEmpty(this.A0)) {
                            hc2Var.K3(this.A0);
                        } else {
                            hc2Var.K3(null);
                        }
                        if (this.w.getScrollState() == 0) {
                            z2 = false;
                        }
                        hc2Var.setSpoilersSuppressed(z2);
                    }
                } else if (childAt instanceof wl1) {
                    wl1 wl1Var = (wl1) childAt;
                    wl1Var.setMessageObject(wl1Var.getMessageObject());
                    if (this.w.getScrollState() == 0) {
                        z2 = false;
                    }
                    wl1Var.setSpoilersSuppressed(z2);
                }
            }
        }
    }
}
