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
public final class jh1 extends e implements uv7 {
    public static int U0 = 10;
    public static final int[] V0 = {yv7.V, yv7.r, yv7.s, yv7.C, yv7.I0};
    public String A0;
    public xo6 B0;
    public final cp C0;
    public final HashMap D0;
    public HashMap E0;
    public boolean F0;
    public final ah1 G0;
    public m27 H;
    public ch1 H0;
    public hh1 I;
    public final ArrayList I0;
    public TextView J;
    public final xo6 J0;
    public fw1 K;
    public yg1 K0;
    public FrameLayout L;
    public int L0;
    public u92 M;
    public ug1 M0;
    public LinearLayout N;
    public od2 N0;
    public ImageView O;
    public int O0;
    public yb P;
    public final ih1 P0;
    public om1 Q;
    public long Q0;
    public r7 R;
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
    public final e75 a;
    public n02 a0;
    public final kn0 b;
    public bh1 b0;
    public final kn0 c;
    public xa7 c0;
    public final iu3 d;
    public TLRPC.ChannelParticipant d0;
    public final int e;
    public FrameLayout e0;
    public final tub f;
    public ImageView f0;
    public hua g0;
    public final ArrayList h;
    public ie h0;
    public ry i0;
    public TextureView j0;
    private Path k0;
    public int l0;
    public int m0;
    public FrameLayout n;
    public boolean n0;
    public boolean o0;
    public final xo6 p0;
    public final xo6 q0;
    public View r;
    public final HashMap r0;
    public RadialProgressView s;
    public final ArrayList s0;
    public final ArrayList t0;
    public final HashSet u0;
    public boolean v0;
    public ov w;
    public boolean w0;
    public UndoView x;
    public boolean x0;
    public lt y;
    public ArrayList y0;
    public hub z0;

    public jh1(tub tubVar) {
        super(null);
        int M;
        int M2;
        this.h = new ArrayList();
        this.X = new int[]{2};
        this.l0 = -1;
        this.m0 = 0;
        this.n0 = true;
        this.o0 = false;
        this.p0 = new xo6();
        this.q0 = new xo6();
        this.r0 = new HashMap();
        this.s0 = new ArrayList();
        this.t0 = new ArrayList();
        this.u0 = new HashSet();
        this.z0 = null;
        this.A0 = "";
        this.C0 = new cp(V0);
        this.D0 = new HashMap();
        this.G0 = new ah1(this);
        this.I0 = new ArrayList();
        this.J0 = new xo6();
        this.L0 = Integer.MAX_VALUE;
        this.P0 = new ih1(this);
        this.R0 = -1;
        this.T0 = new RectF();
        c65 c65Var = this.glassEngine;
        c65Var.a = new sg1(this);
        ?? obj = new Object();
        this.a = obj;
        kn0 kn0Var = new kn0(obj, obj, obj);
        this.b = kn0Var;
        kn0Var.j = c65Var;
        if (Build.VERSION.SDK_INT >= 31 && fna.f()) {
            iu3 iu3Var = new iu3(false);
            this.d = iu3Var;
            this.glassEngine.a(iu3Var);
            d75 d75Var = new d75(obj);
            d75Var.d = iu3Var;
            d75Var.e = -3;
            d75Var.f = obj;
            if (crh.e(262144)) {
                d75 d75Var2 = new d75(obj);
                d75Var2.d = iu3Var;
                d75Var2.e = -2;
                d75Var2.f = obj;
                kn0 kn0Var2 = new kn0(d75Var2, d75Var2, d75Var2);
                this.c = kn0Var2;
                kn0Var2.j = this.glassEngine;
                if (crh.e(262144)) {
                    M2 = nm.M(8.0f);
                } else {
                    M2 = nm.M(48.0f);
                }
                kn0Var2.d = M2;
                kn0Var2.e = M2;
                kn0Var2.k = true;
                this.e = 0;
            } else {
                kn0 kn0Var3 = new kn0(d75Var, d75Var, d75Var);
                this.c = kn0Var3;
                kn0Var3.j = this.glassEngine;
                if (crh.e(262144)) {
                    M = nm.M(8.0f);
                } else {
                    M = nm.M(48.0f);
                }
                kn0Var3.d = M;
                kn0Var3.e = M;
                this.e = nm.M(48.0f);
            }
        } else {
            this.d = null;
            this.e = 0;
            kn0 kn0Var4 = new kn0(obj, obj, obj);
            this.c = kn0Var4;
            kn0Var4.j = this.glassEngine;
        }
        this.f = tubVar;
    }

    public static a E0(jh1 jh1Var) {
        return jh1Var.actionBar;
    }

    public static a F0(jh1 jh1Var) {
        return jh1Var.actionBar;
    }

    public static a G0(jh1 jh1Var) {
        return jh1Var.actionBar;
    }

    public static t09 X0(CharSequence charSequence) {
        so2[] so2VarArr;
        if (charSequence instanceof Spannable) {
            for (so2 so2Var : (so2[]) ((Spannable) charSequence).getSpans(0, charSequence.length(), so2.class)) {
                if (so2Var != null) {
                    Drawable drawable = so2Var.c;
                    if (drawable instanceof t09) {
                        return (t09) drawable;
                    }
                }
            }
            return null;
        }
        return null;
    }

    public static int k0(jh1 jh1Var) {
        return jh1Var.currentAccount;
    }

    public static int l0(jh1 jh1Var) {
        return jh1Var.currentAccount;
    }

    public static void l1(int i, xa7 xa7Var) {
        if (xa7Var == null) {
            return;
        }
        if (i <= 0) {
            TLRPC.ReplyMarkup replyMarkup = xa7Var.k.reply_markup;
            if (replyMarkup instanceof TLRPC.TL_replyInlineMarkup) {
                ((TLRPC.TL_replyInlineMarkup) replyMarkup).rows.clear();
            }
            TLRPC.ReplyMarkup replyMarkup2 = xa7Var.k.reply_markup;
            if (replyMarkup2 instanceof TLRPC.TL_replyKeyboardMarkup) {
                ((TLRPC.TL_replyKeyboardMarkup) replyMarkup2).rows.clear();
            }
        } else {
            TLRPC.TL_replyInlineMarkup tL_replyInlineMarkup = new TLRPC.TL_replyInlineMarkup();
            xa7Var.k.reply_markup = tL_replyInlineMarkup;
            TL_keyboard.TL_keyboardInlineButtonRow tL_keyboardInlineButtonRow = new TL_keyboard.TL_keyboardInlineButtonRow();
            tL_replyInlineMarkup.rows.add(tL_keyboardInlineButtonRow);
            TL_keyboard.TL_keyboardInlineButton tL_keyboardInlineButton = new TL_keyboard.TL_keyboardInlineButton();
            tL_keyboardInlineButton.text = ki6.G(i, "EventLogExpandMore", new Object[0]);
            tL_keyboardInlineButtonRow.buttons.add(tL_keyboardInlineButton);
        }
        xa7Var.x5();
    }

    public static int m0(jh1 jh1Var) {
        return jh1Var.currentAccount;
    }

    public static int n0(jh1 jh1Var) {
        return jh1Var.classGuid;
    }

    public static CharSequence n1(SpannableStringBuilder spannableStringBuilder) {
        int t = nm.t(spannableStringBuilder, "\n\n");
        if (t >= 0 && Build.VERSION.SDK_INT >= 29) {
            aw1.p();
            spannableStringBuilder.setSpan(aw1.g(nm.M(8.0f)), t + 1, t + 2, 33);
        }
        return spannableStringBuilder;
    }

    public static int o0(jh1 jh1Var) {
        return jh1Var.currentAccount;
    }

    public static int p0(jh1 jh1Var) {
        return jh1Var.currentAccount;
    }

    public static int q0(jh1 jh1Var) {
        return jh1Var.currentAccount;
    }

    public static int r0(jh1 jh1Var) {
        return jh1Var.currentAccount;
    }

    public static int t0(jh1 jh1Var) {
        return jh1Var.currentAccount;
    }

    public static int u0(jh1 jh1Var) {
        return jh1Var.currentAccount;
    }

    public static int v0(jh1 jh1Var) {
        return jh1Var.currentAccount;
    }

    public static int w0(jh1 jh1Var) {
        return jh1Var.currentAccount;
    }

    public static int x0(jh1 jh1Var) {
        return jh1Var.classGuid;
    }

