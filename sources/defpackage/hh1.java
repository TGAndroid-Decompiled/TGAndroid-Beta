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
public final class hh1 extends e implements zu7 {
    public static int R0 = 10;
    public static final int[] S0 = {dv7.V, dv7.r, dv7.s, dv7.C, dv7.I0};
    public final HashMap A0;
    public HashMap B0;
    public boolean C0;
    public final vg1 D0;
    public z17 E;
    public yg1 E0;
    public eh1 F;
    public final ArrayList F0;
    public TextView G;
    public final wn6 G0;
    public qw1 H;
    public tg1 H0;
    public FrameLayout I;
    public int I0;
    public ca2 J;
    public pg1 J0;
    public LinearLayout K;
    public vd2 K0;
    public ImageView L;
    public int L0;
    public ac M;
    public final gh1 M0;
    public pm1 N;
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
    public t02 X;
    public fh1 Y;
    public pa7 Z;
    public final w45 a;
    public TLRPC.ChannelParticipant a0;
    public final sm0 b;
    public FrameLayout b0;
    public final sm0 c;
    public ImageView c0;
    public final et3 d;
    public qua d0;
    public final int e;
    public kd e0;
    public final TLRPC.Chat f;
    public gy f0;
    public TextureView g0;
    public final ArrayList h;
    private Path h0;
    public int i0;
    public int j0;
    public boolean k0;
    public boolean l0;
    public final wn6 m0;
    public FrameLayout n;
    public final wn6 n0;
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
    public cv w;
    public TLRPC.TL_channelAdminLogEventsFilter w0;
    public UndoView x;
    public String x0;
    public xs y;
    public wn6 y0;
    public final po z0;

    public hh1(TLRPC.Chat chat) {
        super(null);
        int M;
        int M2;
        this.h = new ArrayList();
        this.U = new int[]{2};
        this.i0 = -1;
        this.j0 = 0;
        this.k0 = true;
        this.l0 = false;
        this.m0 = new wn6();
        this.n0 = new wn6();
        this.o0 = new HashMap();
        this.p0 = new ArrayList();
        this.q0 = new ArrayList();
        this.r0 = new HashSet();
        this.w0 = null;
        this.x0 = "";
        this.z0 = new po(S0);
        this.A0 = new HashMap();
        this.D0 = new vg1(this);
        this.F0 = new ArrayList();
        this.G0 = new wn6();
        this.I0 = Integer.MAX_VALUE;
        this.M0 = new gh1(this);
        this.O0 = -1;
        this.Q0 = new RectF();
        y35 y35Var = this.glassEngine;
        y35Var.a = new mg1(this);
        ?? obj = new Object();
        this.a = obj;
        sm0 sm0Var = new sm0(obj, obj, obj);
        this.b = sm0Var;
        sm0Var.j = y35Var;
        if (Build.VERSION.SDK_INT >= 31 && bna.f()) {
            et3 et3Var = new et3(false);
            this.d = et3Var;
            this.glassEngine.a(et3Var);
            v45 v45Var = new v45(obj);
            v45Var.d = et3Var;
            v45Var.e = -3;
            v45Var.f = obj;
            if (be6.e(262144)) {
                v45 v45Var2 = new v45(obj);
                v45Var2.d = et3Var;
                v45Var2.e = -2;
                v45Var2.f = obj;
                sm0 sm0Var2 = new sm0(v45Var2, v45Var2, v45Var2);
                this.c = sm0Var2;
                sm0Var2.j = this.glassEngine;
                if (be6.e(262144)) {
                    M2 = bm.M(8.0f);
                } else {
                    M2 = bm.M(48.0f);
                }
                sm0Var2.d = M2;
                sm0Var2.e = M2;
                sm0Var2.k = true;
                this.e = 0;
            } else {
                sm0 sm0Var3 = new sm0(v45Var, v45Var, v45Var);
                this.c = sm0Var3;
                sm0Var3.j = this.glassEngine;
                if (be6.e(262144)) {
                    M = bm.M(8.0f);
                } else {
                    M = bm.M(48.0f);
                }
                sm0Var3.d = M;
                sm0Var3.e = M;
                this.e = bm.M(48.0f);
            }
        } else {
            this.d = null;
            this.e = 0;
            sm0 sm0Var4 = new sm0(obj, obj, obj);
            this.c = sm0Var4;
            sm0Var4.j = this.glassEngine;
        }
        this.f = chat;
    }

    public static p09 P0(CharSequence charSequence) {
        wo2[] wo2VarArr;
        if (charSequence instanceof Spannable) {
            for (wo2 wo2Var : (wo2[]) ((Spannable) charSequence).getSpans(0, charSequence.length(), wo2.class)) {
                if (wo2Var != null) {
                    Drawable drawable = wo2Var.c;
                    if (drawable instanceof p09) {
                        return (p09) drawable;
                    }
                }
            }
            return null;
        }
        return null;
    }

    public static void d1(int i, pa7 pa7Var) {
        if (pa7Var == null) {
            return;
        }
        if (i <= 0) {
            TLRPC.ReplyMarkup replyMarkup = pa7Var.k.reply_markup;
            if (replyMarkup instanceof TLRPC.TL_replyInlineMarkup) {
                ((TLRPC.TL_replyInlineMarkup) replyMarkup).rows.clear();
            }
            TLRPC.ReplyMarkup replyMarkup2 = pa7Var.k.reply_markup;
            if (replyMarkup2 instanceof TLRPC.TL_replyKeyboardMarkup) {
                ((TLRPC.TL_replyKeyboardMarkup) replyMarkup2).rows.clear();
            }
        } else {
            TLRPC.TL_replyInlineMarkup tL_replyInlineMarkup = new TLRPC.TL_replyInlineMarkup();
            pa7Var.k.reply_markup = tL_replyInlineMarkup;
            TL_keyboard.TL_keyboardInlineButtonRow tL_keyboardInlineButtonRow = new TL_keyboard.TL_keyboardInlineButtonRow();
            tL_replyInlineMarkup.rows.add(tL_keyboardInlineButtonRow);
            TL_keyboard.TL_keyboardInlineButton tL_keyboardInlineButton = new TL_keyboard.TL_keyboardInlineButton();
            tL_keyboardInlineButton.text = kh6.G(i, "EventLogExpandMore", new Object[0]);
            tL_keyboardInlineButtonRow.buttons.add(tL_keyboardInlineButton);
        }
        pa7Var.j5();
    }

    public static CharSequence f1(SpannableStringBuilder spannableStringBuilder) {
        int t = bm.t(spannableStringBuilder, "\n\n");
        if (t >= 0 && Build.VERSION.SDK_INT >= 29) {
            hm1.j();
            spannableStringBuilder.setSpan(hm1.g(bm.M(8.0f)), t + 1, t + 2, 33);
        }
        return spannableStringBuilder;
    }

    public static int n0(hh1 hh1Var) {
        return hh1Var.currentAccount;
    }

    public static int o0(hh1 hh1Var) {
        return hh1Var.currentAccount;
    }

    public static int p0(hh1 hh1Var) {
        return hh1Var.classGuid;
    }

    public static a w0(hh1 hh1Var) {
        return hh1Var.actionBar;
    }

    public static a x0(hh1 hh1Var) {
        return hh1Var.actionBar;
    }

    public static a y0(hh1 hh1Var) {
        return hh1Var.actionBar;
    }

