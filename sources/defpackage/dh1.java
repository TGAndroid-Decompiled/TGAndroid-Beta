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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.Components.UndoView;
public final class dh1 extends e implements ut7 {
    public static int R0 = 10;
    public static final int[] S0 = {yt7.V, yt7.r, yt7.s, yt7.C, yt7.I0};
    public final HashMap A0;
    public HashMap B0;
    public boolean C0;
    public final rg1 D0;
    public v07 E;
    public ug1 E0;
    public ah1 F;
    public final ArrayList F0;
    public TextView G;
    public final qm6 G0;
    public mw1 H;
    public pg1 H0;
    public FrameLayout I;
    public int I0;
    public y92 J;
    public lg1 J0;
    public LinearLayout K;
    public qd2 K0;
    public ImageView L;
    public int L0;
    public zb M;
    public final ch1 M0;
    public km1 N;
    public long N0;
    public t7 O;
    public int O0;
    public long P;
    public int P0;
    public boolean Q;
    public final RectF Q0;
    public boolean R;
    public AnimatorSet S;
    public boolean T;
    public final int[] U;
    public boolean V;
    public boolean W;
    public p02 X;
    public bh1 Y;
    public k97 Z;
    public final r35 a;
    public TLRPC.ChannelParticipant a0;
    public final nm0 b;
    public FrameLayout b0;
    public final nm0 c;
    public ImageView c0;
    public final at3 d;
    public tta d0;
    public final int e;
    public ld e0;
    public final TLRPC.Chat f;
    public ay f0;
    public TextureView g0;
    public final ArrayList h;
    private Path h0;
    public int i0;
    public int j0;
    public boolean k0;
    public boolean l0;
    public final qm6 m0;
    public FrameLayout n;
    public final qm6 n0;
    public final HashMap o0;
    public final ArrayList p0;
    public final ArrayList q0;
    public View r;
    public final HashSet r0;
    public RadialProgressView s;
    public boolean s0;
    public boolean t0;
    public boolean u0;
    public ArrayList v0;
    public xu w;
    public TLRPC.TL_channelAdminLogEventsFilter w0;
    public UndoView x;
    public String x0;
    public rs y;
    public qm6 y0;
    public final io z0;

    public dh1(TLRPC.Chat chat) {
        super(null);
        int M;
        int M2;
        this.h = new ArrayList();
        this.U = new int[]{2};
        this.i0 = -1;
        this.j0 = 0;
        this.k0 = true;
        this.l0 = false;
        this.m0 = new qm6();
        this.n0 = new qm6();
        this.o0 = new HashMap();
        this.p0 = new ArrayList();
        this.q0 = new ArrayList();
        this.r0 = new HashSet();
        this.w0 = null;
        this.x0 = "";
        this.z0 = new io(S0);
        this.A0 = new HashMap();
        this.D0 = new rg1(this);
        this.F0 = new ArrayList();
        this.G0 = new qm6();
        this.I0 = Integer.MAX_VALUE;
        this.M0 = new ch1(this);
        this.O0 = -1;
        this.Q0 = new RectF();
        t25 t25Var = this.glassEngine;
        t25Var.a = new ig1(this);
        ?? obj = new Object();
        this.a = obj;
        nm0 nm0Var = new nm0(obj, obj, obj);
        this.b = nm0Var;
        nm0Var.j = t25Var;
        if (Build.VERSION.SDK_INT >= 31 && fma.f()) {
            at3 at3Var = new at3(false);
            this.d = at3Var;
            this.glassEngine.a(at3Var);
            q35 q35Var = new q35(obj);
            q35Var.d = at3Var;
            q35Var.e = -3;
            q35Var.f = obj;
            if (wc6.e(262144)) {
                q35 q35Var2 = new q35(obj);
                q35Var2.d = at3Var;
                q35Var2.e = -2;
                q35Var2.f = obj;
                nm0 nm0Var2 = new nm0(q35Var2, q35Var2, q35Var2);
                this.c = nm0Var2;
                nm0Var2.j = this.glassEngine;
                if (wc6.e(262144)) {
                    M2 = ul.M(8.0f);
                } else {
                    M2 = ul.M(48.0f);
                }
                nm0Var2.d = M2;
                nm0Var2.e = M2;
                nm0Var2.k = true;
                this.e = 0;
            } else {
                nm0 nm0Var3 = new nm0(q35Var, q35Var, q35Var);
                this.c = nm0Var3;
                nm0Var3.j = this.glassEngine;
                if (wc6.e(262144)) {
                    M = ul.M(8.0f);
                } else {
                    M = ul.M(48.0f);
                }
                nm0Var3.d = M;
                nm0Var3.e = M;
                this.e = ul.M(48.0f);
            }
        } else {
            this.d = null;
            this.e = 0;
            nm0 nm0Var4 = new nm0(obj, obj, obj);
            this.c = nm0Var4;
            nm0Var4.j = this.glassEngine;
        }
        this.f = chat;
    }

    public static hz8 P0(CharSequence charSequence) {
        ro2[] ro2VarArr;
        if (charSequence instanceof Spannable) {
            for (ro2 ro2Var : (ro2[]) ((Spannable) charSequence).getSpans(0, charSequence.length(), ro2.class)) {
                if (ro2Var != null) {
                    Drawable drawable = ro2Var.c;
                    if (drawable instanceof hz8) {
                        return (hz8) drawable;
                    }
                }
            }
            return null;
        }
        return null;
    }

    public static void d1(int i, k97 k97Var) {
        if (k97Var == null) {
            return;
        }
        if (i <= 0) {
            TLRPC.ReplyMarkup replyMarkup = k97Var.k.reply_markup;
            if (replyMarkup instanceof TLRPC.TL_replyInlineMarkup) {
                ((TLRPC.TL_replyInlineMarkup) replyMarkup).rows.clear();
            }
            TLRPC.ReplyMarkup replyMarkup2 = k97Var.k.reply_markup;
            if (replyMarkup2 instanceof TLRPC.TL_replyKeyboardMarkup) {
                ((TLRPC.TL_replyKeyboardMarkup) replyMarkup2).rows.clear();
            }
        } else {
            TLRPC.TL_replyInlineMarkup tL_replyInlineMarkup = new TLRPC.TL_replyInlineMarkup();
            k97Var.k.reply_markup = tL_replyInlineMarkup;
            TL_keyboard.TL_keyboardInlineButtonRow tL_keyboardInlineButtonRow = new TL_keyboard.TL_keyboardInlineButtonRow();
            tL_replyInlineMarkup.rows.add(tL_keyboardInlineButtonRow);
            TL_keyboard.TL_keyboardInlineButton tL_keyboardInlineButton = new TL_keyboard.TL_keyboardInlineButton();
            tL_keyboardInlineButton.text = fg6.G(i, "EventLogExpandMore", new Object[0]);
            tL_keyboardInlineButtonRow.buttons.add(tL_keyboardInlineButton);
        }
        k97Var.j5();
    }

    public static CharSequence f1(SpannableStringBuilder spannableStringBuilder) {
        int t = ul.t(spannableStringBuilder, "\n\n");
        if (t >= 0 && Build.VERSION.SDK_INT >= 29) {
            cm1.j();
            spannableStringBuilder.setSpan(cm1.g(ul.M(8.0f)), t + 1, t + 2, 33);
        }
        return spannableStringBuilder;
    }