    public final xa7 Q0(long j, long j2, ArrayList arrayList, boolean z, boolean z2) {
        xa7 xa7Var;
        xa7 xa7Var2;
        String str;
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.t0;
            xa7Var = null;
            if (i < arrayList2.size()) {
                xa7Var2 = (xa7) arrayList2.get(i);
                if (xa7Var2 != null && xa7Var2.U == ub2.b && xa7Var2.J0 == j) {
                    break;
                }
                i++;
            } else {
                xa7Var2 = null;
                break;
            }
        }
        if (xa7Var2 == null) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.dialog_id = -this.f.id;
            tL_message.id = -1;
            try {
                tL_message.date = ((xa7) arrayList.get(0)).k.date;
            } catch (Exception e) {
                tg4.g(e, true);
            }
            xa7Var2 = new xa7(this.currentAccount, tL_message, false, false);
        }
        qzc b2 = getMessagesController().b2(Long.valueOf(j2));
        xa7Var2.U = ub2.b;
        if (z2 && arrayList.size() > 1) {
            xa7Var2.J0 = j;
        } else {
            xa7Var2.J0 = -1L;
        }
        String join = TextUtils.join(", ", Collection.EL.stream(arrayList).map(new v10((byte) 2)).distinct().map(new tg1(this, (byte) 0)).filter(new nf((byte) 2)).limit(4L).toArray());
        if (z2) {
            str = "EventLogDeletedMultipleMessagesToExpand";
        } else {
            str = "EventLogDeletedMultipleMessages";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(xa7.S5(ki6.G(arrayList.size(), str, join), "un1", b2));
        if (z2 && arrayList.size() > 1) {
            t09 X0 = X0(xa7Var2.v);
            int i2 = 2131750958;
            if (X0 == null) {
                if (z) {
                    i2 = 2131750959;
                }
                X0 = new t09(ki6.M0(i2, null));
                Typeface o = nm.o();
                uo uoVar = X0.a;
                uoVar.x(o);
                uoVar.w(nm.M(10.0f));
                if (X0.c != -1) {
                    X0.c = -1;
                    X0.invalidateSelf();
                }
                X0.a(503316480);
            } else {
                uo uoVar2 = X0.a;
                if (z) {
                    i2 = 2131750959;
                }
                uoVar2.t(ki6.M0(i2, null), false, true);
            }
            X0.setBounds(0, 0, X0.getIntrinsicWidth(), nm.M(17.33f));
            spannableStringBuilder.append((CharSequence) " S");
            spannableStringBuilder.setSpan(new so2(0, X0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        xa7Var2.v = spannableStringBuilder;
        if (arrayList.size() > 0) {
            xa7Var = (xa7) h50.g(1, arrayList);
        }
        if (xa7Var != null) {
            long j3 = xa7Var.T;
            xo6 xo6Var = this.J0;
            if (!xo6Var.d(j3)) {
                long j4 = xa7Var.T;
                int i3 = U0;
                U0 = i3 + 1;
                xo6Var.k(j4, Integer.valueOf(i3));
            }
            xa7Var2.m1 = ((Integer) xo6Var.f(xa7Var.T)).intValue();
        }
        return xa7Var2;
    }

    public final void R0(android.os.Bundle r6, long r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jh1.R0(android.os.Bundle, long):void");
    }

    public final void S0(xa7 xa7Var) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = ki6.M0(2131689472, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        alertDialog$Builder.j(ki6.M0(2131747396, null), null);
        if (xa7Var.D == 3) {
            zeVar.X = ki6.M0(2131747747, null);
        } else {
            zeVar.X = ki6.a0(null, null, 2131747774, xa7Var.I0().mime_type);
        }
        showDialog(zeVar);
    }

    public final void T0(boolean z) {
        int abs;
        lt ltVar = this.y;
        if (ltVar != null && !this.n0) {
            int K0 = ltVar.K0();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jh1.U0(android.view.View, float, float):boolean");
    }

    public final TextureView V0(boolean z) {
        if (this.parentLayout == null) {
            return null;
        }
        if (this.h0 == null) {
            ie ieVar = new ie((byte) 8, getParentActivity(), this);
            this.h0 = ieVar;
            ieVar.setOutlineProvider(new hk((byte) 2));
            this.h0.setClipToOutline(true);
            this.h0.setWillNotDraw(false);
            this.h0.setVisibility(4);
            ry ryVar = new ry(getParentActivity());
            this.i0 = ryVar;
            ryVar.setBackgroundColor(0);
            if (z) {
                this.h0.addView(this.i0, nqh.c(-1.0f, -1));
            }
            TextureView textureView = new TextureView(getParentActivity());
            this.j0 = textureView;
            textureView.setOpaque(false);
            this.i0.addView(this.j0, nqh.c(-1.0f, -1));
        }
        if (this.h0.getParent() == null) {
            bh1 bh1Var = this.b0;
            ie ieVar2 = this.h0;
            int i = nm.u;
            bh1Var.addView(ieVar2, 1, new FrameLayout.LayoutParams(i, i));
        }
        this.h0.setVisibility(4);
        this.i0.setDrawingReady(false);
        return this.j0;
    }

    public final void W0() {
        long j;
        xa7 xa7Var;
        long j2;
        ArrayList arrayList;
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        int i2;
        dsb dsbVar;
        dsb dsbVar2;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        this.I0.clear();
        int i3 = 0;
        while (true) {
            ArrayList arrayList4 = this.s0;
            if (i3 < arrayList4.size()) {
                xa7 xa7Var2 = (xa7) arrayList4.get(i3);
                if (xa7Var2 != null && (dsbVar2 = xa7Var2.L1) != null && (dsbVar2.action instanceof ysb)) {
                    j = dsbVar2.user_id;
                } else {
                    j = 0;
                }
                if (xa7Var2.m1 <= 0) {
                    int i4 = U0;
                    U0 = i4 + 1;
                    xa7Var2.m1 = i4;
                }
                int i5 = i3 + 1;
                if (i5 < arrayList4.size()) {
                    xa7Var = (xa7) arrayList4.get(i5);
                } else {
                    xa7Var = null;
                }
                if (xa7Var != null && (dsbVar = xa7Var.L1) != null && (dsbVar.action instanceof ysb)) {
                    j2 = dsbVar.user_id;
                } else {
                    j2 = 0;
                }
                if (j != 0) {
                    arrayList3.add(xa7Var2);
                } else {
                    arrayList2.add(xa7Var2);
                }
                if (j != j2 && !arrayList3.isEmpty()) {
                    TLRPC.ReplyMarkup replyMarkup = xa7Var2.k.reply_markup;
                    if ((replyMarkup instanceof TLRPC.TL_replyInlineMarkup) && !((TLRPC.TL_replyInlineMarkup) replyMarkup).rows.isEmpty()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    int size = arrayList2.size();
                    ArrayList arrayList5 = new ArrayList();
                    for (int size2 = arrayList3.size() - 1; size2 >= 0 && ((xa7) arrayList3.get(size2)).U == ub2.b; size2--) {
                        arrayList5.add((xa7) arrayList3.remove(size2));
                    }
                    if (!arrayList3.isEmpty()) {
                        xa7 xa7Var3 = (xa7) h50.g(1, arrayList3);
                        if (TextUtils.isEmpty(this.A0) && arrayList3.size() > 3) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        Long valueOf = Long.valueOf(xa7Var3.T);
                        HashSet hashSet = this.u0;
                        if (!hashSet.contains(valueOf) && z2) {
                            l1(arrayList3.size() - 1, xa7Var3);
                            arrayList2.add(xa7Var3);
                        } else {
                            for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                                l1(0, (xa7) arrayList3.get(i6));
                            }
                            arrayList2.addAll(arrayList3);
                        }
                        TLRPC.ReplyMarkup replyMarkup2 = xa7Var3.k.reply_markup;
                        if ((replyMarkup2 instanceof TLRPC.TL_replyInlineMarkup) && !((TLRPC.TL_replyInlineMarkup) replyMarkup2).rows.isEmpty()) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (z != z3) {
                            xa7Var3.M1 = true;
                            hh1 hh1Var = this.I;
                            if (z) {
                                i = arrayList3.size() - 1;
                            } else {
                                i = 0;
                            }
                            hh1Var.g(i + size);
                            hh1 hh1Var2 = this.I;
                            if (z) {
                                i2 = arrayList3.size() - 1;
                            } else {
                                i2 = 0;
                            }
                            hh1Var2.g(size + i2 + 1);
                        }
                        long j3 = xa7Var2.T;
                        arrayList = arrayList3;
                        arrayList2.add(Q0(j3, xa7Var2.L1.user_id, arrayList3, hashSet.contains(Long.valueOf(j3)), z2));
                    } else {
                        arrayList = arrayList3;
                    }
                    if (!arrayList5.isEmpty()) {
                        xa7 xa7Var4 = (xa7) h50.g(1, arrayList5);
                        arrayList2.addAll(arrayList5);
                        arrayList2.add(Q0(xa7Var4.T, xa7Var4.L1.user_id, arrayList5, true, false));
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
                    this.V.addListener(new sz0(this, (byte) 5));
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
        iu3 iu3Var;
        if (Build.VERSION.SDK_INT >= 31 && (iu3Var = this.d) != null) {
            if (esg.a(i, 4)) {
                m65 e = this.glassEngine.e();
                e.b(this.w.getY(), this.b0.getWidth(), this.w.getY() + this.w.getHeight());
                iu3Var.h(e);
            }
            bh1 bh1Var = this.b0;
            Objects.requireNonNull(bh1Var);
            iu3Var.e(new cd0(bh1Var, (byte) 3), this.b0.getWidth(), this.b0.getHeight());
        }
    }

    public final void a1(int r21, java.util.ArrayList r22, java.lang.Integer r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jh1.a1(int, java.util.ArrayList, java.lang.Integer):void");
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(aje.qj));
        hashSet.add(Integer.valueOf(aje.pj));
        hashSet.add(Integer.valueOf(aje.oj));
        hashSet.add(Integer.valueOf(aje.qf));
        hashSet.add(Integer.valueOf(aje.pf));
        hashSet.add(Integer.valueOf(aje.Ac));
        hashSet.add(Integer.valueOf(aje.bf));
        hashSet.add(Integer.valueOf(aje.Cc));
        hashSet.add(Integer.valueOf(aje.Bc));
        hashSet.add(Integer.valueOf(aje.df));
        hashSet.add(Integer.valueOf(aje.cf));
        hashSet.add(Integer.valueOf(aje.gd));
        hashSet.add(Integer.valueOf(aje.Ue));
        hashSet.add(Integer.valueOf(aje.fd));
        hashSet.add(Integer.valueOf(aje.Te));
        hashSet.add(Integer.valueOf(aje.Bb));
        hashSet.add(Integer.valueOf(aje.zc));
        hashSet.add(Integer.valueOf(aje.Ab));
        hashSet.add(Integer.valueOf(aje.yc));
        hashSet.add(Integer.valueOf(aje.Lb));
        hashSet.add(Integer.valueOf(aje.Fd));
        hashSet.add(Integer.valueOf(aje.ve));
        hashSet.add(Integer.valueOf(aje.wc));
        hashSet.add(Integer.valueOf(aje.ue));
        hashSet.add(Integer.valueOf(aje.vc));
        hashSet.add(Integer.valueOf(aje.te));
        hashSet.add(Integer.valueOf(aje.uc));
        hashSet.add(Integer.valueOf(aje.se));
        hashSet.add(Integer.valueOf(aje.tc));
        hashSet.add(Integer.valueOf(aje.re));
        hashSet.add(Integer.valueOf(aje.sc));
        hashSet.add(Integer.valueOf(aje.qe));
        hashSet.add(Integer.valueOf(aje.rc));
        hashSet.add(Integer.valueOf(aje.pe));
        hashSet.add(Integer.valueOf(aje.qc));
        hashSet.add(Integer.valueOf(aje.oe));
        hashSet.add(Integer.valueOf(aje.pc));
        hashSet.add(Integer.valueOf(aje.ne));
        hashSet.add(Integer.valueOf(aje.oc));
        hashSet.add(Integer.valueOf(aje.me));
        hashSet.add(Integer.valueOf(aje.nc));
        hashSet.add(Integer.valueOf(aje.le));
        hashSet.add(Integer.valueOf(aje.mc));
        hashSet.add(Integer.valueOf(aje.ke));
        hashSet.add(Integer.valueOf(aje.lc));
        hashSet.add(Integer.valueOf(aje.je));
        hashSet.add(Integer.valueOf(aje.kc));
        hashSet.add(Integer.valueOf(aje.ge));
        hashSet.add(Integer.valueOf(aje.ie));
        hashSet.add(Integer.valueOf(aje.he));
        hashSet.add(Integer.valueOf(aje.fe));
        hashSet.add(Integer.valueOf(aje.gc));
        hashSet.add(Integer.valueOf(aje.ee));
        hashSet.add(Integer.valueOf(aje.fc));
        hashSet.add(Integer.valueOf(aje.de));
        hashSet.add(Integer.valueOf(aje.ec));
        hashSet.add(Integer.valueOf(aje.ce));
        hashSet.add(Integer.valueOf(aje.Wb));
        hashSet.add(Integer.valueOf(aje.ae));
        hashSet.add(Integer.valueOf(aje.Yb));
        hashSet.add(Integer.valueOf(aje.Zd));
        hashSet.add(Integer.valueOf(aje.dc));
        hashSet.add(Integer.valueOf(aje.Yd));
        hashSet.add(Integer.valueOf(aje.Vd));
        hashSet.add(Integer.valueOf(aje.cc));
        hashSet.add(Integer.valueOf(aje.Ud));
        hashSet.add(Integer.valueOf(aje.bc));
        hashSet.add(Integer.valueOf(aje.Td));
        hashSet.add(Integer.valueOf(aje.Sd));
        hashSet.add(Integer.valueOf(aje.Sb));
        hashSet.add(Integer.valueOf(aje.Od));
        hashSet.add(Integer.valueOf(aje.Rb));
        hashSet.add(Integer.valueOf(aje.Nd));
        hashSet.add(Integer.valueOf(aje.Md));
        hashSet.add(Integer.valueOf(aje.Qb));
        hashSet.add(Integer.valueOf(aje.Ld));
        hashSet.add(Integer.valueOf(aje.Pb));
        hashSet.add(Integer.valueOf(aje.Kd));
        hashSet.add(Integer.valueOf(aje.Ob));
        hashSet.add(Integer.valueOf(aje.Jd));
        hashSet.add(Integer.valueOf(aje.Id));
        hashSet.add(Integer.valueOf(aje.Gd));
        hashSet.add(Integer.valueOf(aje.Cd));
        hashSet.add(Integer.valueOf(aje.Kb));
        hashSet.add(Integer.valueOf(aje.Bd));
        hashSet.add(Integer.valueOf(aje.Jb));
        hashSet.add(Integer.valueOf(aje.zd));
        hashSet.add(Integer.valueOf(aje.yd));
        hashSet.add(Integer.valueOf(aje.xd));
        hashSet.add(Integer.valueOf(aje.wd));
        hashSet.add(Integer.valueOf(aje.Ib));
        hashSet.add(Integer.valueOf(aje.vd));
        hashSet.add(Integer.valueOf(aje.ud));
        hashSet.add(Integer.valueOf(aje.td));
        hashSet.add(Integer.valueOf(aje.rd));
        hashSet.add(Integer.valueOf(aje.qd));
        hashSet.add(Integer.valueOf(aje.ka));
        hashSet.add(Integer.valueOf(aje.l7));
        hashSet.add(Integer.valueOf(aje.tb));
        hashSet.add(Integer.valueOf(aje.pd));
        hashSet.add(Integer.valueOf(aje.od));
        hashSet.add(Integer.valueOf(aje.Hb));
        hashSet.add(Integer.valueOf(aje.Gb));
        hashSet.add(Integer.valueOf(aje.nd));
        hashSet.add(Integer.valueOf(aje.md));
        hashSet.add(Integer.valueOf(aje.ld));
        hashSet.add(Integer.valueOf(aje.Fb));
        hashSet.add(Integer.valueOf(aje.Eb));
        hashSet.add(Integer.valueOf(aje.kd));
        hashSet.add(Integer.valueOf(aje.jd));
        hashSet.add(Integer.valueOf(aje.id));
        hashSet.add(Integer.valueOf(aje.Db));
        hashSet.add(Integer.valueOf(aje.Cb));
        hashSet.add(Integer.valueOf(aje.dd));
        hashSet.add(Integer.valueOf(aje.xb));
        hashSet.add(Integer.valueOf(aje.wb));
        hashSet.add(Integer.valueOf(aje.vb));
        hashSet.add(Integer.valueOf(aje.ub));
        hashSet.add(Integer.valueOf(aje.Sc));
        hashSet.add(Integer.valueOf(aje.Rc));
        hashSet.add(Integer.valueOf(aje.Qc));
        hashSet.add(Integer.valueOf(aje.Pc));
        hashSet.add(Integer.valueOf(aje.Xc));
        hashSet.add(Integer.valueOf(aje.Wc));
        hashSet.add(Integer.valueOf(aje.Vc));
        hashSet.add(Integer.valueOf(aje.Uc));
        hashSet.add(Integer.valueOf(aje.mb));
        hashSet.add(Integer.valueOf(aje.qb));
        hashSet.add(Integer.valueOf(aje.pb));
        hashSet.add(Integer.valueOf(aje.ob));
        hashSet.add(Integer.valueOf(aje.lb));
        hashSet.add(Integer.valueOf(aje.nb));
        hashSet.add(Integer.valueOf(aje.na));
        hashSet.add(Integer.valueOf(aje.Oc));
        hashSet.add(Integer.valueOf(aje.la));
        hashSet.add(Integer.valueOf(aje.i8));
        hashSet.add(Integer.valueOf(aje.h8));
        hashSet.add(Integer.valueOf(aje.g8));
        hashSet.add(Integer.valueOf(aje.f8));
        hashSet.add(Integer.valueOf(aje.e8));
        hashSet.add(Integer.valueOf(aje.d8));
        hashSet.add(Integer.valueOf(aje.c8));
        hashSet.add(Integer.valueOf(aje.O7));
        hashSet.add(Integer.valueOf(aje.N7));
        hashSet.add(Integer.valueOf(aje.M7));
        hashSet.add(Integer.valueOf(aje.L7));
        hashSet.add(Integer.valueOf(aje.K7));
        hashSet.add(Integer.valueOf(aje.J7));
        hashSet.add(Integer.valueOf(aje.I7));
        hashSet.add(Integer.valueOf(aje.D7));
        hashSet.add(Integer.valueOf(aje.n8));
        hashSet.add(Integer.valueOf(aje.v8));
        hashSet.add(Integer.valueOf(aje.p8));
        hashSet.add(Integer.valueOf(aje.m8));
    }

    public final void b1(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, View view, float f, float f2) {
        int i;
        boolean z;
        boolean z2;
        ArrayList arrayList4 = arrayList;
        if (!arrayList4.isEmpty() && getParentActivity() != null) {
            int i2 = 0;
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232595, 0, getResourceProvider(), getParentActivity());
            actionBarPopupWindow$ActionBarPopupWindowLayout.setMinimumWidth(nm.M(200.0f));
            Rect rect = new Rect();
            getParentActivity().getResources().getDrawable(2131232595).mutate().getPadding(rect);
            cke.h(aje.A8, getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                if (arrayList4.get(i3) == null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(new j8(getParentActivity(), getResourceProvider()), nqh.o(-1, 8));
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
                    a8 a8Var = new a8(0, getResourceProvider(), parentActivity, z, z2);
                    a8Var.setMinimumWidth(nm.M(200.0f));
                    a8Var.k((CharSequence) arrayList2.get(i3), ((Integer) arrayList3.get(i3)).intValue(), null);
                    if (((Integer) arrayList4.get(i3)).intValue() == 35) {
                        a8Var.d(getThemedColor(aje.k7), getThemedColor(aje.j7));
                    }
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
                    a8Var.setOnClickListener(new ah(this, i3, arrayList4, (Integer) arrayList4.get(i3), (byte) 1));
                }
                i3++;
                arrayList4 = arrayList;
            }
            xg1 xg1Var = new xg1(this, this.b0.getContext(), (byte) 0);
            xg1Var.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, nqh.u(-2.0f, -2.0f, 3, 0.0f, 0.0f, 0.0f, 0.0f));
            xg1Var.setPopupWindowLayout(actionBarPopupWindow$ActionBarPopupWindowLayout);
            yg1 yg1Var = new yg1(this, xg1Var);
            this.K0 = yg1Var;
            yg1Var.e = true;
            yg1Var.c = (short) 220;
            yg1Var.setOutsideTouchable(true);
            this.K0.setClippingEnabled(true);
            this.K0.setAnimationStyle(2131755192);
            this.K0.setFocusable(true);
            xg1Var.measure(View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), Integer.MIN_VALUE));
            this.K0.setInputMethodMode(2);
            this.K0.setSoftInputMode(48);
            this.K0.getContentView().setFocusableInTouchMode(true);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
            int left = (((view.getLeft() + ((int) f)) - xg1Var.getMeasuredWidth()) + rect.left) - nm.M(28.0f);
            if (left < nm.M(6.0f)) {
                left = nm.M(6.0f);
            } else if (left > (this.w.getMeasuredWidth() - nm.M(6.0f)) - xg1Var.getMeasuredWidth()) {
                left = (this.w.getMeasuredWidth() - nm.M(6.0f)) - xg1Var.getMeasuredWidth();
            }
            if (nm.S1()) {
                int[] iArr = new int[2];
                this.fragmentView.getLocationInWindow(iArr);
                left += iArr[0];
            }
            int height = this.b0.getHeight();
            int M = nm.M(48.0f) + xg1Var.getMeasuredHeight();
            int J = this.b0.J();
            if (J > nm.M(20.0f)) {
                height += J;
            }
            if (M < height) {
                i = (int) (this.w.getY() + view.getTop() + f2);
                if ((M - rect.top) - rect.bottom > nm.M(240.0f)) {
                    i += nm.M(240.0f) - M;
                }
                if (i < this.w.getY() + nm.M(24.0f)) {
                    i = (int) (this.w.getY() + nm.M(24.0f));
                } else {
                    int i4 = height - M;
                    if (i > i4 - nm.M(8.0f)) {
                        i = i4 - nm.M(8.0f);
                    }
                }
            } else {
                if (!this.inBubbleMode) {
                    i2 = nm.m;
                }
                i = i2;
            }
            xg1Var.setMaxHeight(height - i);
            this.K0.showAtLocation(this.w, 51, left, i);
            this.K0.b();
        }
    }

    public final void c1(TLObject tLObject, TLRPC.TL_error tL_error) {
        vub P0;
        if (tL_error == null) {
            m6d m6dVar = (m6d) tLObject;
            getMessagesController().q4(m6dVar.users, false);
            getMessagesController().j4(m6dVar.chats, false);
            this.y0 = m6dVar.participants;
            tub tubVar = this.f;
            if (tubVar != null && (P0 = getMessagesController().P0(tubVar.id)) != null && P0.antispam) {
                TLRPC.ChannelParticipant channelParticipant = new TLRPC.ChannelParticipant();
                channelParticipant.user_id = getMessagesController().R3;
                channelParticipant.peer = getMessagesController().C1(channelParticipant.user_id);
                long j = getMessagesController().R3;
                if (getMessagesController().b2(Long.valueOf(j)) == null) {
                    qbe qbeVar = new qbe();
                    ?? tLObject2 = new TLObject();
                    tLObject2.user_id = j;
                    qbeVar.id.add(tLObject2);
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(qbeVar, new rg1(this, (byte) 1));
                }
                this.y0.add(0, channelParticipant);
            }
            Dialog dialog = this.visibleDialog;
            if (dialog instanceof kb) {
                ((kb) dialog).V0(this.y0);
            }
        }
    }

    @Override
    public final View createView(Context context) {
        ArrayList arrayList = this.h;
        if (arrayList.isEmpty()) {
            for (int i = 0; i < 8; i++) {
                arrayList.add(new od2(context, this.currentAccount));
            }
        }
        this.Y = false;
        this.hasOwnBackground = true;
        aje.H(context, false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setCastShadows(false);
        this.actionBar.setBackground(null);
        this.actionBar.setOccupyStatusBar(!nm.S1());
        this.actionBar.setBackButtonDrawable(new ff0(false));
        this.actionBar.setActionBarMenuOnItemClick(new s8(this, (byte) 21));
        u92 u92Var = new u92(context, null, false, null);
        this.M = u92Var;
        pt1 pt1Var = u92Var.h;
        if (pt1Var != null) {
            pt1Var.setTextSizePx(nm.M(17.5f));
        }
        pt1 pt1Var2 = u92Var.r;
        if (pt1Var2 != null) {
            pt1Var2.setTextSizePx(nm.M(13.5f));
        }
        u92Var.p0 = true;
        this.M.setOccupyStatusBar(!nm.S1());
        this.actionBar.addView(this.M, 0, nqh.d(-2, -1.0f, 51, 54.0f, 0.0f, 52.0f, 0.0f));
        r7 a = this.actionBar.y().a(0, 2131232517);
        a.N();
        a.L = new s30(this, (byte) 1);
        this.R = a;
        a.setSearchFieldHint(ki6.M0(2131745398, null));
        this.R.setSearchPaddingStart(7);
        this.M.setEnabled(false);
        u92 u92Var2 = this.M;
        tub tubVar = this.f;
        u92Var2.setTitle(tubVar.title);
        this.M.setSubtitle(ki6.M0(2131750997, null));
        this.M.setChatAvatar(tubVar);
        bh1 bh1Var = new bh1(this, context);
        this.fragmentView = bh1Var;
        this.b0 = bh1Var;
        bh1Var.setOccupyStatusBar(!nm.S1());
        this.b0.O(aje.q0());
        a aVar = this.actionBar;
        qn0 p = ksg.p(this.resourceProvider);
        kn0 kn0Var = this.c;
        aVar.U(kn0Var, p, false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.L = frameLayout;
        frameLayout.setVisibility(4);
        this.b0.addView(this.L, nqh.e(-1, -2, 17));
        this.L.setOnTouchListener(new q8((byte) 22));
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
        this.N.addView(this.O, nqh.t(54, 54, 17, 16, 20, 16, -4));
        this.P = new yb(context, (byte) 18);
        this.N.setBackground(aje.f0(nm.M(12.0f), this.P, this.b0, null));
        this.P.setTextSize(1, 14.0f);
        this.P.setGravity(17);
        yb ybVar = this.P;
        int i2 = aje.Tc;
        cke.X(ybVar, i2, null);
        this.P.setPadding(nm.M(8.0f), nm.M(5.0f), nm.M(8.0f), nm.M(5.0f));
        this.N.addView(this.P, nqh.t(-2, -2, 17, 0, 0, 0, 0));
        this.L.addView(this.N, nqh.d(-2, -2.0f, 17, 20.0f, 0.0f, 20.0f, 0.0f));
        ov ovVar = new ov((byte) 5, context, this);
        this.w = ovVar;
        ovVar.setOnItemClickListener(new pp6(this, (byte) 14));
        this.w.setTag(1);
        this.w.setVerticalScrollBarEnabled(true);
        ov ovVar2 = this.w;
        hh1 hh1Var = new hh1(this, context);
        this.I = hh1Var;
        ovVar2.setAdapter(hh1Var);
        this.w.setClipToPadding(false);
        ov ovVar3 = this.w;
        int i3 = nm.m;
        int i4 = this.e;
        ovVar3.setPadding(0, nm.M(4.0f) + a.getCurrentActionBarHeight() + i3 + i4, 0, nm.M(60.0f) + i4 + nm.n);
        ov ovVar4 = this.w;
        ch1 ch1Var = new ch1(this, this.w, this.resourceProvider);
        this.H0 = ch1Var;
        ovVar4.setItemAnimator(ch1Var);
        this.H0.Q = true;
        this.w.setLayoutAnimation(null);
        lt ltVar = new lt(this);
        this.y = ltVar;
        ltVar.i1(1);
        this.y.k1(true);
        this.w.setLayoutManager(this.y);
        m27 m27Var = new m27(this.w, this.y);
        this.H = m27Var;
        m27Var.h = new sg1(this);
        m27Var.i = this.P0;
        this.b0.addView(this.w, nqh.c(-1.0f, -1));
        this.w.setOnScrollListener(new x(this));
        this.glassEngine.b(this.w);
        int i5 = this.l0;
        if (i5 != -1) {
            this.y.g1(i5, this.m0);
            this.l0 = -1;
        }
        n02 n02Var = new n02(context);
        this.a0 = n02Var;
        n02Var.setup(this.b);
        this.a0.setFadeZoneTop(nm.M(2.0f) + a.getCurrentActionBarHeight() + nm.m);
        this.a0.setFadeHeightTop(nm.M(60.0f));
        this.a0.setFadeZoneBottom(nm.M(7.0f) + nm.M(44.0f) + nm.M(9.0f) + nm.n);
        this.a0.setFadeHeightBottom(nm.M(60.0f));
        this.b0.addView(this.a0, nqh.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.n = frameLayout2;
        frameLayout2.setVisibility(4);
        this.b0.addView(this.n, nqh.e(-1, -1, 51));
        View view = new View(context);
        this.r = view;
        view.setBackground(aje.f0(nm.M(18.0f), this.r, this.b0, null));
        this.n.addView(this.r, nqh.e(36, 36, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.s = radialProgressView;
        radialProgressView.setSize(nm.M(28.0f));
        this.s.setProgressColor(aje.v0(null, i2, false));
        this.n.addView(this.s, nqh.e(32, 32, 17));
        om1 om1Var = new om1(context);
        this.Q = om1Var;
        om1Var.setAlpha(0.0f);
        this.Q.setImportantForAccessibility(2);
        this.b0.addView(this.Q, nqh.d(-2, -2.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        this.b0.addView(this.actionBar);
        wie wieVar = this.resourceProvider;
        fw1 fw1Var = new fw1(context, wieVar, ksg.b(wieVar), kn0Var);
        this.K = fw1Var;
        fw1Var.setTotalVisibilityFactor(1.0f);
        this.K.setTranslationY(-nm.n);
        this.K.c(4, true, false);
        fw1 fw1Var2 = this.K;
        in0 c = fw1Var2.n.c(fw1Var2, null, false);
        c.q(fw1Var2.r);
        vs8.s(c, nm.M(22.0f), 6.0f);
        fw1Var2.w = c;
        this.b0.addView(this.K, nqh.d(-1, 56.0f, 80, 54.0f, 0.0f, 0.0f, 3.0f));
        TextView textView = new TextView(context);
        this.J = textView;
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final jh1 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                jh1 jh1Var = this.b;
                switch (b) {
                    case 0:
                        if (jh1Var.getParentActivity() != null) {
                            kb kbVar = new kb(jh1Var, jh1Var.z0, jh1Var.B0, jh1Var.f.megagroup);
                            kbVar.V0(jh1Var.y0);
                            kbVar.a2 = new sg1(jh1Var);
                            jh1Var.showDialog(kbVar);
                            return;
                        }
                        return;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(jh1Var.getParentActivity());
                        boolean z = jh1Var.f.megagroup;
                        ze zeVar = alertDialog$Builder.a;
                        if (z) {
                            zeVar.X = nm.X2(ki6.M0(2131750900, null));
                        } else {
                            zeVar.X = nm.X2(ki6.M0(2131750899, null));
                        }
                        alertDialog$Builder.j(ki6.M0(2131747396, null), null);
                        zeVar.V = ki6.M0(2131750898, null);
                        jh1Var.showDialog(zeVar);
                        return;
                    default:
                        if (jh1Var.getParentActivity() != null) {
                            nm.x1(jh1Var.R.getSearchField());
                            jh1Var.showDialog((dz0) qk.o(jh1Var.getParentActivity(), new qg1(jh1Var, (byte) 0), null).b);
                            return;
                        }
                        return;
                }
            }
        });
        this.J.setTextSize(1, 15.0f);
        this.J.setTypeface(nm.o());
        cke.X(this.J, aje.mf, null);
        this.J.setText(ki6.M0(2131745545, null));
        this.J.setPadding(nm.M(24.0f), 0, nm.M(24.0f), 0);
        this.K.getContainer().addView(this.J, nqh.e(-2, -2, 17));
        this.K.f.add(this.J);
        this.K.d(false);
        this.K.b[4] = new View.OnClickListener(this) {
            public final jh1 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                jh1 jh1Var = this.b;
                switch (b) {
                    case 0:
                        if (jh1Var.getParentActivity() != null) {
                            kb kbVar = new kb(jh1Var, jh1Var.z0, jh1Var.B0, jh1Var.f.megagroup);
                            kbVar.V0(jh1Var.y0);
                            kbVar.a2 = new sg1(jh1Var);
                            jh1Var.showDialog(kbVar);
                            return;
                        }
                        return;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(jh1Var.getParentActivity());
                        boolean z = jh1Var.f.megagroup;
                        ze zeVar = alertDialog$Builder.a;
                        if (z) {
                            zeVar.X = nm.X2(ki6.M0(2131750900, null));
                        } else {
                            zeVar.X = nm.X2(ki6.M0(2131750899, null));
                        }
                        alertDialog$Builder.j(ki6.M0(2131747396, null), null);
                        zeVar.V = ki6.M0(2131750898, null);
                        jh1Var.showDialog(zeVar);
                        return;
                    default:
                        if (jh1Var.getParentActivity() != null) {
                            nm.x1(jh1Var.R.getSearchField());
                            jh1Var.showDialog((dz0) qk.o(jh1Var.getParentActivity(), new qg1(jh1Var, (byte) 0), null).b);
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
        this.e0.setPadding(0, nm.M(3.0f), 0, 0);
        this.b0.addView(this.e0, nqh.e(-1, 51, 80));
        ImageView imageView2 = new ImageView(context);
        this.f0 = imageView2;
        imageView2.setScaleType(scaleType);
        this.f0.setImageResource(2131232091);
        cke.s(this.f0, aje.jf, null, PorterDuff.Mode.MULTIPLY);
        this.e0.addView(this.f0, nqh.e(48, 48, 53));
        this.f0.setOnClickListener(new View.OnClickListener(this) {
            public final jh1 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                jh1 jh1Var = this.b;
                switch (b) {
                    case 0:
                        if (jh1Var.getParentActivity() != null) {
                            kb kbVar = new kb(jh1Var, jh1Var.z0, jh1Var.B0, jh1Var.f.megagroup);
                            kbVar.V0(jh1Var.y0);
                            kbVar.a2 = new sg1(jh1Var);
                            jh1Var.showDialog(kbVar);
                            return;
                        }
                        return;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(jh1Var.getParentActivity());
                        boolean z = jh1Var.f.megagroup;
                        ze zeVar = alertDialog$Builder.a;
                        if (z) {
                            zeVar.X = nm.X2(ki6.M0(2131750900, null));
                        } else {
                            zeVar.X = nm.X2(ki6.M0(2131750899, null));
                        }
                        alertDialog$Builder.j(ki6.M0(2131747396, null), null);
                        zeVar.V = ki6.M0(2131750898, null);
                        jh1Var.showDialog(zeVar);
                        return;
                    default:
                        if (jh1Var.getParentActivity() != null) {
                            nm.x1(jh1Var.R.getSearchField());
                            jh1Var.showDialog((dz0) qk.o(jh1Var.getParentActivity(), new qg1(jh1Var, (byte) 0), null).b);
                            return;
                        }
                        return;
                }
            }
        });
        hua huaVar = new hua(context);
        this.g0 = huaVar;
        cke.W(huaVar, aje.kf, null);
        this.g0.setTextSize(15);
        this.g0.setTypeface(nm.o());
        this.e0.addView(this.g0, nqh.d(-1, -2.0f, 19, 108.0f, 0.0f, 0.0f, 0.0f));
        this.I.D(true);
        if (this.w0 && this.s0.isEmpty()) {
            nm.Y3(this.n, true, 0.3f, true, true);
            this.w.setEmptyView(null);
        } else {
            nm.Y3(this.n, false, 0.3f, true, true);
            this.w.setEmptyView(this.L);
        }
        ov ovVar5 = this.w;
        ovVar5.a2 = true;
        ovVar5.b2 = true;
        UndoView undoView = new UndoView(context);
        this.x = undoView;
        undoView.setAdditionalTranslationY(nm.M(51.0f));
        this.b0.addView(this.x, nqh.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        o1();
        return this.fragmentView;
    }

    public final void d1(j6d j6dVar) {
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        xa7 xa7Var;
        int i = 0;
        this.H0.N = false;
        i1(false);
        gj7.w1(this.currentAccount).q4(j6dVar.users, false);
        gj7.w1(this.currentAccount).j4(j6dVar.chats, false);
        ArrayList arrayList = this.s0;
        boolean z = false;
        for (int i2 = 0; i2 < j6dVar.events.size(); i2++) {
            dsb dsbVar = j6dVar.events.get(i2);
            long j = dsbVar.id;
            xo6 xo6Var = this.p0;
            if (xo6Var.h(j) < 0) {
                esb esbVar = dsbVar.action;
                if (esbVar instanceof otb) {
                    otb otbVar = (otb) esbVar;
                    if ((otbVar.prev_participant instanceof TLRPC.TL_channelParticipantCreator) && !(otbVar.new_participant instanceof TLRPC.TL_channelParticipantCreator)) {
                    }
                }
                this.S = Math.min(this.S, dsbVar.id);
                xa7 xa7Var2 = new xa7(this.currentAccount, dsbVar, arrayList, this.r0, this.f, this.X, false);
                if (xa7Var2.U != ub2.y) {
                    xo6Var.k(dsbVar.id, xa7Var2);
                }
                z = true;
            }
        }
        arrayList.size();
        ArrayList arrayList2 = new ArrayList();
        for (int size = arrayList.size(); size < arrayList.size(); size++) {
            xa7 xa7Var3 = (xa7) arrayList.get(size);
            if (xa7Var3 != null && xa7Var3.U != ub2.a && xa7Var3.Q1() >= 0) {
                this.q0.k(xa7Var3.Q1(), xa7Var3);
            }
            if (xa7Var3 != null && (message = xa7Var3.k) != null && (messageReplyHeader = message.reply_to) != null) {
                if (messageReplyHeader.reply_to_peer_id == null) {
                    int i3 = 0;
                    while (true) {
                        if (i3 < arrayList.size()) {
                            if (size != i3) {
                                xa7Var = (xa7) arrayList.get(i3);
                                if (xa7Var.U != ub2.b && xa7Var.Q1() == messageReplyHeader.reply_to_msg_id) {
                                    break;
                                }
                            }
                            i3++;
                        } else {
                            xa7Var = null;
                            break;
                        }
                    }
                    if (xa7Var != null) {
                        xa7Var3.C = xa7Var;
                    }
                }
                arrayList2.add(xa7Var3);
            }
        }
        if (!arrayList2.isEmpty()) {
            sy6.e0(this.currentAccount).a1(arrayList2, -this.f.id, 0, 0L, new ug1(this, (byte) 0), getClassGuid(), null);
        }
        W0();
        this.w0 = false;
        if (!z) {
            this.v0 = true;
        }
        nm.Y3(this.n, false, 0.3f, true, true);
        this.w.setEmptyView(this.L);
        hh1 hh1Var = this.I;
        if (hh1Var != null) {
            hh1Var.f();
        }
        r7 r7Var = this.R;
        if (r7Var != null) {
            if (this.t0.isEmpty() && TextUtils.isEmpty(this.A0)) {
                i = 8;
            }
            r7Var.setVisibility(i);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        od2 od2Var;
        xa7 messageObject;
        od2 od2Var2;
        xa7 messageObject2;
        od2 od2Var3;
        xa7 messageObject3;
        boolean z;
        if (i == yv7.r4) {
            ov ovVar = this.w;
            if (ovVar != null) {
                ovVar.n1();
                return;
            }
            return;
        }
        if (i == yv7.j2) {
            if (((xa7) objArr[0]).t4()) {
                MediaController.x().o0(V0(true), this.i0, this.h0, true);
                int childCount = this.w.getChildCount();
                int i3 = 0;
                while (true) {
                    if (i3 < childCount) {
                        View childAt = this.w.getChildAt(i3);
                        if (childAt instanceof od2) {
                            od2 od2Var4 = (od2) childAt;
                            xa7 messageObject4 = od2Var4.getMessageObject();
                            if (this.h0 != null && messageObject4.t4() && MediaController.x().H(messageObject4)) {
                                ImageReceiver photoImage = od2Var4.getPhotoImage();
                                this.h0.setTranslationX(photoImage.O0);
                                this.h0.setTranslationY(od2Var4.getTop() + this.fragmentView.getPaddingTop() + photoImage.P0);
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
                    xa7 xa7Var = MediaController.x().y0;
                    if (!z) {
                        this.h0.setTranslationY((-nm.u) - 100);
                        this.fragmentView.invalidate();
                        if (xa7Var != null && xa7Var.t4() && (this.Z || MediaController.x().L0 != null)) {
                            MediaController.x().i0(false);
                        }
                    } else {
                        MediaController.x().i0(true);
                    }
                }
            }
            ov ovVar2 = this.w;
            if (ovVar2 != null) {
                int childCount2 = ovVar2.getChildCount();
                for (int i4 = 0; i4 < childCount2; i4++) {
                    View childAt2 = this.w.getChildAt(i4);
                    if ((childAt2 instanceof od2) && (messageObject3 = (od2Var3 = (od2) childAt2).getMessageObject()) != null) {
                        if (!xa7.e5(messageObject3.k) && !messageObject3.V3()) {
                            if (messageObject3.t4()) {
                                od2Var3.q0(null, false);
                                if (!MediaController.x().H(messageObject3) && messageObject3.b0 != 0.0f) {
                                    messageObject3.U5();
                                    od2Var3.invalidate();
                                }
                            }
                        } else {
                            od2Var3.i4(false, true, false);
                        }
                    }
                }
            }
        } else if (i != yv7.h2 && i != yv7.i2) {
            if (i == yv7.g2) {
                Integer num = (Integer) objArr[0];
                ov ovVar3 = this.w;
                if (ovVar3 != null) {
                    int childCount3 = ovVar3.getChildCount();
                    for (int i5 = 0; i5 < childCount3; i5++) {
                        View childAt3 = this.w.getChildAt(i5);
                        if ((childAt3 instanceof od2) && (messageObject2 = (od2Var2 = (od2) childAt3).getMessageObject()) != null && messageObject2.j1() == num.intValue()) {
                            xa7 xa7Var2 = MediaController.x().y0;
                            if (xa7Var2 != null) {
                                messageObject2.b0 = xa7Var2.b0;
                                messageObject2.i0 = xa7Var2.i0;
                                messageObject2.j0 = xa7Var2.j0;
                                od2Var2.o4();
                                return;
                            }
                            return;
                        }
                    }
                }
            } else if (i == yv7.I4 && this.fragmentView != null) {
                this.b0.O(aje.q0());
                this.r.invalidate();
                yb ybVar = this.P;
                if (ybVar != null) {
                    ybVar.invalidate();
                }
                this.w.n1();
            }
        } else {
            ov ovVar4 = this.w;
            if (ovVar4 != null) {
                int childCount4 = ovVar4.getChildCount();
                for (int i6 = 0; i6 < childCount4; i6++) {
                    View childAt4 = this.w.getChildAt(i6);
                    if ((childAt4 instanceof od2) && (messageObject = (od2Var = (od2) childAt4).getMessageObject()) != null) {
                        if (!xa7.e5(messageObject.k) && !messageObject.V3()) {
                            if (messageObject.t4() && !MediaController.x().H(messageObject)) {
                                od2Var.q0(null, true);
                            }
                        } else {
                            od2Var.i4(false, true, false);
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

    public final void e1(j6d j6dVar) {
        dsb dsbVar;
        this.x0 = false;
        this.H0.N = false;
        i1(false);
        gj7.w1(this.currentAccount).q4(j6dVar.users, false);
        gj7.w1(this.currentAccount).j4(j6dVar.chats, false);
        ArrayList arrayList = new ArrayList();
        HashMap hashMap = new HashMap();
        boolean z = false;
        for (int i = 0; i < j6dVar.events.size(); i++) {
            dsb dsbVar2 = j6dVar.events.get(i);
            long j = dsbVar2.id;
            xo6 xo6Var = this.p0;
            if (xo6Var.h(j) < 0) {
                esb esbVar = dsbVar2.action;
                if (esbVar instanceof otb) {
                    otb otbVar = (otb) esbVar;
                    if ((otbVar.prev_participant instanceof TLRPC.TL_channelParticipantCreator) && !(otbVar.new_participant instanceof TLRPC.TL_channelParticipantCreator)) {
                    }
                }
                this.S = Math.min(this.S, dsbVar2.id);
                xa7 xa7Var = new xa7(this.currentAccount, dsbVar2, arrayList, hashMap, this.f, this.X, false);
                if (xa7Var.U != ub2.y && (((dsbVar = xa7Var.L1) == null || !(dsbVar.action instanceof ysb)) && !xo6Var.d(dsbVar2.id))) {
                    this.s0.add(0, xa7Var);
                    xo6Var.k(dsbVar2.id, xa7Var);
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
        hh1 hh1Var;
        if (!this.w0) {
            ArrayList arrayList = this.s0;
            if (z) {
                this.S = Long.MAX_VALUE;
                FrameLayout frameLayout = this.n;
                if (frameLayout != null) {
                    nm.Y3(frameLayout, true, 0.3f, true, true);
                    this.L.setVisibility(4);
                    this.w.setEmptyView(null);
                }
                this.p0.b();
                arrayList.clear();
                this.r0.clear();
                W0();
            }
            this.w0 = true;
            rqd rqdVar = new rqd();
            rqdVar.channel = gj7.k1(this.f);
            rqdVar.q = this.A0;
            rqdVar.limit = 50;
            if (!z && !arrayList.isEmpty()) {
                rqdVar.max_id = this.S;
            } else {
                rqdVar.max_id = 0L;
            }
            rqdVar.min_id = 0L;
            hub hubVar = this.z0;
            if (hubVar != null) {
                rqdVar.events_filter = hubVar;
            }
            if (this.B0 != null) {
                rqdVar.flags |= 2;
                for (int i = 0; i < this.B0.m(); i++) {
                    rqdVar.admins.add(gj7.w1(this.currentAccount).u1((qzc) this.B0.n(i)));
                }
            }
            o1();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(rqdVar, new rg1(this, (byte) 3));
            if (z && (hh1Var = this.I) != null) {
                hh1Var.f();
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
        arrayList.add(new eke(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.ye));
        arrayList.add(new eke(this.actionBar, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.A8));
        arrayList.add(new eke(this.actionBar, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.y8));
        arrayList.add(new eke(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.z8));
        arrayList.add(new eke(this.M.getTitleTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.u8));
        arrayList.add(new eke(this.w, 0, new Class[]{od2.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.Mb));
        arrayList.add(new eke(this.w, 0, new Class[]{od2.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.Hd));
        arrayList.add(new eke(this.w, 0, new Class[]{od2.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.Nb));
        arrayList.add(new eke(this.w, 0, new Class[]{od2.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.Pd));
        arrayList.add(new eke(this.w, 0, new Class[]{od2.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.Tb));
        arrayList.add(new eke(this.w, 0, new Class[]{od2.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.Qd));
        arrayList.add(new eke(this.w, 0, new Class[]{od2.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.Ub));
        arrayList.add(new eke(this.w, 0, new Class[]{od2.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.hc));
        arrayList.add(new eke(this.w, 0, new Class[]{od2.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.jc));
        arrayList.add(new eke(this.w, 0, new Class[]{od2.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.ic));
        arrayList.add(new eke(this.w, 0, new Class[]{od2.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.af));
        arrayList.add(new eke(this.w, 131072, new Class[]{ug2.class}, new String[]{"backgroundLayout"}, (Drawable[]) null, (dke) null, aje.rf));
        View view = this.r;
        int i = aje.Wc;
        arrayList.add(new eke(view, 536870912, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i));
        arrayList.add(new eke(this.P, 536870912, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i));
        return arrayList;
    }

    public final void h1() {
        if (this.x0) {
            return;
        }
        this.x0 = true;
        rqd rqdVar = new rqd();
        rqdVar.channel = gj7.k1(this.f);
        rqdVar.q = this.A0;
        rqdVar.limit = 10;
        rqdVar.max_id = 0L;
        rqdVar.min_id = 0L;
        hub hubVar = this.z0;
        if (hubVar != null) {
            rqdVar.events_filter = hubVar;
        }
        if (this.B0 != null) {
            rqdVar.flags |= 2;
            for (int i = 0; i < this.B0.m(); i++) {
                rqdVar.admins.add(gj7.w1(this.currentAccount).u1((qzc) this.B0.n(i)));
            }
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(rqdVar, new rg1(this, (byte) 0));
    }

    public final void i1(boolean z) {
        int i;
        long j;
        ov ovVar = this.w;
        if (ovVar != null && this.y != null && ovVar.getChildCount() > 0) {
            if (z) {
                i = Integer.MAX_VALUE;
            } else {
                i = Integer.MIN_VALUE;
            }
            od2 od2Var = null;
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
                        od2Var = childAt;
                        i2 = U;
                    } else {
                        if (top <= i) {
                        }
                        i = childAt.getTop();
                        od2Var = childAt;
                        i2 = U;
                    }
                }
            }
            if (od2Var != null) {
                if (od2Var instanceof od2) {
                    j = od2Var.getMessageObject().T;
                } else if (od2Var instanceof om1) {
                    j = od2Var.getMessageObject().T;
                } else {
                    j = 0;
                }
                this.Q0 = j;
                this.R0 = i2;
                this.S0 = (this.w.getMeasuredHeight() - od2Var.getBottom()) - this.w.getPaddingBottom();
            }
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final int j1(xa7 xa7Var) {
        od2 od2Var = this.N0;
        if (od2Var != null) {
            od2Var.ie = 0;
            od2Var.je = null;
        }
        return 0;
    }

    public final void k1(defpackage.xa7 r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jh1.k1(xa7):void");
    }

    public final void m1(rbd rbdVar, HashMap hashMap) {
        gj7 messagesController = getMessagesController();
        tub tubVar = this.f;
        vub P0 = messagesController.P0(tubVar.id);
        b06 b06Var = new b06(this.b0.getContext(), rbdVar.invite, P0, hashMap, this, P0.id, false, pe2.T(tubVar));
        b06Var.c2 = new i75(this, (byte) 18);
        b06Var.show();
    }

    public final void o1() {
        if (this.P == null) {
            return;
        }
        if (!TextUtils.isEmpty(this.A0)) {
            this.O.setVisibility(8);
            this.P.setPadding(nm.M(8.0f), nm.M(3.0f), nm.M(8.0f), nm.M(3.0f));
            this.P.setText(nm.X2(ki6.M0(2131747770, null)));
        } else if (this.B0 == null && this.z0 == null) {
            this.O.setVisibility(0);
            this.P.setPadding(nm.M(16.0f), nm.M(16.0f), nm.M(16.0f), nm.M(16.0f));
            boolean z = this.f.megagroup;
            yb ybVar = this.P;
            if (z) {
                SpannableStringBuilder X2 = nm.X2(ki6.M0(2131750935, null));
                n1(X2);
                ybVar.setText(X2);
                return;
            }
            SpannableStringBuilder X22 = nm.X2(ki6.M0(2131750934, null));
            n1(X22);
            ybVar.setText(X22);
        } else {
            this.O.setVisibility(8);
            this.P.setPadding(nm.M(8.0f), nm.M(3.0f), nm.M(8.0f), nm.M(3.0f));
            this.P.setText(nm.X2(ki6.M0(2131747769, null)));
        }
    }

    @Override
    public final void onBecomeFullyHidden() {
        UndoView undoView = this.x;
        if (undoView != null) {
            undoView.d(0, true);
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
        yv7.e().b(this, yv7.r4);
        yv7.f(this.currentAccount).b(this, yv7.j2);
        yv7.f(this.currentAccount).b(this, yv7.i2);
        yv7.f(this.currentAccount).b(this, yv7.h2);
        yv7.f(this.currentAccount).b(this, yv7.g2);
        yv7.e().b(this, yv7.I4);
        f1(true);
        ?? tLMethod = new TLMethod();
        tLMethod.channel = gj7.k1(this.f);
        tLMethod.filter = new oub((byte) 0);
        tLMethod.offset = 0;
        tLMethod.limit = 200;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new rg1(this, (byte) 4)), this.classGuid);
        setBulletinDelegate(new o00((byte) 3));
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        yv7.e().n(this, yv7.r4);
        yv7.f(this.currentAccount).n(this, yv7.j2);
        yv7.f(this.currentAccount).n(this, yv7.i2);
        yv7.f(this.currentAccount).n(this, yv7.h2);
        yv7.f(this.currentAccount).n(this, yv7.g2);
        yv7.e().n(this, yv7.I4);
        this.C0.e();
    }

    @Override
    public final void onPause() {
        super.onPause();
        bh1 bh1Var = this.b0;
        if (bh1Var != null) {
            itf itfVar = bh1Var.w;
            if (itfVar != null) {
                itfVar.b(false);
            }
            bh1Var.J = true;
        }
        UndoView undoView = this.x;
        if (undoView != null) {
            undoView.d(0, true);
        }
        this.n0 = true;
        this.o0 = true;
        sm4 sm4Var = sm4.h;
        if (sm4Var != null && sm4Var.b) {
            sm4 t = sm4.t();
            if (t.b) {
                int i = de0.J;
                ((ud0) t.e).b(false);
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
        bh1 bh1Var = this.b0;
        if (bh1Var != null) {
            itf itfVar = bh1Var.w;
            if (itfVar != null) {
                itfVar.b(true);
            }
            bh1Var.J = false;
        }
        this.n0 = false;
        T0(false);
        if (this.o0) {
            this.o0 = false;
            hh1 hh1Var = this.I;
            if (hh1Var != null) {
                hh1Var.f();
            }
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            RadialProgressView radialProgressView = this.s;
            if (radialProgressView != null) {
                radialProgressView.setProgressColor(aje.v0(null, aje.Tc, false));
            }
        } catch (Exception e) {
            tg4.g(e, true);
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
        om1 om1Var;
        xa7 messageObject;
        int i;
        ov ovVar = this.w;
        if (ovVar == null) {
            return;
        }
        int childCount = ovVar.getChildCount();
        int measuredHeight = this.w.getMeasuredHeight();
        int i2 = Integer.MAX_VALUE;
        boolean z = false;
        int i3 = Integer.MAX_VALUE;
        boolean z2 = false;
        od2 od2Var = null;
        View view = null;
        View view2 = null;
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = this.w.getChildAt(i4);
            if (childAt instanceof wd2) {
                wd2 wd2Var = (wd2) childAt;
                float y = (childAt.getY() + this.actionBar.getMeasuredHeight()) - this.b0.getBackgroundTranslationY();
                int backgroundSizeY = this.b0.getBackgroundSizeY();
                wd2Var.f = y;
                wd2Var.h = backgroundSizeY;
            } else if (childAt instanceof od2) {
                od2 od2Var2 = (od2) childAt;
                int top = od2Var2.getTop();
                od2Var2.getBottom();
                if (top >= 0) {
                    i = 0;
                } else {
                    i = -top;
                }
                int measuredHeight2 = od2Var2.getMeasuredHeight();
                if (measuredHeight2 > measuredHeight) {
                    measuredHeight2 = i + measuredHeight;
                }
                od2Var2.U3(i, measuredHeight2 - i, (this.b0.getHeightWithKeyboard() - nm.M(48.0f)) - this.w.getTop(), 0.0f, (childAt.getY() + this.actionBar.getMeasuredHeight()) - this.b0.getBackgroundTranslationY(), this.b0.getMeasuredWidth(), this.b0.getBackgroundSizeY(), 0, 0, 0);
                xa7 messageObject2 = od2Var2.getMessageObject();
                if (this.h0 != null && messageObject2.t4() && MediaController.x().H(messageObject2)) {
                    ImageReceiver photoImage = od2Var2.getPhotoImage();
                    this.h0.setTranslationX(photoImage.O0);
                    this.h0.setTranslationY(this.fragmentView.getPaddingTop() + top + photoImage.P0);
                    this.fragmentView.invalidate();
                    this.h0.invalidate();
                    z2 = true;
                }
            } else if (childAt instanceof om1) {
                om1 om1Var2 = (om1) childAt;
                om1Var2.h0((childAt.getY() + this.actionBar.getMeasuredHeight()) - this.b0.getBackgroundTranslationY(), this.b0.getBackgroundSizeY());
                if (om1Var2.V()) {
                    om1Var2.invalidate();
                }
            }
            if (childAt.getBottom() > this.w.getPaddingTop()) {
                int bottom = childAt.getBottom();
                if (bottom < i2) {
                    if ((childAt instanceof od2) || (childAt instanceof om1)) {
                        od2Var = childAt;
                    }
                    i2 = bottom;
                    view2 = childAt;
                }
                ch1 ch1Var = this.H0;
                if ((ch1Var == null || (!ch1Var.a0(childAt) && !this.H0.Z(childAt))) && (childAt instanceof om1) && ((om1) childAt).getMessageObject().l0) {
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
        ie ieVar = this.h0;
        if (ieVar != null) {
            if (!z2) {
                ieVar.setTranslationY((-nm.u) - 100);
                this.fragmentView.invalidate();
                xa7 xa7Var = MediaController.x().y0;
                if (xa7Var != null && xa7Var.t4() && this.Z) {
                    MediaController.x().i0(false);
                }
            } else {
                MediaController.x().i0(true);
            }
        }
        if (od2Var != null) {
            if (od2Var instanceof od2) {
                messageObject = od2Var.getMessageObject();
            } else {
                messageObject = ((om1) od2Var).getMessageObject();
            }
            this.Q.d0(messageObject.k.date, false, true);
        }
        this.T = false;
        if (!(view2 instanceof od2) && !(view2 instanceof om1)) {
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
                this.Q.setTranslationY(((-om1Var.getMeasuredHeight()) << 1) + bottom2);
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
        ov ovVar = this.w;
        if (ovVar != null) {
            int childCount = ovVar.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.w.getChildAt(i);
                boolean z2 = true;
                if (childAt instanceof od2) {
                    od2 od2Var = (od2) childAt;
                    xa7 messageObject = od2Var.getMessageObject();
                    if (messageObject != null) {
                        if (!this.actionBar.D()) {
                            od2Var.setDrawSelectionBackground(false);
                            od2Var.z3(false, true);
                            od2Var.B3(false, false, true);
                        }
                        if (this.L0 != Integer.MAX_VALUE && messageObject.Q1() == this.L0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        od2Var.setHighlighted(z);
                        if (this.L0 != Integer.MAX_VALUE) {
                            ug1 ug1Var = this.M0;
                            if (ug1Var != null) {
                                nm.r(ug1Var);
                            }
                            ug1 ug1Var2 = new ug1(this, (byte) 1);
                            this.M0 = ug1Var2;
                            nm.i3(ug1Var2, 1000L);
                        }
                        if (!TextUtils.isEmpty(this.A0)) {
                            od2Var.I3(this.A0);
                        } else {
                            od2Var.I3(null);
                        }
                        if (this.w.getScrollState() == 0) {
                            z2 = false;
                        }
                        od2Var.setSpoilersSuppressed(z2);
                    }
                } else if (childAt instanceof om1) {
                    om1 om1Var = (om1) childAt;
                    om1Var.setMessageObject(om1Var.getMessageObject());
                    if (this.w.getScrollState() == 0) {
                        z2 = false;
                    }
                    om1Var.setSpoilersSuppressed(z2);
                }
            }
        }
    }
}
