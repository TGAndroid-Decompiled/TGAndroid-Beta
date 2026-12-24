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
import org.telegram.tlgen.TLMethod_channels_getAdminLog;
import org.telegram.tlgen.TLMethod_channels_getParticipants;
import org.telegram.tlgen.TLMethod_users_getUsers;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.Components.UndoView;
public final class fh1 extends e implements tw7 {
    public static int R0 = 10;
    public static final int[] S0 = {xw7.V, xw7.r, xw7.s, xw7.C, xw7.I0};
    public final HashMap A0;
    public HashMap B0;
    public boolean C0;
    public final ug1 D0;
    public q37 E;
    public xg1 E0;
    public ch1 F;
    public final ArrayList F0;
    public TextView G;
    public final kp6 G0;
    public gw1 H;
    public sg1 H0;
    public FrameLayout I;
    public int I0;
    public z92 J;
    public og1 J0;
    public LinearLayout K;
    public yd2 K0;
    public ImageView L;
    public int L0;
    public ac M;
    public final eh1 M0;
    public im1 N;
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
    public j02 X;
    public dh1 Y;
    public fc7 Z;
    public final z55 a;
    public TLRPC.ChannelParticipant a0;
    public final sm0 b;
    public FrameLayout b0;
    public final sm0 c;
    public ImageView c0;
    public final wt3 d;
    public xxa d0;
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
    public final kp6 m0;
    public FrameLayout n;
    public final kp6 n0;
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
    public ys y;
    public kp6 y0;
    public final qo z0;