    public final k97 I0(long j, long j2, ArrayList arrayList, boolean z, boolean z2) {
        k97 k97Var;
        k97 k97Var2;
        String str;
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.q0;
            k97Var = null;
            if (i < arrayList2.size()) {
                k97Var2 = (k97) arrayList2.get(i);
                if (k97Var2 != null && k97Var2.U == 1 && k97Var2.J0 == j) {
                    break;
                }
                i++;
            } else {
                k97Var2 = null;
                break;
            }
        }
        if (k97Var2 == null) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.dialog_id = -this.f.id;
            tL_message.id = -1;
            try {
                tL_message.date = ((k97) arrayList.get(0)).k.date;
            } catch (Exception e) {
                if4.g(e, true);
            }
            k97Var2 = new k97(this.currentAccount, tL_message, false, false);
        }
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j2));
        k97Var2.U = 1;
        if (z2 && arrayList.size() > 1) {
            k97Var2.J0 = j;
        } else {
            k97Var2.J0 = -1L;
        }
        String join = TextUtils.join(", ", Collection.EL.stream(arrayList).map(new c10((byte) 2)).distinct().map(new jg1(this, (byte) 0)).filter(new sh((byte) 2)).limit(4L).toArray());
        if (z2) {
            str = "EventLogDeletedMultipleMessagesToExpand";
        } else {
            str = "EventLogDeletedMultipleMessages";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(k97.F5(fg6.G(arrayList.size(), str, join), "un1", X1));
        if (z2 && arrayList.size() > 1) {
            hz8 P0 = P0(k97Var2.v);
            int i2 = 2131750993;
            if (P0 == null) {
                if (z) {
                    i2 = 2131750994;
                }
                P0 = new hz8(fg6.M0(i2, null));
                Typeface o = ul.o();
                zn znVar = P0.a;
                znVar.x(o);
                znVar.w(ul.M(10.0f));
                if (P0.c != -1) {
                    P0.c = -1;
                    P0.invalidateSelf();
                }
                P0.a(503316480);
            } else {
                zn znVar2 = P0.a;
                if (z) {
                    i2 = 2131750994;
                }
                znVar2.t(fg6.M0(i2, null), false, true);
            }
            P0.setBounds(0, 0, P0.getIntrinsicWidth(), ul.M(17.33f));
            spannableStringBuilder.append((CharSequence) " S");
            spannableStringBuilder.setSpan(new ro2(0, P0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        k97Var2.v = spannableStringBuilder;
        if (arrayList.size() > 0) {
            k97Var = (k97) f10.g(1, arrayList);
        }
        if (k97Var != null) {
            long j3 = k97Var.T;
            qm6 qm6Var = this.G0;
            if (!qm6Var.d(j3)) {
                long j4 = k97Var.T;
                int i3 = R0;
                R0 = i3 + 1;
                qm6Var.k(j4, Integer.valueOf(i3));
            }
            k97Var2.m1 = ((Integer) qm6Var.f(k97Var.T)).intValue();
        }
        return k97Var2;
    }

    public final void J0(android.os.Bundle r6, long r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dh1.J0(android.os.Bundle, long):void");
    }

    public final void K0(k97 k97Var) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = fg6.M0(2131689472, null);
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = M0;
        alertDialog$Builder.j(fg6.M0(2131747506, null), null);
        if (k97Var.D == 3) {
            wdVar.U = fg6.M0(2131747857, null);
        } else {
            wdVar.U = fg6.a0(null, null, 2131747884, k97Var.F0().mime_type);
        }
        showDialog(wdVar);
    }

    public final void L0(boolean z) {
        int abs;
        rs rsVar = this.y;
        if (rsVar != null && !this.k0) {
            int K0 = rsVar.K0();
            int i = 1;
            if (K0 == -1) {
                abs = 0;
            } else {
                abs = Math.abs(this.y.M0() - K0) + 1;
            }
            if (abs > 0) {
                this.F.getClass();
                if (z) {
                    i = 4;
                }
                if (K0 <= i && !this.t0 && !this.s0) {
                    X0(false);
                }
            }
        }
    }

    public final boolean M0(android.view.View r29, float r30, float r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dh1.M0(android.view.View, float, float):boolean");
    }

    public final TextureView N0(boolean z) {
        if (this.parentLayout == null) {
            return null;
        }
        if (this.e0 == null) {
            ld ldVar = new ld((byte) 7, getParentActivity(), this);
            this.e0 = ldVar;
            ldVar.setOutlineProvider(new mj((byte) 2));
            this.e0.setClipToOutline(true);
            this.e0.setWillNotDraw(false);
            this.e0.setVisibility(4);
            ay ayVar = new ay(getParentActivity());
            this.f0 = ayVar;
            ayVar.setBackgroundColor(0);
            if (z) {
                this.e0.addView(this.f0, n0f.c(-1.0f, -1));
            }
            TextureView textureView = new TextureView(getParentActivity());
            this.g0 = textureView;
            textureView.setOpaque(false);
            this.f0.addView(this.g0, n0f.c(-1.0f, -1));
        }
        if (this.e0.getParent() == null) {
            bh1 bh1Var = this.Y;
            ld ldVar2 = this.e0;
            int i = ul.u;
            bh1Var.addView(ldVar2, 1, new FrameLayout.LayoutParams(i, i));
        }
        this.e0.setVisibility(4);
        this.f0.setDrawingReady(false);
        return this.g0;
    }

    public final void O0() {
        long j;
        k97 k97Var;
        long j2;
        ArrayList arrayList;
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        int i2;
        TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent;
        TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent2;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        this.F0.clear();
        int i3 = 0;
        while (true) {
            ArrayList arrayList4 = this.p0;
            if (i3 < arrayList4.size()) {
                k97 k97Var2 = (k97) arrayList4.get(i3);
                if (k97Var2 != null && (tL_channelAdminLogEvent2 = k97Var2.L1) != null && (tL_channelAdminLogEvent2.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) {
                    j = tL_channelAdminLogEvent2.user_id;
                } else {
                    j = 0;
                }
                if (k97Var2.m1 <= 0) {
                    int i4 = R0;
                    R0 = i4 + 1;
                    k97Var2.m1 = i4;
                }
                int i5 = i3 + 1;
                if (i5 < arrayList4.size()) {
                    k97Var = (k97) arrayList4.get(i5);
                } else {
                    k97Var = null;
                }
                if (k97Var != null && (tL_channelAdminLogEvent = k97Var.L1) != null && (tL_channelAdminLogEvent.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) {
                    j2 = tL_channelAdminLogEvent.user_id;
                } else {
                    j2 = 0;
                }
                if (j != 0) {
                    arrayList3.add(k97Var2);
                } else {
                    arrayList2.add(k97Var2);
                }
                if (j != j2 && !arrayList3.isEmpty()) {
                    TLRPC.ReplyMarkup replyMarkup = k97Var2.k.reply_markup;
                    if ((replyMarkup instanceof TLRPC.TL_replyInlineMarkup) && !((TLRPC.TL_replyInlineMarkup) replyMarkup).rows.isEmpty()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    int size = arrayList2.size();
                    ArrayList arrayList5 = new ArrayList();
                    for (int size2 = arrayList3.size() - 1; size2 >= 0 && ((k97) arrayList3.get(size2)).U == 1; size2--) {
                        arrayList5.add((k97) arrayList3.remove(size2));
                    }
                    if (!arrayList3.isEmpty()) {
                        k97 k97Var3 = (k97) f10.g(1, arrayList3);
                        if (TextUtils.isEmpty(this.x0) && arrayList3.size() > 3) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        Long valueOf = Long.valueOf(k97Var3.T);
                        HashSet hashSet = this.r0;
                        if (!hashSet.contains(valueOf) && z2) {
                            d1(arrayList3.size() - 1, k97Var3);
                            arrayList2.add(k97Var3);
                        } else {
                            for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                                d1(0, (k97) arrayList3.get(i6));
                            }
                            arrayList2.addAll(arrayList3);
                        }
                        TLRPC.ReplyMarkup replyMarkup2 = k97Var3.k.reply_markup;
                        if ((replyMarkup2 instanceof TLRPC.TL_replyInlineMarkup) && !((TLRPC.TL_replyInlineMarkup) replyMarkup2).rows.isEmpty()) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (z != z3) {
                            k97Var3.M1 = true;
                            ah1 ah1Var = this.F;
                            if (z) {
                                i = arrayList3.size() - 1;
                            } else {
                                i = 0;
                            }
                            ah1Var.g(i + size);
                            ah1 ah1Var2 = this.F;
                            if (z) {
                                i2 = arrayList3.size() - 1;
                            } else {
                                i2 = 0;
                            }
                            ah1Var2.g(size + i2 + 1);
                        }
                        long j3 = k97Var2.T;
                        arrayList = arrayList3;
                        arrayList2.add(I0(j3, k97Var2.L1.user_id, arrayList3, hashSet.contains(Long.valueOf(j3)), z2));
                    } else {
                        arrayList = arrayList3;
                    }
                    if (!arrayList5.isEmpty()) {
                        k97 k97Var4 = (k97) f10.g(1, arrayList5);
                        arrayList2.addAll(arrayList5);
                        arrayList2.add(I0(k97Var4.T, k97Var4.L1.user_id, arrayList5, true, false));
                    }
                    arrayList.clear();
                } else {
                    arrayList = arrayList3;
                }
                i3 = i5;
                arrayList3 = arrayList;
            } else {
                ArrayList arrayList6 = this.q0;
                arrayList6.clear();
                arrayList6.addAll(arrayList2);
                return;
            }
        }
    }

    public final void Q0(boolean z) {
        if (this.N.getTag() != null && !this.Q) {
            if (!this.T || this.R) {
                this.N.setTag(null);
                if (z) {
                    AnimatorSet animatorSet = new AnimatorSet();
                    this.S = animatorSet;
                    animatorSet.setDuration(150L);
                    this.S.playTogether(ObjectAnimator.ofFloat(this.N, "alpha", 0.0f));
                    this.S.addListener(new f91(this, (byte) 4));
                    this.S.setStartDelay(500L);
                    this.S.start();
                    return;
                }
                AnimatorSet animatorSet2 = this.S;
                if (animatorSet2 != null) {
                    animatorSet2.cancel();
                    this.S = null;
                }
                this.N.setAlpha(0.0f);
            }
        }
    }

    public final void R0(int i) {
        at3 at3Var;
        if (Build.VERSION.SDK_INT >= 31 && (at3Var = this.d) != null) {
            if (v1e.a(i, 4)) {
                d35 e = this.glassEngine.e();
                e.b(this.w.getY(), this.Y.getWidth(), this.w.getY() + this.w.getHeight());
                at3Var.h(e);
            }
            bh1 bh1Var = this.Y;
            Objects.requireNonNull(bh1Var);
            at3Var.e(new ps0(bh1Var, (byte) 2), this.Y.getWidth(), this.Y.getHeight());
        }
    }

    public final void S0(int r21, java.util.ArrayList r22, java.lang.Integer r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dh1.S0(int, java.util.ArrayList, java.lang.Integer):void");
    }

    public final void T0(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, View view, float f, float f2) {
        int i;
        boolean z;
        boolean z2;
        ArrayList arrayList4 = arrayList;
        if (!arrayList4.isEmpty() && getParentActivity() != null) {
            int i2 = 0;
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232588, 0, getResourceProvider(), getParentActivity());
            actionBarPopupWindow$ActionBarPopupWindowLayout.setMinimumWidth(ul.M(200.0f));
            Rect rect = new Rect();
            getParentActivity().getResources().getDrawable(2131232588).mutate().getPadding(rect);
            qwb.h(svb.G8, getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                if (arrayList4.get(i3) == null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(new l8(getParentActivity(), getResourceProvider()), n0f.o(-1, 8));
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
                    c8Var.setMinimumWidth(ul.M(200.0f));
                    c8Var.k((CharSequence) arrayList2.get(i3), ((Integer) arrayList3.get(i3)).intValue(), null);
                    if (((Integer) arrayList4.get(i3)).intValue() == 35) {
                        c8Var.d(getThemedColor(svb.q7), getThemedColor(svb.p7));
                    }
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                    c8Var.setOnClickListener(new xf(this, i3, arrayList4, (Integer) arrayList4.get(i3), (byte) 1));
                }
                i3++;
                arrayList4 = arrayList;
            }
            og1 og1Var = new og1(this, this.Y.getContext(), (byte) 0);
            og1Var.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, n0f.u(-2.0f, -2.0f, 3, 0.0f, 0.0f, 0.0f, 0.0f));
            og1Var.setPopupWindowLayout(actionBarPopupWindow$ActionBarPopupWindowLayout);
            pg1 pg1Var = new pg1(this, og1Var);
            this.H0 = pg1Var;
            pg1Var.e = true;
            pg1Var.c = (short) 220;
            pg1Var.setOutsideTouchable(true);
            this.H0.setClippingEnabled(true);
            this.H0.setAnimationStyle(2131755192);
            this.H0.setFocusable(true);
            og1Var.measure(View.MeasureSpec.makeMeasureSpec(ul.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(ul.M(1000.0f), Integer.MIN_VALUE));
            this.H0.setInputMethodMode(2);
            this.H0.setSoftInputMode(48);
            this.H0.getContentView().setFocusableInTouchMode(true);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
            int left = (((view.getLeft() + ((int) f)) - og1Var.getMeasuredWidth()) + rect.left) - ul.M(28.0f);
            if (left < ul.M(6.0f)) {
                left = ul.M(6.0f);
            } else if (left > (this.w.getMeasuredWidth() - ul.M(6.0f)) - og1Var.getMeasuredWidth()) {
                left = (this.w.getMeasuredWidth() - ul.M(6.0f)) - og1Var.getMeasuredWidth();
            }
            if (ul.Q1()) {
                int[] iArr = new int[2];
                this.fragmentView.getLocationInWindow(iArr);
                left += iArr[0];
            }
            int height = this.Y.getHeight();
            int M = ul.M(48.0f) + og1Var.getMeasuredHeight();
            int J = this.Y.J();
            if (J > ul.M(20.0f)) {
                height += J;
            }
            if (M < height) {
                i = (int) (this.w.getY() + view.getTop() + f2);
                if ((M - rect.top) - rect.bottom > ul.M(240.0f)) {
                    i += ul.M(240.0f) - M;
                }
                if (i < this.w.getY() + ul.M(24.0f)) {
                    i = (int) (this.w.getY() + ul.M(24.0f));
                } else {
                    int i4 = height - M;
                    if (i > i4 - ul.M(8.0f)) {
                        i = i4 - ul.M(8.0f);
                    }
                }
            } else {
                if (!this.inBubbleMode) {
                    i2 = ul.m;
                }
                i = i2;
            }
            og1Var.setMaxHeight(height - i);
            this.H0.showAtLocation(this.w, 51, left, i);
            this.H0.b();
        }
    }

    public final void U0(TLObject tLObject, TLRPC.TL_error tL_error) {
        TLRPC.ChatFull N0;
        if (tL_error == null) {
            TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject;
            getMessagesController().k4(tL_channels_channelParticipants.users, false);
            getMessagesController().d4(tL_channels_channelParticipants.chats, false);
            this.v0 = tL_channels_channelParticipants.participants;
            TLRPC.Chat chat = this.f;
            if (chat != null && (N0 = getMessagesController().N0(chat.id)) != null && N0.antispam) {
                TLRPC.ChannelParticipant channelParticipant = new TLRPC.ChannelParticipant();
                channelParticipant.user_id = getMessagesController().O3;
                channelParticipant.peer = getMessagesController().y1(channelParticipant.user_id);
                long j = getMessagesController().O3;
                if (getMessagesController().X1(Long.valueOf(j)) == null) {
                    TLRPC.TL_users_getUsers tL_users_getUsers = new TLRPC.TL_users_getUsers();
                    TLRPC.TL_inputUser tL_inputUser = new TLRPC.TL_inputUser();
                    tL_inputUser.user_id = j;
                    tL_users_getUsers.id.add(tL_inputUser);
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_users_getUsers, new hg1(this, (byte) 1));
                }
                this.v0.add(0, channelParticipant);
            }
            Dialog dialog = this.visibleDialog;
            if (dialog instanceof lb) {
                ((lb) dialog).U0(this.v0);
            }
        }
    }

    public final void V0(TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults) {
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        k97 k97Var;
        int i = 0;
        this.E0.N = false;
        a1(false);
        qh7.s1(this.currentAccount).k4(tL_channels_adminLogResults.users, false);
        qh7.s1(this.currentAccount).d4(tL_channels_adminLogResults.chats, false);
        ArrayList arrayList = this.p0;
        boolean z = false;
        for (int i2 = 0; i2 < tL_channels_adminLogResults.events.size(); i2++) {
            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = tL_channels_adminLogResults.events.get(i2);
            long j = tL_channelAdminLogEvent.id;
            qm6 qm6Var = this.m0;
            if (qm6Var.h(j) < 0) {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent.action;
                if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) {
                    TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin tL_channelAdminLogEventActionParticipantToggleAdmin = (TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) channelAdminLogEventAction;
                    if ((tL_channelAdminLogEventActionParticipantToggleAdmin.prev_participant instanceof TLRPC.TL_channelParticipantCreator) && !(tL_channelAdminLogEventActionParticipantToggleAdmin.new_participant instanceof TLRPC.TL_channelParticipantCreator)) {
                    }
                }
                this.P = Math.min(this.P, tL_channelAdminLogEvent.id);
                k97 k97Var2 = new k97(this.currentAccount, tL_channelAdminLogEvent, arrayList, this.o0, this.f, this.U, false);
                if (k97Var2.U >= 0) {
                    qm6Var.k(tL_channelAdminLogEvent.id, k97Var2);
                }
                z = true;
            }
        }
        arrayList.size();
        ArrayList arrayList2 = new ArrayList();
        for (int size = arrayList.size(); size < arrayList.size(); size++) {
            k97 k97Var3 = (k97) arrayList.get(size);
            if (k97Var3 != null && k97Var3.U != 0 && k97Var3.M1() >= 0) {
                this.n0.k(k97Var3.M1(), k97Var3);
            }
            if (k97Var3 != null && (message = k97Var3.k) != null && (messageReplyHeader = message.reply_to) != null) {
                if (messageReplyHeader.reply_to_peer_id == null) {
                    int i3 = 0;
                    while (true) {
                        if (i3 < arrayList.size()) {
                            if (size != i3) {
                                k97Var = (k97) arrayList.get(i3);
                                if (k97Var.U != 1 && k97Var.M1() == messageReplyHeader.reply_to_msg_id) {
                                    break;
                                }
                            }
                            i3++;
                        } else {
                            k97Var = null;
                            break;
                        }
                    }
                    if (k97Var != null) {
                        k97Var3.C = k97Var;
                    }
                }
                arrayList2.add(k97Var3);
            }
        }
        if (!arrayList2.isEmpty()) {
            yw6.d0(this.currentAccount).Z0(arrayList2, -this.f.id, 0, 0L, new lg1(this, (byte) 1), getClassGuid(), null);
        }
        O0();
        this.t0 = false;
        if (!z) {
            this.s0 = true;
        }
        ul.V3(this.n, false, 0.3f, true, true);
        this.w.setEmptyView(this.I);
        ah1 ah1Var = this.F;
        if (ah1Var != null) {
            ah1Var.f();
        }
        t7 t7Var = this.O;
        if (t7Var != null) {
            if (this.q0.isEmpty() && TextUtils.isEmpty(this.x0)) {
                i = 8;
            }
            t7Var.setVisibility(i);
        }
    }

    public final void W0(TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults) {
        TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent;
        this.u0 = false;
        this.E0.N = false;
        a1(false);
        qh7.s1(this.currentAccount).k4(tL_channels_adminLogResults.users, false);
        qh7.s1(this.currentAccount).d4(tL_channels_adminLogResults.chats, false);
        ArrayList arrayList = new ArrayList();
        HashMap hashMap = new HashMap();
        boolean z = false;
        for (int i = 0; i < tL_channels_adminLogResults.events.size(); i++) {
            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent2 = tL_channels_adminLogResults.events.get(i);
            long j = tL_channelAdminLogEvent2.id;
            qm6 qm6Var = this.m0;
            if (qm6Var.h(j) < 0) {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent2.action;
                if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) {
                    TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin tL_channelAdminLogEventActionParticipantToggleAdmin = (TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) channelAdminLogEventAction;
                    if ((tL_channelAdminLogEventActionParticipantToggleAdmin.prev_participant instanceof TLRPC.TL_channelParticipantCreator) && !(tL_channelAdminLogEventActionParticipantToggleAdmin.new_participant instanceof TLRPC.TL_channelParticipantCreator)) {
                    }
                }
                this.P = Math.min(this.P, tL_channelAdminLogEvent2.id);
                k97 k97Var = new k97(this.currentAccount, tL_channelAdminLogEvent2, arrayList, hashMap, this.f, this.U, false);
                if (k97Var.U >= 0 && (((tL_channelAdminLogEvent = k97Var.L1) == null || !(tL_channelAdminLogEvent.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) && !qm6Var.d(tL_channelAdminLogEvent2.id))) {
                    this.p0.add(0, k97Var);
                    qm6Var.k(tL_channelAdminLogEvent2.id, k97Var);
                    z = true;
                }
            }
        }
        if (this.F != null && z) {
            O0();
            this.F.f();
        }
    }

    public final void X0(boolean z) {
        ah1 ah1Var;
        if (!this.t0) {
            ArrayList arrayList = this.p0;
            if (z) {
                this.P = Long.MAX_VALUE;
                FrameLayout frameLayout = this.n;
                if (frameLayout != null) {
                    ul.V3(frameLayout, true, 0.3f, true, true);
                    this.I.setVisibility(4);
                    this.w.setEmptyView(null);
                }
                this.m0.b();
                arrayList.clear();
                this.o0.clear();
                O0();
            }
            this.t0 = true;
            TLRPC.TL_channels_getAdminLog tL_channels_getAdminLog = new TLRPC.TL_channels_getAdminLog();
            tL_channels_getAdminLog.channel = qh7.i1(this.f);
            tL_channels_getAdminLog.q = this.x0;
            tL_channels_getAdminLog.limit = 50;
            if (!z && !arrayList.isEmpty()) {
                tL_channels_getAdminLog.max_id = this.P;
            } else {
                tL_channels_getAdminLog.max_id = 0L;
            }
            tL_channels_getAdminLog.min_id = 0L;
            TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter = this.w0;
            if (tL_channelAdminLogEventsFilter != null) {
                tL_channels_getAdminLog.flags |= 1;
                tL_channels_getAdminLog.events_filter = tL_channelAdminLogEventsFilter;
            }
            if (this.y0 != null) {
                tL_channels_getAdminLog.flags |= 2;
                for (int i = 0; i < this.y0.m(); i++) {
                    tL_channels_getAdminLog.admins.add(qh7.s1(this.currentAccount).q1((TLRPC.User) this.y0.n(i)));
                }
            }
            g1();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_getAdminLog, new hg1(this, (byte) 3));
            if (z && (ah1Var = this.F) != null) {
                ah1Var.f();
            }
        }
    }

    public final void Y0() {
        if (this.w != null && !this.p0.isEmpty()) {
            this.y.g1(this.q0.size() - 1, (-100000) - this.w.getPaddingTop());
        }
    }

    public final void Z0() {
        if (this.u0) {
            return;
        }
        this.u0 = true;
        TLRPC.TL_channels_getAdminLog tL_channels_getAdminLog = new TLRPC.TL_channels_getAdminLog();
        tL_channels_getAdminLog.channel = qh7.i1(this.f);
        tL_channels_getAdminLog.q = this.x0;
        tL_channels_getAdminLog.limit = 10;
        tL_channels_getAdminLog.max_id = 0L;
        tL_channels_getAdminLog.min_id = 0L;
        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter = this.w0;
        if (tL_channelAdminLogEventsFilter != null) {
            tL_channels_getAdminLog.flags |= 1;
            tL_channels_getAdminLog.events_filter = tL_channelAdminLogEventsFilter;
        }
        if (this.y0 != null) {
            tL_channels_getAdminLog.flags |= 2;
            for (int i = 0; i < this.y0.m(); i++) {
                tL_channels_getAdminLog.admins.add(qh7.s1(this.currentAccount).q1((TLRPC.User) this.y0.n(i)));
            }
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_getAdminLog, new hg1(this, (byte) 0));
    }

    public final void a1(boolean z) {
        int i;
        long j;
        xu xuVar = this.w;
        if (xuVar != null && this.y != null && xuVar.getChildCount() > 0) {
            if (z) {
                i = Integer.MAX_VALUE;
            } else {
                i = Integer.MIN_VALUE;
            }
            qd2 qd2Var = null;
            int i2 = -1;
            for (int i3 = 0; i3 < this.w.getChildCount(); i3++) {
                View childAt = this.w.getChildAt(i3);
                this.w.getClass();
                int S = RecyclerView.S(childAt);
                if (S >= 0) {
                    int top = childAt.getTop();
                    if (z) {
                        if (top >= i) {
                        }
                        i = childAt.getTop();
                        qd2Var = childAt;
                        i2 = S;
                    } else {
                        if (top <= i) {
                        }
                        i = childAt.getTop();
                        qd2Var = childAt;
                        i2 = S;
                    }
                }
            }
            if (qd2Var != null) {
                if (qd2Var instanceof qd2) {
                    j = qd2Var.getMessageObject().T;
                } else if (qd2Var instanceof km1) {
                    j = qd2Var.getMessageObject().T;
                } else {
                    j = 0;
                }
                this.N0 = j;
                this.O0 = i2;
                this.P0 = (this.w.getMeasuredHeight() - qd2Var.getBottom()) - this.w.getPaddingBottom();
            }
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(svb.wj));
        hashSet.add(Integer.valueOf(svb.vj));
        hashSet.add(Integer.valueOf(svb.uj));
        hashSet.add(Integer.valueOf(svb.wf));
        hashSet.add(Integer.valueOf(svb.vf));
        hashSet.add(Integer.valueOf(svb.Gc));
        hashSet.add(Integer.valueOf(svb.hf));
        hashSet.add(Integer.valueOf(svb.Ic));
        hashSet.add(Integer.valueOf(svb.Hc));
        hashSet.add(Integer.valueOf(svb.kf));
        hashSet.add(Integer.valueOf(svb.jf));
        hashSet.add(Integer.valueOf(svb.md));
        hashSet.add(Integer.valueOf(svb.af));
        hashSet.add(Integer.valueOf(svb.ld));
        hashSet.add(Integer.valueOf(svb.Ze));
        hashSet.add(Integer.valueOf(svb.Hb));
        hashSet.add(Integer.valueOf(svb.Fc));
        hashSet.add(Integer.valueOf(svb.Gb));
        hashSet.add(Integer.valueOf(svb.Ec));
        hashSet.add(Integer.valueOf(svb.Rb));
        hashSet.add(Integer.valueOf(svb.Ld));
        hashSet.add(Integer.valueOf(svb.Be));
        hashSet.add(Integer.valueOf(svb.Cc));
        hashSet.add(Integer.valueOf(svb.Ae));
        hashSet.add(Integer.valueOf(svb.Bc));
        hashSet.add(Integer.valueOf(svb.ze));
        hashSet.add(Integer.valueOf(svb.Ac));
        hashSet.add(Integer.valueOf(svb.ye));
        hashSet.add(Integer.valueOf(svb.zc));
        hashSet.add(Integer.valueOf(svb.xe));
        hashSet.add(Integer.valueOf(svb.yc));
        hashSet.add(Integer.valueOf(svb.we));
        hashSet.add(Integer.valueOf(svb.xc));
        hashSet.add(Integer.valueOf(svb.ve));
        hashSet.add(Integer.valueOf(svb.wc));
        hashSet.add(Integer.valueOf(svb.ue));
        hashSet.add(Integer.valueOf(svb.vc));
        hashSet.add(Integer.valueOf(svb.te));
        hashSet.add(Integer.valueOf(svb.uc));
        hashSet.add(Integer.valueOf(svb.se));
        hashSet.add(Integer.valueOf(svb.tc));
        hashSet.add(Integer.valueOf(svb.re));
        hashSet.add(Integer.valueOf(svb.sc));
        hashSet.add(Integer.valueOf(svb.qe));
        hashSet.add(Integer.valueOf(svb.rc));
        hashSet.add(Integer.valueOf(svb.pe));
        hashSet.add(Integer.valueOf(svb.qc));
        hashSet.add(Integer.valueOf(svb.me));
        hashSet.add(Integer.valueOf(svb.oe));
        hashSet.add(Integer.valueOf(svb.ne));
        hashSet.add(Integer.valueOf(svb.le));
        hashSet.add(Integer.valueOf(svb.mc));
        hashSet.add(Integer.valueOf(svb.ke));
        hashSet.add(Integer.valueOf(svb.lc));
        hashSet.add(Integer.valueOf(svb.je));
        hashSet.add(Integer.valueOf(svb.kc));
        hashSet.add(Integer.valueOf(svb.ie));
        hashSet.add(Integer.valueOf(svb.cc));
        hashSet.add(Integer.valueOf(svb.ge));
        hashSet.add(Integer.valueOf(svb.ec));
        hashSet.add(Integer.valueOf(svb.fe));
        hashSet.add(Integer.valueOf(svb.jc));
        hashSet.add(Integer.valueOf(svb.ee));
        hashSet.add(Integer.valueOf(svb.be));
        hashSet.add(Integer.valueOf(svb.ic));
        hashSet.add(Integer.valueOf(svb.ae));
        hashSet.add(Integer.valueOf(svb.hc));
        hashSet.add(Integer.valueOf(svb.Zd));
        hashSet.add(Integer.valueOf(svb.Yd));
        hashSet.add(Integer.valueOf(svb.Yb));
        hashSet.add(Integer.valueOf(svb.Ud));
        hashSet.add(Integer.valueOf(svb.Xb));
        hashSet.add(Integer.valueOf(svb.Td));
        hashSet.add(Integer.valueOf(svb.Sd));
        hashSet.add(Integer.valueOf(svb.Wb));
        hashSet.add(Integer.valueOf(svb.Rd));
        hashSet.add(Integer.valueOf(svb.Vb));
        hashSet.add(Integer.valueOf(svb.Qd));
        hashSet.add(Integer.valueOf(svb.Ub));
        hashSet.add(Integer.valueOf(svb.Pd));
        hashSet.add(Integer.valueOf(svb.Od));
        hashSet.add(Integer.valueOf(svb.Md));
        hashSet.add(Integer.valueOf(svb.Id));
        hashSet.add(Integer.valueOf(svb.Qb));
        hashSet.add(Integer.valueOf(svb.Hd));
        hashSet.add(Integer.valueOf(svb.Pb));
        hashSet.add(Integer.valueOf(svb.Fd));
        hashSet.add(Integer.valueOf(svb.Ed));
        hashSet.add(Integer.valueOf(svb.Dd));
        hashSet.add(Integer.valueOf(svb.Cd));
        hashSet.add(Integer.valueOf(svb.Ob));
        hashSet.add(Integer.valueOf(svb.Bd));
        hashSet.add(Integer.valueOf(svb.Ad));
        hashSet.add(Integer.valueOf(svb.zd));
        hashSet.add(Integer.valueOf(svb.xd));
        hashSet.add(Integer.valueOf(svb.wd));
        hashSet.add(Integer.valueOf(svb.qa));
        hashSet.add(Integer.valueOf(svb.r7));
        hashSet.add(Integer.valueOf(svb.zb));
        hashSet.add(Integer.valueOf(svb.vd));
        hashSet.add(Integer.valueOf(svb.ud));
        hashSet.add(Integer.valueOf(svb.Nb));
        hashSet.add(Integer.valueOf(svb.Mb));
        hashSet.add(Integer.valueOf(svb.td));
        hashSet.add(Integer.valueOf(svb.sd));
        hashSet.add(Integer.valueOf(svb.rd));
        hashSet.add(Integer.valueOf(svb.Lb));
        hashSet.add(Integer.valueOf(svb.Kb));
        hashSet.add(Integer.valueOf(svb.qd));
        hashSet.add(Integer.valueOf(svb.pd));
        hashSet.add(Integer.valueOf(svb.od));
        hashSet.add(Integer.valueOf(svb.Jb));
        hashSet.add(Integer.valueOf(svb.Ib));
        hashSet.add(Integer.valueOf(svb.jd));
        hashSet.add(Integer.valueOf(svb.Db));
        hashSet.add(Integer.valueOf(svb.Cb));
        hashSet.add(Integer.valueOf(svb.Bb));
        hashSet.add(Integer.valueOf(svb.Ab));
        hashSet.add(Integer.valueOf(svb.Yc));
        hashSet.add(Integer.valueOf(svb.Xc));
        hashSet.add(Integer.valueOf(svb.Wc));
        hashSet.add(Integer.valueOf(svb.Vc));
        hashSet.add(Integer.valueOf(svb.dd));
        hashSet.add(Integer.valueOf(svb.cd));
        hashSet.add(Integer.valueOf(svb.bd));
        hashSet.add(Integer.valueOf(svb.ad));
        hashSet.add(Integer.valueOf(svb.sb));
        hashSet.add(Integer.valueOf(svb.wb));
        hashSet.add(Integer.valueOf(svb.vb));
        hashSet.add(Integer.valueOf(svb.ub));
        hashSet.add(Integer.valueOf(svb.rb));
        hashSet.add(Integer.valueOf(svb.tb));
        hashSet.add(Integer.valueOf(svb.ta));
        hashSet.add(Integer.valueOf(svb.Uc));
        hashSet.add(Integer.valueOf(svb.ra));
        hashSet.add(Integer.valueOf(svb.o8));
        hashSet.add(Integer.valueOf(svb.n8));
        hashSet.add(Integer.valueOf(svb.m8));
        hashSet.add(Integer.valueOf(svb.l8));
        hashSet.add(Integer.valueOf(svb.k8));
        hashSet.add(Integer.valueOf(svb.j8));
        hashSet.add(Integer.valueOf(svb.i8));
        hashSet.add(Integer.valueOf(svb.U7));
        hashSet.add(Integer.valueOf(svb.T7));
        hashSet.add(Integer.valueOf(svb.S7));
        hashSet.add(Integer.valueOf(svb.R7));
        hashSet.add(Integer.valueOf(svb.Q7));
        hashSet.add(Integer.valueOf(svb.P7));
        hashSet.add(Integer.valueOf(svb.O7));
        hashSet.add(Integer.valueOf(svb.J7));
        hashSet.add(Integer.valueOf(svb.t8));
        hashSet.add(Integer.valueOf(svb.B8));
        hashSet.add(Integer.valueOf(svb.v8));
        hashSet.add(Integer.valueOf(svb.s8));
    }

    public final int b1(k97 k97Var) {
        qd2 qd2Var = this.K0;
        if (qd2Var != null) {
            qd2Var.vd = 0;
            qd2Var.wd = null;
        }
        return 0;
    }

    public final void c1(defpackage.k97 r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dh1.c1(k97):void");
    }

    @Override
    public final View createView(Context context) {
        ArrayList arrayList = this.h;
        if (arrayList.isEmpty()) {
            for (int i = 0; i < 8; i++) {
                arrayList.add(new qd2(context, this.currentAccount));
            }
        }
        this.V = false;
        this.hasOwnBackground = true;
        svb.J(context, false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setCastShadows(false);
        this.actionBar.setBackground(null);
        this.actionBar.setOccupyStatusBar(!ul.Q1());
        this.actionBar.setBackButtonDrawable(new je0(false));
        this.actionBar.setActionBarMenuOnItemClick(new t8(this, (byte) 20));
        y92 y92Var = new y92(context, null, false, null);
        this.J = y92Var;
        tt1 tt1Var = y92Var.h;
        if (tt1Var != null) {
            tt1Var.setTextSizePx(ul.M(17.5f));
        }
        tt1 tt1Var2 = y92Var.r;
        if (tt1Var2 != null) {
            tt1Var2.setTextSizePx(ul.M(13.5f));
        }
        y92Var.m0 = true;
        this.J.setOccupyStatusBar(!ul.Q1());
        this.actionBar.addView(this.J, 0, n0f.d(-2, -1.0f, 51, 54.0f, 0.0f, 52.0f, 0.0f));
        t7 a = this.actionBar.x().a(0, 2131232510);
        a.N();
        a.I = new u20(this, (byte) 1);
        this.O = a;
        a.setSearchFieldHint(fg6.M0(2131745509, null));
        this.O.setSearchPaddingStart(7);
        this.J.setEnabled(false);
        y92 y92Var2 = this.J;
        TLRPC.Chat chat = this.f;
        y92Var2.setTitle(chat.title);
        this.J.setSubtitle(fg6.M0(2131751032, null));
        this.J.setChatAvatar(chat);
        tg1 tg1Var = new tg1(this, context);
        this.fragmentView = tg1Var;
        this.Y = tg1Var;
        tg1Var.setOccupyStatusBar(!ul.Q1());
        this.Y.P(svb.r0());
        a aVar = this.actionBar;
        tm0 o = c2e.o(this.resourceProvider);
        nm0 nm0Var = this.c;
        aVar.T(nm0Var, o, false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.I = frameLayout;
        frameLayout.setVisibility(4);
        this.Y.addView(this.I, n0f.e(-1, -2, 17));
        this.I.setOnTouchListener(new r8((byte) 24));
        LinearLayout linearLayout = new LinearLayout(context);
        this.K = linearLayout;
        linearLayout.setBackground(new m1a(this.M, this.Y, ul.M(12.0f), svb.f2));
        this.K.setOrientation(1);
        ImageView imageView = new ImageView(context);
        this.L = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        this.L.setImageResource(2131231618);
        this.L.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        this.L.setVisibility(8);
        this.K.addView(this.L, n0f.t(54, 54, 17, 16, 20, 16, -4));
        zb zbVar = new zb(context, (byte) 14);
        this.M = zbVar;
        zbVar.setTextSize(1, 14.0f);
        this.M.setGravity(17);
        zb zbVar2 = this.M;
        int i2 = svb.Zc;
        qwb.X(zbVar2, i2, null);
        this.M.setPadding(ul.M(8.0f), ul.M(5.0f), ul.M(8.0f), ul.M(5.0f));
        this.K.addView(this.M, n0f.t(-2, -2, 17, 0, 0, 0, 0));
        this.I.addView(this.K, n0f.d(-2, -2.0f, 17, 20.0f, 0.0f, 20.0f, 0.0f));
        xu xuVar = new xu((byte) 5, context, this);
        this.w = xuVar;
        xuVar.setOnItemClickListener(new v35(this, (byte) 13));
        this.w.setTag(1);
        this.w.setVerticalScrollBarEnabled(true);
        xu xuVar2 = this.w;
        ah1 ah1Var = new ah1(this, context);
        this.F = ah1Var;
        xuVar2.setAdapter(ah1Var);
        this.w.setClipToPadding(false);
        xu xuVar3 = this.w;
        int i3 = ul.m;
        int i4 = this.e;
        xuVar3.setPadding(0, ul.M(4.0f) + a.getCurrentActionBarHeight() + i3 + i4, 0, ul.M(60.0f) + i4 + ul.n);
        xu xuVar4 = this.w;
        ug1 ug1Var = new ug1(this, this.w, this.resourceProvider);
        this.E0 = ug1Var;
        xuVar4.setItemAnimator(ug1Var);
        this.E0.Q = true;
        this.w.setLayoutAnimation(null);
        rs rsVar = new rs(this);
        this.y = rsVar;
        rsVar.i1(1);
        this.y.k1(true);
        this.w.setLayoutManager(this.y);
        v07 v07Var = new v07(this.w, this.y);
        this.E = v07Var;
        v07Var.n = new ig1(this);
        v07Var.r = this.M0;
        this.Y.addView(this.w, n0f.c(-1.0f, -1));
        this.w.setOnScrollListener(new y(this));
        this.glassEngine.b(this.w);
        int i5 = this.i0;
        if (i5 != -1) {
            this.y.g1(i5, this.j0);
            this.i0 = -1;
        }
        p02 p02Var = new p02(context);
        this.X = p02Var;
        p02Var.setup(this.b);
        this.X.setFadeZoneTop(ul.M(2.0f) + a.getCurrentActionBarHeight() + ul.m);
        this.X.setFadeHeightTop(ul.M(60.0f));
        this.X.setFadeZoneBottom(ul.M(7.0f) + ul.M(44.0f) + ul.M(9.0f) + ul.n);
        this.X.setFadeHeightBottom(ul.M(60.0f));
        this.Y.addView(this.X, n0f.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.n = frameLayout2;
        frameLayout2.setVisibility(4);
        this.Y.addView(this.n, n0f.e(-1, -1, 51));
        View view = new View(context);
        this.r = view;
        view.setBackground(new m1a(this.r, this.Y, ul.M(18.0f), svb.f2));
        this.n.addView(this.r, n0f.e(36, 36, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.s = radialProgressView;
        radialProgressView.setSize(ul.M(28.0f));
        this.s.setProgressColor(svb.x0(null, i2, false));
        this.n.addView(this.s, n0f.e(32, 32, 17));
        km1 km1Var = new km1(context);
        this.N = km1Var;
        km1Var.setAlpha(0.0f);
        this.N.setImportantForAccessibility(2);
        this.Y.addView(this.N, n0f.d(-2, -2.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        this.Y.addView(this.actionBar);
        nvb nvbVar = this.resourceProvider;
        mw1 mw1Var = new mw1(context, nvbVar, c2e.b(nvbVar), nm0Var);
        this.H = mw1Var;
        mw1Var.setTotalVisibilityFactor(1.0f);
        this.H.setTranslationY(-ul.n);
        this.H.c(4, true, false);
        mw1 mw1Var2 = this.H;
        lm0 c = mw1Var2.n.c(mw1Var2, null, false);
        c.q(mw1Var2.r);
        er8.r(c, ul.M(22.0f), 6.0f);
        mw1Var2.w = c;
        this.Y.addView(this.H, n0f.d(-1, 56.0f, 80, 54.0f, 0.0f, 0.0f, 3.0f));
        TextView textView = new TextView(context);
        this.G = textView;
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final dh1 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                dh1 dh1Var = this.b;
                switch (b) {
                    case 0:
                        if (dh1Var.getParentActivity() != null) {
                            lb lbVar = new lb(dh1Var, dh1Var.w0, dh1Var.y0, dh1Var.f.megagroup);
                            lbVar.U0(dh1Var.v0);
                            lbVar.X1 = new ig1(dh1Var);
                            dh1Var.showDialog(lbVar);
                            return;
                        }
                        return;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(dh1Var.getParentActivity());
                        boolean z = dh1Var.f.megagroup;
                        wd wdVar = alertDialog$Builder.a;
                        if (z) {
                            wdVar.U = ul.U2(fg6.M0(2131750935, null));
                        } else {
                            wdVar.U = ul.U2(fg6.M0(2131750934, null));
                        }
                        alertDialog$Builder.j(fg6.M0(2131747506, null), null);
                        wdVar.S = fg6.M0(2131750933, null);
                        dh1Var.showDialog(wdVar);
                        return;
                    default:
                        if (dh1Var.getParentActivity() != null) {
                            ul.v1(dh1Var.O.getSearchField());
                            dh1Var.showDialog((qy0) xj.o(dh1Var.getParentActivity(), new gg1(dh1Var, (byte) 0), null).a);
                            return;
                        }
                        return;
                }
            }
        });
        this.G.setTextSize(1, 15.0f);
        this.G.setTypeface(ul.o());
        qwb.X(this.G, svb.sf, null);
        this.G.setText(fg6.M0(2131745656, null));
        this.G.setPadding(ul.M(24.0f), 0, ul.M(24.0f), 0);
        this.H.getContainer().addView(this.G, n0f.e(-2, -2, 17));
        this.H.f.add(this.G);
        this.H.d(false);
        this.H.b[4] = new View.OnClickListener(this) {
            public final dh1 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                dh1 dh1Var = this.b;
                switch (b) {
                    case 0:
                        if (dh1Var.getParentActivity() != null) {
                            lb lbVar = new lb(dh1Var, dh1Var.w0, dh1Var.y0, dh1Var.f.megagroup);
                            lbVar.U0(dh1Var.v0);
                            lbVar.X1 = new ig1(dh1Var);
                            dh1Var.showDialog(lbVar);
                            return;
                        }
                        return;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(dh1Var.getParentActivity());
                        boolean z = dh1Var.f.megagroup;
                        wd wdVar = alertDialog$Builder.a;
                        if (z) {
                            wdVar.U = ul.U2(fg6.M0(2131750935, null));
                        } else {
                            wdVar.U = ul.U2(fg6.M0(2131750934, null));
                        }
                        alertDialog$Builder.j(fg6.M0(2131747506, null), null);
                        wdVar.S = fg6.M0(2131750933, null);
                        dh1Var.showDialog(wdVar);
                        return;
                    default:
                        if (dh1Var.getParentActivity() != null) {
                            ul.v1(dh1Var.O.getSearchField());
                            dh1Var.showDialog((qy0) xj.o(dh1Var.getParentActivity(), new gg1(dh1Var, (byte) 0), null).a);
                            return;
                        }
                        return;
                }
            }
        };
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.b0 = frameLayout3;
        frameLayout3.setWillNotDraw(false);
        this.b0.setVisibility(4);
        this.b0.setFocusable(true);
        this.b0.setFocusableInTouchMode(true);
        this.b0.setClickable(true);
        this.b0.setPadding(0, ul.M(3.0f), 0, 0);
        this.Y.addView(this.b0, n0f.e(-1, 51, 80));
        ImageView imageView2 = new ImageView(context);
        this.c0 = imageView2;
        imageView2.setScaleType(scaleType);
        this.c0.setImageResource(2131232084);
        qwb.s(this.c0, svb.pf, null, PorterDuff.Mode.MULTIPLY);
        this.b0.addView(this.c0, n0f.e(48, 48, 53));
        this.c0.setOnClickListener(new View.OnClickListener(this) {
            public final dh1 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                dh1 dh1Var = this.b;
                switch (b) {
                    case 0:
                        if (dh1Var.getParentActivity() != null) {
                            lb lbVar = new lb(dh1Var, dh1Var.w0, dh1Var.y0, dh1Var.f.megagroup);
                            lbVar.U0(dh1Var.v0);
                            lbVar.X1 = new ig1(dh1Var);
                            dh1Var.showDialog(lbVar);
                            return;
                        }
                        return;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(dh1Var.getParentActivity());
                        boolean z = dh1Var.f.megagroup;
                        wd wdVar = alertDialog$Builder.a;
                        if (z) {
                            wdVar.U = ul.U2(fg6.M0(2131750935, null));
                        } else {
                            wdVar.U = ul.U2(fg6.M0(2131750934, null));
                        }
                        alertDialog$Builder.j(fg6.M0(2131747506, null), null);
                        wdVar.S = fg6.M0(2131750933, null);
                        dh1Var.showDialog(wdVar);
                        return;
                    default:
                        if (dh1Var.getParentActivity() != null) {
                            ul.v1(dh1Var.O.getSearchField());
                            dh1Var.showDialog((qy0) xj.o(dh1Var.getParentActivity(), new gg1(dh1Var, (byte) 0), null).a);
                            return;
                        }
                        return;
                }
            }
        });
        tta ttaVar = new tta(context);
        this.d0 = ttaVar;
        qwb.W(ttaVar, svb.qf, null);
        this.d0.setTextSize(15);
        this.d0.setTypeface(ul.o());
        this.b0.addView(this.d0, n0f.d(-1, -2.0f, 19, 108.0f, 0.0f, 0.0f, 0.0f));
        this.F.D(true);
        if (this.t0 && this.p0.isEmpty()) {
            ul.V3(this.n, true, 0.3f, true, true);
            this.w.setEmptyView(null);
        } else {
            ul.V3(this.n, false, 0.3f, true, true);
            this.w.setEmptyView(this.I);
        }
        xu xuVar5 = this.w;
        xuVar5.X1 = true;
        xuVar5.Y1 = true;
        UndoView undoView = new UndoView(context);
        this.x = undoView;
        undoView.setAdditionalTranslationY(ul.M(51.0f));
        this.Y.addView(this.x, n0f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        g1();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        qd2 qd2Var;
        k97 messageObject;
        qd2 qd2Var2;
        k97 messageObject2;
        qd2 qd2Var3;
        k97 messageObject3;
        boolean z;
        if (i == yt7.n4) {
            xu xuVar = this.w;
            if (xuVar != null) {
                xuVar.m1();
                return;
            }
            return;
        }
        if (i == yt7.j2) {
            if (((k97) objArr[0]).h4()) {
                MediaController.z().s0(N0(true), this.f0, this.e0, true);
                int childCount = this.w.getChildCount();
                int i3 = 0;
                while (true) {
                    if (i3 < childCount) {
                        View childAt = this.w.getChildAt(i3);
                        if (childAt instanceof qd2) {
                            qd2 qd2Var4 = (qd2) childAt;
                            k97 messageObject4 = qd2Var4.getMessageObject();
                            if (this.e0 != null && messageObject4.h4() && MediaController.z().H(messageObject4)) {
                                ImageReceiver photoImage = qd2Var4.getPhotoImage();
                                this.e0.setTranslationX(photoImage.L0);
                                this.e0.setTranslationY(qd2Var4.getTop() + this.fragmentView.getPaddingTop() + photoImage.M0);
                                this.fragmentView.invalidate();
                                this.e0.invalidate();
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
                if (this.e0 != null) {
                    k97 k97Var = MediaController.z().v0;
                    if (!z) {
                        this.e0.setTranslationY((-ul.u) - 100);
                        this.fragmentView.invalidate();
                        if (k97Var != null && k97Var.h4() && (this.W || MediaController.z().I0 != null)) {
                            MediaController.z().m0(false);
                        }
                    } else {
                        MediaController.z().m0(true);
                    }
                }
            }
            xu xuVar2 = this.w;
            if (xuVar2 != null) {
                int childCount2 = xuVar2.getChildCount();
                for (int i4 = 0; i4 < childCount2; i4++) {
                    View childAt2 = this.w.getChildAt(i4);
                    if ((childAt2 instanceof qd2) && (messageObject3 = (qd2Var3 = (qd2) childAt2).getMessageObject()) != null) {
                        if (!k97.R4(messageObject3.k) && !messageObject3.J3()) {
                            if (messageObject3.h4()) {
                                qd2Var3.o0(null, false);
                                if (!MediaController.z().H(messageObject3) && messageObject3.b0 != 0.0f) {
                                    messageObject3.H5();
                                    qd2Var3.invalidate();
                                }
                            }
                        } else {
                            qd2Var3.P3(false, true, false);
                        }
                    }
                }
            }
        } else if (i != yt7.h2 && i != yt7.i2) {
            if (i == yt7.g2) {
                Integer num = (Integer) objArr[0];
                xu xuVar3 = this.w;
                if (xuVar3 != null) {
                    int childCount3 = xuVar3.getChildCount();
                    for (int i5 = 0; i5 < childCount3; i5++) {
                        View childAt3 = this.w.getChildAt(i5);
                        if ((childAt3 instanceof qd2) && (messageObject2 = (qd2Var2 = (qd2) childAt3).getMessageObject()) != null && messageObject2.f1() == num.intValue()) {
                            k97 k97Var2 = MediaController.z().v0;
                            if (k97Var2 != null) {
                                messageObject2.b0 = k97Var2.b0;
                                messageObject2.i0 = k97Var2.i0;
                                messageObject2.j0 = k97Var2.j0;
                                qd2Var2.U3();
                                return;
                            }
                            return;
                        }
                    }
                }
            } else if (i == yt7.E4 && this.fragmentView != null) {
                this.Y.P(svb.r0());
                this.r.invalidate();
                zb zbVar = this.M;
                if (zbVar != null) {
                    zbVar.invalidate();
                }
                this.w.m1();
            }
        } else {
            xu xuVar4 = this.w;
            if (xuVar4 != null) {
                int childCount4 = xuVar4.getChildCount();
                for (int i6 = 0; i6 < childCount4; i6++) {
                    View childAt4 = this.w.getChildAt(i6);
                    if ((childAt4 instanceof qd2) && (messageObject = (qd2Var = (qd2) childAt4).getMessageObject()) != null) {
                        if (!k97.R4(messageObject.k) && !messageObject.J3()) {
                            if (messageObject.h4() && !MediaController.z().H(messageObject)) {
                                qd2Var.o0(null, true);
                            }
                        } else {
                            qd2Var.P3(false, true, false);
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

    public final void e1(TLRPC.TL_messages_exportedChatInvite tL_messages_exportedChatInvite, HashMap hashMap) {
        qh7 messagesController = getMessagesController();
        TLRPC.Chat chat = this.f;
        TLRPC.ChatFull N0 = messagesController.N0(chat.id);
        lx5 lx5Var = new lx5(this.Y.getContext(), (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInvite.invite, N0, hashMap, this, N0.id, false, se2.T(chat));
        lx5Var.Z1 = new sg1(this);
        lx5Var.show();
    }

    public final void g1() {
        if (this.M == null) {
            return;
        }
        if (!TextUtils.isEmpty(this.x0)) {
            this.L.setVisibility(8);
            this.M.setPadding(ul.M(8.0f), ul.M(3.0f), ul.M(8.0f), ul.M(3.0f));
            this.M.setText(ul.U2(fg6.M0(2131747880, null)));
        } else if (this.y0 == null && this.w0 == null) {
            this.L.setVisibility(0);
            this.M.setPadding(ul.M(16.0f), ul.M(16.0f), ul.M(16.0f), ul.M(16.0f));
            boolean z = this.f.megagroup;
            zb zbVar = this.M;
            if (z) {
                SpannableStringBuilder U2 = ul.U2(fg6.M0(2131750970, null));
                f1(U2);
                zbVar.setText(U2);
                return;
            }
            SpannableStringBuilder U22 = ul.U2(fg6.M0(2131750969, null));
            f1(U22);
            zbVar.setText(U22);
        } else {
            this.L.setVisibility(8);
            this.M.setPadding(ul.M(8.0f), ul.M(3.0f), ul.M(8.0f), ul.M(3.0f));
            this.M.setText(ul.U2(fg6.M0(2131747879, null)));
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new swb(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Ee));
        arrayList.add(new swb(this.actionBar, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.G8));
        arrayList.add(new swb(this.actionBar, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.E8));
        arrayList.add(new swb(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.F8));
        arrayList.add(new swb(this.J.getTitleTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.A8));
        arrayList.add(new swb(this.w, 0, new Class[]{qd2.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.Sb));
        arrayList.add(new swb(this.w, 0, new Class[]{qd2.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.Nd));
        arrayList.add(new swb(this.w, 0, new Class[]{qd2.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.Tb));
        arrayList.add(new swb(this.w, 0, new Class[]{qd2.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.Vd));
        arrayList.add(new swb(this.w, 0, new Class[]{qd2.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.Zb));
        arrayList.add(new swb(this.w, 0, new Class[]{qd2.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.Wd));
        arrayList.add(new swb(this.w, 0, new Class[]{qd2.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.ac));
        arrayList.add(new swb(this.w, 0, new Class[]{qd2.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.nc));
        arrayList.add(new swb(this.w, 0, new Class[]{qd2.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.pc));
        arrayList.add(new swb(this.w, 0, new Class[]{qd2.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.oc));
        arrayList.add(new swb(this.w, 0, new Class[]{qd2.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.gf));
        arrayList.add(new swb(this.w, 131072, new Class[]{wg2.class}, new String[]{"backgroundLayout"}, (Drawable[]) null, (rwb) null, svb.xf));
        View view = this.r;
        int i = svb.cd;
        arrayList.add(new swb(view, 536870912, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i));
        arrayList.add(new swb(this.M, 536870912, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i));
        return arrayList;
    }

    public final void h1() {
        km1 km1Var;
        k97 messageObject;
        int i;
        xu xuVar = this.w;
        if (xuVar == null) {
            return;
        }
        int childCount = xuVar.getChildCount();
        int measuredHeight = this.w.getMeasuredHeight();
        int i2 = Integer.MAX_VALUE;
        boolean z = false;
        int i3 = Integer.MAX_VALUE;
        boolean z2 = false;
        qd2 qd2Var = null;
        View view = null;
        View view2 = null;
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = this.w.getChildAt(i4);
            if (childAt instanceof yd2) {
                yd2 yd2Var = (yd2) childAt;
                float y = (childAt.getY() + this.actionBar.getMeasuredHeight()) - this.Y.getBackgroundTranslationY();
                int backgroundSizeY = this.Y.getBackgroundSizeY();
                yd2Var.f = y;
                yd2Var.h = backgroundSizeY;
            } else if (childAt instanceof qd2) {
                qd2 qd2Var2 = (qd2) childAt;
                int top = qd2Var2.getTop();
                qd2Var2.getBottom();
                if (top >= 0) {
                    i = 0;
                } else {
                    i = -top;
                }
                int measuredHeight2 = qd2Var2.getMeasuredHeight();
                if (measuredHeight2 > measuredHeight) {
                    measuredHeight2 = i + measuredHeight;
                }
                qd2Var2.B3(i, measuredHeight2 - i, (this.Y.getHeightWithKeyboard() - ul.M(48.0f)) - this.w.getTop(), 0.0f, (childAt.getY() + this.actionBar.getMeasuredHeight()) - this.Y.getBackgroundTranslationY(), this.Y.getMeasuredWidth(), this.Y.getBackgroundSizeY(), 0, 0, 0);
                k97 messageObject2 = qd2Var2.getMessageObject();
                if (this.e0 != null && messageObject2.h4() && MediaController.z().H(messageObject2)) {
                    ImageReceiver photoImage = qd2Var2.getPhotoImage();
                    this.e0.setTranslationX(photoImage.L0);
                    this.e0.setTranslationY(this.fragmentView.getPaddingTop() + top + photoImage.M0);
                    this.fragmentView.invalidate();
                    this.e0.invalidate();
                    z2 = true;
                }
            } else if (childAt instanceof km1) {
                km1 km1Var2 = (km1) childAt;
                km1Var2.j0((childAt.getY() + this.actionBar.getMeasuredHeight()) - this.Y.getBackgroundTranslationY(), this.Y.getBackgroundSizeY());
                if (km1Var2.S()) {
                    km1Var2.invalidate();
                }
            }
            if (childAt.getBottom() > this.w.getPaddingTop()) {
                int bottom = childAt.getBottom();
                if (bottom < i2) {
                    if ((childAt instanceof qd2) || (childAt instanceof km1)) {
                        qd2Var = childAt;
                    }
                    i2 = bottom;
                    view2 = childAt;
                }
                ug1 ug1Var = this.E0;
                if ((ug1Var == null || (!ug1Var.Z(childAt) && !this.E0.Y(childAt))) && (childAt instanceof km1) && ((km1) childAt).getMessageObject().l0) {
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
        ld ldVar = this.e0;
        if (ldVar != null) {
            if (!z2) {
                ldVar.setTranslationY((-ul.u) - 100);
                this.fragmentView.invalidate();
                k97 k97Var = MediaController.z().v0;
                if (k97Var != null && k97Var.h4() && this.W) {
                    MediaController.z().m0(false);
                }
            } else {
                MediaController.z().m0(true);
            }
        }
        if (qd2Var != null) {
            if (qd2Var instanceof qd2) {
                messageObject = qd2Var.getMessageObject();
            } else {
                messageObject = ((km1) qd2Var).getMessageObject();
            }
            this.N.h0(messageObject.k.date, false, true);
        }
        this.Q = false;
        if (!(view2 instanceof qd2) && !(view2 instanceof km1)) {
            z = true;
        }
        this.R = z;
        if (view != null) {
            if (view.getTop() <= this.w.getPaddingTop() && !this.R) {
                if (view.getAlpha() != 0.0f) {
                    view.setAlpha(0.0f);
                }
                AnimatorSet animatorSet = this.S;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    this.S = null;
                }
                if (this.N.getTag() == null) {
                    this.N.setTag(1);
                }
                if (this.N.getAlpha() != 1.0f) {
                    this.N.setAlpha(1.0f);
                }
                this.Q = true;
            } else {
                if (view.getAlpha() != 1.0f) {
                    view.setAlpha(1.0f);
                }
                Q0(!this.R);
            }
            int bottom2 = view.getBottom() - this.w.getPaddingTop();
            if (bottom2 > this.N.getMeasuredHeight() && bottom2 < (this.N.getMeasuredHeight() << 1)) {
                this.N.setTranslationY(((-km1Var.getMeasuredHeight()) << 1) + bottom2);
                return;
            }
            this.N.setTranslationY(0.0f);
            return;
        }
        Q0(true);
        this.N.setTranslationY(0.0f);
    }

    public final void i1() {
        boolean z;
        xu xuVar = this.w;
        if (xuVar != null) {
            int childCount = xuVar.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.w.getChildAt(i);
                boolean z2 = true;
                if (childAt instanceof qd2) {
                    qd2 qd2Var = (qd2) childAt;
                    k97 messageObject = qd2Var.getMessageObject();
                    if (messageObject != null) {
                        if (!this.actionBar.C()) {
                            qd2Var.setDrawSelectionBackground(false);
                            qd2Var.j3(false, true);
                            qd2Var.l3(false, false, true);
                        }
                        if (this.I0 != Integer.MAX_VALUE && messageObject.M1() == this.I0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        qd2Var.setHighlighted(z);
                        if (this.I0 != Integer.MAX_VALUE) {
                            lg1 lg1Var = this.J0;
                            if (lg1Var != null) {
                                ul.r(lg1Var);
                            }
                            lg1 lg1Var2 = new lg1(this, (byte) 0);
                            this.J0 = lg1Var2;
                            ul.f3(lg1Var2, 1000L);
                        }
                        if (!TextUtils.isEmpty(this.x0)) {
                            qd2Var.s3(this.x0);
                        } else {
                            qd2Var.s3(null);
                        }
                        if (this.w.getScrollState() == 0) {
                            z2 = false;
                        }
                        qd2Var.setSpoilersSuppressed(z2);
                    }
                } else if (childAt instanceof km1) {
                    km1 km1Var = (km1) childAt;
                    km1Var.setMessageObject(km1Var.getMessageObject());
                    if (this.w.getScrollState() == 0) {
                        z2 = false;
                    }
                    km1Var.setSpoilersSuppressed(z2);
                }
            }
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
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
        yt7.e().b(this, yt7.n4);
        yt7.f(this.currentAccount).b(this, yt7.j2);
        yt7.f(this.currentAccount).b(this, yt7.i2);
        yt7.f(this.currentAccount).b(this, yt7.h2);
        yt7.f(this.currentAccount).b(this, yt7.g2);
        yt7.e().b(this, yt7.E4);
        X0(true);
        TLRPC.TL_channels_getParticipants tL_channels_getParticipants = new TLRPC.TL_channels_getParticipants();
        tL_channels_getParticipants.channel = qh7.i1(this.f);
        tL_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsAdmins();
        tL_channels_getParticipants.offset = 0;
        tL_channels_getParticipants.limit = 200;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_getParticipants, new hg1(this, (byte) 4)), this.classGuid);
        setBulletinDelegate(new tz((byte) 4));
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        yt7.e().n(this, yt7.n4);
        yt7.f(this.currentAccount).n(this, yt7.j2);
        yt7.f(this.currentAccount).n(this, yt7.i2);
        yt7.f(this.currentAccount).n(this, yt7.h2);
        yt7.f(this.currentAccount).n(this, yt7.g2);
        yt7.e().n(this, yt7.E4);
        this.z0.e();
    }

    @Override
    public final void onPause() {
        super.onPause();
        bh1 bh1Var = this.Y;
        if (bh1Var != null) {
            b4d b4dVar = bh1Var.w;
            if (b4dVar != null) {
                b4dVar.b(false);
            }
            bh1Var.G = true;
        }
        UndoView undoView = this.x;
        if (undoView != null) {
            undoView.d(0, true);
        }
        this.k0 = true;
        this.l0 = true;
        dl4 dl4Var = dl4.f;
        if (dl4Var != null && dl4Var.a) {
            dl4 t = dl4.t();
            if (t.a) {
                int i = gd0.G;
                ((wc0) t.d).b(false);
            }
        }
    }

    @Override
    public final void onRemoveFromParent() {
        MediaController.z().s0(this.g0, null, null, false);
        super.onRemoveFromParent();
    }

    @Override
    public final void onResume() {
        super.onResume();
        System.currentTimeMillis();
        bh1 bh1Var = this.Y;
        if (bh1Var != null) {
            b4d b4dVar = bh1Var.w;
            if (b4dVar != null) {
                b4dVar.b(true);
            }
            bh1Var.G = false;
        }
        this.k0 = false;
        L0(false);
        if (this.l0) {
            this.l0 = false;
            ah1 ah1Var = this.F;
            if (ah1Var != null) {
                ah1Var.f();
            }
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            RadialProgressView radialProgressView = this.s;
            if (radialProgressView != null) {
                radialProgressView.setProgressColor(svb.x0(null, svb.Zc, false));
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            this.z0.e();
        }
    }

    @Override
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        if (z) {
            this.z0.d();
        }
    }
}