    public final pa7 I0(long j, long j2, ArrayList arrayList, boolean z, boolean z2) {
        pa7 pa7Var;
        pa7 pa7Var2;
        String str;
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.q0;
            pa7Var = null;
            if (i < arrayList2.size()) {
                pa7Var2 = (pa7) arrayList2.get(i);
                if (pa7Var2 != null && pa7Var2.U == 1 && pa7Var2.J0 == j) {
                    break;
                }
                i++;
            } else {
                pa7Var2 = null;
                break;
            }
        }
        if (pa7Var2 == null) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.dialog_id = -this.f.id;
            tL_message.id = -1;
            try {
                tL_message.date = ((pa7) arrayList.get(0)).k.date;
            } catch (Exception e) {
                mf4.g(e, true);
            }
            pa7Var2 = new pa7(this.currentAccount, tL_message, false, false);
        }
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j2));
        pa7Var2.U = 1;
        if (z2 && arrayList.size() > 1) {
            pa7Var2.J0 = j;
        } else {
            pa7Var2.J0 = -1L;
        }
        String join = TextUtils.join(", ", Collection.EL.stream(arrayList).map(new h10((byte) 2)).distinct().map(new ng1(this, (byte) 0)).filter(new yh((byte) 2)).limit(4L).toArray());
        if (z2) {
            str = "EventLogDeletedMultipleMessagesToExpand";
        } else {
            str = "EventLogDeletedMultipleMessages";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(pa7.F5(kh6.G(arrayList.size(), str, join), "un1", X1));
        if (z2 && arrayList.size() > 1) {
            p09 P0 = P0(pa7Var2.v);
            int i2 = 2131750993;
            if (P0 == null) {
                if (z) {
                    i2 = 2131750994;
                }
                P0 = new p09(kh6.M0(i2, null));
                Typeface o = bm.o();
                ho hoVar = P0.a;
                hoVar.x(o);
                hoVar.w(bm.M(10.0f));
                if (P0.c != -1) {
                    P0.c = -1;
                    P0.invalidateSelf();
                }
                P0.a(503316480);
            } else {
                ho hoVar2 = P0.a;
                if (z) {
                    i2 = 2131750994;
                }
                hoVar2.t(kh6.M0(i2, null), false, true);
            }
            P0.setBounds(0, 0, P0.getIntrinsicWidth(), bm.M(17.33f));
            spannableStringBuilder.append((CharSequence) " S");
            spannableStringBuilder.setSpan(new wo2(0, P0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        pa7Var2.v = spannableStringBuilder;
        if (arrayList.size() > 0) {
            pa7Var = (pa7) k10.g(1, arrayList);
        }
        if (pa7Var != null) {
            long j3 = pa7Var.T;
            wn6 wn6Var = this.G0;
            if (!wn6Var.d(j3)) {
                long j4 = pa7Var.T;
                int i3 = R0;
                R0 = i3 + 1;
                wn6Var.k(j4, Integer.valueOf(i3));
            }
            pa7Var2.m1 = ((Integer) wn6Var.f(pa7Var.T)).intValue();
        }
        return pa7Var2;
    }

    public final void J0(android.os.Bundle r6, long r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hh1.J0(android.os.Bundle, long):void");
    }

    public final void K0(pa7 pa7Var) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = kh6.M0(2131689472, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        alertDialog$Builder.j(kh6.M0(2131747497, null), null);
        if (pa7Var.D == 3) {
            deVar.U = kh6.M0(2131747848, null);
        } else {
            deVar.U = kh6.a0(null, null, 2131747875, pa7Var.F0().mime_type);
        }
        showDialog(deVar);
    }

    public final void L0(boolean z) {
        int abs;
        xs xsVar = this.y;
        if (xsVar != null && !this.k0) {
            int K0 = xsVar.K0();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hh1.M0(android.view.View, float, float):boolean");
    }

    public final TextureView N0(boolean z) {
        if (this.parentLayout == null) {
            return null;
        }
        if (this.e0 == null) {
            kd kdVar = new kd((byte) 7, getParentActivity(), this);
            this.e0 = kdVar;
            kdVar.setOutlineProvider(new sj((byte) 2));
            this.e0.setClipToOutline(true);
            this.e0.setWillNotDraw(false);
            this.e0.setVisibility(4);
            gy gyVar = new gy(getParentActivity());
            this.f0 = gyVar;
            gyVar.setBackgroundColor(0);
            if (z) {
                this.e0.addView(this.f0, k1f.c(-1.0f, -1));
            }
            TextureView textureView = new TextureView(getParentActivity());
            this.g0 = textureView;
            textureView.setOpaque(false);
            this.f0.addView(this.g0, k1f.c(-1.0f, -1));
        }
        if (this.e0.getParent() == null) {
            fh1 fh1Var = this.Y;
            kd kdVar2 = this.e0;
            int i = bm.u;
            fh1Var.addView(kdVar2, 1, new FrameLayout.LayoutParams(i, i));
        }
        this.e0.setVisibility(4);
        this.f0.setDrawingReady(false);
        return this.g0;
    }

    public final void O0() {
        long j;
        pa7 pa7Var;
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
                pa7 pa7Var2 = (pa7) arrayList4.get(i3);
                if (pa7Var2 != null && (tL_channelAdminLogEvent2 = pa7Var2.L1) != null && (tL_channelAdminLogEvent2.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) {
                    j = tL_channelAdminLogEvent2.user_id;
                } else {
                    j = 0;
                }
                if (pa7Var2.m1 <= 0) {
                    int i4 = R0;
                    R0 = i4 + 1;
                    pa7Var2.m1 = i4;
                }
                int i5 = i3 + 1;
                if (i5 < arrayList4.size()) {
                    pa7Var = (pa7) arrayList4.get(i5);
                } else {
                    pa7Var = null;
                }
                if (pa7Var != null && (tL_channelAdminLogEvent = pa7Var.L1) != null && (tL_channelAdminLogEvent.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) {
                    j2 = tL_channelAdminLogEvent.user_id;
                } else {
                    j2 = 0;
                }
                if (j != 0) {
                    arrayList3.add(pa7Var2);
                } else {
                    arrayList2.add(pa7Var2);
                }
                if (j != j2 && !arrayList3.isEmpty()) {
                    TLRPC.ReplyMarkup replyMarkup = pa7Var2.k.reply_markup;
                    if ((replyMarkup instanceof TLRPC.TL_replyInlineMarkup) && !((TLRPC.TL_replyInlineMarkup) replyMarkup).rows.isEmpty()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    int size = arrayList2.size();
                    ArrayList arrayList5 = new ArrayList();
                    for (int size2 = arrayList3.size() - 1; size2 >= 0 && ((pa7) arrayList3.get(size2)).U == 1; size2--) {
                        arrayList5.add((pa7) arrayList3.remove(size2));
                    }
                    if (!arrayList3.isEmpty()) {
                        pa7 pa7Var3 = (pa7) k10.g(1, arrayList3);
                        if (TextUtils.isEmpty(this.x0) && arrayList3.size() > 3) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        Long valueOf = Long.valueOf(pa7Var3.T);
                        HashSet hashSet = this.r0;
                        if (!hashSet.contains(valueOf) && z2) {
                            d1(arrayList3.size() - 1, pa7Var3);
                            arrayList2.add(pa7Var3);
                        } else {
                            for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                                d1(0, (pa7) arrayList3.get(i6));
                            }
                            arrayList2.addAll(arrayList3);
                        }
                        TLRPC.ReplyMarkup replyMarkup2 = pa7Var3.k.reply_markup;
                        if ((replyMarkup2 instanceof TLRPC.TL_replyInlineMarkup) && !((TLRPC.TL_replyInlineMarkup) replyMarkup2).rows.isEmpty()) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (z != z3) {
                            pa7Var3.M1 = true;
                            eh1 eh1Var = this.F;
                            if (z) {
                                i = arrayList3.size() - 1;
                            } else {
                                i = 0;
                            }
                            eh1Var.g(i + size);
                            eh1 eh1Var2 = this.F;
                            if (z) {
                                i2 = arrayList3.size() - 1;
                            } else {
                                i2 = 0;
                            }
                            eh1Var2.g(size + i2 + 1);
                        }
                        long j3 = pa7Var2.T;
                        arrayList = arrayList3;
                        arrayList2.add(I0(j3, pa7Var2.L1.user_id, arrayList3, hashSet.contains(Long.valueOf(j3)), z2));
                    } else {
                        arrayList = arrayList3;
                    }
                    if (!arrayList5.isEmpty()) {
                        pa7 pa7Var4 = (pa7) k10.g(1, arrayList5);
                        arrayList2.addAll(arrayList5);
                        arrayList2.add(I0(pa7Var4.T, pa7Var4.L1.user_id, arrayList5, true, false));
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
                    this.S.addListener(new l91(this, (byte) 4));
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
        et3 et3Var;
        if (Build.VERSION.SDK_INT >= 31 && (et3Var = this.d) != null) {
            if (o2e.a(i, 4)) {
                i45 e = this.glassEngine.e();
                e.b(this.w.getY(), this.Y.getWidth(), this.w.getY() + this.w.getHeight());
                et3Var.h(e);
            }
            fh1 fh1Var = this.Y;
            Objects.requireNonNull(fh1Var);
            et3Var.e(new us0(fh1Var, (byte) 2), this.Y.getWidth(), this.Y.getHeight());
        }
    }

    public final void S0(int r21, java.util.ArrayList r22, java.lang.Integer r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hh1.S0(int, java.util.ArrayList, java.lang.Integer):void");
    }

    public final void T0(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, View view, float f, float f2) {
        int i;
        boolean z;
        boolean z2;
        ArrayList arrayList4 = arrayList;
        if (!arrayList4.isEmpty() && getParentActivity() != null) {
            int i2 = 0;
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232590, 0, getResourceProvider(), getParentActivity());
            actionBarPopupWindow$ActionBarPopupWindowLayout.setMinimumWidth(bm.M(200.0f));
            Rect rect = new Rect();
            getParentActivity().getResources().getDrawable(2131232590).mutate().getPadding(rect);
            lxb.h(nwb.G8, getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                if (arrayList4.get(i3) == null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(new l8(getParentActivity(), getResourceProvider()), k1f.o(-1, 8));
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
                    c8Var.setMinimumWidth(bm.M(200.0f));
                    c8Var.k((CharSequence) arrayList2.get(i3), ((Integer) arrayList3.get(i3)).intValue(), null);
                    if (((Integer) arrayList4.get(i3)).intValue() == 35) {
                        c8Var.d(getThemedColor(nwb.q7), getThemedColor(nwb.p7));
                    }
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                    c8Var.setOnClickListener(new dg(this, i3, arrayList4, (Integer) arrayList4.get(i3), (byte) 1));
                }
                i3++;
                arrayList4 = arrayList;
            }
            sg1 sg1Var = new sg1(this, this.Y.getContext(), (byte) 0);
            sg1Var.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, k1f.u(-2.0f, -2.0f, 3, 0.0f, 0.0f, 0.0f, 0.0f));
            sg1Var.setPopupWindowLayout(actionBarPopupWindow$ActionBarPopupWindowLayout);
            tg1 tg1Var = new tg1(this, sg1Var);
            this.H0 = tg1Var;
            tg1Var.e = true;
            tg1Var.c = (short) 220;
            tg1Var.setOutsideTouchable(true);
            this.H0.setClippingEnabled(true);
            this.H0.setAnimationStyle(2131755192);
            this.H0.setFocusable(true);
            sg1Var.measure(View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), Integer.MIN_VALUE));
            this.H0.setInputMethodMode(2);
            this.H0.setSoftInputMode(48);
            this.H0.getContentView().setFocusableInTouchMode(true);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
            int left = (((view.getLeft() + ((int) f)) - sg1Var.getMeasuredWidth()) + rect.left) - bm.M(28.0f);
            if (left < bm.M(6.0f)) {
                left = bm.M(6.0f);
            } else if (left > (this.w.getMeasuredWidth() - bm.M(6.0f)) - sg1Var.getMeasuredWidth()) {
                left = (this.w.getMeasuredWidth() - bm.M(6.0f)) - sg1Var.getMeasuredWidth();
            }
            if (bm.R1()) {
                int[] iArr = new int[2];
                this.fragmentView.getLocationInWindow(iArr);
                left += iArr[0];
            }
            int height = this.Y.getHeight();
            int M = bm.M(48.0f) + sg1Var.getMeasuredHeight();
            int J = this.Y.J();
            if (J > bm.M(20.0f)) {
                height += J;
            }
            if (M < height) {
                i = (int) (this.w.getY() + view.getTop() + f2);
                if ((M - rect.top) - rect.bottom > bm.M(240.0f)) {
                    i += bm.M(240.0f) - M;
                }
                if (i < this.w.getY() + bm.M(24.0f)) {
                    i = (int) (this.w.getY() + bm.M(24.0f));
                } else {
                    int i4 = height - M;
                    if (i > i4 - bm.M(8.0f)) {
                        i = i4 - bm.M(8.0f);
                    }
                }
            } else {
                if (!this.inBubbleMode) {
                    i2 = bm.m;
                }
                i = i2;
            }
            sg1Var.setMaxHeight(height - i);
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
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_users_getUsers, new lg1(this, (byte) 1));
                }
                this.v0.add(0, channelParticipant);
            }
            Dialog dialog = this.visibleDialog;
            if (dialog instanceof mb) {
                ((mb) dialog).U0(this.v0);
            }
        }
    }

    public final void V0(TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults) {
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        pa7 pa7Var;
        int i = 0;
        this.E0.N = false;
        a1(false);
        xi7.s1(this.currentAccount).k4(tL_channels_adminLogResults.users, false);
        xi7.s1(this.currentAccount).d4(tL_channels_adminLogResults.chats, false);
        ArrayList arrayList = this.p0;
        boolean z = false;
        for (int i2 = 0; i2 < tL_channels_adminLogResults.events.size(); i2++) {
            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = tL_channels_adminLogResults.events.get(i2);
            long j = tL_channelAdminLogEvent.id;
            wn6 wn6Var = this.m0;
            if (wn6Var.h(j) < 0) {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent.action;
                if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) {
                    TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin tL_channelAdminLogEventActionParticipantToggleAdmin = (TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) channelAdminLogEventAction;
                    if ((tL_channelAdminLogEventActionParticipantToggleAdmin.prev_participant instanceof TLRPC.TL_channelParticipantCreator) && !(tL_channelAdminLogEventActionParticipantToggleAdmin.new_participant instanceof TLRPC.TL_channelParticipantCreator)) {
                    }
                }
                this.P = Math.min(this.P, tL_channelAdminLogEvent.id);
                pa7 pa7Var2 = new pa7(this.currentAccount, tL_channelAdminLogEvent, arrayList, this.o0, this.f, this.U, false);
                if (pa7Var2.U >= 0) {
                    wn6Var.k(tL_channelAdminLogEvent.id, pa7Var2);
                }
                z = true;
            }
        }
        arrayList.size();
        ArrayList arrayList2 = new ArrayList();
        for (int size = arrayList.size(); size < arrayList.size(); size++) {
            pa7 pa7Var3 = (pa7) arrayList.get(size);
            if (pa7Var3 != null && pa7Var3.U != 0 && pa7Var3.M1() >= 0) {
                this.n0.k(pa7Var3.M1(), pa7Var3);
            }
            if (pa7Var3 != null && (message = pa7Var3.k) != null && (messageReplyHeader = message.reply_to) != null) {
                if (messageReplyHeader.reply_to_peer_id == null) {
                    int i3 = 0;
                    while (true) {
                        if (i3 < arrayList.size()) {
                            if (size != i3) {
                                pa7Var = (pa7) arrayList.get(i3);
                                if (pa7Var.U != 1 && pa7Var.M1() == messageReplyHeader.reply_to_msg_id) {
                                    break;
                                }
                            }
                            i3++;
                        } else {
                            pa7Var = null;
                            break;
                        }
                    }
                    if (pa7Var != null) {
                        pa7Var3.C = pa7Var;
                    }
                }
                arrayList2.add(pa7Var3);
            }
        }
        if (!arrayList2.isEmpty()) {
            dy6.d0(this.currentAccount).Z0(arrayList2, -this.f.id, 0, 0L, new pg1(this, (byte) 1), getClassGuid(), null);
        }
        O0();
        this.t0 = false;
        if (!z) {
            this.s0 = true;
        }
        bm.W3(this.n, false, 0.3f, true, true);
        this.w.setEmptyView(this.I);
        eh1 eh1Var = this.F;
        if (eh1Var != null) {
            eh1Var.f();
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
        xi7.s1(this.currentAccount).k4(tL_channels_adminLogResults.users, false);
        xi7.s1(this.currentAccount).d4(tL_channels_adminLogResults.chats, false);
        ArrayList arrayList = new ArrayList();
        HashMap hashMap = new HashMap();
        boolean z = false;
        for (int i = 0; i < tL_channels_adminLogResults.events.size(); i++) {
            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent2 = tL_channels_adminLogResults.events.get(i);
            long j = tL_channelAdminLogEvent2.id;
            wn6 wn6Var = this.m0;
            if (wn6Var.h(j) < 0) {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent2.action;
                if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) {
                    TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin tL_channelAdminLogEventActionParticipantToggleAdmin = (TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) channelAdminLogEventAction;
                    if ((tL_channelAdminLogEventActionParticipantToggleAdmin.prev_participant instanceof TLRPC.TL_channelParticipantCreator) && !(tL_channelAdminLogEventActionParticipantToggleAdmin.new_participant instanceof TLRPC.TL_channelParticipantCreator)) {
                    }
                }
                this.P = Math.min(this.P, tL_channelAdminLogEvent2.id);
                pa7 pa7Var = new pa7(this.currentAccount, tL_channelAdminLogEvent2, arrayList, hashMap, this.f, this.U, false);
                if (pa7Var.U >= 0 && (((tL_channelAdminLogEvent = pa7Var.L1) == null || !(tL_channelAdminLogEvent.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) && !wn6Var.d(tL_channelAdminLogEvent2.id))) {
                    this.p0.add(0, pa7Var);
                    wn6Var.k(tL_channelAdminLogEvent2.id, pa7Var);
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
        eh1 eh1Var;
        if (!this.t0) {
            ArrayList arrayList = this.p0;
            if (z) {
                this.P = Long.MAX_VALUE;
                FrameLayout frameLayout = this.n;
                if (frameLayout != null) {
                    bm.W3(frameLayout, true, 0.3f, true, true);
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
            tL_channels_getAdminLog.channel = xi7.i1(this.f);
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
                    tL_channels_getAdminLog.admins.add(xi7.s1(this.currentAccount).q1((TLRPC.User) this.y0.n(i)));
                }
            }
            g1();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_getAdminLog, new lg1(this, (byte) 3));
            if (z && (eh1Var = this.F) != null) {
                eh1Var.f();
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
        tL_channels_getAdminLog.channel = xi7.i1(this.f);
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
                tL_channels_getAdminLog.admins.add(xi7.s1(this.currentAccount).q1((TLRPC.User) this.y0.n(i)));
            }
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_getAdminLog, new lg1(this, (byte) 0));
    }

    public final void a1(boolean z) {
        int i;
        long j;
        cv cvVar = this.w;
        if (cvVar != null && this.y != null && cvVar.getChildCount() > 0) {
            if (z) {
                i = Integer.MAX_VALUE;
            } else {
                i = Integer.MIN_VALUE;
            }
            vd2 vd2Var = null;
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
                        vd2Var = childAt;
                        i2 = S;
                    } else {
                        if (top <= i) {
                        }
                        i = childAt.getTop();
                        vd2Var = childAt;
                        i2 = S;
                    }
                }
            }
            if (vd2Var != null) {
                if (vd2Var instanceof vd2) {
                    j = vd2Var.getMessageObject().T;
                } else if (vd2Var instanceof pm1) {
                    j = vd2Var.getMessageObject().T;
                } else {
                    j = 0;
                }
                this.N0 = j;
                this.O0 = i2;
                this.P0 = (this.w.getMeasuredHeight() - vd2Var.getBottom()) - this.w.getPaddingBottom();
            }
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(nwb.wj));
        hashSet.add(Integer.valueOf(nwb.vj));
        hashSet.add(Integer.valueOf(nwb.uj));
        hashSet.add(Integer.valueOf(nwb.wf));
        hashSet.add(Integer.valueOf(nwb.vf));
        hashSet.add(Integer.valueOf(nwb.Gc));
        hashSet.add(Integer.valueOf(nwb.hf));
        hashSet.add(Integer.valueOf(nwb.Ic));
        hashSet.add(Integer.valueOf(nwb.Hc));
        hashSet.add(Integer.valueOf(nwb.kf));
        hashSet.add(Integer.valueOf(nwb.jf));
        hashSet.add(Integer.valueOf(nwb.md));
        hashSet.add(Integer.valueOf(nwb.af));
        hashSet.add(Integer.valueOf(nwb.ld));
        hashSet.add(Integer.valueOf(nwb.Ze));
        hashSet.add(Integer.valueOf(nwb.Hb));
        hashSet.add(Integer.valueOf(nwb.Fc));
        hashSet.add(Integer.valueOf(nwb.Gb));
        hashSet.add(Integer.valueOf(nwb.Ec));
        hashSet.add(Integer.valueOf(nwb.Rb));
        hashSet.add(Integer.valueOf(nwb.Ld));
        hashSet.add(Integer.valueOf(nwb.Be));
        hashSet.add(Integer.valueOf(nwb.Cc));
        hashSet.add(Integer.valueOf(nwb.Ae));
        hashSet.add(Integer.valueOf(nwb.Bc));
        hashSet.add(Integer.valueOf(nwb.ze));
        hashSet.add(Integer.valueOf(nwb.Ac));
        hashSet.add(Integer.valueOf(nwb.ye));
        hashSet.add(Integer.valueOf(nwb.zc));
        hashSet.add(Integer.valueOf(nwb.xe));
        hashSet.add(Integer.valueOf(nwb.yc));
        hashSet.add(Integer.valueOf(nwb.we));
        hashSet.add(Integer.valueOf(nwb.xc));
        hashSet.add(Integer.valueOf(nwb.ve));
        hashSet.add(Integer.valueOf(nwb.wc));
        hashSet.add(Integer.valueOf(nwb.ue));
        hashSet.add(Integer.valueOf(nwb.vc));
        hashSet.add(Integer.valueOf(nwb.te));
        hashSet.add(Integer.valueOf(nwb.uc));
        hashSet.add(Integer.valueOf(nwb.se));
        hashSet.add(Integer.valueOf(nwb.tc));
        hashSet.add(Integer.valueOf(nwb.re));
        hashSet.add(Integer.valueOf(nwb.sc));
        hashSet.add(Integer.valueOf(nwb.qe));
        hashSet.add(Integer.valueOf(nwb.rc));
        hashSet.add(Integer.valueOf(nwb.pe));
        hashSet.add(Integer.valueOf(nwb.qc));
        hashSet.add(Integer.valueOf(nwb.me));
        hashSet.add(Integer.valueOf(nwb.oe));
        hashSet.add(Integer.valueOf(nwb.ne));
        hashSet.add(Integer.valueOf(nwb.le));
        hashSet.add(Integer.valueOf(nwb.mc));
        hashSet.add(Integer.valueOf(nwb.ke));
        hashSet.add(Integer.valueOf(nwb.lc));
        hashSet.add(Integer.valueOf(nwb.je));
        hashSet.add(Integer.valueOf(nwb.kc));
        hashSet.add(Integer.valueOf(nwb.ie));
        hashSet.add(Integer.valueOf(nwb.cc));
        hashSet.add(Integer.valueOf(nwb.ge));
        hashSet.add(Integer.valueOf(nwb.ec));
        hashSet.add(Integer.valueOf(nwb.fe));
        hashSet.add(Integer.valueOf(nwb.jc));
        hashSet.add(Integer.valueOf(nwb.ee));
        hashSet.add(Integer.valueOf(nwb.be));
        hashSet.add(Integer.valueOf(nwb.ic));
        hashSet.add(Integer.valueOf(nwb.ae));
        hashSet.add(Integer.valueOf(nwb.hc));
        hashSet.add(Integer.valueOf(nwb.Zd));
        hashSet.add(Integer.valueOf(nwb.Yd));
        hashSet.add(Integer.valueOf(nwb.Yb));
        hashSet.add(Integer.valueOf(nwb.Ud));
        hashSet.add(Integer.valueOf(nwb.Xb));
        hashSet.add(Integer.valueOf(nwb.Td));
        hashSet.add(Integer.valueOf(nwb.Sd));
        hashSet.add(Integer.valueOf(nwb.Wb));
        hashSet.add(Integer.valueOf(nwb.Rd));
        hashSet.add(Integer.valueOf(nwb.Vb));
        hashSet.add(Integer.valueOf(nwb.Qd));
        hashSet.add(Integer.valueOf(nwb.Ub));
        hashSet.add(Integer.valueOf(nwb.Pd));
        hashSet.add(Integer.valueOf(nwb.Od));
        hashSet.add(Integer.valueOf(nwb.Md));
        hashSet.add(Integer.valueOf(nwb.Id));
        hashSet.add(Integer.valueOf(nwb.Qb));
        hashSet.add(Integer.valueOf(nwb.Hd));
        hashSet.add(Integer.valueOf(nwb.Pb));
        hashSet.add(Integer.valueOf(nwb.Fd));
        hashSet.add(Integer.valueOf(nwb.Ed));
        hashSet.add(Integer.valueOf(nwb.Dd));
        hashSet.add(Integer.valueOf(nwb.Cd));
        hashSet.add(Integer.valueOf(nwb.Ob));
        hashSet.add(Integer.valueOf(nwb.Bd));
        hashSet.add(Integer.valueOf(nwb.Ad));
        hashSet.add(Integer.valueOf(nwb.zd));
        hashSet.add(Integer.valueOf(nwb.xd));
        hashSet.add(Integer.valueOf(nwb.wd));
        hashSet.add(Integer.valueOf(nwb.qa));
        hashSet.add(Integer.valueOf(nwb.r7));
        hashSet.add(Integer.valueOf(nwb.zb));
        hashSet.add(Integer.valueOf(nwb.vd));
        hashSet.add(Integer.valueOf(nwb.ud));
        hashSet.add(Integer.valueOf(nwb.Nb));
        hashSet.add(Integer.valueOf(nwb.Mb));
        hashSet.add(Integer.valueOf(nwb.td));
        hashSet.add(Integer.valueOf(nwb.sd));
        hashSet.add(Integer.valueOf(nwb.rd));
        hashSet.add(Integer.valueOf(nwb.Lb));
        hashSet.add(Integer.valueOf(nwb.Kb));
        hashSet.add(Integer.valueOf(nwb.qd));
        hashSet.add(Integer.valueOf(nwb.pd));
        hashSet.add(Integer.valueOf(nwb.od));
        hashSet.add(Integer.valueOf(nwb.Jb));
        hashSet.add(Integer.valueOf(nwb.Ib));
        hashSet.add(Integer.valueOf(nwb.jd));
        hashSet.add(Integer.valueOf(nwb.Db));
        hashSet.add(Integer.valueOf(nwb.Cb));
        hashSet.add(Integer.valueOf(nwb.Bb));
        hashSet.add(Integer.valueOf(nwb.Ab));
        hashSet.add(Integer.valueOf(nwb.Yc));
        hashSet.add(Integer.valueOf(nwb.Xc));
        hashSet.add(Integer.valueOf(nwb.Wc));
        hashSet.add(Integer.valueOf(nwb.Vc));
        hashSet.add(Integer.valueOf(nwb.dd));
        hashSet.add(Integer.valueOf(nwb.cd));
        hashSet.add(Integer.valueOf(nwb.bd));
        hashSet.add(Integer.valueOf(nwb.ad));
        hashSet.add(Integer.valueOf(nwb.sb));
        hashSet.add(Integer.valueOf(nwb.wb));
        hashSet.add(Integer.valueOf(nwb.vb));
        hashSet.add(Integer.valueOf(nwb.ub));
        hashSet.add(Integer.valueOf(nwb.rb));
        hashSet.add(Integer.valueOf(nwb.tb));
        hashSet.add(Integer.valueOf(nwb.ta));
        hashSet.add(Integer.valueOf(nwb.Uc));
        hashSet.add(Integer.valueOf(nwb.ra));
        hashSet.add(Integer.valueOf(nwb.o8));
        hashSet.add(Integer.valueOf(nwb.n8));
        hashSet.add(Integer.valueOf(nwb.m8));
        hashSet.add(Integer.valueOf(nwb.l8));
        hashSet.add(Integer.valueOf(nwb.k8));
        hashSet.add(Integer.valueOf(nwb.j8));
        hashSet.add(Integer.valueOf(nwb.i8));
        hashSet.add(Integer.valueOf(nwb.U7));
        hashSet.add(Integer.valueOf(nwb.T7));
        hashSet.add(Integer.valueOf(nwb.S7));
        hashSet.add(Integer.valueOf(nwb.R7));
        hashSet.add(Integer.valueOf(nwb.Q7));
        hashSet.add(Integer.valueOf(nwb.P7));
        hashSet.add(Integer.valueOf(nwb.O7));
        hashSet.add(Integer.valueOf(nwb.J7));
        hashSet.add(Integer.valueOf(nwb.t8));
        hashSet.add(Integer.valueOf(nwb.B8));
        hashSet.add(Integer.valueOf(nwb.v8));
        hashSet.add(Integer.valueOf(nwb.s8));
    }

    public final int b1(pa7 pa7Var) {
        vd2 vd2Var = this.K0;
        if (vd2Var != null) {
            vd2Var.vd = 0;
            vd2Var.wd = null;
        }
        return 0;
    }

    public final void c1(defpackage.pa7 r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hh1.c1(pa7):void");
    }

    @Override
    public final View createView(Context context) {
        ArrayList arrayList = this.h;
        if (arrayList.isEmpty()) {
            for (int i = 0; i < 8; i++) {
                arrayList.add(new vd2(context, this.currentAccount));
            }
        }
        this.V = false;
        this.hasOwnBackground = true;
        nwb.J(context, false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setCastShadows(false);
        this.actionBar.setBackground(null);
        this.actionBar.setOccupyStatusBar(!bm.R1());
        this.actionBar.setBackButtonDrawable(new oe0(false));
        this.actionBar.setActionBarMenuOnItemClick(new t8(this, (byte) 20));
        ca2 ca2Var = new ca2(context, null, false, null);
        this.J = ca2Var;
        xt1 xt1Var = ca2Var.h;
        if (xt1Var != null) {
            xt1Var.setTextSizePx(bm.M(17.5f));
        }
        xt1 xt1Var2 = ca2Var.r;
        if (xt1Var2 != null) {
            xt1Var2.setTextSizePx(bm.M(13.5f));
        }
        ca2Var.m0 = true;
        this.J.setOccupyStatusBar(!bm.R1());
        this.actionBar.addView(this.J, 0, k1f.d(-2, -1.0f, 51, 54.0f, 0.0f, 52.0f, 0.0f));
        t7 a = this.actionBar.x().a(0, 2131232512);
        a.N();
        a.I = new z20(this, (byte) 1);
        this.O = a;
        a.setSearchFieldHint(kh6.M0(2131745500, null));
        this.O.setSearchPaddingStart(7);
        this.J.setEnabled(false);
        ca2 ca2Var2 = this.J;
        TLRPC.Chat chat = this.f;
        ca2Var2.setTitle(chat.title);
        this.J.setSubtitle(kh6.M0(2131751032, null));
        this.J.setChatAvatar(chat);
        xg1 xg1Var = new xg1(this, context);
        this.fragmentView = xg1Var;
        this.Y = xg1Var;
        xg1Var.setOccupyStatusBar(!bm.R1());
        this.Y.P(nwb.r0());
        a aVar = this.actionBar;
        ym0 o = v2e.o(this.resourceProvider);
        sm0 sm0Var = this.c;
        aVar.T(sm0Var, o, false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.I = frameLayout;
        frameLayout.setVisibility(4);
        this.Y.addView(this.I, k1f.e(-1, -2, 17));
        this.I.setOnTouchListener(new r8((byte) 24));
        LinearLayout linearLayout = new LinearLayout(context);
        this.K = linearLayout;
        linearLayout.setBackground(new h2a(this.M, this.Y, bm.M(12.0f), nwb.f2));
        this.K.setOrientation(1);
        ImageView imageView = new ImageView(context);
        this.L = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        this.L.setImageResource(2131231618);
        this.L.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        this.L.setVisibility(8);
        this.K.addView(this.L, k1f.t(54, 54, 17, 16, 20, 16, -4));
        ac acVar = new ac(context, (byte) 14);
        this.M = acVar;
        acVar.setTextSize(1, 14.0f);
        this.M.setGravity(17);
        ac acVar2 = this.M;
        int i2 = nwb.Zc;
        lxb.X(acVar2, i2, null);
        this.M.setPadding(bm.M(8.0f), bm.M(5.0f), bm.M(8.0f), bm.M(5.0f));
        this.K.addView(this.M, k1f.t(-2, -2, 17, 0, 0, 0, 0));
        this.I.addView(this.K, k1f.d(-2, -2.0f, 17, 20.0f, 0.0f, 20.0f, 0.0f));
        cv cvVar = new cv((byte) 5, context, this);
        this.w = cvVar;
        cvVar.setOnItemClickListener(new a55(this, (byte) 13));
        this.w.setTag(1);
        this.w.setVerticalScrollBarEnabled(true);
        cv cvVar2 = this.w;
        eh1 eh1Var = new eh1(this, context);
        this.F = eh1Var;
        cvVar2.setAdapter(eh1Var);
        this.w.setClipToPadding(false);
        cv cvVar3 = this.w;
        int i3 = bm.m;
        int i4 = this.e;
        cvVar3.setPadding(0, bm.M(4.0f) + a.getCurrentActionBarHeight() + i3 + i4, 0, bm.M(60.0f) + i4 + bm.n);
        cv cvVar4 = this.w;
        yg1 yg1Var = new yg1(this, this.w, this.resourceProvider);
        this.E0 = yg1Var;
        cvVar4.setItemAnimator(yg1Var);
        this.E0.Q = true;
        this.w.setLayoutAnimation(null);
        xs xsVar = new xs(this);
        this.y = xsVar;
        xsVar.i1(1);
        this.y.k1(true);
        this.w.setLayoutManager(this.y);
        z17 z17Var = new z17(this.w, this.y);
        this.E = z17Var;
        z17Var.n = new mg1(this);
        z17Var.r = this.M0;
        this.Y.addView(this.w, k1f.c(-1.0f, -1));
        this.w.setOnScrollListener(new y(this));
        this.glassEngine.b(this.w);
        int i5 = this.i0;
        if (i5 != -1) {
            this.y.g1(i5, this.j0);
            this.i0 = -1;
        }
        t02 t02Var = new t02(context);
        this.X = t02Var;
        t02Var.setup(this.b);
        this.X.setFadeZoneTop(bm.M(2.0f) + a.getCurrentActionBarHeight() + bm.m);
        this.X.setFadeHeightTop(bm.M(60.0f));
        this.X.setFadeZoneBottom(bm.M(7.0f) + bm.M(44.0f) + bm.M(9.0f) + bm.n);
        this.X.setFadeHeightBottom(bm.M(60.0f));
        this.Y.addView(this.X, k1f.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.n = frameLayout2;
        frameLayout2.setVisibility(4);
        this.Y.addView(this.n, k1f.e(-1, -1, 51));
        View view = new View(context);
        this.r = view;
        view.setBackground(new h2a(this.r, this.Y, bm.M(18.0f), nwb.f2));
        this.n.addView(this.r, k1f.e(36, 36, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.s = radialProgressView;
        radialProgressView.setSize(bm.M(28.0f));
        this.s.setProgressColor(nwb.x0(null, i2, false));
        this.n.addView(this.s, k1f.e(32, 32, 17));
        pm1 pm1Var = new pm1(context);
        this.N = pm1Var;
        pm1Var.setAlpha(0.0f);
        this.N.setImportantForAccessibility(2);
        this.Y.addView(this.N, k1f.d(-2, -2.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        this.Y.addView(this.actionBar);
        iwb iwbVar = this.resourceProvider;
        qw1 qw1Var = new qw1(context, iwbVar, v2e.b(iwbVar), sm0Var);
        this.H = qw1Var;
        qw1Var.setTotalVisibilityFactor(1.0f);
        this.H.setTranslationY(-bm.n);
        this.H.c(4, true, false);
        qw1 qw1Var2 = this.H;
        qm0 c = qw1Var2.n.c(qw1Var2, null, false);
        c.q(qw1Var2.r);
        js8.r(c, bm.M(22.0f), 6.0f);
        qw1Var2.w = c;
        this.Y.addView(this.H, k1f.d(-1, 56.0f, 80, 54.0f, 0.0f, 0.0f, 3.0f));
        TextView textView = new TextView(context);
        this.G = textView;
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final hh1 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                hh1 hh1Var = this.b;
                switch (b) {
                    case 0:
                        if (hh1Var.getParentActivity() != null) {
                            mb mbVar = new mb(hh1Var, hh1Var.w0, hh1Var.y0, hh1Var.f.megagroup);
                            mbVar.U0(hh1Var.v0);
                            mbVar.X1 = new mg1(hh1Var);
                            hh1Var.showDialog(mbVar);
                            return;
                        }
                        return;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(hh1Var.getParentActivity());
                        boolean z = hh1Var.f.megagroup;
                        de deVar = alertDialog$Builder.a;
                        if (z) {
                            deVar.U = bm.V2(kh6.M0(2131750935, null));
                        } else {
                            deVar.U = bm.V2(kh6.M0(2131750934, null));
                        }
                        alertDialog$Builder.j(kh6.M0(2131747497, null), null);
                        deVar.S = kh6.M0(2131750933, null);
                        hh1Var.showDialog(deVar);
                        return;
                    default:
                        if (hh1Var.getParentActivity() != null) {
                            bm.w1(hh1Var.O.getSearchField());
                            hh1Var.showDialog((vy0) dk.o(hh1Var.getParentActivity(), new kg1(hh1Var, (byte) 0), null).a);
                            return;
                        }
                        return;
                }
            }
        });
        this.G.setTextSize(1, 15.0f);
        this.G.setTypeface(bm.o());
        lxb.X(this.G, nwb.sf, null);
        this.G.setText(kh6.M0(2131745647, null));
        this.G.setPadding(bm.M(24.0f), 0, bm.M(24.0f), 0);
        this.H.getContainer().addView(this.G, k1f.e(-2, -2, 17));
        this.H.f.add(this.G);
        this.H.d(false);
        this.H.b[4] = new View.OnClickListener(this) {
            public final hh1 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                hh1 hh1Var = this.b;
                switch (b) {
                    case 0:
                        if (hh1Var.getParentActivity() != null) {
                            mb mbVar = new mb(hh1Var, hh1Var.w0, hh1Var.y0, hh1Var.f.megagroup);
                            mbVar.U0(hh1Var.v0);
                            mbVar.X1 = new mg1(hh1Var);
                            hh1Var.showDialog(mbVar);
                            return;
                        }
                        return;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(hh1Var.getParentActivity());
                        boolean z = hh1Var.f.megagroup;
                        de deVar = alertDialog$Builder.a;
                        if (z) {
                            deVar.U = bm.V2(kh6.M0(2131750935, null));
                        } else {
                            deVar.U = bm.V2(kh6.M0(2131750934, null));
                        }
                        alertDialog$Builder.j(kh6.M0(2131747497, null), null);
                        deVar.S = kh6.M0(2131750933, null);
                        hh1Var.showDialog(deVar);
                        return;
                    default:
                        if (hh1Var.getParentActivity() != null) {
                            bm.w1(hh1Var.O.getSearchField());
                            hh1Var.showDialog((vy0) dk.o(hh1Var.getParentActivity(), new kg1(hh1Var, (byte) 0), null).a);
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
        this.b0.setPadding(0, bm.M(3.0f), 0, 0);
        this.Y.addView(this.b0, k1f.e(-1, 51, 80));
        ImageView imageView2 = new ImageView(context);
        this.c0 = imageView2;
        imageView2.setScaleType(scaleType);
        this.c0.setImageResource(2131232086);
        lxb.s(this.c0, nwb.pf, null, PorterDuff.Mode.MULTIPLY);
        this.b0.addView(this.c0, k1f.e(48, 48, 53));
        this.c0.setOnClickListener(new View.OnClickListener(this) {
            public final hh1 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                hh1 hh1Var = this.b;
                switch (b) {
                    case 0:
                        if (hh1Var.getParentActivity() != null) {
                            mb mbVar = new mb(hh1Var, hh1Var.w0, hh1Var.y0, hh1Var.f.megagroup);
                            mbVar.U0(hh1Var.v0);
                            mbVar.X1 = new mg1(hh1Var);
                            hh1Var.showDialog(mbVar);
                            return;
                        }
                        return;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(hh1Var.getParentActivity());
                        boolean z = hh1Var.f.megagroup;
                        de deVar = alertDialog$Builder.a;
                        if (z) {
                            deVar.U = bm.V2(kh6.M0(2131750935, null));
                        } else {
                            deVar.U = bm.V2(kh6.M0(2131750934, null));
                        }
                        alertDialog$Builder.j(kh6.M0(2131747497, null), null);
                        deVar.S = kh6.M0(2131750933, null);
                        hh1Var.showDialog(deVar);
                        return;
                    default:
                        if (hh1Var.getParentActivity() != null) {
                            bm.w1(hh1Var.O.getSearchField());
                            hh1Var.showDialog((vy0) dk.o(hh1Var.getParentActivity(), new kg1(hh1Var, (byte) 0), null).a);
                            return;
                        }
                        return;
                }
            }
        });
        qua quaVar = new qua(context);
        this.d0 = quaVar;
        lxb.W(quaVar, nwb.qf, null);
        this.d0.setTextSize(15);
        this.d0.setTypeface(bm.o());
        this.b0.addView(this.d0, k1f.d(-1, -2.0f, 19, 108.0f, 0.0f, 0.0f, 0.0f));
        this.F.D(true);
        if (this.t0 && this.p0.isEmpty()) {
            bm.W3(this.n, true, 0.3f, true, true);
            this.w.setEmptyView(null);
        } else {
            bm.W3(this.n, false, 0.3f, true, true);
            this.w.setEmptyView(this.I);
        }
        cv cvVar5 = this.w;
        cvVar5.X1 = true;
        cvVar5.Y1 = true;
        UndoView undoView = new UndoView(context);
        this.x = undoView;
        undoView.setAdditionalTranslationY(bm.M(51.0f));
        this.Y.addView(this.x, k1f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        g1();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        vd2 vd2Var;
        pa7 messageObject;
        vd2 vd2Var2;
        pa7 messageObject2;
        vd2 vd2Var3;
        pa7 messageObject3;
        boolean z;
        if (i == dv7.n4) {
            cv cvVar = this.w;
            if (cvVar != null) {
                cvVar.m1();
                return;
            }
            return;
        }
        if (i == dv7.j2) {
            if (((pa7) objArr[0]).h4()) {
                MediaController.z().s0(N0(true), this.f0, this.e0, true);
                int childCount = this.w.getChildCount();
                int i3 = 0;
                while (true) {
                    if (i3 < childCount) {
                        View childAt = this.w.getChildAt(i3);
                        if (childAt instanceof vd2) {
                            vd2 vd2Var4 = (vd2) childAt;
                            pa7 messageObject4 = vd2Var4.getMessageObject();
                            if (this.e0 != null && messageObject4.h4() && MediaController.z().H(messageObject4)) {
                                ImageReceiver photoImage = vd2Var4.getPhotoImage();
                                this.e0.setTranslationX(photoImage.L0);
                                this.e0.setTranslationY(vd2Var4.getTop() + this.fragmentView.getPaddingTop() + photoImage.M0);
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
                    pa7 pa7Var = MediaController.z().v0;
                    if (!z) {
                        this.e0.setTranslationY((-bm.u) - 100);
                        this.fragmentView.invalidate();
                        if (pa7Var != null && pa7Var.h4() && (this.W || MediaController.z().I0 != null)) {
                            MediaController.z().m0(false);
                        }
                    } else {
                        MediaController.z().m0(true);
                    }
                }
            }
            cv cvVar2 = this.w;
            if (cvVar2 != null) {
                int childCount2 = cvVar2.getChildCount();
                for (int i4 = 0; i4 < childCount2; i4++) {
                    View childAt2 = this.w.getChildAt(i4);
                    if ((childAt2 instanceof vd2) && (messageObject3 = (vd2Var3 = (vd2) childAt2).getMessageObject()) != null) {
                        if (!pa7.R4(messageObject3.k) && !messageObject3.J3()) {
                            if (messageObject3.h4()) {
                                vd2Var3.n0(null, false);
                                if (!MediaController.z().H(messageObject3) && messageObject3.b0 != 0.0f) {
                                    messageObject3.H5();
                                    vd2Var3.invalidate();
                                }
                            }
                        } else {
                            vd2Var3.P3(false, true, false);
                        }
                    }
                }
            }
        } else if (i != dv7.h2 && i != dv7.i2) {
            if (i == dv7.g2) {
                Integer num = (Integer) objArr[0];
                cv cvVar3 = this.w;
                if (cvVar3 != null) {
                    int childCount3 = cvVar3.getChildCount();
                    for (int i5 = 0; i5 < childCount3; i5++) {
                        View childAt3 = this.w.getChildAt(i5);
                        if ((childAt3 instanceof vd2) && (messageObject2 = (vd2Var2 = (vd2) childAt3).getMessageObject()) != null && messageObject2.f1() == num.intValue()) {
                            pa7 pa7Var2 = MediaController.z().v0;
                            if (pa7Var2 != null) {
                                messageObject2.b0 = pa7Var2.b0;
                                messageObject2.i0 = pa7Var2.i0;
                                messageObject2.j0 = pa7Var2.j0;
                                vd2Var2.U3();
                                return;
                            }
                            return;
                        }
                    }
                }
            } else if (i == dv7.E4 && this.fragmentView != null) {
                this.Y.P(nwb.r0());
                this.r.invalidate();
                ac acVar = this.M;
                if (acVar != null) {
                    acVar.invalidate();
                }
                this.w.m1();
            }
        } else {
            cv cvVar4 = this.w;
            if (cvVar4 != null) {
                int childCount4 = cvVar4.getChildCount();
                for (int i6 = 0; i6 < childCount4; i6++) {
                    View childAt4 = this.w.getChildAt(i6);
                    if ((childAt4 instanceof vd2) && (messageObject = (vd2Var = (vd2) childAt4).getMessageObject()) != null) {
                        if (!pa7.R4(messageObject.k) && !messageObject.J3()) {
                            if (messageObject.h4() && !MediaController.z().H(messageObject)) {
                                vd2Var.n0(null, true);
                            }
                        } else {
                            vd2Var.P3(false, true, false);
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
        xi7 messagesController = getMessagesController();
        TLRPC.Chat chat = this.f;
        TLRPC.ChatFull N0 = messagesController.N0(chat.id);
        py5 py5Var = new py5(this.Y.getContext(), (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInvite.invite, N0, hashMap, this, N0.id, false, we2.T(chat));
        py5Var.Z1 = new wg1(this);
        py5Var.show();
    }

    public final void g1() {
        if (this.M == null) {
            return;
        }
        if (!TextUtils.isEmpty(this.x0)) {
            this.L.setVisibility(8);
            this.M.setPadding(bm.M(8.0f), bm.M(3.0f), bm.M(8.0f), bm.M(3.0f));
            this.M.setText(bm.V2(kh6.M0(2131747871, null)));
        } else if (this.y0 == null && this.w0 == null) {
            this.L.setVisibility(0);
            this.M.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
            boolean z = this.f.megagroup;
            ac acVar = this.M;
            if (z) {
                SpannableStringBuilder V2 = bm.V2(kh6.M0(2131750970, null));
                f1(V2);
                acVar.setText(V2);
                return;
            }
            SpannableStringBuilder V22 = bm.V2(kh6.M0(2131750969, null));
            f1(V22);
            acVar.setText(V22);
        } else {
            this.L.setVisibility(8);
            this.M.setPadding(bm.M(8.0f), bm.M(3.0f), bm.M(8.0f), bm.M(3.0f));
            this.M.setText(bm.V2(kh6.M0(2131747870, null)));
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new nxb(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Ee));
        arrayList.add(new nxb(this.actionBar, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.G8));
        arrayList.add(new nxb(this.actionBar, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.E8));
        arrayList.add(new nxb(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.F8));
        arrayList.add(new nxb(this.J.getTitleTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.A8));
        arrayList.add(new nxb(this.w, 0, new Class[]{vd2.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Sb));
        arrayList.add(new nxb(this.w, 0, new Class[]{vd2.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Nd));
        arrayList.add(new nxb(this.w, 0, new Class[]{vd2.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Tb));
        arrayList.add(new nxb(this.w, 0, new Class[]{vd2.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Vd));
        arrayList.add(new nxb(this.w, 0, new Class[]{vd2.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Zb));
        arrayList.add(new nxb(this.w, 0, new Class[]{vd2.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Wd));
        arrayList.add(new nxb(this.w, 0, new Class[]{vd2.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.ac));
        arrayList.add(new nxb(this.w, 0, new Class[]{vd2.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.nc));
        arrayList.add(new nxb(this.w, 0, new Class[]{vd2.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.pc));
        arrayList.add(new nxb(this.w, 0, new Class[]{vd2.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.oc));
        arrayList.add(new nxb(this.w, 0, new Class[]{vd2.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.gf));
        arrayList.add(new nxb(this.w, 131072, new Class[]{ah2.class}, new String[]{"backgroundLayout"}, (Drawable[]) null, (mxb) null, nwb.xf));
        View view = this.r;
        int i = nwb.cd;
        arrayList.add(new nxb(view, 536870912, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i));
        arrayList.add(new nxb(this.M, 536870912, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i));
        return arrayList;
    }

    public final void h1() {
        pm1 pm1Var;
        pa7 messageObject;
        int i;
        cv cvVar = this.w;
        if (cvVar == null) {
            return;
        }
        int childCount = cvVar.getChildCount();
        int measuredHeight = this.w.getMeasuredHeight();
        int i2 = Integer.MAX_VALUE;
        boolean z = false;
        int i3 = Integer.MAX_VALUE;
        boolean z2 = false;
        vd2 vd2Var = null;
        View view = null;
        View view2 = null;
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = this.w.getChildAt(i4);
            if (childAt instanceof de2) {
                de2 de2Var = (de2) childAt;
                float y = (childAt.getY() + this.actionBar.getMeasuredHeight()) - this.Y.getBackgroundTranslationY();
                int backgroundSizeY = this.Y.getBackgroundSizeY();
                de2Var.f = y;
                de2Var.h = backgroundSizeY;
            } else if (childAt instanceof vd2) {
                vd2 vd2Var2 = (vd2) childAt;
                int top = vd2Var2.getTop();
                vd2Var2.getBottom();
                if (top >= 0) {
                    i = 0;
                } else {
                    i = -top;
                }
                int measuredHeight2 = vd2Var2.getMeasuredHeight();
                if (measuredHeight2 > measuredHeight) {
                    measuredHeight2 = i + measuredHeight;
                }
                vd2Var2.B3(i, measuredHeight2 - i, (this.Y.getHeightWithKeyboard() - bm.M(48.0f)) - this.w.getTop(), 0.0f, (childAt.getY() + this.actionBar.getMeasuredHeight()) - this.Y.getBackgroundTranslationY(), this.Y.getMeasuredWidth(), this.Y.getBackgroundSizeY(), 0, 0, 0);
                pa7 messageObject2 = vd2Var2.getMessageObject();
                if (this.e0 != null && messageObject2.h4() && MediaController.z().H(messageObject2)) {
                    ImageReceiver photoImage = vd2Var2.getPhotoImage();
                    this.e0.setTranslationX(photoImage.L0);
                    this.e0.setTranslationY(this.fragmentView.getPaddingTop() + top + photoImage.M0);
                    this.fragmentView.invalidate();
                    this.e0.invalidate();
                    z2 = true;
                }
            } else if (childAt instanceof pm1) {
                pm1 pm1Var2 = (pm1) childAt;
                pm1Var2.i0((childAt.getY() + this.actionBar.getMeasuredHeight()) - this.Y.getBackgroundTranslationY(), this.Y.getBackgroundSizeY());
                if (pm1Var2.Q()) {
                    pm1Var2.invalidate();
                }
            }
            if (childAt.getBottom() > this.w.getPaddingTop()) {
                int bottom = childAt.getBottom();
                if (bottom < i2) {
                    if ((childAt instanceof vd2) || (childAt instanceof pm1)) {
                        vd2Var = childAt;
                    }
                    i2 = bottom;
                    view2 = childAt;
                }
                yg1 yg1Var = this.E0;
                if ((yg1Var == null || (!yg1Var.Z(childAt) && !this.E0.Y(childAt))) && (childAt instanceof pm1) && ((pm1) childAt).getMessageObject().l0) {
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
        kd kdVar = this.e0;
        if (kdVar != null) {
            if (!z2) {
                kdVar.setTranslationY((-bm.u) - 100);
                this.fragmentView.invalidate();
                pa7 pa7Var = MediaController.z().v0;
                if (pa7Var != null && pa7Var.h4() && this.W) {
                    MediaController.z().m0(false);
                }
            } else {
                MediaController.z().m0(true);
            }
        }
        if (vd2Var != null) {
            if (vd2Var instanceof vd2) {
                messageObject = vd2Var.getMessageObject();
            } else {
                messageObject = ((pm1) vd2Var).getMessageObject();
            }
            this.N.g0(messageObject.k.date, false, true);
        }
        this.Q = false;
        if (!(view2 instanceof vd2) && !(view2 instanceof pm1)) {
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
                this.N.setTranslationY(((-pm1Var.getMeasuredHeight()) << 1) + bottom2);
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
        cv cvVar = this.w;
        if (cvVar != null) {
            int childCount = cvVar.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.w.getChildAt(i);
                boolean z2 = true;
                if (childAt instanceof vd2) {
                    vd2 vd2Var = (vd2) childAt;
                    pa7 messageObject = vd2Var.getMessageObject();
                    if (messageObject != null) {
                        if (!this.actionBar.C()) {
                            vd2Var.setDrawSelectionBackground(false);
                            vd2Var.j3(false, true);
                            vd2Var.l3(false, false, true);
                        }
                        if (this.I0 != Integer.MAX_VALUE && messageObject.M1() == this.I0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        vd2Var.setHighlighted(z);
                        if (this.I0 != Integer.MAX_VALUE) {
                            pg1 pg1Var = this.J0;
                            if (pg1Var != null) {
                                bm.r(pg1Var);
                            }
                            pg1 pg1Var2 = new pg1(this, (byte) 0);
                            this.J0 = pg1Var2;
                            bm.g3(pg1Var2, 1000L);
                        }
                        if (!TextUtils.isEmpty(this.x0)) {
                            vd2Var.s3(this.x0);
                        } else {
                            vd2Var.s3(null);
                        }
                        if (this.w.getScrollState() == 0) {
                            z2 = false;
                        }
                        vd2Var.setSpoilersSuppressed(z2);
                    }
                } else if (childAt instanceof pm1) {
                    pm1 pm1Var = (pm1) childAt;
                    pm1Var.setMessageObject(pm1Var.getMessageObject());
                    if (this.w.getScrollState() == 0) {
                        z2 = false;
                    }
                    pm1Var.setSpoilersSuppressed(z2);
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
        dv7.e().b(this, dv7.n4);
        dv7.f(this.currentAccount).b(this, dv7.j2);
        dv7.f(this.currentAccount).b(this, dv7.i2);
        dv7.f(this.currentAccount).b(this, dv7.h2);
        dv7.f(this.currentAccount).b(this, dv7.g2);
        dv7.e().b(this, dv7.E4);
        X0(true);
        TLRPC.TL_channels_getParticipants tL_channels_getParticipants = new TLRPC.TL_channels_getParticipants();
        tL_channels_getParticipants.channel = xi7.i1(this.f);
        tL_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsAdmins();
        tL_channels_getParticipants.offset = 0;
        tL_channels_getParticipants.limit = 200;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_getParticipants, new lg1(this, (byte) 4)), this.classGuid);
        setBulletinDelegate(new zz((byte) 4));
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        dv7.e().n(this, dv7.n4);
        dv7.f(this.currentAccount).n(this, dv7.j2);
        dv7.f(this.currentAccount).n(this, dv7.i2);
        dv7.f(this.currentAccount).n(this, dv7.h2);
        dv7.f(this.currentAccount).n(this, dv7.g2);
        dv7.e().n(this, dv7.E4);
        this.z0.e();
    }

    @Override
    public final void onPause() {
        super.onPause();
        fh1 fh1Var = this.Y;
        if (fh1Var != null) {
            w4d w4dVar = fh1Var.w;
            if (w4dVar != null) {
                w4dVar.b(false);
            }
            fh1Var.G = true;
        }
        UndoView undoView = this.x;
        if (undoView != null) {
            undoView.d(0, true);
        }
        this.k0 = true;
        this.l0 = true;
        hl4 hl4Var = hl4.f;
        if (hl4Var != null && hl4Var.a) {
            hl4 r = hl4.r();
            if (r.a) {
                int i = ld0.G;
                ((bd0) r.d).b(false);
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
        fh1 fh1Var = this.Y;
        if (fh1Var != null) {
            w4d w4dVar = fh1Var.w;
            if (w4dVar != null) {
                w4dVar.b(true);
            }
            fh1Var.G = false;
        }
        this.k0 = false;
        L0(false);
        if (this.l0) {
            this.l0 = false;
            eh1 eh1Var = this.F;
            if (eh1Var != null) {
                eh1Var.f();
            }
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            RadialProgressView radialProgressView = this.s;
            if (radialProgressView != null) {
                radialProgressView.setProgressColor(nwb.x0(null, nwb.Zc, false));
            }
        } catch (Exception e) {
            mf4.g(e, true);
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
