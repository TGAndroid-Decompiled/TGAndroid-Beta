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
public final class fh1 extends e implements nu7 {
    public static int R0 = 10;
    public static final int[] S0 = {ru7.V, ru7.r, ru7.s, ru7.C, ru7.I0};
    public final HashMap A0;
    public HashMap B0;
    public boolean C0;
    public final tg1 D0;
    public n17 E;
    public wg1 E0;
    public ch1 F;
    public final ArrayList F0;
    public TextView G;
    public final vn6 G0;
    public nw1 H;
    public rg1 H0;
    public FrameLayout I;
    public int I0;
    public aa2 J;
    public ng1 J0;
    public LinearLayout K;
    public td2 K0;
    public ImageView L;
    public int L0;
    public zb M;
    public final eh1 M0;
    public mm1 N;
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
    public q02 X;
    public dh1 Y;
    public ca7 Z;
    public final w45 a;
    public TLRPC.ChannelParticipant a0;
    public final tm0 b;
    public FrameLayout b0;
    public final tm0 c;
    public ImageView c0;
    public final ct3 d;
    public kua d0;
    public final int e;
    public jd e0;
    public final TLRPC.Chat f;
    public fy f0;
    public TextureView g0;
    public final ArrayList h;
    private Path h0;
    public int i0;
    public int j0;
    public boolean k0;
    public boolean l0;
    public final vn6 m0;
    public FrameLayout n;
    public final vn6 n0;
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
    public bv w;
    public TLRPC.TL_channelAdminLogEventsFilter w0;
    public UndoView x;
    public String x0;
    public xs y;
    public vn6 y0;
    public final po z0;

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
        this.m0 = new vn6();
        this.n0 = new vn6();
        this.o0 = new HashMap();
        this.p0 = new ArrayList();
        this.q0 = new ArrayList();
        this.r0 = new HashSet();
        this.w0 = null;
        this.x0 = "";
        this.z0 = new po(S0);
        this.A0 = new HashMap();
        this.D0 = new tg1(this);
        this.F0 = new ArrayList();
        this.G0 = new vn6();
        this.I0 = Integer.MAX_VALUE;
        this.M0 = new eh1(this);
        this.O0 = -1;
        this.Q0 = new RectF();
        y35 y35Var = this.glassEngine;
        y35Var.a = new kg1(this);
        ?? obj = new Object();
        this.a = obj;
        tm0 tm0Var = new tm0(obj, obj, obj);
        this.b = tm0Var;
        tm0Var.j = y35Var;
        if (Build.VERSION.SDK_INT >= 31 && uma.f()) {
            ct3 ct3Var = new ct3(false);
            this.d = ct3Var;
            this.glassEngine.a(ct3Var);
            v45 v45Var = new v45(obj);
            v45Var.d = ct3Var;
            v45Var.e = -3;
            v45Var.f = obj;
            if (ae6.e(262144)) {
                v45 v45Var2 = new v45(obj);
                v45Var2.d = ct3Var;
                v45Var2.e = -2;
                v45Var2.f = obj;
                tm0 tm0Var2 = new tm0(v45Var2, v45Var2, v45Var2);
                this.c = tm0Var2;
                tm0Var2.j = this.glassEngine;
                if (ae6.e(262144)) {
                    M2 = am.M(8.0f);
                } else {
                    M2 = am.M(48.0f);
                }
                tm0Var2.d = M2;
                tm0Var2.e = M2;
                tm0Var2.k = true;
                this.e = 0;
            } else {
                tm0 tm0Var3 = new tm0(v45Var, v45Var, v45Var);
                this.c = tm0Var3;
                tm0Var3.j = this.glassEngine;
                if (ae6.e(262144)) {
                    M = am.M(8.0f);
                } else {
                    M = am.M(48.0f);
                }
                tm0Var3.d = M;
                tm0Var3.e = M;
                this.e = am.M(48.0f);
            }
        } else {
            this.d = null;
            this.e = 0;
            tm0 tm0Var4 = new tm0(obj, obj, obj);
            this.c = tm0Var4;
            tm0Var4.j = this.glassEngine;
        }
        this.f = chat;
    }

    public static int B0(fh1 fh1Var) {
        return fh1Var.currentAccount;
    }

    public static f09 Q0(CharSequence charSequence) {
        wo2[] wo2VarArr;
        if (charSequence instanceof Spannable) {
            for (wo2 wo2Var : (wo2[]) ((Spannable) charSequence).getSpans(0, charSequence.length(), wo2.class)) {
                if (wo2Var != null) {
                    Drawable drawable = wo2Var.c;
                    if (drawable instanceof f09) {
                        return (f09) drawable;
                    }
                }
            }
            return null;
        }
        return null;
    }

    public static void e1(int i, ca7 ca7Var) {
        if (ca7Var == null) {
            return;
        }
        if (i <= 0) {
            TLRPC.ReplyMarkup replyMarkup = ca7Var.k.reply_markup;
            if (replyMarkup instanceof TLRPC.TL_replyInlineMarkup) {
                ((TLRPC.TL_replyInlineMarkup) replyMarkup).rows.clear();
            }
            TLRPC.ReplyMarkup replyMarkup2 = ca7Var.k.reply_markup;
            if (replyMarkup2 instanceof TLRPC.TL_replyKeyboardMarkup) {
                ((TLRPC.TL_replyKeyboardMarkup) replyMarkup2).rows.clear();
            }
        } else {
            TLRPC.TL_replyInlineMarkup tL_replyInlineMarkup = new TLRPC.TL_replyInlineMarkup();
            ca7Var.k.reply_markup = tL_replyInlineMarkup;
            TL_keyboard.TL_keyboardInlineButtonRow tL_keyboardInlineButtonRow = new TL_keyboard.TL_keyboardInlineButtonRow();
            tL_replyInlineMarkup.rows.add(tL_keyboardInlineButtonRow);
            TL_keyboard.TL_keyboardInlineButton tL_keyboardInlineButton = new TL_keyboard.TL_keyboardInlineButton();
            tL_keyboardInlineButton.text = jh6.G(i, "EventLogExpandMore", new Object[0]);
            tL_keyboardInlineButtonRow.buttons.add(tL_keyboardInlineButton);
        }
        ca7Var.k5();
    }

    public static CharSequence g1(SpannableStringBuilder spannableStringBuilder) {
        int t = am.t(spannableStringBuilder, "\n\n");
        if (t >= 0 && Build.VERSION.SDK_INT >= 29) {
            em1.j();
            spannableStringBuilder.setSpan(em1.g(am.M(8.0f)), t + 1, t + 2, 33);
        }
        return spannableStringBuilder;
    }

    public static int o0(fh1 fh1Var) {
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

    public final ca7 J0(long j, long j2, ArrayList arrayList, boolean z, boolean z2) {
        ca7 ca7Var;
        ca7 ca7Var2;
        String str;
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.q0;
            ca7Var = null;
            if (i < arrayList2.size()) {
                ca7Var2 = (ca7) arrayList2.get(i);
                if (ca7Var2 != null && ca7Var2.U == 1 && ca7Var2.J0 == j) {
                    break;
                }
                i++;
            } else {
                ca7Var2 = null;
                break;
            }
        }
        if (ca7Var2 == null) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.dialog_id = -this.f.id;
            tL_message.id = -1;
            try {
                tL_message.date = ((ca7) arrayList.get(0)).k.date;
            } catch (Exception e) {
                lf4.g(e, true);
            }
            ca7Var2 = new ca7(this.currentAccount, tL_message, false, false);
        }
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j2));
        ca7Var2.U = 1;
        if (z2 && arrayList.size() > 1) {
            ca7Var2.J0 = j;
        } else {
            ca7Var2.J0 = -1L;
        }
        String join = TextUtils.join(", ", Collection.EL.stream(arrayList).map(new g10((byte) 2)).distinct().map(new lg1(this, (byte) 0)).filter(new xh((byte) 2)).limit(4L).toArray());
        if (z2) {
            str = "EventLogDeletedMultipleMessagesToExpand";
        } else {
            str = "EventLogDeletedMultipleMessages";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ca7.G5(jh6.G(arrayList.size(), str, join), "un1", X1));
        if (z2 && arrayList.size() > 1) {
            f09 Q0 = Q0(ca7Var2.v);
            int i2 = 2131750994;
            if (Q0 == null) {
                if (z) {
                    i2 = 2131750995;
                }
                Q0 = new f09(jh6.M0(i2, null));
                Typeface o = am.o();
                ho hoVar = Q0.a;
                hoVar.x(o);
                hoVar.w(am.M(10.0f));
                if (Q0.c != -1) {
                    Q0.c = -1;
                    Q0.invalidateSelf();
                }
                Q0.a(503316480);
            } else {
                ho hoVar2 = Q0.a;
                if (z) {
                    i2 = 2131750995;
                }
                hoVar2.t(jh6.M0(i2, null), false, true);
            }
            Q0.setBounds(0, 0, Q0.getIntrinsicWidth(), am.M(17.33f));
            spannableStringBuilder.append((CharSequence) " S");
            spannableStringBuilder.setSpan(new wo2(0, Q0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        ca7Var2.v = spannableStringBuilder;
        if (arrayList.size() > 0) {
            ca7Var = (ca7) j10.g(1, arrayList);
        }
        if (ca7Var != null) {
            long j3 = ca7Var.T;
            vn6 vn6Var = this.G0;
            if (!vn6Var.d(j3)) {
                long j4 = ca7Var.T;
                int i3 = R0;
                R0 = i3 + 1;
                vn6Var.k(j4, Integer.valueOf(i3));
            }
            ca7Var2.m1 = ((Integer) vn6Var.f(ca7Var.T)).intValue();
        }
        return ca7Var2;
    }

    public final void K0(android.os.Bundle r6, long r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fh1.K0(android.os.Bundle, long):void");
    }

    public final void L0(ca7 ca7Var) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = jh6.M0(2131689472, null);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = M0;
        alertDialog$Builder.j(jh6.M0(2131747489, null), null);
        if (ca7Var.D == 3) {
            ceVar.U = jh6.M0(2131747840, null);
        } else {
            ceVar.U = jh6.a0(null, null, 2131747867, ca7Var.F0().mime_type);
        }
        showDialog(ceVar);
    }

    public final void M0(boolean z) {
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
            jd jdVar = new jd((byte) 7, getParentActivity(), this);
            this.e0 = jdVar;
            jdVar.setOutlineProvider(new rj((byte) 2));
            this.e0.setClipToOutline(true);
            this.e0.setWillNotDraw(false);
            this.e0.setVisibility(4);
            fy fyVar = new fy(getParentActivity());
            this.f0 = fyVar;
            fyVar.setBackgroundColor(0);
            if (z) {
                this.e0.addView(this.f0, b1f.c(-1.0f, -1));
            }
            TextureView textureView = new TextureView(getParentActivity());
            this.g0 = textureView;
            textureView.setOpaque(false);
            this.f0.addView(this.g0, b1f.c(-1.0f, -1));
        }
        if (this.e0.getParent() == null) {
            dh1 dh1Var = this.Y;
            jd jdVar2 = this.e0;
            int i = am.u;
            dh1Var.addView(jdVar2, 1, new FrameLayout.LayoutParams(i, i));
        }
        this.e0.setVisibility(4);
        this.f0.setDrawingReady(false);
        return this.g0;
    }

    public final void P0() {
        long j;
        ca7 ca7Var;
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
                ca7 ca7Var2 = (ca7) arrayList4.get(i3);
                if (ca7Var2 != null && (tL_channelAdminLogEvent2 = ca7Var2.L1) != null && (tL_channelAdminLogEvent2.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) {
                    j = tL_channelAdminLogEvent2.user_id;
                } else {
                    j = 0;
                }
                if (ca7Var2.m1 <= 0) {
                    int i4 = R0;
                    R0 = i4 + 1;
                    ca7Var2.m1 = i4;
                }
                int i5 = i3 + 1;
                if (i5 < arrayList4.size()) {
                    ca7Var = (ca7) arrayList4.get(i5);
                } else {
                    ca7Var = null;
                }
                if (ca7Var != null && (tL_channelAdminLogEvent = ca7Var.L1) != null && (tL_channelAdminLogEvent.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) {
                    j2 = tL_channelAdminLogEvent.user_id;
                } else {
                    j2 = 0;
                }
                if (j != 0) {
                    arrayList3.add(ca7Var2);
                } else {
                    arrayList2.add(ca7Var2);
                }
                if (j != j2 && !arrayList3.isEmpty()) {
                    TLRPC.ReplyMarkup replyMarkup = ca7Var2.k.reply_markup;
                    if ((replyMarkup instanceof TLRPC.TL_replyInlineMarkup) && !((TLRPC.TL_replyInlineMarkup) replyMarkup).rows.isEmpty()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    int size = arrayList2.size();
                    ArrayList arrayList5 = new ArrayList();
                    for (int size2 = arrayList3.size() - 1; size2 >= 0 && ((ca7) arrayList3.get(size2)).U == 1; size2--) {
                        arrayList5.add((ca7) arrayList3.remove(size2));
                    }
                    if (!arrayList3.isEmpty()) {
                        ca7 ca7Var3 = (ca7) j10.g(1, arrayList3);
                        if (TextUtils.isEmpty(this.x0) && arrayList3.size() > 3) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        Long valueOf = Long.valueOf(ca7Var3.T);
                        HashSet hashSet = this.r0;
                        if (!hashSet.contains(valueOf) && z2) {
                            e1(arrayList3.size() - 1, ca7Var3);
                            arrayList2.add(ca7Var3);
                        } else {
                            for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                                e1(0, (ca7) arrayList3.get(i6));
                            }
                            arrayList2.addAll(arrayList3);
                        }
                        TLRPC.ReplyMarkup replyMarkup2 = ca7Var3.k.reply_markup;
                        if ((replyMarkup2 instanceof TLRPC.TL_replyInlineMarkup) && !((TLRPC.TL_replyInlineMarkup) replyMarkup2).rows.isEmpty()) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (z != z3) {
                            ca7Var3.M1 = true;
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
                        long j3 = ca7Var2.T;
                        arrayList = arrayList3;
                        arrayList2.add(J0(j3, ca7Var2.L1.user_id, arrayList3, hashSet.contains(Long.valueOf(j3)), z2));
                    } else {
                        arrayList = arrayList3;
                    }
                    if (!arrayList5.isEmpty()) {
                        ca7 ca7Var4 = (ca7) j10.g(1, arrayList5);
                        arrayList2.addAll(arrayList5);
                        arrayList2.add(J0(ca7Var4.T, ca7Var4.L1.user_id, arrayList5, true, false));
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
        ct3 ct3Var;
        if (Build.VERSION.SDK_INT >= 31 && (ct3Var = this.d) != null) {
            if (h2e.a(i, 4)) {
                i45 e = this.glassEngine.e();
                e.b(this.w.getY(), this.Y.getWidth(), this.w.getY() + this.w.getHeight());
                ct3Var.h(e);
            }
            dh1 dh1Var = this.Y;
            Objects.requireNonNull(dh1Var);
            ct3Var.e(new ic0(dh1Var, (byte) 3), this.Y.getWidth(), this.Y.getHeight());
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
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232590, 0, getResourceProvider(), getParentActivity());
            actionBarPopupWindow$ActionBarPopupWindowLayout.setMinimumWidth(am.M(200.0f));
            Rect rect = new Rect();
            getParentActivity().getResources().getDrawable(2131232590).mutate().getPadding(rect);
            hxb.h(jwb.G8, getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                if (arrayList4.get(i3) == null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(new l8(getParentActivity(), getResourceProvider()), b1f.o(-1, 8));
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
                    c8Var.setMinimumWidth(am.M(200.0f));
                    c8Var.k((CharSequence) arrayList2.get(i3), ((Integer) arrayList3.get(i3)).intValue(), null);
                    if (((Integer) arrayList4.get(i3)).intValue() == 35) {
                        c8Var.d(getThemedColor(jwb.q7), getThemedColor(jwb.p7));
                    }
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                    c8Var.setOnClickListener(new cg(this, i3, arrayList4, (Integer) arrayList4.get(i3), (byte) 1));
                }
                i3++;
                arrayList4 = arrayList;
            }
            qg1 qg1Var = new qg1(this, this.Y.getContext(), (byte) 0);
            qg1Var.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, b1f.u(-2.0f, -2.0f, 3, 0.0f, 0.0f, 0.0f, 0.0f));
            qg1Var.setPopupWindowLayout(actionBarPopupWindow$ActionBarPopupWindowLayout);
            rg1 rg1Var = new rg1(this, qg1Var);
            this.H0 = rg1Var;
            rg1Var.e = true;
            rg1Var.c = (short) 220;
            rg1Var.setOutsideTouchable(true);
            this.H0.setClippingEnabled(true);
            this.H0.setAnimationStyle(2131755192);
            this.H0.setFocusable(true);
            qg1Var.measure(View.MeasureSpec.makeMeasureSpec(am.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(am.M(1000.0f), Integer.MIN_VALUE));
            this.H0.setInputMethodMode(2);
            this.H0.setSoftInputMode(48);
            this.H0.getContentView().setFocusableInTouchMode(true);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
            int left = (((view.getLeft() + ((int) f)) - qg1Var.getMeasuredWidth()) + rect.left) - am.M(28.0f);
            if (left < am.M(6.0f)) {
                left = am.M(6.0f);
            } else if (left > (this.w.getMeasuredWidth() - am.M(6.0f)) - qg1Var.getMeasuredWidth()) {
                left = (this.w.getMeasuredWidth() - am.M(6.0f)) - qg1Var.getMeasuredWidth();
            }
            if (am.R1()) {
                int[] iArr = new int[2];
                this.fragmentView.getLocationInWindow(iArr);
                left += iArr[0];
            }
            int height = this.Y.getHeight();
            int M = am.M(48.0f) + qg1Var.getMeasuredHeight();
            int J = this.Y.J();
            if (J > am.M(20.0f)) {
                height += J;
            }
            if (M < height) {
                i = (int) (this.w.getY() + view.getTop() + f2);
                if ((M - rect.top) - rect.bottom > am.M(240.0f)) {
                    i += am.M(240.0f) - M;
                }
                if (i < this.w.getY() + am.M(24.0f)) {
                    i = (int) (this.w.getY() + am.M(24.0f));
                } else {
                    int i4 = height - M;
                    if (i > i4 - am.M(8.0f)) {
                        i = i4 - am.M(8.0f);
                    }
                }
            } else {
                if (!this.inBubbleMode) {
                    i2 = am.m;
                }
                i = i2;
            }
            qg1Var.setMaxHeight(height - i);
            this.H0.showAtLocation(this.w, 51, left, i);
            this.H0.b();
        }
    }

    public final void V0(TLObject tLObject, TLRPC.TL_error tL_error) {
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
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_users_getUsers, new jg1(this, (byte) 1));
                }
                this.v0.add(0, channelParticipant);
            }
            Dialog dialog = this.visibleDialog;
            if (dialog instanceof lb) {
                ((lb) dialog).U0(this.v0);
            }
        }
    }

    public final void W0(TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults) {
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        ca7 ca7Var;
        int i = 0;
        this.E0.N = false;
        b1(false);
        li7.s1(this.currentAccount).k4(tL_channels_adminLogResults.users, false);
        li7.s1(this.currentAccount).d4(tL_channels_adminLogResults.chats, false);
        ArrayList arrayList = this.p0;
        boolean z = false;
        for (int i2 = 0; i2 < tL_channels_adminLogResults.events.size(); i2++) {
            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = tL_channels_adminLogResults.events.get(i2);
            long j = tL_channelAdminLogEvent.id;
            vn6 vn6Var = this.m0;
            if (vn6Var.h(j) < 0) {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent.action;
                if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) {
                    TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin tL_channelAdminLogEventActionParticipantToggleAdmin = (TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) channelAdminLogEventAction;
                    if ((tL_channelAdminLogEventActionParticipantToggleAdmin.prev_participant instanceof TLRPC.TL_channelParticipantCreator) && !(tL_channelAdminLogEventActionParticipantToggleAdmin.new_participant instanceof TLRPC.TL_channelParticipantCreator)) {
                    }
                }
                this.P = Math.min(this.P, tL_channelAdminLogEvent.id);
                ca7 ca7Var2 = new ca7(this.currentAccount, tL_channelAdminLogEvent, arrayList, this.o0, this.f, this.U, false);
                if (ca7Var2.U >= 0) {
                    vn6Var.k(tL_channelAdminLogEvent.id, ca7Var2);
                }
                z = true;
            }
        }
        arrayList.size();
        ArrayList arrayList2 = new ArrayList();
        for (int size = arrayList.size(); size < arrayList.size(); size++) {
            ca7 ca7Var3 = (ca7) arrayList.get(size);
            if (ca7Var3 != null && ca7Var3.U != 0 && ca7Var3.M1() >= 0) {
                this.n0.k(ca7Var3.M1(), ca7Var3);
            }
            if (ca7Var3 != null && (message = ca7Var3.k) != null && (messageReplyHeader = message.reply_to) != null) {
                if (messageReplyHeader.reply_to_peer_id == null) {
                    int i3 = 0;
                    while (true) {
                        if (i3 < arrayList.size()) {
                            if (size != i3) {
                                ca7Var = (ca7) arrayList.get(i3);
                                if (ca7Var.U != 1 && ca7Var.M1() == messageReplyHeader.reply_to_msg_id) {
                                    break;
                                }
                            }
                            i3++;
                        } else {
                            ca7Var = null;
                            break;
                        }
                    }
                    if (ca7Var != null) {
                        ca7Var3.C = ca7Var;
                    }
                }
                arrayList2.add(ca7Var3);
            }
        }
        if (!arrayList2.isEmpty()) {
            rx6.d0(this.currentAccount).Z0(arrayList2, -this.f.id, 0, 0L, new ng1(this, (byte) 1), getClassGuid(), null);
        }
        P0();
        this.t0 = false;
        if (!z) {
            this.s0 = true;
        }
        am.W3(this.n, false, 0.3f, true, true);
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
        li7.s1(this.currentAccount).k4(tL_channels_adminLogResults.users, false);
        li7.s1(this.currentAccount).d4(tL_channels_adminLogResults.chats, false);
        ArrayList arrayList = new ArrayList();
        HashMap hashMap = new HashMap();
        boolean z = false;
        for (int i = 0; i < tL_channels_adminLogResults.events.size(); i++) {
            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent2 = tL_channels_adminLogResults.events.get(i);
            long j = tL_channelAdminLogEvent2.id;
            vn6 vn6Var = this.m0;
            if (vn6Var.h(j) < 0) {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent2.action;
                if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) {
                    TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin tL_channelAdminLogEventActionParticipantToggleAdmin = (TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) channelAdminLogEventAction;
                    if ((tL_channelAdminLogEventActionParticipantToggleAdmin.prev_participant instanceof TLRPC.TL_channelParticipantCreator) && !(tL_channelAdminLogEventActionParticipantToggleAdmin.new_participant instanceof TLRPC.TL_channelParticipantCreator)) {
                    }
                }
                this.P = Math.min(this.P, tL_channelAdminLogEvent2.id);
                ca7 ca7Var = new ca7(this.currentAccount, tL_channelAdminLogEvent2, arrayList, hashMap, this.f, this.U, false);
                if (ca7Var.U >= 0 && (((tL_channelAdminLogEvent = ca7Var.L1) == null || !(tL_channelAdminLogEvent.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) && !vn6Var.d(tL_channelAdminLogEvent2.id))) {
                    this.p0.add(0, ca7Var);
                    vn6Var.k(tL_channelAdminLogEvent2.id, ca7Var);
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
                    am.W3(frameLayout, true, 0.3f, true, true);
                    this.I.setVisibility(4);
                    this.w.setEmptyView(null);
                }
                this.m0.b();
                arrayList.clear();
                this.o0.clear();
                P0();
            }
            this.t0 = true;
            TLRPC.TL_channels_getAdminLog tL_channels_getAdminLog = new TLRPC.TL_channels_getAdminLog();
            tL_channels_getAdminLog.channel = li7.i1(this.f);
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
                    tL_channels_getAdminLog.admins.add(li7.s1(this.currentAccount).q1((TLRPC.User) this.y0.n(i)));
                }
            }
            h1();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_getAdminLog, new jg1(this, (byte) 3));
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
        TLRPC.TL_channels_getAdminLog tL_channels_getAdminLog = new TLRPC.TL_channels_getAdminLog();
        tL_channels_getAdminLog.channel = li7.i1(this.f);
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
                tL_channels_getAdminLog.admins.add(li7.s1(this.currentAccount).q1((TLRPC.User) this.y0.n(i)));
            }
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_getAdminLog, new jg1(this, (byte) 0));
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(jwb.wj));
        hashSet.add(Integer.valueOf(jwb.vj));
        hashSet.add(Integer.valueOf(jwb.uj));
        hashSet.add(Integer.valueOf(jwb.wf));
        hashSet.add(Integer.valueOf(jwb.vf));
        hashSet.add(Integer.valueOf(jwb.Gc));
        hashSet.add(Integer.valueOf(jwb.hf));
        hashSet.add(Integer.valueOf(jwb.Ic));
        hashSet.add(Integer.valueOf(jwb.Hc));
        hashSet.add(Integer.valueOf(jwb.kf));
        hashSet.add(Integer.valueOf(jwb.jf));
        hashSet.add(Integer.valueOf(jwb.md));
        hashSet.add(Integer.valueOf(jwb.af));
        hashSet.add(Integer.valueOf(jwb.ld));
        hashSet.add(Integer.valueOf(jwb.Ze));
        hashSet.add(Integer.valueOf(jwb.Hb));
        hashSet.add(Integer.valueOf(jwb.Fc));
        hashSet.add(Integer.valueOf(jwb.Gb));
        hashSet.add(Integer.valueOf(jwb.Ec));
        hashSet.add(Integer.valueOf(jwb.Rb));
        hashSet.add(Integer.valueOf(jwb.Ld));
        hashSet.add(Integer.valueOf(jwb.Be));
        hashSet.add(Integer.valueOf(jwb.Cc));
        hashSet.add(Integer.valueOf(jwb.Ae));
        hashSet.add(Integer.valueOf(jwb.Bc));
        hashSet.add(Integer.valueOf(jwb.ze));
        hashSet.add(Integer.valueOf(jwb.Ac));
        hashSet.add(Integer.valueOf(jwb.ye));
        hashSet.add(Integer.valueOf(jwb.zc));
        hashSet.add(Integer.valueOf(jwb.xe));
        hashSet.add(Integer.valueOf(jwb.yc));
        hashSet.add(Integer.valueOf(jwb.we));
        hashSet.add(Integer.valueOf(jwb.xc));
        hashSet.add(Integer.valueOf(jwb.ve));
        hashSet.add(Integer.valueOf(jwb.wc));
        hashSet.add(Integer.valueOf(jwb.ue));
        hashSet.add(Integer.valueOf(jwb.vc));
        hashSet.add(Integer.valueOf(jwb.te));
        hashSet.add(Integer.valueOf(jwb.uc));
        hashSet.add(Integer.valueOf(jwb.se));
        hashSet.add(Integer.valueOf(jwb.tc));
        hashSet.add(Integer.valueOf(jwb.re));
        hashSet.add(Integer.valueOf(jwb.sc));
        hashSet.add(Integer.valueOf(jwb.qe));
        hashSet.add(Integer.valueOf(jwb.rc));
        hashSet.add(Integer.valueOf(jwb.pe));
        hashSet.add(Integer.valueOf(jwb.qc));
        hashSet.add(Integer.valueOf(jwb.me));
        hashSet.add(Integer.valueOf(jwb.oe));
        hashSet.add(Integer.valueOf(jwb.ne));
        hashSet.add(Integer.valueOf(jwb.le));
        hashSet.add(Integer.valueOf(jwb.mc));
        hashSet.add(Integer.valueOf(jwb.ke));
        hashSet.add(Integer.valueOf(jwb.lc));
        hashSet.add(Integer.valueOf(jwb.je));
        hashSet.add(Integer.valueOf(jwb.kc));
        hashSet.add(Integer.valueOf(jwb.ie));
        hashSet.add(Integer.valueOf(jwb.cc));
        hashSet.add(Integer.valueOf(jwb.ge));
        hashSet.add(Integer.valueOf(jwb.ec));
        hashSet.add(Integer.valueOf(jwb.fe));
        hashSet.add(Integer.valueOf(jwb.jc));
        hashSet.add(Integer.valueOf(jwb.ee));
        hashSet.add(Integer.valueOf(jwb.be));
        hashSet.add(Integer.valueOf(jwb.ic));
        hashSet.add(Integer.valueOf(jwb.ae));
        hashSet.add(Integer.valueOf(jwb.hc));
        hashSet.add(Integer.valueOf(jwb.Zd));
        hashSet.add(Integer.valueOf(jwb.Yd));
        hashSet.add(Integer.valueOf(jwb.Yb));
        hashSet.add(Integer.valueOf(jwb.Ud));
        hashSet.add(Integer.valueOf(jwb.Xb));
        hashSet.add(Integer.valueOf(jwb.Td));
        hashSet.add(Integer.valueOf(jwb.Sd));
        hashSet.add(Integer.valueOf(jwb.Wb));
        hashSet.add(Integer.valueOf(jwb.Rd));
        hashSet.add(Integer.valueOf(jwb.Vb));
        hashSet.add(Integer.valueOf(jwb.Qd));
        hashSet.add(Integer.valueOf(jwb.Ub));
        hashSet.add(Integer.valueOf(jwb.Pd));
        hashSet.add(Integer.valueOf(jwb.Od));
        hashSet.add(Integer.valueOf(jwb.Md));
        hashSet.add(Integer.valueOf(jwb.Id));
        hashSet.add(Integer.valueOf(jwb.Qb));
        hashSet.add(Integer.valueOf(jwb.Hd));
        hashSet.add(Integer.valueOf(jwb.Pb));
        hashSet.add(Integer.valueOf(jwb.Fd));
        hashSet.add(Integer.valueOf(jwb.Ed));
        hashSet.add(Integer.valueOf(jwb.Dd));
        hashSet.add(Integer.valueOf(jwb.Cd));
        hashSet.add(Integer.valueOf(jwb.Ob));
        hashSet.add(Integer.valueOf(jwb.Bd));
        hashSet.add(Integer.valueOf(jwb.Ad));
        hashSet.add(Integer.valueOf(jwb.zd));
        hashSet.add(Integer.valueOf(jwb.xd));
        hashSet.add(Integer.valueOf(jwb.wd));
        hashSet.add(Integer.valueOf(jwb.qa));
        hashSet.add(Integer.valueOf(jwb.r7));
        hashSet.add(Integer.valueOf(jwb.zb));
        hashSet.add(Integer.valueOf(jwb.vd));
        hashSet.add(Integer.valueOf(jwb.ud));
        hashSet.add(Integer.valueOf(jwb.Nb));
        hashSet.add(Integer.valueOf(jwb.Mb));
        hashSet.add(Integer.valueOf(jwb.td));
        hashSet.add(Integer.valueOf(jwb.sd));
        hashSet.add(Integer.valueOf(jwb.rd));
        hashSet.add(Integer.valueOf(jwb.Lb));
        hashSet.add(Integer.valueOf(jwb.Kb));
        hashSet.add(Integer.valueOf(jwb.qd));
        hashSet.add(Integer.valueOf(jwb.pd));
        hashSet.add(Integer.valueOf(jwb.od));
        hashSet.add(Integer.valueOf(jwb.Jb));
        hashSet.add(Integer.valueOf(jwb.Ib));
        hashSet.add(Integer.valueOf(jwb.jd));
        hashSet.add(Integer.valueOf(jwb.Db));
        hashSet.add(Integer.valueOf(jwb.Cb));
        hashSet.add(Integer.valueOf(jwb.Bb));
        hashSet.add(Integer.valueOf(jwb.Ab));
        hashSet.add(Integer.valueOf(jwb.Yc));
        hashSet.add(Integer.valueOf(jwb.Xc));
        hashSet.add(Integer.valueOf(jwb.Wc));
        hashSet.add(Integer.valueOf(jwb.Vc));
        hashSet.add(Integer.valueOf(jwb.dd));
        hashSet.add(Integer.valueOf(jwb.cd));
        hashSet.add(Integer.valueOf(jwb.bd));
        hashSet.add(Integer.valueOf(jwb.ad));
        hashSet.add(Integer.valueOf(jwb.sb));
        hashSet.add(Integer.valueOf(jwb.wb));
        hashSet.add(Integer.valueOf(jwb.vb));
        hashSet.add(Integer.valueOf(jwb.ub));
        hashSet.add(Integer.valueOf(jwb.rb));
        hashSet.add(Integer.valueOf(jwb.tb));
        hashSet.add(Integer.valueOf(jwb.ta));
        hashSet.add(Integer.valueOf(jwb.Uc));
        hashSet.add(Integer.valueOf(jwb.ra));
        hashSet.add(Integer.valueOf(jwb.o8));
        hashSet.add(Integer.valueOf(jwb.n8));
        hashSet.add(Integer.valueOf(jwb.m8));
        hashSet.add(Integer.valueOf(jwb.l8));
        hashSet.add(Integer.valueOf(jwb.k8));
        hashSet.add(Integer.valueOf(jwb.j8));
        hashSet.add(Integer.valueOf(jwb.i8));
        hashSet.add(Integer.valueOf(jwb.U7));
        hashSet.add(Integer.valueOf(jwb.T7));
        hashSet.add(Integer.valueOf(jwb.S7));
        hashSet.add(Integer.valueOf(jwb.R7));
        hashSet.add(Integer.valueOf(jwb.Q7));
        hashSet.add(Integer.valueOf(jwb.P7));
        hashSet.add(Integer.valueOf(jwb.O7));
        hashSet.add(Integer.valueOf(jwb.J7));
        hashSet.add(Integer.valueOf(jwb.t8));
        hashSet.add(Integer.valueOf(jwb.B8));
        hashSet.add(Integer.valueOf(jwb.v8));
        hashSet.add(Integer.valueOf(jwb.s8));
    }

    public final void b1(boolean z) {
        int i;
        long j;
        bv bvVar = this.w;
        if (bvVar != null && this.y != null && bvVar.getChildCount() > 0) {
            if (z) {
                i = Integer.MAX_VALUE;
            } else {
                i = Integer.MIN_VALUE;
            }
            td2 td2Var = null;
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
                        td2Var = childAt;
                        i2 = S;
                    } else {
                        if (top <= i) {
                        }
                        i = childAt.getTop();
                        td2Var = childAt;
                        i2 = S;
                    }
                }
            }
            if (td2Var != null) {
                if (td2Var instanceof td2) {
                    j = td2Var.getMessageObject().T;
                } else if (td2Var instanceof mm1) {
                    j = td2Var.getMessageObject().T;
                } else {
                    j = 0;
                }
                this.N0 = j;
                this.O0 = i2;
                this.P0 = (this.w.getMeasuredHeight() - td2Var.getBottom()) - this.w.getPaddingBottom();
            }
        }
    }

    public final int c1(ca7 ca7Var) {
        td2 td2Var = this.K0;
        if (td2Var != null) {
            td2Var.Gd = 0;
            td2Var.Hd = null;
        }
        return 0;
    }

    @Override
    public final View createView(Context context) {
        ArrayList arrayList = this.h;
        if (arrayList.isEmpty()) {
            for (int i = 0; i < 8; i++) {
                arrayList.add(new td2(context, this.currentAccount));
            }
        }
        this.V = false;
        this.hasOwnBackground = true;
        jwb.J(context, false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setCastShadows(false);
        this.actionBar.setBackground(null);
        this.actionBar.setOccupyStatusBar(!am.R1());
        this.actionBar.setBackButtonDrawable(new oe0(false));
        this.actionBar.setActionBarMenuOnItemClick(new t8(this, (byte) 21));
        aa2 aa2Var = new aa2(context, null, false, null);
        this.J = aa2Var;
        ut1 ut1Var = aa2Var.h;
        if (ut1Var != null) {
            ut1Var.setTextSizePx(am.M(17.5f));
        }
        ut1 ut1Var2 = aa2Var.r;
        if (ut1Var2 != null) {
            ut1Var2.setTextSizePx(am.M(13.5f));
        }
        aa2Var.m0 = true;
        this.J.setOccupyStatusBar(!am.R1());
        this.actionBar.addView(this.J, 0, b1f.d(-2, -1.0f, 51, 54.0f, 0.0f, 52.0f, 0.0f));
        t7 a = this.actionBar.x().a(0, 2131232512);
        a.N();
        a.I = new y20(this, (byte) 1);
        this.O = a;
        a.setSearchFieldHint(jh6.M0(2131745492, null));
        this.O.setSearchPaddingStart(7);
        this.J.setEnabled(false);
        aa2 aa2Var2 = this.J;
        TLRPC.Chat chat = this.f;
        aa2Var2.setTitle(chat.title);
        this.J.setSubtitle(jh6.M0(2131751033, null));
        this.J.setChatAvatar(chat);
        vg1 vg1Var = new vg1(this, context);
        this.fragmentView = vg1Var;
        this.Y = vg1Var;
        vg1Var.setOccupyStatusBar(!am.R1());
        this.Y.P(jwb.r0());
        a aVar = this.actionBar;
        zm0 o = o2e.o(this.resourceProvider);
        tm0 tm0Var = this.c;
        aVar.T(tm0Var, o, false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.I = frameLayout;
        frameLayout.setVisibility(4);
        this.Y.addView(this.I, b1f.e(-1, -2, 17));
        this.I.setOnTouchListener(new r8((byte) 22));
        LinearLayout linearLayout = new LinearLayout(context);
        this.K = linearLayout;
        linearLayout.setBackground(new y1a(this.M, this.Y, am.M(12.0f), jwb.f2));
        this.K.setOrientation(1);
        ImageView imageView = new ImageView(context);
        this.L = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        this.L.setImageResource(2131231618);
        this.L.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        this.L.setVisibility(8);
        this.K.addView(this.L, b1f.t(54, 54, 17, 16, 20, 16, -4));
        zb zbVar = new zb(context, (byte) 14);
        this.M = zbVar;
        zbVar.setTextSize(1, 14.0f);
        this.M.setGravity(17);
        zb zbVar2 = this.M;
        int i2 = jwb.Zc;
        hxb.X(zbVar2, i2, null);
        this.M.setPadding(am.M(8.0f), am.M(5.0f), am.M(8.0f), am.M(5.0f));
        this.K.addView(this.M, b1f.t(-2, -2, 17, 0, 0, 0, 0));
        this.I.addView(this.K, b1f.d(-2, -2.0f, 17, 20.0f, 0.0f, 20.0f, 0.0f));
        bv bvVar = new bv((byte) 5, context, this);
        this.w = bvVar;
        bvVar.setOnItemClickListener(new no6(this));
        this.w.setTag(1);
        this.w.setVerticalScrollBarEnabled(true);
        bv bvVar2 = this.w;
        ch1 ch1Var = new ch1(this, context);
        this.F = ch1Var;
        bvVar2.setAdapter(ch1Var);
        this.w.setClipToPadding(false);
        bv bvVar3 = this.w;
        int i3 = am.m;
        int i4 = this.e;
        bvVar3.setPadding(0, am.M(4.0f) + a.getCurrentActionBarHeight() + i3 + i4, 0, am.M(60.0f) + i4 + am.n);
        bv bvVar4 = this.w;
        wg1 wg1Var = new wg1(this, this.w, this.resourceProvider);
        this.E0 = wg1Var;
        bvVar4.setItemAnimator(wg1Var);
        this.E0.Q = true;
        this.w.setLayoutAnimation(null);
        xs xsVar = new xs(this);
        this.y = xsVar;
        xsVar.i1(1);
        this.y.k1(true);
        this.w.setLayoutManager(this.y);
        n17 n17Var = new n17(this.w, this.y);
        this.E = n17Var;
        n17Var.h = new kg1(this);
        n17Var.i = this.M0;
        this.Y.addView(this.w, b1f.c(-1.0f, -1));
        this.w.setOnScrollListener(new y(this));
        this.glassEngine.b(this.w);
        int i5 = this.i0;
        if (i5 != -1) {
            this.y.g1(i5, this.j0);
            this.i0 = -1;
        }
        q02 q02Var = new q02(context);
        this.X = q02Var;
        q02Var.setup(this.b);
        this.X.setFadeZoneTop(am.M(2.0f) + a.getCurrentActionBarHeight() + am.m);
        this.X.setFadeHeightTop(am.M(60.0f));
        this.X.setFadeZoneBottom(am.M(7.0f) + am.M(44.0f) + am.M(9.0f) + am.n);
        this.X.setFadeHeightBottom(am.M(60.0f));
        this.Y.addView(this.X, b1f.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.n = frameLayout2;
        frameLayout2.setVisibility(4);
        this.Y.addView(this.n, b1f.e(-1, -1, 51));
        View view = new View(context);
        this.r = view;
        view.setBackground(new y1a(this.r, this.Y, am.M(18.0f), jwb.f2));
        this.n.addView(this.r, b1f.e(36, 36, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.s = radialProgressView;
        radialProgressView.setSize(am.M(28.0f));
        this.s.setProgressColor(jwb.x0(null, i2, false));
        this.n.addView(this.s, b1f.e(32, 32, 17));
        mm1 mm1Var = new mm1(context);
        this.N = mm1Var;
        mm1Var.setAlpha(0.0f);
        this.N.setImportantForAccessibility(2);
        this.Y.addView(this.N, b1f.d(-2, -2.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        this.Y.addView(this.actionBar);
        ewb ewbVar = this.resourceProvider;
        nw1 nw1Var = new nw1(context, ewbVar, o2e.b(ewbVar), tm0Var);
        this.H = nw1Var;
        nw1Var.setTotalVisibilityFactor(1.0f);
        this.H.setTranslationY(-am.n);
        this.H.c(4, true, false);
        nw1 nw1Var2 = this.H;
        rm0 c = nw1Var2.n.c(nw1Var2, null, false);
        c.q(nw1Var2.r);
        zr8.r(c, am.M(22.0f), 6.0f);
        nw1Var2.w = c;
        this.Y.addView(this.H, b1f.d(-1, 56.0f, 80, 54.0f, 0.0f, 0.0f, 3.0f));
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
                            lb lbVar = new lb(fh1Var, fh1Var.w0, fh1Var.y0, fh1Var.f.megagroup);
                            lbVar.U0(fh1Var.v0);
                            lbVar.X1 = new kg1(fh1Var);
                            fh1Var.showDialog(lbVar);
                            return;
                        }
                        return;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(fh1Var.getParentActivity());
                        boolean z = fh1Var.f.megagroup;
                        ce ceVar = alertDialog$Builder.a;
                        if (z) {
                            ceVar.U = am.V2(jh6.M0(2131750936, null));
                        } else {
                            ceVar.U = am.V2(jh6.M0(2131750935, null));
                        }
                        alertDialog$Builder.j(jh6.M0(2131747489, null), null);
                        ceVar.S = jh6.M0(2131750934, null);
                        fh1Var.showDialog(ceVar);
                        return;
                    default:
                        if (fh1Var.getParentActivity() != null) {
                            am.w1(fh1Var.O.getSearchField());
                            fh1Var.showDialog((vy0) ck.o(fh1Var.getParentActivity(), new ig1(fh1Var, (byte) 0), null).a);
                            return;
                        }
                        return;
                }
            }
        });
        this.G.setTextSize(1, 15.0f);
        this.G.setTypeface(am.o());
        hxb.X(this.G, jwb.sf, null);
        this.G.setText(jh6.M0(2131745639, null));
        this.G.setPadding(am.M(24.0f), 0, am.M(24.0f), 0);
        this.H.getContainer().addView(this.G, b1f.e(-2, -2, 17));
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
                            lb lbVar = new lb(fh1Var, fh1Var.w0, fh1Var.y0, fh1Var.f.megagroup);
                            lbVar.U0(fh1Var.v0);
                            lbVar.X1 = new kg1(fh1Var);
                            fh1Var.showDialog(lbVar);
                            return;
                        }
                        return;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(fh1Var.getParentActivity());
                        boolean z = fh1Var.f.megagroup;
                        ce ceVar = alertDialog$Builder.a;
                        if (z) {
                            ceVar.U = am.V2(jh6.M0(2131750936, null));
                        } else {
                            ceVar.U = am.V2(jh6.M0(2131750935, null));
                        }
                        alertDialog$Builder.j(jh6.M0(2131747489, null), null);
                        ceVar.S = jh6.M0(2131750934, null);
                        fh1Var.showDialog(ceVar);
                        return;
                    default:
                        if (fh1Var.getParentActivity() != null) {
                            am.w1(fh1Var.O.getSearchField());
                            fh1Var.showDialog((vy0) ck.o(fh1Var.getParentActivity(), new ig1(fh1Var, (byte) 0), null).a);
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
        this.b0.setPadding(0, am.M(3.0f), 0, 0);
        this.Y.addView(this.b0, b1f.e(-1, 51, 80));
        ImageView imageView2 = new ImageView(context);
        this.c0 = imageView2;
        imageView2.setScaleType(scaleType);
        this.c0.setImageResource(2131232086);
        hxb.s(this.c0, jwb.pf, null, PorterDuff.Mode.MULTIPLY);
        this.b0.addView(this.c0, b1f.e(48, 48, 53));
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
                            lb lbVar = new lb(fh1Var, fh1Var.w0, fh1Var.y0, fh1Var.f.megagroup);
                            lbVar.U0(fh1Var.v0);
                            lbVar.X1 = new kg1(fh1Var);
                            fh1Var.showDialog(lbVar);
                            return;
                        }
                        return;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(fh1Var.getParentActivity());
                        boolean z = fh1Var.f.megagroup;
                        ce ceVar = alertDialog$Builder.a;
                        if (z) {
                            ceVar.U = am.V2(jh6.M0(2131750936, null));
                        } else {
                            ceVar.U = am.V2(jh6.M0(2131750935, null));
                        }
                        alertDialog$Builder.j(jh6.M0(2131747489, null), null);
                        ceVar.S = jh6.M0(2131750934, null);
                        fh1Var.showDialog(ceVar);
                        return;
                    default:
                        if (fh1Var.getParentActivity() != null) {
                            am.w1(fh1Var.O.getSearchField());
                            fh1Var.showDialog((vy0) ck.o(fh1Var.getParentActivity(), new ig1(fh1Var, (byte) 0), null).a);
                            return;
                        }
                        return;
                }
            }
        });
        kua kuaVar = new kua(context);
        this.d0 = kuaVar;
        hxb.W(kuaVar, jwb.qf, null);
        this.d0.setTextSize(15);
        this.d0.setTypeface(am.o());
        this.b0.addView(this.d0, b1f.d(-1, -2.0f, 19, 108.0f, 0.0f, 0.0f, 0.0f));
        this.F.D(true);
        if (this.t0 && this.p0.isEmpty()) {
            am.W3(this.n, true, 0.3f, true, true);
            this.w.setEmptyView(null);
        } else {
            am.W3(this.n, false, 0.3f, true, true);
            this.w.setEmptyView(this.I);
        }
        bv bvVar5 = this.w;
        bvVar5.X1 = true;
        bvVar5.Y1 = true;
        UndoView undoView = new UndoView(context);
        this.x = undoView;
        undoView.setAdditionalTranslationY(am.M(51.0f));
        this.Y.addView(this.x, b1f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        h1();
        return this.fragmentView;
    }

    public final void d1(defpackage.ca7 r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fh1.d1(ca7):void");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        td2 td2Var;
        ca7 messageObject;
        td2 td2Var2;
        ca7 messageObject2;
        td2 td2Var3;
        ca7 messageObject3;
        boolean z;
        if (i == ru7.n4) {
            bv bvVar = this.w;
            if (bvVar != null) {
                bvVar.m1();
                return;
            }
            return;
        }
        if (i == ru7.j2) {
            if (((ca7) objArr[0]).h4()) {
                MediaController.y().p0(O0(true), this.f0, this.e0, true);
                int childCount = this.w.getChildCount();
                int i3 = 0;
                while (true) {
                    if (i3 < childCount) {
                        View childAt = this.w.getChildAt(i3);
                        if (childAt instanceof td2) {
                            td2 td2Var4 = (td2) childAt;
                            ca7 messageObject4 = td2Var4.getMessageObject();
                            if (this.e0 != null && messageObject4.h4() && MediaController.y().I(messageObject4)) {
                                ImageReceiver photoImage = td2Var4.getPhotoImage();
                                this.e0.setTranslationX(photoImage.L0);
                                this.e0.setTranslationY(td2Var4.getTop() + this.fragmentView.getPaddingTop() + photoImage.M0);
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
                    ca7 ca7Var = MediaController.y().v0;
                    if (!z) {
                        this.e0.setTranslationY((-am.u) - 100);
                        this.fragmentView.invalidate();
                        if (ca7Var != null && ca7Var.h4() && (this.W || MediaController.y().I0 != null)) {
                            MediaController.y().j0(false);
                        }
                    } else {
                        MediaController.y().j0(true);
                    }
                }
            }
            bv bvVar2 = this.w;
            if (bvVar2 != null) {
                int childCount2 = bvVar2.getChildCount();
                for (int i4 = 0; i4 < childCount2; i4++) {
                    View childAt2 = this.w.getChildAt(i4);
                    if ((childAt2 instanceof td2) && (messageObject3 = (td2Var3 = (td2) childAt2).getMessageObject()) != null) {
                        if (!ca7.R4(messageObject3.k) && !messageObject3.J3()) {
                            if (messageObject3.h4()) {
                                td2Var3.p0(null, false);
                                if (!MediaController.y().I(messageObject3) && messageObject3.b0 != 0.0f) {
                                    messageObject3.I5();
                                    td2Var3.invalidate();
                                }
                            }
                        } else {
                            td2Var3.T3(false, true, false);
                        }
                    }
                }
            }
        } else if (i != ru7.h2 && i != ru7.i2) {
            if (i == ru7.g2) {
                Integer num = (Integer) objArr[0];
                bv bvVar3 = this.w;
                if (bvVar3 != null) {
                    int childCount3 = bvVar3.getChildCount();
                    for (int i5 = 0; i5 < childCount3; i5++) {
                        View childAt3 = this.w.getChildAt(i5);
                        if ((childAt3 instanceof td2) && (messageObject2 = (td2Var2 = (td2) childAt3).getMessageObject()) != null && messageObject2.f1() == num.intValue()) {
                            ca7 ca7Var2 = MediaController.y().v0;
                            if (ca7Var2 != null) {
                                messageObject2.b0 = ca7Var2.b0;
                                messageObject2.i0 = ca7Var2.i0;
                                messageObject2.j0 = ca7Var2.j0;
                                td2Var2.Y3();
                                return;
                            }
                            return;
                        }
                    }
                }
            } else if (i == ru7.E4 && this.fragmentView != null) {
                this.Y.P(jwb.r0());
                this.r.invalidate();
                zb zbVar = this.M;
                if (zbVar != null) {
                    zbVar.invalidate();
                }
                this.w.m1();
            }
        } else {
            bv bvVar4 = this.w;
            if (bvVar4 != null) {
                int childCount4 = bvVar4.getChildCount();
                for (int i6 = 0; i6 < childCount4; i6++) {
                    View childAt4 = this.w.getChildAt(i6);
                    if ((childAt4 instanceof td2) && (messageObject = (td2Var = (td2) childAt4).getMessageObject()) != null) {
                        if (!ca7.R4(messageObject.k) && !messageObject.J3()) {
                            if (messageObject.h4() && !MediaController.y().I(messageObject)) {
                                td2Var.p0(null, true);
                            }
                        } else {
                            td2Var.T3(false, true, false);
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

    public final void f1(TLRPC.TL_messages_exportedChatInvite tL_messages_exportedChatInvite, HashMap hashMap) {
        li7 messagesController = getMessagesController();
        TLRPC.Chat chat = this.f;
        TLRPC.ChatFull N0 = messagesController.N0(chat.id);
        ny5 ny5Var = new ny5(this.Y.getContext(), (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInvite.invite, N0, hashMap, this, N0.id, false, ve2.T(chat));
        ny5Var.Z1 = new ug1(this);
        ny5Var.show();
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new jxb(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Ee));
        arrayList.add(new jxb(this.actionBar, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.G8));
        arrayList.add(new jxb(this.actionBar, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.E8));
        arrayList.add(new jxb(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.F8));
        arrayList.add(new jxb(this.J.getTitleTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.A8));
        arrayList.add(new jxb(this.w, 0, new Class[]{td2.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Sb));
        arrayList.add(new jxb(this.w, 0, new Class[]{td2.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Nd));
        arrayList.add(new jxb(this.w, 0, new Class[]{td2.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Tb));
        arrayList.add(new jxb(this.w, 0, new Class[]{td2.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Vd));
        arrayList.add(new jxb(this.w, 0, new Class[]{td2.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Zb));
        arrayList.add(new jxb(this.w, 0, new Class[]{td2.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Wd));
        arrayList.add(new jxb(this.w, 0, new Class[]{td2.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.ac));
        arrayList.add(new jxb(this.w, 0, new Class[]{td2.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.nc));
        arrayList.add(new jxb(this.w, 0, new Class[]{td2.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.pc));
        arrayList.add(new jxb(this.w, 0, new Class[]{td2.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.oc));
        arrayList.add(new jxb(this.w, 0, new Class[]{td2.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.gf));
        arrayList.add(new jxb(this.w, 131072, new Class[]{zg2.class}, new String[]{"backgroundLayout"}, (Drawable[]) null, (ixb) null, jwb.xf));
        View view = this.r;
        int i = jwb.cd;
        arrayList.add(new jxb(view, 536870912, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i));
        arrayList.add(new jxb(this.M, 536870912, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i));
        return arrayList;
    }

    public final void h1() {
        if (this.M == null) {
            return;
        }
        if (!TextUtils.isEmpty(this.x0)) {
            this.L.setVisibility(8);
            this.M.setPadding(am.M(8.0f), am.M(3.0f), am.M(8.0f), am.M(3.0f));
            this.M.setText(am.V2(jh6.M0(2131747863, null)));
        } else if (this.y0 == null && this.w0 == null) {
            this.L.setVisibility(0);
            this.M.setPadding(am.M(16.0f), am.M(16.0f), am.M(16.0f), am.M(16.0f));
            boolean z = this.f.megagroup;
            zb zbVar = this.M;
            if (z) {
                SpannableStringBuilder V2 = am.V2(jh6.M0(2131750971, null));
                g1(V2);
                zbVar.setText(V2);
                return;
            }
            SpannableStringBuilder V22 = am.V2(jh6.M0(2131750970, null));
            g1(V22);
            zbVar.setText(V22);
        } else {
            this.L.setVisibility(8);
            this.M.setPadding(am.M(8.0f), am.M(3.0f), am.M(8.0f), am.M(3.0f));
            this.M.setText(am.V2(jh6.M0(2131747862, null)));
        }
    }

    public final void i1() {
        mm1 mm1Var;
        ca7 messageObject;
        int i;
        bv bvVar = this.w;
        if (bvVar == null) {
            return;
        }
        int childCount = bvVar.getChildCount();
        int measuredHeight = this.w.getMeasuredHeight();
        int i2 = Integer.MAX_VALUE;
        boolean z = false;
        int i3 = Integer.MAX_VALUE;
        boolean z2 = false;
        td2 td2Var = null;
        View view = null;
        View view2 = null;
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = this.w.getChildAt(i4);
            if (childAt instanceof be2) {
                be2 be2Var = (be2) childAt;
                float y = (childAt.getY() + this.actionBar.getMeasuredHeight()) - this.Y.getBackgroundTranslationY();
                int backgroundSizeY = this.Y.getBackgroundSizeY();
                be2Var.f = y;
                be2Var.h = backgroundSizeY;
            } else if (childAt instanceof td2) {
                td2 td2Var2 = (td2) childAt;
                int top = td2Var2.getTop();
                td2Var2.getBottom();
                if (top >= 0) {
                    i = 0;
                } else {
                    i = -top;
                }
                int measuredHeight2 = td2Var2.getMeasuredHeight();
                if (measuredHeight2 > measuredHeight) {
                    measuredHeight2 = i + measuredHeight;
                }
                td2Var2.F3(i, measuredHeight2 - i, (this.Y.getHeightWithKeyboard() - am.M(48.0f)) - this.w.getTop(), 0.0f, (childAt.getY() + this.actionBar.getMeasuredHeight()) - this.Y.getBackgroundTranslationY(), this.Y.getMeasuredWidth(), this.Y.getBackgroundSizeY(), 0, 0, 0);
                ca7 messageObject2 = td2Var2.getMessageObject();
                if (this.e0 != null && messageObject2.h4() && MediaController.y().I(messageObject2)) {
                    ImageReceiver photoImage = td2Var2.getPhotoImage();
                    this.e0.setTranslationX(photoImage.L0);
                    this.e0.setTranslationY(this.fragmentView.getPaddingTop() + top + photoImage.M0);
                    this.fragmentView.invalidate();
                    this.e0.invalidate();
                    z2 = true;
                }
            } else if (childAt instanceof mm1) {
                mm1 mm1Var2 = (mm1) childAt;
                mm1Var2.i0((childAt.getY() + this.actionBar.getMeasuredHeight()) - this.Y.getBackgroundTranslationY(), this.Y.getBackgroundSizeY());
                if (mm1Var2.Q()) {
                    mm1Var2.invalidate();
                }
            }
            if (childAt.getBottom() > this.w.getPaddingTop()) {
                int bottom = childAt.getBottom();
                if (bottom < i2) {
                    if ((childAt instanceof td2) || (childAt instanceof mm1)) {
                        td2Var = childAt;
                    }
                    i2 = bottom;
                    view2 = childAt;
                }
                wg1 wg1Var = this.E0;
                if ((wg1Var == null || (!wg1Var.Z(childAt) && !this.E0.Y(childAt))) && (childAt instanceof mm1) && ((mm1) childAt).getMessageObject().l0) {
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
        jd jdVar = this.e0;
        if (jdVar != null) {
            if (!z2) {
                jdVar.setTranslationY((-am.u) - 100);
                this.fragmentView.invalidate();
                ca7 ca7Var = MediaController.y().v0;
                if (ca7Var != null && ca7Var.h4() && this.W) {
                    MediaController.y().j0(false);
                }
            } else {
                MediaController.y().j0(true);
            }
        }
        if (td2Var != null) {
            if (td2Var instanceof td2) {
                messageObject = td2Var.getMessageObject();
            } else {
                messageObject = ((mm1) td2Var).getMessageObject();
            }
            this.N.g0(messageObject.k.date, false, true);
        }
        this.Q = false;
        if (!(view2 instanceof td2) && !(view2 instanceof mm1)) {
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
                this.N.setTranslationY(((-mm1Var.getMeasuredHeight()) << 1) + bottom2);
                return;
            }
            this.N.setTranslationY(0.0f);
            return;
        }
        R0(true);
        this.N.setTranslationY(0.0f);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j1() {
        boolean z;
        bv bvVar = this.w;
        if (bvVar != null) {
            int childCount = bvVar.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.w.getChildAt(i);
                boolean z2 = true;
                if (childAt instanceof td2) {
                    td2 td2Var = (td2) childAt;
                    ca7 messageObject = td2Var.getMessageObject();
                    if (messageObject != null) {
                        if (!this.actionBar.C()) {
                            td2Var.setDrawSelectionBackground(false);
                            td2Var.n3(false, true);
                            td2Var.p3(false, false, true);
                        }
                        if (this.I0 != Integer.MAX_VALUE && messageObject.M1() == this.I0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        td2Var.setHighlighted(z);
                        if (this.I0 != Integer.MAX_VALUE) {
                            ng1 ng1Var = this.J0;
                            if (ng1Var != null) {
                                am.r(ng1Var);
                            }
                            ng1 ng1Var2 = new ng1(this, (byte) 0);
                            this.J0 = ng1Var2;
                            am.g3(ng1Var2, 1000L);
                        }
                        if (!TextUtils.isEmpty(this.x0)) {
                            td2Var.w3(this.x0);
                        } else {
                            td2Var.w3(null);
                        }
                        if (this.w.getScrollState() == 0) {
                            z2 = false;
                        }
                        td2Var.setSpoilersSuppressed(z2);
                    }
                } else if (childAt instanceof mm1) {
                    mm1 mm1Var = (mm1) childAt;
                    mm1Var.setMessageObject(mm1Var.getMessageObject());
                    if (this.w.getScrollState() == 0) {
                        z2 = false;
                    }
                    mm1Var.setSpoilersSuppressed(z2);
                }
            }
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
        ru7.e().b(this, ru7.n4);
        ru7.f(this.currentAccount).b(this, ru7.j2);
        ru7.f(this.currentAccount).b(this, ru7.i2);
        ru7.f(this.currentAccount).b(this, ru7.h2);
        ru7.f(this.currentAccount).b(this, ru7.g2);
        ru7.e().b(this, ru7.E4);
        Y0(true);
        TLRPC.TL_channels_getParticipants tL_channels_getParticipants = new TLRPC.TL_channels_getParticipants();
        tL_channels_getParticipants.channel = li7.i1(this.f);
        tL_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsAdmins();
        tL_channels_getParticipants.offset = 0;
        tL_channels_getParticipants.limit = 200;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_getParticipants, new jg1(this, (byte) 4)), this.classGuid);
        setBulletinDelegate(new yz((byte) 4));
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ru7.e().n(this, ru7.n4);
        ru7.f(this.currentAccount).n(this, ru7.j2);
        ru7.f(this.currentAccount).n(this, ru7.i2);
        ru7.f(this.currentAccount).n(this, ru7.h2);
        ru7.f(this.currentAccount).n(this, ru7.g2);
        ru7.e().n(this, ru7.E4);
        this.z0.e();
    }

    @Override
    public final void onPause() {
        super.onPause();
        dh1 dh1Var = this.Y;
        if (dh1Var != null) {
            m4d m4dVar = dh1Var.w;
            if (m4dVar != null) {
                m4dVar.b(false);
            }
            dh1Var.G = true;
        }
        UndoView undoView = this.x;
        if (undoView != null) {
            undoView.d(0, true);
        }
        this.k0 = true;
        this.l0 = true;
        hl4 hl4Var = hl4.f;
        if (hl4Var != null && hl4Var.a) {
            hl4 t = hl4.t();
            if (t.a) {
                int i = ld0.G;
                ((bd0) t.d).b(false);
            }
        }
    }

    @Override
    public final void onRemoveFromParent() {
        MediaController.y().p0(this.g0, null, null, false);
        super.onRemoveFromParent();
    }

    @Override
    public final void onResume() {
        super.onResume();
        System.currentTimeMillis();
        dh1 dh1Var = this.Y;
        if (dh1Var != null) {
            m4d m4dVar = dh1Var.w;
            if (m4dVar != null) {
                m4dVar.b(true);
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
                radialProgressView.setProgressColor(jwb.x0(null, jwb.Zc, false));
            }
        } catch (Exception e) {
            lf4.g(e, true);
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