    public fh1(TLRPC.Chat chat) {
        super(null);
        int M;
        int M2;
        this.h = new ArrayList();
        this.U = new int[]{2};
        this.i0 = -1;
        this.j0 = 0;
        this.k0 = true;
        this.l0 = false;
        this.m0 = new kp6();
        this.n0 = new kp6();
        this.o0 = new HashMap();
        this.p0 = new ArrayList();
        this.q0 = new ArrayList();
        this.r0 = new HashSet();
        this.w0 = null;
        this.x0 = "";
        this.z0 = new qo(S0);
        this.A0 = new HashMap();
        this.D0 = new ug1(this);
        this.F0 = new ArrayList();
        this.G0 = new kp6();
        this.I0 = Integer.MAX_VALUE;
        this.M0 = new eh1(this);
        this.O0 = -1;
        this.Q0 = new RectF();
        x45 x45Var = this.glassEngine;
        x45Var.a = new lg1(this);
        ?? obj = new Object();
        this.a = obj;
        sm0 sm0Var = new sm0(obj, obj, obj);
        this.b = sm0Var;
        sm0Var.j = x45Var;
        if (Build.VERSION.SDK_INT >= 31 && hqa.f()) {
            wt3 wt3Var = new wt3(false);
            this.d = wt3Var;
            this.glassEngine.a(wt3Var);
            y55 y55Var = new y55(obj);
            y55Var.d = wt3Var;
            y55Var.e = -3;
            y55Var.f = obj;
            if (nf6.e(262144)) {
                y55 y55Var2 = new y55(obj);
                y55Var2.d = wt3Var;
                y55Var2.e = -2;
                y55Var2.f = obj;
                sm0 sm0Var2 = new sm0(y55Var2, y55Var2, y55Var2);
                this.c = sm0Var2;
                sm0Var2.j = this.glassEngine;
                if (nf6.e(262144)) {
                    M2 = bm.M(8.0f);
                } else {
                    M2 = bm.M(48.0f);
                }
                sm0Var2.d = M2;
                sm0Var2.e = M2;
                sm0Var2.k = true;
                this.e = 0;
            } else {
                sm0 sm0Var3 = new sm0(y55Var, y55Var, y55Var);
                this.c = sm0Var3;
                sm0Var3.j = this.glassEngine;
                if (nf6.e(262144)) {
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

    public static int B0(fh1 fh1Var) {
        return fh1Var.currentAccount;
    }

    public static z29 Q0(CharSequence charSequence) {
        gp2[] gp2VarArr;
        if (charSequence instanceof Spannable) {
            for (gp2 gp2Var : (gp2[]) ((Spannable) charSequence).getSpans(0, charSequence.length(), gp2.class)) {
                if (gp2Var != null) {
                    Drawable drawable = gp2Var.c;
                    if (drawable instanceof z29) {
                        return (z29) drawable;
                    }
                }
            }
            return null;
        }
        return null;
    }

    public static void d1(int i, fc7 fc7Var) {
        if (fc7Var == null) {
            return;
        }
        if (i <= 0) {
            TLRPC.ReplyMarkup replyMarkup = fc7Var.k.reply_markup;
            if (replyMarkup instanceof TLRPC.TL_replyInlineMarkup) {
                ((TLRPC.TL_replyInlineMarkup) replyMarkup).rows.clear();
            }
            TLRPC.ReplyMarkup replyMarkup2 = fc7Var.k.reply_markup;
            if (replyMarkup2 instanceof TLRPC.TL_replyKeyboardMarkup) {
                ((TLRPC.TL_replyKeyboardMarkup) replyMarkup2).rows.clear();
            }
        } else {
            TLRPC.TL_replyInlineMarkup tL_replyInlineMarkup = new TLRPC.TL_replyInlineMarkup();
            fc7Var.k.reply_markup = tL_replyInlineMarkup;
            TL_keyboard.TL_keyboardInlineButtonRow tL_keyboardInlineButtonRow = new TL_keyboard.TL_keyboardInlineButtonRow();
            tL_replyInlineMarkup.rows.add(tL_keyboardInlineButtonRow);
            TL_keyboard.TL_keyboardInlineButton tL_keyboardInlineButton = new TL_keyboard.TL_keyboardInlineButton();
            tL_keyboardInlineButton.text = wi6.G(i, "EventLogExpandMore", new Object[0]);
            tL_keyboardInlineButtonRow.buttons.add(tL_keyboardInlineButton);
        }
        fc7Var.u5();
    }

    public static CharSequence f1(SpannableStringBuilder spannableStringBuilder) {
        int t = bm.t(spannableStringBuilder, "\n\n");
        if (t >= 0 && Build.VERSION.SDK_INT >= 29) {
            bw1.p();
            spannableStringBuilder.setSpan(bw1.g(bm.M(8.0f)), t + 1, t + 2, 33);
        }
        return spannableStringBuilder;
    }

    public static int n0(fh1 fh1Var) {
        return fh1Var.currentAccount;
    }

    public static int p0(fh1 fh1Var) {
        return fh1Var.currentAccount;
    }

    public static int q0(fh1 fh1Var) {
        return fh1Var.classGuid;
    }

    public static a x0(fh1 fh1Var) {
        return fh1Var.actionBar;
    }

    public static a y0(fh1 fh1Var) {
        return fh1Var.actionBar;
    }

    public static a z0(fh1 fh1Var) {
        return fh1Var.actionBar;
    }

    public final fc7 J0(long j, long j2, ArrayList arrayList, boolean z, boolean z2) {
        fc7 fc7Var;
        fc7 fc7Var2;
        String str;
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.q0;
            fc7Var = null;
            if (i < arrayList2.size()) {
                fc7Var2 = (fc7) arrayList2.get(i);
                if (fc7Var2 != null && fc7Var2.U == ac2.b && fc7Var2.J0 == j) {
                    break;
                }
                i++;
            } else {
                fc7Var2 = null;
                break;
            }
        }
        if (fc7Var2 == null) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.dialog_id = -this.f.id;
            tL_message.id = -1;
            try {
                tL_message.date = ((fc7) arrayList.get(0)).k.date;
            } catch (Exception e) {
                zf4.g(e, true);
            }
            fc7Var2 = new fc7(this.currentAccount, tL_message, false, false);
        }
        TLRPC.User Z1 = getMessagesController().Z1(Long.valueOf(j2));
        fc7Var2.U = ac2.b;
        if (z2 && arrayList.size() > 1) {
            fc7Var2.J0 = j;
        } else {
            fc7Var2.J0 = -1L;
        }
        String join = TextUtils.join(", ", Collection.EL.stream(arrayList).map(new h10((byte) 2)).distinct().map(new mg1(this, (byte) 0)).filter(new yh((byte) 2)).limit(4L).toArray());
        if (z2) {
            str = "EventLogDeletedMultipleMessagesToExpand";
        } else {
            str = "EventLogDeletedMultipleMessages";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fc7.P5(wi6.G(arrayList.size(), str, join), "un1", Z1));
        if (z2 && arrayList.size() > 1) {
            z29 Q0 = Q0(fc7Var2.v);
            int i2 = 2131750991;
            if (Q0 == null) {
                if (z) {
                    i2 = 2131750992;
                }
                Q0 = new z29(wi6.M0(i2, null));
                Typeface o = bm.o();
                io ioVar = Q0.a;
                ioVar.x(o);
                ioVar.w(bm.M(10.0f));
                if (Q0.c != -1) {
                    Q0.c = -1;
                    Q0.invalidateSelf();
                }
                Q0.a(503316480);
            } else {
                io ioVar2 = Q0.a;
                if (z) {
                    i2 = 2131750992;
                }
                ioVar2.t(wi6.M0(i2, null), false, true);
            }
            Q0.setBounds(0, 0, Q0.getIntrinsicWidth(), bm.M(17.33f));
            spannableStringBuilder.append((CharSequence) " S");
            spannableStringBuilder.setSpan(new gp2(0, Q0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        fc7Var2.v = spannableStringBuilder;
        if (arrayList.size() > 0) {
            fc7Var = (fc7) o40.h(1, arrayList);
        }
        if (fc7Var != null) {
            long j3 = fc7Var.T;
            kp6 kp6Var = this.G0;
            if (!kp6Var.d(j3)) {
                long j4 = fc7Var.T;
                int i3 = R0;
                R0 = i3 + 1;
                kp6Var.k(j4, Integer.valueOf(i3));
            }
            fc7Var2.m1 = ((Integer) kp6Var.f(fc7Var.T)).intValue();
        }
        return fc7Var2;
    }

    public final void K0(android.os.Bundle r6, long r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fh1.K0(android.os.Bundle, long):void");
    }

    public final void L0(fc7 fc7Var) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = wi6.M0(2131689472, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        alertDialog$Builder.j(wi6.M0(2131747424, null), null);
        if (fc7Var.D == 3) {
            deVar.U = wi6.M0(2131747775, null);
        } else {
            deVar.U = wi6.a0(null, null, 2131747802, fc7Var.I0().mime_type);
        }
        showDialog(deVar);
    }

    public final void M0(boolean z) {
        int abs;
        ys ysVar = this.y;
        if (ysVar != null && !this.k0) {
            int K0 = ysVar.K0();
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
                    Y0(false);
                }
            }
        }
    }

    public final boolean N0(android.view.View r29, float r30, float r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fh1.N0(android.view.View, float, float):boolean");
    }

    public final TextureView O0(boolean z) {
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
                this.e0.addView(this.f0, n6f.c(-1.0f, -1));
            }
            TextureView textureView = new TextureView(getParentActivity());
            this.g0 = textureView;
            textureView.setOpaque(false);
            this.f0.addView(this.g0, n6f.c(-1.0f, -1));
        }
        if (this.e0.getParent() == null) {
            dh1 dh1Var = this.Y;
            kd kdVar2 = this.e0;
            int i = bm.u;
            dh1Var.addView(kdVar2, 1, new FrameLayout.LayoutParams(i, i));
        }
        this.e0.setVisibility(4);
        this.f0.setDrawingReady(false);
        return this.g0;
    }

    public final void P0() {
        long j;
        fc7 fc7Var;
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
                fc7 fc7Var2 = (fc7) arrayList4.get(i3);
                if (fc7Var2 != null && (tL_channelAdminLogEvent2 = fc7Var2.L1) != null && (tL_channelAdminLogEvent2.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) {
                    j = tL_channelAdminLogEvent2.user_id;
                } else {
                    j = 0;
                }
                if (fc7Var2.m1 <= 0) {
                    int i4 = R0;
                    R0 = i4 + 1;
                    fc7Var2.m1 = i4;
                }
                int i5 = i3 + 1;
                if (i5 < arrayList4.size()) {
                    fc7Var = (fc7) arrayList4.get(i5);
                } else {
                    fc7Var = null;
                }
                if (fc7Var != null && (tL_channelAdminLogEvent = fc7Var.L1) != null && (tL_channelAdminLogEvent.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) {
                    j2 = tL_channelAdminLogEvent.user_id;
                } else {
                    j2 = 0;
                }
                if (j != 0) {
                    arrayList3.add(fc7Var2);
                } else {
                    arrayList2.add(fc7Var2);
                }
                if (j != j2 && !arrayList3.isEmpty()) {
                    TLRPC.ReplyMarkup replyMarkup = fc7Var2.k.reply_markup;
                    if ((replyMarkup instanceof TLRPC.TL_replyInlineMarkup) && !((TLRPC.TL_replyInlineMarkup) replyMarkup).rows.isEmpty()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    int size = arrayList2.size();
                    ArrayList arrayList5 = new ArrayList();
                    for (int size2 = arrayList3.size() - 1; size2 >= 0 && ((fc7) arrayList3.get(size2)).U == ac2.b; size2--) {
                        arrayList5.add((fc7) arrayList3.remove(size2));
                    }
                    if (!arrayList3.isEmpty()) {
                        fc7 fc7Var3 = (fc7) o40.h(1, arrayList3);
                        if (TextUtils.isEmpty(this.x0) && arrayList3.size() > 3) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        Long valueOf = Long.valueOf(fc7Var3.T);
                        HashSet hashSet = this.r0;
                        if (!hashSet.contains(valueOf) && z2) {
                            d1(arrayList3.size() - 1, fc7Var3);
                            arrayList2.add(fc7Var3);
                        } else {
                            for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                                d1(0, (fc7) arrayList3.get(i6));
                            }
                            arrayList2.addAll(arrayList3);
                        }
                        TLRPC.ReplyMarkup replyMarkup2 = fc7Var3.k.reply_markup;
                        if ((replyMarkup2 instanceof TLRPC.TL_replyInlineMarkup) && !((TLRPC.TL_replyInlineMarkup) replyMarkup2).rows.isEmpty()) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (z != z3) {
                            fc7Var3.M1 = true;
                            ch1 ch1Var = this.F;
                            if (z) {
                                i = arrayList3.size() - 1;
                            } else {
                                i = 0;
                            }
                            ch1Var.g(i + size);
                            ch1 ch1Var2 = this.F;
                            if (z) {
                                i2 = arrayList3.size() - 1;
                            } else {
                                i2 = 0;
                            }
                            ch1Var2.g(size + i2 + 1);
                        }
                        long j3 = fc7Var2.T;
                        arrayList = arrayList3;
                        arrayList2.add(J0(j3, fc7Var2.L1.user_id, arrayList3, hashSet.contains(Long.valueOf(j3)), z2));
                    } else {
                        arrayList = arrayList3;
                    }
                    if (!arrayList5.isEmpty()) {
                        fc7 fc7Var4 = (fc7) o40.h(1, arrayList5);
                        arrayList2.addAll(arrayList5);
                        arrayList2.add(J0(fc7Var4.T, fc7Var4.L1.user_id, arrayList5, true, false));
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

    public final void R0(boolean z) {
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

    public final void S0(int i) {
        wt3 wt3Var;
        if (Build.VERSION.SDK_INT >= 31 && (wt3Var = this.d) != null) {
            if (q7e.a(i, 4)) {
                h55 e = this.glassEngine.e();
                e.b(this.w.getY(), this.Y.getWidth(), this.w.getY() + this.w.getHeight());
                wt3Var.h(e);
            }
            dh1 dh1Var = this.Y;
            Objects.requireNonNull(dh1Var);
            wt3Var.e(new jc0(dh1Var, (byte) 3), this.Y.getWidth(), this.Y.getHeight());
        }
    }

    public final void T0(int r21, java.util.ArrayList r22, java.lang.Integer r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fh1.T0(int, java.util.ArrayList, java.lang.Integer):void");
    }

    public final void U0(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, View view, float f, float f2) {
        int i;
        boolean z;
        boolean z2;
        ArrayList arrayList4 = arrayList;
        if (!arrayList4.isEmpty() && getParentActivity() != null) {
            int i2 = 0;
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232594, 0, getResourceProvider(), getParentActivity());
            actionBarPopupWindow$ActionBarPopupWindowLayout.setMinimumWidth(bm.M(200.0f));
            Rect rect = new Rect();
            getParentActivity().getResources().getDrawable(2131232594).mutate().getPadding(rect);
            r1c.h(p0c.A8, getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                if (arrayList4.get(i3) == null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(new l8(getParentActivity(), getResourceProvider()), n6f.o(-1, 8));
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
                        c8Var.d(getThemedColor(p0c.k7), getThemedColor(p0c.j7));
                    }
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                    c8Var.setOnClickListener(new dg(this, i3, arrayList4, (Integer) arrayList4.get(i3), (byte) 1));
                }
                i3++;
                arrayList4 = arrayList;
            }
            rg1 rg1Var = new rg1(this, this.Y.getContext(), (byte) 0);
            rg1Var.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, n6f.u(-2.0f, -2.0f, 3, 0.0f, 0.0f, 0.0f, 0.0f));
            rg1Var.setPopupWindowLayout(actionBarPopupWindow$ActionBarPopupWindowLayout);
            sg1 sg1Var = new sg1(this, rg1Var);
            this.H0 = sg1Var;
            sg1Var.e = true;
            sg1Var.c = (short) 220;
            sg1Var.setOutsideTouchable(true);
            this.H0.setClippingEnabled(true);
            this.H0.setAnimationStyle(2131755192);
            this.H0.setFocusable(true);
            rg1Var.measure(View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), Integer.MIN_VALUE));
            this.H0.setInputMethodMode(2);
            this.H0.setSoftInputMode(48);
            this.H0.getContentView().setFocusableInTouchMode(true);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
            int left = (((view.getLeft() + ((int) f)) - rg1Var.getMeasuredWidth()) + rect.left) - bm.M(28.0f);
            if (left < bm.M(6.0f)) {
                left = bm.M(6.0f);
            } else if (left > (this.w.getMeasuredWidth() - bm.M(6.0f)) - rg1Var.getMeasuredWidth()) {
                left = (this.w.getMeasuredWidth() - bm.M(6.0f)) - rg1Var.getMeasuredWidth();
            }
            if (bm.S1()) {
                int[] iArr = new int[2];
                this.fragmentView.getLocationInWindow(iArr);
                left += iArr[0];
            }
            int height = this.Y.getHeight();
            int M = bm.M(48.0f) + rg1Var.getMeasuredHeight();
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
            rg1Var.setMaxHeight(height - i);
            this.H0.showAtLocation(this.w, 51, left, i);
            this.H0.b();
        }
    }

    public final void V0(TLObject tLObject, TLRPC.TL_error tL_error) {
        TLRPC.ChatFull N0;
        if (tL_error == null) {
            TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject;
            getMessagesController().m4(tL_channels_channelParticipants.users, false);
            getMessagesController().f4(tL_channels_channelParticipants.chats, false);
            this.v0 = tL_channels_channelParticipants.participants;
            TLRPC.Chat chat = this.f;
            if (chat != null && (N0 = getMessagesController().N0(chat.id)) != null && N0.antispam) {
                TLRPC.ChannelParticipant channelParticipant = new TLRPC.ChannelParticipant();
                channelParticipant.user_id = getMessagesController().O3;
                channelParticipant.peer = getMessagesController().A1(channelParticipant.user_id);
                long j = getMessagesController().O3;
                if (getMessagesController().Z1(Long.valueOf(j)) == null) {
                    TLMethod_users_getUsers tLMethod_users_getUsers = new TLMethod_users_getUsers();
                    TLRPC.TL_inputUser tL_inputUser = new TLRPC.TL_inputUser();
                    tL_inputUser.user_id = j;
                    tLMethod_users_getUsers.id.add(tL_inputUser);
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_users_getUsers, new kg1(this, (byte) 1));
                }
                this.v0.add(0, channelParticipant);
            }
            Dialog dialog = this.visibleDialog;
            if (dialog instanceof mb) {
                ((mb) dialog).V0(this.v0);
            }
        }
    }

    public final void W0(TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults) {
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        fc7 fc7Var;
        int i = 0;
        this.E0.N = false;
        b1(false);
        pk7.u1(this.currentAccount).m4(tL_channels_adminLogResults.users, false);
        pk7.u1(this.currentAccount).f4(tL_channels_adminLogResults.chats, false);
        ArrayList arrayList = this.p0;
        boolean z = false;
        for (int i2 = 0; i2 < tL_channels_adminLogResults.events.size(); i2++) {
            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = tL_channels_adminLogResults.events.get(i2);
            long j = tL_channelAdminLogEvent.id;
            kp6 kp6Var = this.m0;
            if (kp6Var.h(j) < 0) {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent.action;
                if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) {
                    TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin tL_channelAdminLogEventActionParticipantToggleAdmin = (TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) channelAdminLogEventAction;
                    if ((tL_channelAdminLogEventActionParticipantToggleAdmin.prev_participant instanceof TLRPC.TL_channelParticipantCreator) && !(tL_channelAdminLogEventActionParticipantToggleAdmin.new_participant instanceof TLRPC.TL_channelParticipantCreator)) {
                    }
                }
                this.P = Math.min(this.P, tL_channelAdminLogEvent.id);
                fc7 fc7Var2 = new fc7(this.currentAccount, tL_channelAdminLogEvent, arrayList, this.o0, this.f, this.U, false);
                if (fc7Var2.U != ac2.y) {
                    kp6Var.k(tL_channelAdminLogEvent.id, fc7Var2);
                }
                z = true;
            }
        }
        arrayList.size();
        ArrayList arrayList2 = new ArrayList();
        for (int size = arrayList.size(); size < arrayList.size(); size++) {
            fc7 fc7Var3 = (fc7) arrayList.get(size);
            if (fc7Var3 != null && fc7Var3.U != ac2.a && fc7Var3.P1() >= 0) {
                this.n0.k(fc7Var3.P1(), fc7Var3);
            }
            if (fc7Var3 != null && (message = fc7Var3.k) != null && (messageReplyHeader = message.reply_to) != null) {
                if (messageReplyHeader.reply_to_peer_id == null) {
                    int i3 = 0;
                    while (true) {
                        if (i3 < arrayList.size()) {
                            if (size != i3) {
                                fc7Var = (fc7) arrayList.get(i3);
                                if (fc7Var.U != ac2.b && fc7Var.P1() == messageReplyHeader.reply_to_msg_id) {
                                    break;
                                }
                            }
                            i3++;
                        } else {
                            fc7Var = null;
                            break;
                        }
                    }
                    if (fc7Var != null) {
                        fc7Var3.C = fc7Var;
                    }
                }
                arrayList2.add(fc7Var3);
            }
        }
        if (!arrayList2.isEmpty()) {
            uz6.e0(this.currentAccount).a1(arrayList2, -this.f.id, 0, 0L, new og1(this, (byte) 1), getClassGuid(), null);
        }
        P0();
        this.t0 = false;
        if (!z) {
            this.s0 = true;
        }
        bm.X3(this.n, false, 0.3f, true, true);
        this.w.setEmptyView(this.I);
        ch1 ch1Var = this.F;
        if (ch1Var != null) {
            ch1Var.f();
        }
        t7 t7Var = this.O;
        if (t7Var != null) {
            if (this.q0.isEmpty() && TextUtils.isEmpty(this.x0)) {
                i = 8;
            }
            t7Var.setVisibility(i);
        }
    }

    public final void X0(TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults) {
        TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent;
        this.u0 = false;
        this.E0.N = false;
        b1(false);
        pk7.u1(this.currentAccount).m4(tL_channels_adminLogResults.users, false);
        pk7.u1(this.currentAccount).f4(tL_channels_adminLogResults.chats, false);
        ArrayList arrayList = new ArrayList();
        HashMap hashMap = new HashMap();
        boolean z = false;
        for (int i = 0; i < tL_channels_adminLogResults.events.size(); i++) {
            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent2 = tL_channels_adminLogResults.events.get(i);
            long j = tL_channelAdminLogEvent2.id;
            kp6 kp6Var = this.m0;
            if (kp6Var.h(j) < 0) {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent2.action;
                if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) {
                    TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin tL_channelAdminLogEventActionParticipantToggleAdmin = (TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) channelAdminLogEventAction;
                    if ((tL_channelAdminLogEventActionParticipantToggleAdmin.prev_participant instanceof TLRPC.TL_channelParticipantCreator) && !(tL_channelAdminLogEventActionParticipantToggleAdmin.new_participant instanceof TLRPC.TL_channelParticipantCreator)) {
                    }
                }
                this.P = Math.min(this.P, tL_channelAdminLogEvent2.id);
                fc7 fc7Var = new fc7(this.currentAccount, tL_channelAdminLogEvent2, arrayList, hashMap, this.f, this.U, false);
                if (fc7Var.U != ac2.y && (((tL_channelAdminLogEvent = fc7Var.L1) == null || !(tL_channelAdminLogEvent.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) && !kp6Var.d(tL_channelAdminLogEvent2.id))) {
                    this.p0.add(0, fc7Var);
                    kp6Var.k(tL_channelAdminLogEvent2.id, fc7Var);
                    z = true;
                }
            }
        }
        if (this.F != null && z) {
            P0();
            this.F.f();
        }
    }

    public final void Y0(boolean z) {
        ch1 ch1Var;
        if (!this.t0) {
            ArrayList arrayList = this.p0;
            if (z) {
                this.P = Long.MAX_VALUE;
                FrameLayout frameLayout = this.n;
                if (frameLayout != null) {
                    bm.X3(frameLayout, true, 0.3f, true, true);
                    this.I.setVisibility(4);
                    this.w.setEmptyView(null);
                }
                this.m0.b();
                arrayList.clear();
                this.o0.clear();
                P0();
            }
            this.t0 = true;
            TLMethod_channels_getAdminLog tLMethod_channels_getAdminLog = new TLMethod_channels_getAdminLog();
            tLMethod_channels_getAdminLog.channel = pk7.i1(this.f);
            tLMethod_channels_getAdminLog.q = this.x0;
            tLMethod_channels_getAdminLog.limit = 50;
            if (!z && !arrayList.isEmpty()) {
                tLMethod_channels_getAdminLog.max_id = this.P;
            } else {
                tLMethod_channels_getAdminLog.max_id = 0L;
            }
            tLMethod_channels_getAdminLog.min_id = 0L;
            TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter = this.w0;
            if (tL_channelAdminLogEventsFilter != null) {
                tLMethod_channels_getAdminLog.events_filter = tL_channelAdminLogEventsFilter;
            }
            if (this.y0 != null) {
                tLMethod_channels_getAdminLog.flags |= 2;
                for (int i = 0; i < this.y0.m(); i++) {
                    tLMethod_channels_getAdminLog.admins.add(pk7.u1(this.currentAccount).s1((TLRPC.User) this.y0.n(i)));
                }
            }
            g1();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_channels_getAdminLog, new kg1(this, (byte) 3));
            if (z && (ch1Var = this.F) != null) {
                ch1Var.f();
            }
        }
    }

    public final void Z0() {
        if (this.w != null && !this.p0.isEmpty()) {
            this.y.g1(this.q0.size() - 1, (-100000) - this.w.getPaddingTop());
        }
    }

    public final void a1() {
        if (this.u0) {
            return;
        }
        this.u0 = true;
        TLMethod_channels_getAdminLog tLMethod_channels_getAdminLog = new TLMethod_channels_getAdminLog();
        tLMethod_channels_getAdminLog.channel = pk7.i1(this.f);
        tLMethod_channels_getAdminLog.q = this.x0;
        tLMethod_channels_getAdminLog.limit = 10;
        tLMethod_channels_getAdminLog.max_id = 0L;
        tLMethod_channels_getAdminLog.min_id = 0L;
        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter = this.w0;
        if (tL_channelAdminLogEventsFilter != null) {
            tLMethod_channels_getAdminLog.events_filter = tL_channelAdminLogEventsFilter;
        }
        if (this.y0 != null) {
            tLMethod_channels_getAdminLog.flags |= 2;
            for (int i = 0; i < this.y0.m(); i++) {
                tLMethod_channels_getAdminLog.admins.add(pk7.u1(this.currentAccount).s1((TLRPC.User) this.y0.n(i)));
            }
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_channels_getAdminLog, new kg1(this, (byte) 0));
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(p0c.qj));
        hashSet.add(Integer.valueOf(p0c.pj));
        hashSet.add(Integer.valueOf(p0c.oj));
        hashSet.add(Integer.valueOf(p0c.qf));
        hashSet.add(Integer.valueOf(p0c.pf));
        hashSet.add(Integer.valueOf(p0c.Ac));
        hashSet.add(Integer.valueOf(p0c.bf));
        hashSet.add(Integer.valueOf(p0c.Cc));
        hashSet.add(Integer.valueOf(p0c.Bc));
        hashSet.add(Integer.valueOf(p0c.df));
        hashSet.add(Integer.valueOf(p0c.cf));
        hashSet.add(Integer.valueOf(p0c.gd));
        hashSet.add(Integer.valueOf(p0c.Ue));
        hashSet.add(Integer.valueOf(p0c.fd));
        hashSet.add(Integer.valueOf(p0c.Te));
        hashSet.add(Integer.valueOf(p0c.Bb));
        hashSet.add(Integer.valueOf(p0c.zc));
        hashSet.add(Integer.valueOf(p0c.Ab));
        hashSet.add(Integer.valueOf(p0c.yc));
        hashSet.add(Integer.valueOf(p0c.Lb));
        hashSet.add(Integer.valueOf(p0c.Fd));
        hashSet.add(Integer.valueOf(p0c.ve));
        hashSet.add(Integer.valueOf(p0c.wc));
        hashSet.add(Integer.valueOf(p0c.ue));
        hashSet.add(Integer.valueOf(p0c.vc));
        hashSet.add(Integer.valueOf(p0c.te));
        hashSet.add(Integer.valueOf(p0c.uc));
        hashSet.add(Integer.valueOf(p0c.se));
        hashSet.add(Integer.valueOf(p0c.tc));
        hashSet.add(Integer.valueOf(p0c.re));
        hashSet.add(Integer.valueOf(p0c.sc));
        hashSet.add(Integer.valueOf(p0c.qe));
        hashSet.add(Integer.valueOf(p0c.rc));
        hashSet.add(Integer.valueOf(p0c.pe));
        hashSet.add(Integer.valueOf(p0c.qc));
        hashSet.add(Integer.valueOf(p0c.oe));
        hashSet.add(Integer.valueOf(p0c.pc));
        hashSet.add(Integer.valueOf(p0c.ne));
        hashSet.add(Integer.valueOf(p0c.oc));
        hashSet.add(Integer.valueOf(p0c.me));
        hashSet.add(Integer.valueOf(p0c.nc));
        hashSet.add(Integer.valueOf(p0c.le));
        hashSet.add(Integer.valueOf(p0c.mc));
        hashSet.add(Integer.valueOf(p0c.ke));
        hashSet.add(Integer.valueOf(p0c.lc));
        hashSet.add(Integer.valueOf(p0c.je));
        hashSet.add(Integer.valueOf(p0c.kc));
        hashSet.add(Integer.valueOf(p0c.ge));
        hashSet.add(Integer.valueOf(p0c.ie));
        hashSet.add(Integer.valueOf(p0c.he));
        hashSet.add(Integer.valueOf(p0c.fe));
        hashSet.add(Integer.valueOf(p0c.gc));
        hashSet.add(Integer.valueOf(p0c.ee));
        hashSet.add(Integer.valueOf(p0c.fc));
        hashSet.add(Integer.valueOf(p0c.de));
        hashSet.add(Integer.valueOf(p0c.ec));
        hashSet.add(Integer.valueOf(p0c.ce));
        hashSet.add(Integer.valueOf(p0c.Wb));
        hashSet.add(Integer.valueOf(p0c.ae));
        hashSet.add(Integer.valueOf(p0c.Yb));
        hashSet.add(Integer.valueOf(p0c.Zd));
        hashSet.add(Integer.valueOf(p0c.dc));
        hashSet.add(Integer.valueOf(p0c.Yd));
        hashSet.add(Integer.valueOf(p0c.Vd));
        hashSet.add(Integer.valueOf(p0c.cc));
        hashSet.add(Integer.valueOf(p0c.Ud));
        hashSet.add(Integer.valueOf(p0c.bc));
        hashSet.add(Integer.valueOf(p0c.Td));
        hashSet.add(Integer.valueOf(p0c.Sd));
        hashSet.add(Integer.valueOf(p0c.Sb));
        hashSet.add(Integer.valueOf(p0c.Od));
        hashSet.add(Integer.valueOf(p0c.Rb));
        hashSet.add(Integer.valueOf(p0c.Nd));
        hashSet.add(Integer.valueOf(p0c.Md));
        hashSet.add(Integer.valueOf(p0c.Qb));
        hashSet.add(Integer.valueOf(p0c.Ld));
        hashSet.add(Integer.valueOf(p0c.Pb));
        hashSet.add(Integer.valueOf(p0c.Kd));
        hashSet.add(Integer.valueOf(p0c.Ob));
        hashSet.add(Integer.valueOf(p0c.Jd));
        hashSet.add(Integer.valueOf(p0c.Id));
        hashSet.add(Integer.valueOf(p0c.Gd));
        hashSet.add(Integer.valueOf(p0c.Cd));
        hashSet.add(Integer.valueOf(p0c.Kb));
        hashSet.add(Integer.valueOf(p0c.Bd));
        hashSet.add(Integer.valueOf(p0c.Jb));
        hashSet.add(Integer.valueOf(p0c.zd));
        hashSet.add(Integer.valueOf(p0c.yd));
        hashSet.add(Integer.valueOf(p0c.xd));
        hashSet.add(Integer.valueOf(p0c.wd));
        hashSet.add(Integer.valueOf(p0c.Ib));
        hashSet.add(Integer.valueOf(p0c.vd));
        hashSet.add(Integer.valueOf(p0c.ud));
        hashSet.add(Integer.valueOf(p0c.td));
        hashSet.add(Integer.valueOf(p0c.rd));
        hashSet.add(Integer.valueOf(p0c.qd));
        hashSet.add(Integer.valueOf(p0c.ka));
        hashSet.add(Integer.valueOf(p0c.l7));
        hashSet.add(Integer.valueOf(p0c.tb));
        hashSet.add(Integer.valueOf(p0c.pd));
        hashSet.add(Integer.valueOf(p0c.od));
        hashSet.add(Integer.valueOf(p0c.Hb));
        hashSet.add(Integer.valueOf(p0c.Gb));
        hashSet.add(Integer.valueOf(p0c.nd));
        hashSet.add(Integer.valueOf(p0c.md));
        hashSet.add(Integer.valueOf(p0c.ld));
        hashSet.add(Integer.valueOf(p0c.Fb));
        hashSet.add(Integer.valueOf(p0c.Eb));
        hashSet.add(Integer.valueOf(p0c.kd));
        hashSet.add(Integer.valueOf(p0c.jd));
        hashSet.add(Integer.valueOf(p0c.id));
        hashSet.add(Integer.valueOf(p0c.Db));
        hashSet.add(Integer.valueOf(p0c.Cb));
        hashSet.add(Integer.valueOf(p0c.dd));
        hashSet.add(Integer.valueOf(p0c.xb));
        hashSet.add(Integer.valueOf(p0c.wb));
        hashSet.add(Integer.valueOf(p0c.vb));
        hashSet.add(Integer.valueOf(p0c.ub));
        hashSet.add(Integer.valueOf(p0c.Sc));
        hashSet.add(Integer.valueOf(p0c.Rc));
        hashSet.add(Integer.valueOf(p0c.Qc));
        hashSet.add(Integer.valueOf(p0c.Pc));
        hashSet.add(Integer.valueOf(p0c.Xc));
        hashSet.add(Integer.valueOf(p0c.Wc));
        hashSet.add(Integer.valueOf(p0c.Vc));
        hashSet.add(Integer.valueOf(p0c.Uc));
        hashSet.add(Integer.valueOf(p0c.mb));
        hashSet.add(Integer.valueOf(p0c.qb));
        hashSet.add(Integer.valueOf(p0c.pb));
        hashSet.add(Integer.valueOf(p0c.ob));
        hashSet.add(Integer.valueOf(p0c.lb));
        hashSet.add(Integer.valueOf(p0c.nb));
        hashSet.add(Integer.valueOf(p0c.na));
        hashSet.add(Integer.valueOf(p0c.Oc));
        hashSet.add(Integer.valueOf(p0c.la));
        hashSet.add(Integer.valueOf(p0c.i8));
        hashSet.add(Integer.valueOf(p0c.h8));
        hashSet.add(Integer.valueOf(p0c.g8));
        hashSet.add(Integer.valueOf(p0c.f8));
        hashSet.add(Integer.valueOf(p0c.e8));
        hashSet.add(Integer.valueOf(p0c.d8));
        hashSet.add(Integer.valueOf(p0c.c8));
        hashSet.add(Integer.valueOf(p0c.O7));
        hashSet.add(Integer.valueOf(p0c.N7));
        hashSet.add(Integer.valueOf(p0c.M7));
        hashSet.add(Integer.valueOf(p0c.L7));
        hashSet.add(Integer.valueOf(p0c.K7));
        hashSet.add(Integer.valueOf(p0c.J7));
        hashSet.add(Integer.valueOf(p0c.I7));
        hashSet.add(Integer.valueOf(p0c.D7));
        hashSet.add(Integer.valueOf(p0c.n8));
        hashSet.add(Integer.valueOf(p0c.v8));
        hashSet.add(Integer.valueOf(p0c.p8));
        hashSet.add(Integer.valueOf(p0c.m8));
    }

    public final void b1(boolean z) {
        int i;
        long j;
        cv cvVar = this.w;
        if (cvVar != null && this.y != null && cvVar.getChildCount() > 0) {
            if (z) {
                i = Integer.MAX_VALUE;
            } else {
                i = Integer.MIN_VALUE;
            }
            yd2 yd2Var = null;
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
                        yd2Var = childAt;
                        i2 = U;
                    } else {
                        if (top <= i) {
                        }
                        i = childAt.getTop();
                        yd2Var = childAt;
                        i2 = U;
                    }
                }
            }
            if (yd2Var != null) {
                if (yd2Var instanceof yd2) {
                    j = yd2Var.getMessageObject().T;
                } else if (yd2Var instanceof im1) {
                    j = yd2Var.getMessageObject().T;
                } else {
                    j = 0;
                }
                this.N0 = j;
                this.O0 = i2;
                this.P0 = (this.w.getMeasuredHeight() - yd2Var.getBottom()) - this.w.getPaddingBottom();
            }
        }
    }

    public final void c1(defpackage.fc7 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fh1.c1(fc7):void");
    }

    @Override
    public final View createView(Context context) {
        ArrayList arrayList = this.h;
        if (arrayList.isEmpty()) {
            for (int i = 0; i < 8; i++) {
                arrayList.add(new yd2(context, this.currentAccount));
            }
        }
        this.V = false;
        this.hasOwnBackground = true;
        p0c.H(context, false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setCastShadows(false);
        this.actionBar.setBackground(null);
        this.actionBar.setOccupyStatusBar(!bm.S1());
        this.actionBar.setBackButtonDrawable(new pe0(false));
        this.actionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 21));
        z92 z92Var = new z92(context, null, false, null);
        this.J = z92Var;
        nt1 nt1Var = z92Var.h;
        if (nt1Var != null) {
            nt1Var.setTextSizePx(bm.M(17.5f));
        }
        nt1 nt1Var2 = z92Var.r;
        if (nt1Var2 != null) {
            nt1Var2.setTextSizePx(bm.M(13.5f));
        }
        z92Var.m0 = true;
        this.J.setOccupyStatusBar(!bm.S1());
        this.actionBar.addView(this.J, 0, n6f.d(-2, -1.0f, 51, 54.0f, 0.0f, 52.0f, 0.0f));
        t7 a = this.actionBar.w().a(0, 2131232516);
        a.N();
        a.I = new y20(this, (byte) 1);
        this.O = a;
        a.setSearchFieldHint(wi6.M0(2131745426, null));
        this.O.setSearchPaddingStart(7);
        this.J.setEnabled(false);
        z92 z92Var2 = this.J;
        TLRPC.Chat chat = this.f;
        z92Var2.setTitle(chat.title);
        this.J.setSubtitle(wi6.M0(2131751030, null));
        this.J.setChatAvatar(chat);
        wg1 wg1Var = new wg1(this, context);
        this.fragmentView = wg1Var;
        this.Y = wg1Var;
        wg1Var.setOccupyStatusBar(!bm.S1());
        this.Y.P(p0c.q0());
        a aVar = this.actionBar;
        xm0 p = v7e.p(this.resourceProvider);
        sm0 sm0Var = this.c;
        aVar.S(sm0Var, p, false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.I = frameLayout;
        frameLayout.setVisibility(4);
        this.Y.addView(this.I, n6f.e(-1, -2, 17));
        this.I.setOnTouchListener(new s8((byte) 22));
        LinearLayout linearLayout = new LinearLayout(context);
        this.K = linearLayout;
        linearLayout.setOrientation(1);
        ImageView imageView = new ImageView(context);
        this.L = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        this.L.setImageResource(2131231620);
        this.L.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        this.L.setVisibility(8);
        this.K.addView(this.L, n6f.t(54, 54, 17, 16, 20, 16, -4));
        this.M = new ac(context, (byte) 14);
        this.K.setBackground(p0c.f0(bm.M(12.0f), this.M, this.Y, null));
        this.M.setTextSize(1, 14.0f);
        this.M.setGravity(17);
        ac acVar = this.M;
        int i2 = p0c.Tc;
        r1c.X(acVar, i2, null);
        this.M.setPadding(bm.M(8.0f), bm.M(5.0f), bm.M(8.0f), bm.M(5.0f));
        this.K.addView(this.M, n6f.t(-2, -2, 17, 0, 0, 0, 0));
        this.I.addView(this.K, n6f.d(-2, -2.0f, 17, 20.0f, 0.0f, 20.0f, 0.0f));
        cv cvVar = new cv((byte) 5, context, this);
        this.w = cvVar;
        cvVar.setOnItemClickListener(new cq6(this, (byte) 12));
        this.w.setTag(1);
        this.w.setVerticalScrollBarEnabled(true);
        cv cvVar2 = this.w;
        ch1 ch1Var = new ch1(this, context);
        this.F = ch1Var;
        cvVar2.setAdapter(ch1Var);
        this.w.setClipToPadding(false);
        cv cvVar3 = this.w;
        int i3 = bm.m;
        int i4 = this.e;
        cvVar3.setPadding(0, bm.M(4.0f) + a.getCurrentActionBarHeight() + i3 + i4, 0, bm.M(60.0f) + i4 + bm.n);
        cv cvVar4 = this.w;
        xg1 xg1Var = new xg1(this, this.w, this.resourceProvider);
        this.E0 = xg1Var;
        cvVar4.setItemAnimator(xg1Var);
        this.E0.Q = true;
        this.w.setLayoutAnimation(null);
        ys ysVar = new ys(this);
        this.y = ysVar;
        ysVar.i1(1);
        this.y.k1(true);
        this.w.setLayoutManager(this.y);
        q37 q37Var = new q37(this.w, this.y);
        this.E = q37Var;
        q37Var.h = new lg1(this);
        q37Var.i = this.M0;
        this.Y.addView(this.w, n6f.c(-1.0f, -1));
        this.w.setOnScrollListener(new y(this));
        this.glassEngine.b(this.w);
        int i5 = this.i0;
        if (i5 != -1) {
            this.y.g1(i5, this.j0);
            this.i0 = -1;
        }
        j02 j02Var = new j02(context);
        this.X = j02Var;
        j02Var.setup(this.b);
        this.X.setFadeZoneTop(bm.M(2.0f) + a.getCurrentActionBarHeight() + bm.m);
        this.X.setFadeHeightTop(bm.M(60.0f));
        this.X.setFadeZoneBottom(bm.M(7.0f) + bm.M(44.0f) + bm.M(9.0f) + bm.n);
        this.X.setFadeHeightBottom(bm.M(60.0f));
        this.Y.addView(this.X, n6f.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.n = frameLayout2;
        frameLayout2.setVisibility(4);
        this.Y.addView(this.n, n6f.e(-1, -1, 51));
        View view = new View(context);
        this.r = view;
        view.setBackground(p0c.f0(bm.M(18.0f), this.r, this.Y, null));
        this.n.addView(this.r, n6f.e(36, 36, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.s = radialProgressView;
        radialProgressView.setSize(bm.M(28.0f));
        this.s.setProgressColor(p0c.v0(null, i2, false));
        this.n.addView(this.s, n6f.e(32, 32, 17));
        im1 im1Var = new im1(context);
        this.N = im1Var;
        im1Var.setAlpha(0.0f);
        this.N.setImportantForAccessibility(2);
        this.Y.addView(this.N, n6f.d(-2, -2.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        this.Y.addView(this.actionBar);
        k0c k0cVar = this.resourceProvider;
        gw1 gw1Var = new gw1(context, k0cVar, v7e.b(k0cVar), sm0Var);
        this.H = gw1Var;
        gw1Var.setTotalVisibilityFactor(1.0f);
        this.H.setTranslationY(-bm.n);
        this.H.c(4, true, false);
        gw1 gw1Var2 = this.H;
        qm0 c = gw1Var2.n.c(gw1Var2, null, false);
        c.q(gw1Var2.r);
        vu8.s(c, bm.M(22.0f), 6.0f);
        gw1Var2.w = c;
        this.Y.addView(this.H, n6f.d(-1, 56.0f, 80, 54.0f, 0.0f, 0.0f, 3.0f));
        TextView textView = new TextView(context);
        this.G = textView;
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final fh1 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                fh1 fh1Var = this.b;
                switch (b) {
                    case 0:
                        if (fh1Var.getParentActivity() != null) {
                            mb mbVar = new mb(fh1Var, fh1Var.w0, fh1Var.y0, fh1Var.f.megagroup);
                            mbVar.V0(fh1Var.v0);
                            mbVar.X1 = new lg1(fh1Var);
                            fh1Var.showDialog(mbVar);
                            return;
                        }
                        return;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(fh1Var.getParentActivity());
                        boolean z = fh1Var.f.megagroup;
                        de deVar = alertDialog$Builder.a;
                        if (z) {
                            deVar.U = bm.W2(wi6.M0(2131750933, null));
                        } else {
                            deVar.U = bm.W2(wi6.M0(2131750932, null));
                        }
                        alertDialog$Builder.j(wi6.M0(2131747424, null), null);
                        deVar.S = wi6.M0(2131750931, null);
                        fh1Var.showDialog(deVar);
                        return;
                    default:
                        if (fh1Var.getParentActivity() != null) {
                            bm.x1(fh1Var.O.getSearchField());
                            fh1Var.showDialog((ry0) dk.o(fh1Var.getParentActivity(), new jg1(fh1Var, (byte) 0), null).b);
                            return;
                        }
                        return;
                }
            }
        });
        this.G.setTextSize(1, 15.0f);
        this.G.setTypeface(bm.o());
        r1c.X(this.G, p0c.mf, null);
        this.G.setText(wi6.M0(2131745573, null));
        this.G.setPadding(bm.M(24.0f), 0, bm.M(24.0f), 0);
        this.H.getContainer().addView(this.G, n6f.e(-2, -2, 17));
        this.H.f.add(this.G);
        this.H.d(false);
        this.H.b[4] = new View.OnClickListener(this) {
            public final fh1 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                fh1 fh1Var = this.b;
                switch (b) {
                    case 0:
                        if (fh1Var.getParentActivity() != null) {
                            mb mbVar = new mb(fh1Var, fh1Var.w0, fh1Var.y0, fh1Var.f.megagroup);
                            mbVar.V0(fh1Var.v0);
                            mbVar.X1 = new lg1(fh1Var);
                            fh1Var.showDialog(mbVar);
                            return;
                        }
                        return;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(fh1Var.getParentActivity());
                        boolean z = fh1Var.f.megagroup;
                        de deVar = alertDialog$Builder.a;
                        if (z) {
                            deVar.U = bm.W2(wi6.M0(2131750933, null));
                        } else {
                            deVar.U = bm.W2(wi6.M0(2131750932, null));
                        }
                        alertDialog$Builder.j(wi6.M0(2131747424, null), null);
                        deVar.S = wi6.M0(2131750931, null);
                        fh1Var.showDialog(deVar);
                        return;
                    default:
                        if (fh1Var.getParentActivity() != null) {
                            bm.x1(fh1Var.O.getSearchField());
                            fh1Var.showDialog((ry0) dk.o(fh1Var.getParentActivity(), new jg1(fh1Var, (byte) 0), null).b);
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
        this.Y.addView(this.b0, n6f.e(-1, 51, 80));
        ImageView imageView2 = new ImageView(context);
        this.c0 = imageView2;
        imageView2.setScaleType(scaleType);
        this.c0.setImageResource(2131232090);
        r1c.s(this.c0, p0c.jf, null, PorterDuff.Mode.MULTIPLY);
        this.b0.addView(this.c0, n6f.e(48, 48, 53));
        this.c0.setOnClickListener(new View.OnClickListener(this) {
            public final fh1 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                fh1 fh1Var = this.b;
                switch (b) {
                    case 0:
                        if (fh1Var.getParentActivity() != null) {
                            mb mbVar = new mb(fh1Var, fh1Var.w0, fh1Var.y0, fh1Var.f.megagroup);
                            mbVar.V0(fh1Var.v0);
                            mbVar.X1 = new lg1(fh1Var);
                            fh1Var.showDialog(mbVar);
                            return;
                        }
                        return;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(fh1Var.getParentActivity());
                        boolean z = fh1Var.f.megagroup;
                        de deVar = alertDialog$Builder.a;
                        if (z) {
                            deVar.U = bm.W2(wi6.M0(2131750933, null));
                        } else {
                            deVar.U = bm.W2(wi6.M0(2131750932, null));
                        }
                        alertDialog$Builder.j(wi6.M0(2131747424, null), null);
                        deVar.S = wi6.M0(2131750931, null);
                        fh1Var.showDialog(deVar);
                        return;
                    default:
                        if (fh1Var.getParentActivity() != null) {
                            bm.x1(fh1Var.O.getSearchField());
                            fh1Var.showDialog((ry0) dk.o(fh1Var.getParentActivity(), new jg1(fh1Var, (byte) 0), null).b);
                            return;
                        }
                        return;
                }
            }
        });
        xxa xxaVar = new xxa(context);
        this.d0 = xxaVar;
        r1c.W(xxaVar, p0c.kf, null);
        this.d0.setTextSize(15);
        this.d0.setTypeface(bm.o());
        this.b0.addView(this.d0, n6f.d(-1, -2.0f, 19, 108.0f, 0.0f, 0.0f, 0.0f));
        this.F.D(true);
        if (this.t0 && this.p0.isEmpty()) {
            bm.X3(this.n, true, 0.3f, true, true);
            this.w.setEmptyView(null);
        } else {
            bm.X3(this.n, false, 0.3f, true, true);
            this.w.setEmptyView(this.I);
        }
        cv cvVar5 = this.w;
        cvVar5.X1 = true;
        cvVar5.Y1 = true;
        UndoView undoView = new UndoView(context);
        this.x = undoView;
        undoView.setAdditionalTranslationY(bm.M(51.0f));
        this.Y.addView(this.x, n6f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        g1();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        yd2 yd2Var;
        fc7 messageObject;
        yd2 yd2Var2;
        fc7 messageObject2;
        yd2 yd2Var3;
        fc7 messageObject3;
        boolean z;
        if (i == xw7.q4) {
            cv cvVar = this.w;
            if (cvVar != null) {
                cvVar.n1();
                return;
            }
            return;
        }
        if (i == xw7.j2) {
            if (((fc7) objArr[0]).q4()) {
                MediaController.y().o0(O0(true), this.f0, this.e0, true);
                int childCount = this.w.getChildCount();
                int i3 = 0;
                while (true) {
                    if (i3 < childCount) {
                        View childAt = this.w.getChildAt(i3);
                        if (childAt instanceof yd2) {
                            yd2 yd2Var4 = (yd2) childAt;
                            fc7 messageObject4 = yd2Var4.getMessageObject();
                            if (this.e0 != null && messageObject4.q4() && MediaController.y().H(messageObject4)) {
                                ImageReceiver photoImage = yd2Var4.getPhotoImage();
                                this.e0.setTranslationX(photoImage.L0);
                                this.e0.setTranslationY(yd2Var4.getTop() + this.fragmentView.getPaddingTop() + photoImage.M0);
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
                    fc7 fc7Var = MediaController.y().v0;
                    if (!z) {
                        this.e0.setTranslationY((-bm.u) - 100);
                        this.fragmentView.invalidate();
                        if (fc7Var != null && fc7Var.q4() && (this.W || MediaController.y().I0 != null)) {
                            MediaController.y().i0(false);
                        }
                    } else {
                        MediaController.y().i0(true);
                    }
                }
            }
            cv cvVar2 = this.w;
            if (cvVar2 != null) {
                int childCount2 = cvVar2.getChildCount();
                for (int i4 = 0; i4 < childCount2; i4++) {
                    View childAt2 = this.w.getChildAt(i4);
                    if ((childAt2 instanceof yd2) && (messageObject3 = (yd2Var3 = (yd2) childAt2).getMessageObject()) != null) {
                        if (!fc7.b5(messageObject3.k) && !messageObject3.S3()) {
                            if (messageObject3.q4()) {
                                yd2Var3.p0(null, false);
                                if (!MediaController.y().H(messageObject3) && messageObject3.b0 != 0.0f) {
                                    messageObject3.R5();
                                    yd2Var3.invalidate();
                                }
                            }
                        } else {
                            yd2Var3.g4(false, true, false);
                        }
                    }
                }
            }
        } else if (i != xw7.h2 && i != xw7.i2) {
            if (i == xw7.g2) {
                Integer num = (Integer) objArr[0];
                cv cvVar3 = this.w;
                if (cvVar3 != null) {
                    int childCount3 = cvVar3.getChildCount();
                    for (int i5 = 0; i5 < childCount3; i5++) {
                        View childAt3 = this.w.getChildAt(i5);
                        if ((childAt3 instanceof yd2) && (messageObject2 = (yd2Var2 = (yd2) childAt3).getMessageObject()) != null && messageObject2.i1() == num.intValue()) {
                            fc7 fc7Var2 = MediaController.y().v0;
                            if (fc7Var2 != null) {
                                messageObject2.b0 = fc7Var2.b0;
                                messageObject2.i0 = fc7Var2.i0;
                                messageObject2.j0 = fc7Var2.j0;
                                yd2Var2.l4();
                                return;
                            }
                            return;
                        }
                    }
                }
            } else if (i == xw7.H4 && this.fragmentView != null) {
                this.Y.P(p0c.q0());
                this.r.invalidate();
                ac acVar = this.M;
                if (acVar != null) {
                    acVar.invalidate();
                }
                this.w.n1();
            }
        } else {
            cv cvVar4 = this.w;
            if (cvVar4 != null) {
                int childCount4 = cvVar4.getChildCount();
                for (int i6 = 0; i6 < childCount4; i6++) {
                    View childAt4 = this.w.getChildAt(i6);
                    if ((childAt4 instanceof yd2) && (messageObject = (yd2Var = (yd2) childAt4).getMessageObject()) != null) {
                        if (!fc7.b5(messageObject.k) && !messageObject.S3()) {
                            if (messageObject.q4() && !MediaController.y().H(messageObject)) {
                                yd2Var.p0(null, true);
                            }
                        } else {
                            yd2Var.g4(false, true, false);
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
        pk7 messagesController = getMessagesController();
        TLRPC.Chat chat = this.f;
        TLRPC.ChatFull N0 = messagesController.N0(chat.id);
        a06 a06Var = new a06(this.Y.getContext(), (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInvite.invite, N0, hashMap, this, N0.id, false, bf2.T(chat));
        a06Var.Z1 = new vg1(this);
        a06Var.show();
    }

    public final void g1() {
        if (this.M == null) {
            return;
        }
        if (!TextUtils.isEmpty(this.x0)) {
            this.L.setVisibility(8);
            this.M.setPadding(bm.M(8.0f), bm.M(3.0f), bm.M(8.0f), bm.M(3.0f));
            this.M.setText(bm.W2(wi6.M0(2131747798, null)));
        } else if (this.y0 == null && this.w0 == null) {
            this.L.setVisibility(0);
            this.M.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
            boolean z = this.f.megagroup;
            ac acVar = this.M;
            if (z) {
                SpannableStringBuilder W2 = bm.W2(wi6.M0(2131750968, null));
                f1(W2);
                acVar.setText(W2);
                return;
            }
            SpannableStringBuilder W22 = bm.W2(wi6.M0(2131750967, null));
            f1(W22);
            acVar.setText(W22);
        } else {
            this.L.setVisibility(8);
            this.M.setPadding(bm.M(8.0f), bm.M(3.0f), bm.M(8.0f), bm.M(3.0f));
            this.M.setText(bm.W2(wi6.M0(2131747797, null)));
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new t1c(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.ye));
        arrayList.add(new t1c(this.actionBar, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.A8));
        arrayList.add(new t1c(this.actionBar, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.y8));
        arrayList.add(new t1c(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.z8));
        arrayList.add(new t1c(this.J.getTitleTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.u8));
        arrayList.add(new t1c(this.w, 0, new Class[]{yd2.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Mb));
        arrayList.add(new t1c(this.w, 0, new Class[]{yd2.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Hd));
        arrayList.add(new t1c(this.w, 0, new Class[]{yd2.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Nb));
        arrayList.add(new t1c(this.w, 0, new Class[]{yd2.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Pd));
        arrayList.add(new t1c(this.w, 0, new Class[]{yd2.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Tb));
        arrayList.add(new t1c(this.w, 0, new Class[]{yd2.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Qd));
        arrayList.add(new t1c(this.w, 0, new Class[]{yd2.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Ub));
        arrayList.add(new t1c(this.w, 0, new Class[]{yd2.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.hc));
        arrayList.add(new t1c(this.w, 0, new Class[]{yd2.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.jc));
        arrayList.add(new t1c(this.w, 0, new Class[]{yd2.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.ic));
        arrayList.add(new t1c(this.w, 0, new Class[]{yd2.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.af));
        arrayList.add(new t1c(this.w, 131072, new Class[]{jh2.class}, new String[]{"backgroundLayout"}, (Drawable[]) null, (s1c) null, p0c.rf));
        View view = this.r;
        int i = p0c.Wc;
        arrayList.add(new t1c(view, 536870912, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i));
        arrayList.add(new t1c(this.M, 536870912, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i));
        return arrayList;
    }

    public final void h1() {
        im1 im1Var;
        fc7 messageObject;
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
        yd2 yd2Var = null;
        View view = null;
        View view2 = null;
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = this.w.getChildAt(i4);
            if (childAt instanceof ge2) {
                ge2 ge2Var = (ge2) childAt;
                float y = (childAt.getY() + this.actionBar.getMeasuredHeight()) - this.Y.getBackgroundTranslationY();
                int backgroundSizeY = this.Y.getBackgroundSizeY();
                ge2Var.f = y;
                ge2Var.h = backgroundSizeY;
            } else if (childAt instanceof yd2) {
                yd2 yd2Var2 = (yd2) childAt;
                int top = yd2Var2.getTop();
                yd2Var2.getBottom();
                if (top >= 0) {
                    i = 0;
                } else {
                    i = -top;
                }
                int measuredHeight2 = yd2Var2.getMeasuredHeight();
                if (measuredHeight2 > measuredHeight) {
                    measuredHeight2 = i + measuredHeight;
                }
                yd2Var2.S3(i, measuredHeight2 - i, (this.Y.getHeightWithKeyboard() - bm.M(48.0f)) - this.w.getTop(), 0.0f, (childAt.getY() + this.actionBar.getMeasuredHeight()) - this.Y.getBackgroundTranslationY(), this.Y.getMeasuredWidth(), this.Y.getBackgroundSizeY(), 0, 0, 0);
                fc7 messageObject2 = yd2Var2.getMessageObject();
                if (this.e0 != null && messageObject2.q4() && MediaController.y().H(messageObject2)) {
                    ImageReceiver photoImage = yd2Var2.getPhotoImage();
                    this.e0.setTranslationX(photoImage.L0);
                    this.e0.setTranslationY(this.fragmentView.getPaddingTop() + top + photoImage.M0);
                    this.fragmentView.invalidate();
                    this.e0.invalidate();
                    z2 = true;
                }
            } else if (childAt instanceof im1) {
                im1 im1Var2 = (im1) childAt;
                im1Var2.g0((childAt.getY() + this.actionBar.getMeasuredHeight()) - this.Y.getBackgroundTranslationY(), this.Y.getBackgroundSizeY());
                if (im1Var2.V()) {
                    im1Var2.invalidate();
                }
            }
            if (childAt.getBottom() > this.w.getPaddingTop()) {
                int bottom = childAt.getBottom();
                if (bottom < i2) {
                    if ((childAt instanceof yd2) || (childAt instanceof im1)) {
                        yd2Var = childAt;
                    }
                    i2 = bottom;
                    view2 = childAt;
                }
                xg1 xg1Var = this.E0;
                if ((xg1Var == null || (!xg1Var.Z(childAt) && !this.E0.Y(childAt))) && (childAt instanceof im1) && ((im1) childAt).getMessageObject().l0) {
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
                fc7 fc7Var = MediaController.y().v0;
                if (fc7Var != null && fc7Var.q4() && this.W) {
                    MediaController.y().i0(false);
                }
            } else {
                MediaController.y().i0(true);
            }
        }
        if (yd2Var != null) {
            if (yd2Var instanceof yd2) {
                messageObject = yd2Var.getMessageObject();
            } else {
                messageObject = ((im1) yd2Var).getMessageObject();
            }
            this.N.c0(messageObject.k.date, false, true);
        }
        this.Q = false;
        if (!(view2 instanceof yd2) && !(view2 instanceof im1)) {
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
                R0(!this.R);
            }
            int bottom2 = view.getBottom() - this.w.getPaddingTop();
            if (bottom2 > this.N.getMeasuredHeight() && bottom2 < (this.N.getMeasuredHeight() << 1)) {
                this.N.setTranslationY(((-im1Var.getMeasuredHeight()) << 1) + bottom2);
                return;
            }
            this.N.setTranslationY(0.0f);
            return;
        }
        R0(true);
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
                if (childAt instanceof yd2) {
                    yd2 yd2Var = (yd2) childAt;
                    fc7 messageObject = yd2Var.getMessageObject();
                    if (messageObject != null) {
                        if (!this.actionBar.C()) {
                            yd2Var.setDrawSelectionBackground(false);
                            yd2Var.x3(false, true);
                            yd2Var.z3(false, false, true);
                        }
                        if (this.I0 != Integer.MAX_VALUE && messageObject.P1() == this.I0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        yd2Var.setHighlighted(z);
                        if (this.I0 != Integer.MAX_VALUE) {
                            og1 og1Var = this.J0;
                            if (og1Var != null) {
                                bm.r(og1Var);
                            }
                            og1 og1Var2 = new og1(this, (byte) 0);
                            this.J0 = og1Var2;
                            bm.h3(og1Var2, 1000L);
                        }
                        if (!TextUtils.isEmpty(this.x0)) {
                            yd2Var.G3(this.x0);
                        } else {
                            yd2Var.G3(null);
                        }
                        if (this.w.getScrollState() == 0) {
                            z2 = false;
                        }
                        yd2Var.setSpoilersSuppressed(z2);
                    }
                } else if (childAt instanceof im1) {
                    im1 im1Var = (im1) childAt;
                    im1Var.setMessageObject(im1Var.getMessageObject());
                    if (this.w.getScrollState() == 0) {
                        z2 = false;
                    }
                    im1Var.setSpoilersSuppressed(z2);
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
        xw7.e().b(this, xw7.q4);
        xw7.f(this.currentAccount).b(this, xw7.j2);
        xw7.f(this.currentAccount).b(this, xw7.i2);
        xw7.f(this.currentAccount).b(this, xw7.h2);
        xw7.f(this.currentAccount).b(this, xw7.g2);
        xw7.e().b(this, xw7.H4);
        Y0(true);
        TLMethod_channels_getParticipants tLMethod_channels_getParticipants = new TLMethod_channels_getParticipants();
        tLMethod_channels_getParticipants.channel = pk7.i1(this.f);
        tLMethod_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsAdmins();
        tLMethod_channels_getParticipants.offset = 0;
        tLMethod_channels_getParticipants.limit = 200;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_channels_getParticipants, new kg1(this, (byte) 4)), this.classGuid);
        setBulletinDelegate(new a00((byte) 3));
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        xw7.e().n(this, xw7.q4);
        xw7.f(this.currentAccount).n(this, xw7.j2);
        xw7.f(this.currentAccount).n(this, xw7.i2);
        xw7.f(this.currentAccount).n(this, xw7.h2);
        xw7.f(this.currentAccount).n(this, xw7.g2);
        xw7.e().n(this, xw7.H4);
        this.z0.e();
    }

    @Override
    public final void onPause() {
        super.onPause();
        dh1 dh1Var = this.Y;
        if (dh1Var != null) {
            aad aadVar = dh1Var.w;
            if (aadVar != null) {
                aadVar.b(false);
            }
            dh1Var.G = true;
        }
        UndoView undoView = this.x;
        if (undoView != null) {
            undoView.d(0, true);
        }
        this.k0 = true;
        this.l0 = true;
        sl4 sl4Var = sl4.f;
        if (sl4Var != null && sl4Var.a) {
            sl4 t = sl4.t();
            if (t.a) {
                int i = md0.G;
                ((cd0) t.d).b(false);
            }
        }
    }

    @Override
    public final void onRemoveFromParent() {
        MediaController.y().o0(this.g0, null, null, false);
        super.onRemoveFromParent();
    }

    @Override
    public final void onResume() {
        super.onResume();
        System.currentTimeMillis();
        dh1 dh1Var = this.Y;
        if (dh1Var != null) {
            aad aadVar = dh1Var.w;
            if (aadVar != null) {
                aadVar.b(true);
            }
            dh1Var.G = false;
        }
        this.k0 = false;
        M0(false);
        if (this.l0) {
            this.l0 = false;
            ch1 ch1Var = this.F;
            if (ch1Var != null) {
                ch1Var.f();
            }
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            RadialProgressView radialProgressView = this.s;
            if (radialProgressView != null) {
                radialProgressView.setProgressColor(p0c.v0(null, p0c.Tc, false));
            }
        } catch (Exception e) {
            zf4.g(e, true);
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
