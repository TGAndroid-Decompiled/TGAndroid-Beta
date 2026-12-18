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
public final class ci1 extends e implements r18 {
    public static int U0 = 10;
    public static final int[] V0 = {v18.V, v18.r, v18.s, v18.C, v18.I0};
    public String A0;
    public cu6 B0;
    public final ro C0;
    public final HashMap D0;
    public HashMap E0;
    public boolean F0;
    public final rh1 G0;
    public f87 H;
    public uh1 H0;
    public zh1 I;
    public final ArrayList I0;
    public TextView J;
    public final cu6 J0;
    public gx1 K;
    public ph1 K0;
    public FrameLayout L;
    public int L0;
    public db2 M;
    public lh1 M0;
    public LinearLayout N;
    public bf2 N0;
    public ImageView O;
    public int O0;
    public ac P;
    public final bi1 P0;
    public hn1 Q;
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
    public final da5 a;
    public s12 a0;
    public final jn0 b;
    public ai1 b0;
    public final jn0 c;
    public ug7 c0;
    public final jw3 d;
    public TLRPC.ChannelParticipant d0;
    public final int e;
    public FrameLayout e0;
    public final TLRPC.Chat f;
    public ImageView f0;
    public t3b g0;
    public final ArrayList h;
    public ld h0;
    public iy i0;
    public TextureView j0;
    private Path k0;
    public int l0;
    public int m0;
    public FrameLayout n;
    public boolean n0;
    public boolean o0;
    public final cu6 p0;
    public final cu6 q0;
    public View r;
    public final HashMap r0;
    public RadialProgressView s;
    public final ArrayList s0;
    public final ArrayList t0;
    public final HashSet u0;
    public boolean v0;
    public ev w;
    public boolean w0;
    public UndoView x;
    public boolean x0;
    public zs y;
    public ArrayList y0;
    public TLRPC.TL_channelAdminLogEventsFilter z0;

    public ci1(TLRPC.Chat chat) {
        super(null);
        int M;
        int M2;
        this.h = new ArrayList();
        this.X = new int[]{2};
        this.l0 = -1;
        this.m0 = 0;
        this.n0 = true;
        this.o0 = false;
        this.p0 = new cu6();
        this.q0 = new cu6();
        this.r0 = new HashMap();
        this.s0 = new ArrayList();
        this.t0 = new ArrayList();
        this.u0 = new HashSet();
        this.z0 = null;
        this.A0 = "";
        this.C0 = new ro(V0);
        this.D0 = new HashMap();
        this.G0 = new rh1(this);
        this.I0 = new ArrayList();
        this.J0 = new cu6();
        this.L0 = Integer.MAX_VALUE;
        this.P0 = new bi1(this);
        this.R0 = -1;
        this.T0 = new RectF();
        b95 b95Var = this.glassEngine;
        b95Var.a = new ih1(this);
        ?? obj = new Object();
        this.a = obj;
        jn0 jn0Var = new jn0(obj, obj, obj);
        this.b = jn0Var;
        jn0Var.j = b95Var;
        if (Build.VERSION.SDK_INT >= 31 && hwa.f()) {
            jw3 jw3Var = new jw3(false);
            this.d = jw3Var;
            this.glassEngine.a(jw3Var);
            ca5 ca5Var = new ca5(obj);
            ca5Var.d = jw3Var;
            ca5Var.e = -3;
            ca5Var.f = obj;
            if (fk6.e(262144)) {
                ca5 ca5Var2 = new ca5(obj);
                ca5Var2.d = jw3Var;
                ca5Var2.e = -2;
                ca5Var2.f = obj;
                jn0 jn0Var2 = new jn0(ca5Var2, ca5Var2, ca5Var2);
                this.c = jn0Var2;
                jn0Var2.j = this.glassEngine;
                if (fk6.e(262144)) {
                    M2 = cm.M(8.0f);
                } else {
                    M2 = cm.M(48.0f);
                }
                jn0Var2.d = M2;
                jn0Var2.e = M2;
                jn0Var2.k = true;
                this.e = 0;
            } else {
                jn0 jn0Var3 = new jn0(ca5Var, ca5Var, ca5Var);
                this.c = jn0Var3;
                jn0Var3.j = this.glassEngine;
                if (fk6.e(262144)) {
                    M = cm.M(8.0f);
                } else {
                    M = cm.M(48.0f);
                }
                jn0Var3.d = M;
                jn0Var3.e = M;
                this.e = cm.M(48.0f);
            }
        } else {
            this.d = null;
            this.e = 0;
            jn0 jn0Var4 = new jn0(obj, obj, obj);
            this.c = jn0Var4;
            jn0Var4.j = this.glassEngine;
        }
        this.f = chat;
    }

    public static a D0(ci1 ci1Var) {
        return ci1Var.actionBar;
    }

    public static a K0(ci1 ci1Var) {
        return ci1Var.actionBar;
    }

    public static a L0(ci1 ci1Var) {
        return ci1Var.actionBar;
    }

    public static a M0(ci1 ci1Var) {
        return ci1Var.actionBar;
    }

    public static a N0(ci1 ci1Var) {
        return ci1Var.actionBar;
    }

    public static a O0(ci1 ci1Var) {
        return ci1Var.actionBar;
    }

    public static a P0(ci1 ci1Var) {
        return ci1Var.actionBar;
    }

    public static f89 X0(CharSequence charSequence) {
        mq2[] mq2VarArr;
        if (charSequence instanceof Spannable) {
            for (mq2 mq2Var : (mq2[]) ((Spannable) charSequence).getSpans(0, charSequence.length(), mq2.class)) {
                if (mq2Var != null) {
                    Drawable drawable = mq2Var.c;
                    if (drawable instanceof f89) {
                        return (f89) drawable;
                    }
                }
            }
            return null;
        }
        return null;
    }

    public static a g0(ci1 ci1Var) {
        return ci1Var.actionBar;
    }

    public static a h0(ci1 ci1Var) {
        return ci1Var.actionBar;
    }

    public static void l1(int i, ug7 ug7Var) {
        if (ug7Var == null) {
            return;
        }
        if (i <= 0) {
            TLRPC.ReplyMarkup replyMarkup = ug7Var.k.reply_markup;
            if (replyMarkup instanceof TLRPC.TL_replyInlineMarkup) {
                ((TLRPC.TL_replyInlineMarkup) replyMarkup).rows.clear();
            }
            TLRPC.ReplyMarkup replyMarkup2 = ug7Var.k.reply_markup;
            if (replyMarkup2 instanceof TLRPC.TL_replyKeyboardMarkup) {
                ((TLRPC.TL_replyKeyboardMarkup) replyMarkup2).rows.clear();
            }
        } else {
            TLRPC.TL_replyInlineMarkup tL_replyInlineMarkup = new TLRPC.TL_replyInlineMarkup();
            ug7Var.k.reply_markup = tL_replyInlineMarkup;
            TL_keyboard.TL_keyboardInlineButtonRow tL_keyboardInlineButtonRow = new TL_keyboard.TL_keyboardInlineButtonRow();
            tL_replyInlineMarkup.rows.add(tL_keyboardInlineButtonRow);
            TL_keyboard.TL_keyboardInlineButton tL_keyboardInlineButton = new TL_keyboard.TL_keyboardInlineButton();
            tL_keyboardInlineButton.text = on6.G(i, "EventLogExpandMore", new Object[0]);
            tL_keyboardInlineButtonRow.buttons.add(tL_keyboardInlineButton);
        }
        ug7Var.p5();
    }

    public static CharSequence n1(SpannableStringBuilder spannableStringBuilder) {
        int t = cm.t(spannableStringBuilder, "\n\n");
        if (t >= 0 && Build.VERSION.SDK_INT >= 29) {
            bx1.p();
            spannableStringBuilder.setSpan(bx1.g(cm.M(8.0f)), t + 1, t + 2, 33);
        }
        return spannableStringBuilder;
    }

    public static a r0(ci1 ci1Var) {
        return ci1Var.actionBar;
    }

    public final ug7 Q0(long j, long j2, ArrayList arrayList, boolean z, boolean z2) {
        ug7 ug7Var;
        ug7 ug7Var2;
        String str;
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.t0;
            ug7Var = null;
            if (i < arrayList2.size()) {
                ug7Var2 = (ug7) arrayList2.get(i);
                if (ug7Var2 != null && ug7Var2.U == ed2.b && ug7Var2.J0 == j) {
                    break;
                }
                i++;
            } else {
                ug7Var2 = null;
                break;
            }
        }
        if (ug7Var2 == null) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.dialog_id = -this.f.id;
            tL_message.id = -1;
            try {
                tL_message.date = ((ug7) arrayList.get(0)).k.date;
            } catch (Exception e) {
                pj4.g(e, true);
            }
            ug7Var2 = new ug7(this.currentAccount, tL_message, false, false);
        }
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j2));
        ug7Var2.U = ed2.b;
        if (z2 && arrayList.size() > 1) {
            ug7Var2.J0 = j;
        } else {
            ug7Var2.J0 = -1L;
        }
        String join = TextUtils.join(", ", Collection.EL.stream(arrayList).map(new m10((byte) 2)).distinct().map(new jh1(this, (byte) 0)).filter(new zh((byte) 2)).limit(4L).toArray());
        if (z2) {
            str = "EventLogDeletedMultipleMessagesToExpand";
        } else {
            str = "EventLogDeletedMultipleMessages";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ug7.K5(on6.G(arrayList.size(), str, join), "un1", X1));
        if (z2 && arrayList.size() > 1) {
            f89 X0 = X0(ug7Var2.v);
            int i2 = 2131750994;
            if (X0 == null) {
                if (z) {
                    i2 = 2131750995;
                }
                X0 = new f89(on6.M0(i2, null));
                Typeface o = cm.o();
                jo joVar = X0.a;
                joVar.x(o);
                joVar.w(cm.M(10.0f));
                if (X0.c != -1) {
                    X0.c = -1;
                    X0.invalidateSelf();
                }
                X0.a(503316480);
            } else {
                jo joVar2 = X0.a;
                if (z) {
                    i2 = 2131750995;
                }
                joVar2.t(on6.M0(i2, null), false, true);
            }
            X0.setBounds(0, 0, X0.getIntrinsicWidth(), cm.M(17.33f));
            spannableStringBuilder.append((CharSequence) " S");
            spannableStringBuilder.setSpan(new mq2(0, X0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        ug7Var2.v = spannableStringBuilder;
        if (arrayList.size() > 0) {
            ug7Var = (ug7) y40.g(1, arrayList);
        }
        if (ug7Var != null) {
            long j3 = ug7Var.T;
            cu6 cu6Var = this.J0;
            if (!cu6Var.d(j3)) {
                long j4 = ug7Var.T;
                int i3 = U0;
                U0 = i3 + 1;
                cu6Var.k(j4, Integer.valueOf(i3));
            }
            ug7Var2.m1 = ((Integer) cu6Var.f(ug7Var.T)).intValue();
        }
        return ug7Var2;
    }

    public final void R0(android.os.Bundle r6, long r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ci1.R0(android.os.Bundle, long):void");
    }

    public final void S0(ug7 ug7Var) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = on6.M0(2131689472, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M0;
        alertDialog$Builder.j(on6.M0(2131747437, null), null);
        if (ug7Var.D == 3) {
            eeVar.X = on6.M0(2131747788, null);
        } else {
            eeVar.X = on6.a0(null, null, 2131747815, ug7Var.F0().mime_type);
        }
        showDialog(eeVar);
    }

    public final void T0(boolean z) {
        int abs;
        zs zsVar = this.y;
        if (zsVar != null && !this.n0) {
            int K0 = zsVar.K0();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ci1.U0(android.view.View, float, float):boolean");
    }

    public final TextureView V0(boolean z) {
        if (this.parentLayout == null) {
            return null;
        }
        if (this.h0 == null) {
            ld ldVar = new ld((byte) 7, getParentActivity(), this);
            this.h0 = ldVar;
            ldVar.setOutlineProvider(new tj((byte) 2));
            this.h0.setClipToOutline(true);
            this.h0.setWillNotDraw(false);
            this.h0.setVisibility(4);
            iy iyVar = new iy(getParentActivity());
            this.i0 = iyVar;
            iyVar.setBackgroundColor(0);
            if (z) {
                this.h0.addView(this.i0, zdf.c(-1.0f, -1));
            }
            TextureView textureView = new TextureView(getParentActivity());
            this.j0 = textureView;
            textureView.setOpaque(false);
            this.i0.addView(this.j0, zdf.c(-1.0f, -1));
        }
        if (this.h0.getParent() == null) {
            ai1 ai1Var = this.b0;
            ld ldVar2 = this.h0;
            int i = cm.u;
            ai1Var.addView(ldVar2, 1, new FrameLayout.LayoutParams(i, i));
        }
        this.h0.setVisibility(4);
        this.i0.setDrawingReady(false);
        return this.j0;
    }

    public final void W0() {
        long j;
        ug7 ug7Var;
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
        this.I0.clear();
        int i3 = 0;
        while (true) {
            ArrayList arrayList4 = this.s0;
            if (i3 < arrayList4.size()) {
                ug7 ug7Var2 = (ug7) arrayList4.get(i3);
                if (ug7Var2 != null && (tL_channelAdminLogEvent2 = ug7Var2.L1) != null && (tL_channelAdminLogEvent2.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) {
                    j = tL_channelAdminLogEvent2.user_id;
                } else {
                    j = 0;
                }
                if (ug7Var2.m1 <= 0) {
                    int i4 = U0;
                    U0 = i4 + 1;
                    ug7Var2.m1 = i4;
                }
                int i5 = i3 + 1;
                if (i5 < arrayList4.size()) {
                    ug7Var = (ug7) arrayList4.get(i5);
                } else {
                    ug7Var = null;
                }
                if (ug7Var != null && (tL_channelAdminLogEvent = ug7Var.L1) != null && (tL_channelAdminLogEvent.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) {
                    j2 = tL_channelAdminLogEvent.user_id;
                } else {
                    j2 = 0;
                }
                if (j != 0) {
                    arrayList3.add(ug7Var2);
                } else {
                    arrayList2.add(ug7Var2);
                }
                if (j != j2 && !arrayList3.isEmpty()) {
                    TLRPC.ReplyMarkup replyMarkup = ug7Var2.k.reply_markup;
                    if ((replyMarkup instanceof TLRPC.TL_replyInlineMarkup) && !((TLRPC.TL_replyInlineMarkup) replyMarkup).rows.isEmpty()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    int size = arrayList2.size();
                    ArrayList arrayList5 = new ArrayList();
                    for (int size2 = arrayList3.size() - 1; size2 >= 0 && ((ug7) arrayList3.get(size2)).U == ed2.b; size2--) {
                        arrayList5.add((ug7) arrayList3.remove(size2));
                    }
                    if (!arrayList3.isEmpty()) {
                        ug7 ug7Var3 = (ug7) y40.g(1, arrayList3);
                        if (TextUtils.isEmpty(this.A0) && arrayList3.size() > 3) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        Long valueOf = Long.valueOf(ug7Var3.T);
                        HashSet hashSet = this.u0;
                        if (!hashSet.contains(valueOf) && z2) {
                            l1(arrayList3.size() - 1, ug7Var3);
                            arrayList2.add(ug7Var3);
                        } else {
                            for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                                l1(0, (ug7) arrayList3.get(i6));
                            }
                            arrayList2.addAll(arrayList3);
                        }
                        TLRPC.ReplyMarkup replyMarkup2 = ug7Var3.k.reply_markup;
                        if ((replyMarkup2 instanceof TLRPC.TL_replyInlineMarkup) && !((TLRPC.TL_replyInlineMarkup) replyMarkup2).rows.isEmpty()) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (z != z3) {
                            ug7Var3.M1 = true;
                            zh1 zh1Var = this.I;
                            if (z) {
                                i = arrayList3.size() - 1;
                            } else {
                                i = 0;
                            }
                            zh1Var.g(i + size);
                            zh1 zh1Var2 = this.I;
                            if (z) {
                                i2 = arrayList3.size() - 1;
                            } else {
                                i2 = 0;
                            }
                            zh1Var2.g(size + i2 + 1);
                        }
                        long j3 = ug7Var2.T;
                        arrayList = arrayList3;
                        arrayList2.add(Q0(j3, ug7Var2.L1.user_id, arrayList3, hashSet.contains(Long.valueOf(j3)), z2));
                    } else {
                        arrayList = arrayList3;
                    }
                    if (!arrayList5.isEmpty()) {
                        ug7 ug7Var4 = (ug7) y40.g(1, arrayList5);
                        arrayList2.addAll(arrayList5);
                        arrayList2.add(Q0(ug7Var4.T, ug7Var4.L1.user_id, arrayList5, true, false));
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
                    this.V.addListener(new fa1(this, (byte) 4));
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
        jw3 jw3Var;
        if (Build.VERSION.SDK_INT >= 31 && (jw3Var = this.d) != null) {
            if (dfe.a(i, 4)) {
                l95 e = this.glassEngine.e();
                e.b(this.w.getY(), this.b0.getWidth(), this.w.getY() + this.w.getHeight());
                jw3Var.h(e);
            }
            ai1 ai1Var = this.b0;
            Objects.requireNonNull(ai1Var);
            jw3Var.e(new uc0(ai1Var, (byte) 3), this.b0.getWidth(), this.b0.getHeight());
        }
    }

    public final void a1(int r21, java.util.ArrayList r22, java.lang.Integer r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ci1.a1(int, java.util.ArrayList, java.lang.Integer):void");
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(j6c.qj));
        hashSet.add(Integer.valueOf(j6c.pj));
        hashSet.add(Integer.valueOf(j6c.oj));
        hashSet.add(Integer.valueOf(j6c.qf));
        hashSet.add(Integer.valueOf(j6c.pf));
        hashSet.add(Integer.valueOf(j6c.Ac));
        hashSet.add(Integer.valueOf(j6c.bf));
        hashSet.add(Integer.valueOf(j6c.Cc));
        hashSet.add(Integer.valueOf(j6c.Bc));
        hashSet.add(Integer.valueOf(j6c.df));
        hashSet.add(Integer.valueOf(j6c.cf));
        hashSet.add(Integer.valueOf(j6c.gd));
        hashSet.add(Integer.valueOf(j6c.Ue));
        hashSet.add(Integer.valueOf(j6c.fd));
        hashSet.add(Integer.valueOf(j6c.Te));
        hashSet.add(Integer.valueOf(j6c.Bb));
        hashSet.add(Integer.valueOf(j6c.zc));
        hashSet.add(Integer.valueOf(j6c.Ab));
        hashSet.add(Integer.valueOf(j6c.yc));
        hashSet.add(Integer.valueOf(j6c.Lb));
        hashSet.add(Integer.valueOf(j6c.Fd));
        hashSet.add(Integer.valueOf(j6c.ve));
        hashSet.add(Integer.valueOf(j6c.wc));
        hashSet.add(Integer.valueOf(j6c.ue));
        hashSet.add(Integer.valueOf(j6c.vc));
        hashSet.add(Integer.valueOf(j6c.te));
        hashSet.add(Integer.valueOf(j6c.uc));
        hashSet.add(Integer.valueOf(j6c.se));
        hashSet.add(Integer.valueOf(j6c.tc));
        hashSet.add(Integer.valueOf(j6c.re));
        hashSet.add(Integer.valueOf(j6c.sc));
        hashSet.add(Integer.valueOf(j6c.qe));
        hashSet.add(Integer.valueOf(j6c.rc));
        hashSet.add(Integer.valueOf(j6c.pe));
        hashSet.add(Integer.valueOf(j6c.qc));
        hashSet.add(Integer.valueOf(j6c.oe));
        hashSet.add(Integer.valueOf(j6c.pc));
        hashSet.add(Integer.valueOf(j6c.ne));
        hashSet.add(Integer.valueOf(j6c.oc));
        hashSet.add(Integer.valueOf(j6c.me));
        hashSet.add(Integer.valueOf(j6c.nc));
        hashSet.add(Integer.valueOf(j6c.le));
        hashSet.add(Integer.valueOf(j6c.mc));
        hashSet.add(Integer.valueOf(j6c.ke));
        hashSet.add(Integer.valueOf(j6c.lc));
        hashSet.add(Integer.valueOf(j6c.je));
        hashSet.add(Integer.valueOf(j6c.kc));
        hashSet.add(Integer.valueOf(j6c.ge));
        hashSet.add(Integer.valueOf(j6c.ie));
        hashSet.add(Integer.valueOf(j6c.he));
        hashSet.add(Integer.valueOf(j6c.fe));
        hashSet.add(Integer.valueOf(j6c.gc));
        hashSet.add(Integer.valueOf(j6c.ee));
        hashSet.add(Integer.valueOf(j6c.fc));
        hashSet.add(Integer.valueOf(j6c.de));
        hashSet.add(Integer.valueOf(j6c.ec));
        hashSet.add(Integer.valueOf(j6c.ce));
        hashSet.add(Integer.valueOf(j6c.Wb));
        hashSet.add(Integer.valueOf(j6c.ae));
        hashSet.add(Integer.valueOf(j6c.Yb));
        hashSet.add(Integer.valueOf(j6c.Zd));
        hashSet.add(Integer.valueOf(j6c.dc));
        hashSet.add(Integer.valueOf(j6c.Yd));
        hashSet.add(Integer.valueOf(j6c.Vd));
        hashSet.add(Integer.valueOf(j6c.cc));
        hashSet.add(Integer.valueOf(j6c.Ud));
        hashSet.add(Integer.valueOf(j6c.bc));
        hashSet.add(Integer.valueOf(j6c.Td));
        hashSet.add(Integer.valueOf(j6c.Sd));
        hashSet.add(Integer.valueOf(j6c.Sb));
        hashSet.add(Integer.valueOf(j6c.Od));
        hashSet.add(Integer.valueOf(j6c.Rb));
        hashSet.add(Integer.valueOf(j6c.Nd));
        hashSet.add(Integer.valueOf(j6c.Md));
        hashSet.add(Integer.valueOf(j6c.Qb));
        hashSet.add(Integer.valueOf(j6c.Ld));
        hashSet.add(Integer.valueOf(j6c.Pb));
        hashSet.add(Integer.valueOf(j6c.Kd));
        hashSet.add(Integer.valueOf(j6c.Ob));
        hashSet.add(Integer.valueOf(j6c.Jd));
        hashSet.add(Integer.valueOf(j6c.Id));
        hashSet.add(Integer.valueOf(j6c.Gd));
        hashSet.add(Integer.valueOf(j6c.Cd));
        hashSet.add(Integer.valueOf(j6c.Kb));
        hashSet.add(Integer.valueOf(j6c.Bd));
        hashSet.add(Integer.valueOf(j6c.Jb));
        hashSet.add(Integer.valueOf(j6c.zd));
        hashSet.add(Integer.valueOf(j6c.yd));
        hashSet.add(Integer.valueOf(j6c.xd));
        hashSet.add(Integer.valueOf(j6c.wd));
        hashSet.add(Integer.valueOf(j6c.Ib));
        hashSet.add(Integer.valueOf(j6c.vd));
        hashSet.add(Integer.valueOf(j6c.ud));
        hashSet.add(Integer.valueOf(j6c.td));
        hashSet.add(Integer.valueOf(j6c.rd));
        hashSet.add(Integer.valueOf(j6c.qd));
        hashSet.add(Integer.valueOf(j6c.ka));
        hashSet.add(Integer.valueOf(j6c.l7));
        hashSet.add(Integer.valueOf(j6c.tb));
        hashSet.add(Integer.valueOf(j6c.pd));
        hashSet.add(Integer.valueOf(j6c.od));
        hashSet.add(Integer.valueOf(j6c.Hb));
        hashSet.add(Integer.valueOf(j6c.Gb));
        hashSet.add(Integer.valueOf(j6c.nd));
        hashSet.add(Integer.valueOf(j6c.md));
        hashSet.add(Integer.valueOf(j6c.ld));
        hashSet.add(Integer.valueOf(j6c.Fb));
        hashSet.add(Integer.valueOf(j6c.Eb));
        hashSet.add(Integer.valueOf(j6c.kd));
        hashSet.add(Integer.valueOf(j6c.jd));
        hashSet.add(Integer.valueOf(j6c.id));
        hashSet.add(Integer.valueOf(j6c.Db));
        hashSet.add(Integer.valueOf(j6c.Cb));
        hashSet.add(Integer.valueOf(j6c.dd));
        hashSet.add(Integer.valueOf(j6c.xb));
        hashSet.add(Integer.valueOf(j6c.wb));
        hashSet.add(Integer.valueOf(j6c.vb));
        hashSet.add(Integer.valueOf(j6c.ub));
        hashSet.add(Integer.valueOf(j6c.Sc));
        hashSet.add(Integer.valueOf(j6c.Rc));
        hashSet.add(Integer.valueOf(j6c.Qc));
        hashSet.add(Integer.valueOf(j6c.Pc));
        hashSet.add(Integer.valueOf(j6c.Xc));
        hashSet.add(Integer.valueOf(j6c.Wc));
        hashSet.add(Integer.valueOf(j6c.Vc));
        hashSet.add(Integer.valueOf(j6c.Uc));
        hashSet.add(Integer.valueOf(j6c.mb));
        hashSet.add(Integer.valueOf(j6c.qb));
        hashSet.add(Integer.valueOf(j6c.pb));
        hashSet.add(Integer.valueOf(j6c.ob));
        hashSet.add(Integer.valueOf(j6c.lb));
        hashSet.add(Integer.valueOf(j6c.nb));
        hashSet.add(Integer.valueOf(j6c.na));
        hashSet.add(Integer.valueOf(j6c.Oc));
        hashSet.add(Integer.valueOf(j6c.la));
        hashSet.add(Integer.valueOf(j6c.i8));
        hashSet.add(Integer.valueOf(j6c.h8));
        hashSet.add(Integer.valueOf(j6c.g8));
        hashSet.add(Integer.valueOf(j6c.f8));
        hashSet.add(Integer.valueOf(j6c.e8));
        hashSet.add(Integer.valueOf(j6c.d8));
        hashSet.add(Integer.valueOf(j6c.c8));
        hashSet.add(Integer.valueOf(j6c.O7));
        hashSet.add(Integer.valueOf(j6c.N7));
        hashSet.add(Integer.valueOf(j6c.M7));
        hashSet.add(Integer.valueOf(j6c.L7));
        hashSet.add(Integer.valueOf(j6c.K7));
        hashSet.add(Integer.valueOf(j6c.J7));
        hashSet.add(Integer.valueOf(j6c.I7));
        hashSet.add(Integer.valueOf(j6c.D7));
        hashSet.add(Integer.valueOf(j6c.n8));
        hashSet.add(Integer.valueOf(j6c.v8));
        hashSet.add(Integer.valueOf(j6c.p8));
        hashSet.add(Integer.valueOf(j6c.m8));
    }

    public final void b1(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, View view, float f, float f2) {
        int i;
        boolean z;
        boolean z2;
        ArrayList arrayList4 = arrayList;
        if (!arrayList4.isEmpty() && getParentActivity() != null) {
            int i2 = 0;
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232594, 0, getResourceProvider(), getParentActivity());
            actionBarPopupWindow$ActionBarPopupWindowLayout.setMinimumWidth(cm.M(200.0f));
            Rect rect = new Rect();
            getParentActivity().getResources().getDrawable(2131232594).mutate().getPadding(rect);
            m7c.h(j6c.A8, getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                if (arrayList4.get(i3) == null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(new l8(getParentActivity(), getResourceProvider()), zdf.o(-1, 8));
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
                    c8Var.setMinimumWidth(cm.M(200.0f));
                    c8Var.k((CharSequence) arrayList2.get(i3), ((Integer) arrayList3.get(i3)).intValue(), null);
                    if (((Integer) arrayList4.get(i3)).intValue() == 35) {
                        c8Var.d(getThemedColor(j6c.k7), getThemedColor(j6c.j7));
                    }
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                    c8Var.setOnClickListener(new eg(this, i3, arrayList4, (Integer) arrayList4.get(i3), (byte) 1));
                }
                i3++;
                arrayList4 = arrayList;
            }
            oh1 oh1Var = new oh1(this, this.b0.getContext(), (byte) 0);
            oh1Var.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, zdf.u(-2.0f, -2.0f, 3, 0.0f, 0.0f, 0.0f, 0.0f));
            oh1Var.setPopupWindowLayout(actionBarPopupWindow$ActionBarPopupWindowLayout);
            ph1 ph1Var = new ph1(this, oh1Var);
            this.K0 = ph1Var;
            ph1Var.e = true;
            ph1Var.c = (short) 220;
            ph1Var.setOutsideTouchable(true);
            this.K0.setClippingEnabled(true);
            this.K0.setAnimationStyle(2131755192);
            this.K0.setFocusable(true);
            oh1Var.measure(View.MeasureSpec.makeMeasureSpec(cm.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(cm.M(1000.0f), Integer.MIN_VALUE));
            this.K0.setInputMethodMode(2);
            this.K0.setSoftInputMode(48);
            this.K0.getContentView().setFocusableInTouchMode(true);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
            int left = (((view.getLeft() + ((int) f)) - oh1Var.getMeasuredWidth()) + rect.left) - cm.M(28.0f);
            if (left < cm.M(6.0f)) {
                left = cm.M(6.0f);
            } else if (left > (this.w.getMeasuredWidth() - cm.M(6.0f)) - oh1Var.getMeasuredWidth()) {
                left = (this.w.getMeasuredWidth() - cm.M(6.0f)) - oh1Var.getMeasuredWidth();
            }
            if (cm.R1()) {
                int[] iArr = new int[2];
                this.fragmentView.getLocationInWindow(iArr);
                left += iArr[0];
            }
            int height = this.b0.getHeight();
            int M = cm.M(48.0f) + oh1Var.getMeasuredHeight();
            int J = this.b0.J();
            if (J > cm.M(20.0f)) {
                height += J;
            }
            if (M < height) {
                i = (int) (this.w.getY() + view.getTop() + f2);
                if ((M - rect.top) - rect.bottom > cm.M(240.0f)) {
                    i += cm.M(240.0f) - M;
                }
                if (i < this.w.getY() + cm.M(24.0f)) {
                    i = (int) (this.w.getY() + cm.M(24.0f));
                } else {
                    int i4 = height - M;
                    if (i > i4 - cm.M(8.0f)) {
                        i = i4 - cm.M(8.0f);
                    }
                }
            } else {
                if (!this.inBubbleMode) {
                    i2 = cm.m;
                }
                i = i2;
            }
            oh1Var.setMaxHeight(height - i);
            this.K0.showAtLocation(this.w, 51, left, i);
            this.K0.b();
        }
    }

    public final void c1(TLObject tLObject, TLRPC.TL_error tL_error) {
        TLRPC.ChatFull N0;
        if (tL_error == null) {
            TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject;
            getMessagesController().k4(tL_channels_channelParticipants.users, false);
            getMessagesController().d4(tL_channels_channelParticipants.chats, false);
            this.y0 = tL_channels_channelParticipants.participants;
            TLRPC.Chat chat = this.f;
            if (chat != null && (N0 = getMessagesController().N0(chat.id)) != null && N0.antispam) {
                TLRPC.ChannelParticipant channelParticipant = new TLRPC.ChannelParticipant();
                channelParticipant.user_id = getMessagesController().R3;
                channelParticipant.peer = getMessagesController().y1(channelParticipant.user_id);
                long j = getMessagesController().R3;
                if (getMessagesController().X1(Long.valueOf(j)) == null) {
                    TLRPC.TL_users_getUsers tL_users_getUsers = new TLRPC.TL_users_getUsers();
                    TLRPC.TL_inputUser tL_inputUser = new TLRPC.TL_inputUser();
                    tL_inputUser.user_id = j;
                    tL_users_getUsers.id.add(tL_inputUser);
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_users_getUsers, new hh1(this, (byte) 1));
                }
                this.y0.add(0, channelParticipant);
            }
            Dialog dialog = this.visibleDialog;
            if (dialog instanceof mb) {
                ((mb) dialog).U0(this.y0);
            }
        }
    }

    @Override
    public final View createView(Context context) {
        ArrayList arrayList = this.h;
        if (arrayList.isEmpty()) {
            for (int i = 0; i < 8; i++) {
                arrayList.add(new bf2(context, this.currentAccount));
            }
        }
        this.Y = false;
        this.hasOwnBackground = true;
        j6c.G(context, false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setCastShadows(false);
        this.actionBar.setBackground(null);
        this.actionBar.setOccupyStatusBar(!cm.R1());
        this.actionBar.setBackButtonDrawable(new af0(false));
        this.actionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 21));
        db2 db2Var = new db2(context, null, false, null);
        this.M = db2Var;
        mu1 mu1Var = db2Var.h;
        if (mu1Var != null) {
            mu1Var.setTextSizePx(cm.M(17.5f));
        }
        mu1 mu1Var2 = db2Var.r;
        if (mu1Var2 != null) {
            mu1Var2.setTextSizePx(cm.M(13.5f));
        }
        db2Var.p0 = true;
        this.M.setOccupyStatusBar(!cm.R1());
        this.actionBar.addView(this.M, 0, zdf.d(-2, -1.0f, 51, 54.0f, 0.0f, 52.0f, 0.0f));
        t7 a = this.actionBar.w().a(0, 2131232516);
        a.N();
        a.L = new i30(this, (byte) 1);
        this.R = a;
        a.setSearchFieldHint(on6.M0(2131745440, null));
        this.R.setSearchPaddingStart(7);
        this.M.setEnabled(false);
        db2 db2Var2 = this.M;
        TLRPC.Chat chat = this.f;
        db2Var2.setTitle(chat.title);
        this.M.setSubtitle(on6.M0(2131751033, null));
        this.M.setChatAvatar(chat);
        th1 th1Var = new th1(this, context);
        this.fragmentView = th1Var;
        this.b0 = th1Var;
        th1Var.setOccupyStatusBar(!cm.R1());
        this.b0.O(j6c.p0());
        a aVar = this.actionBar;
        qn0 o = pfe.o(this.resourceProvider);
        jn0 jn0Var = this.c;
        aVar.S(jn0Var, o, false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.L = frameLayout;
        frameLayout.setVisibility(4);
        this.b0.addView(this.L, zdf.e(-1, -2, 17));
        this.L.setOnTouchListener(new s8((byte) 22));
        LinearLayout linearLayout = new LinearLayout(context);
        this.N = linearLayout;
        linearLayout.setOrientation(1);
        ImageView imageView = new ImageView(context);
        this.O = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        this.O.setImageResource(2131231620);
        this.O.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        this.O.setVisibility(8);
        this.N.addView(this.O, zdf.t(54, 54, 17, 16, 20, 16, -4));
        this.P = new ac(context, (byte) 14);
        this.N.setBackground(j6c.e0(cm.M(12.0f), this.P, this.b0, null));
        this.P.setTextSize(1, 14.0f);
        this.P.setGravity(17);
        ac acVar = this.P;
        int i2 = j6c.Tc;
        m7c.X(acVar, i2, null);
        this.P.setPadding(cm.M(8.0f), cm.M(5.0f), cm.M(8.0f), cm.M(5.0f));
        this.N.addView(this.P, zdf.t(-2, -2, 17, 0, 0, 0, 0));
        this.L.addView(this.N, zdf.d(-2, -2.0f, 17, 20.0f, 0.0f, 20.0f, 0.0f));
        ev evVar = new ev((byte) 5, context, this);
        this.w = evVar;
        evVar.setOnItemClickListener(new uu6(this));
        this.w.setTag(1);
        this.w.setVerticalScrollBarEnabled(true);
        ev evVar2 = this.w;
        zh1 zh1Var = new zh1(this, context);
        this.I = zh1Var;
        evVar2.setAdapter(zh1Var);
        this.w.setClipToPadding(false);
        ev evVar3 = this.w;
        int i3 = cm.m;
        int i4 = this.e;
        evVar3.setPadding(0, cm.M(4.0f) + a.getCurrentActionBarHeight() + i3 + i4, 0, cm.M(60.0f) + i4 + cm.n);
        ev evVar4 = this.w;
        uh1 uh1Var = new uh1(this, this.w, this.resourceProvider);
        this.H0 = uh1Var;
        evVar4.setItemAnimator(uh1Var);
        this.H0.Q = true;
        this.w.setLayoutAnimation(null);
        zs zsVar = new zs(this);
        this.y = zsVar;
        zsVar.i1(1);
        this.y.k1(true);
        this.w.setLayoutManager(this.y);
        f87 f87Var = new f87(this.w, this.y);
        this.H = f87Var;
        f87Var.h = new ih1(this);
        f87Var.i = this.P0;
        this.b0.addView(this.w, zdf.c(-1.0f, -1));
        this.w.setOnScrollListener(new x(this));
        this.glassEngine.b(this.w);
        int i5 = this.l0;
        if (i5 != -1) {
            this.y.g1(i5, this.m0);
            this.l0 = -1;
        }
        s12 s12Var = new s12(context);
        this.a0 = s12Var;
        s12Var.setup(this.b);
        this.a0.setFadeZoneTop(cm.M(2.0f) + a.getCurrentActionBarHeight() + cm.m);
        this.a0.setFadeHeightTop(cm.M(60.0f));
        this.a0.setFadeZoneBottom(cm.M(7.0f) + cm.M(44.0f) + cm.M(9.0f) + cm.n);
        this.a0.setFadeHeightBottom(cm.M(60.0f));
        this.b0.addView(this.a0, zdf.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.n = frameLayout2;
        frameLayout2.setVisibility(4);
        this.b0.addView(this.n, zdf.e(-1, -1, 51));
        View view = new View(context);
        this.r = view;
        view.setBackground(j6c.e0(cm.M(18.0f), this.r, this.b0, null));
        this.n.addView(this.r, zdf.e(36, 36, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.s = radialProgressView;
        radialProgressView.setSize(cm.M(28.0f));
        this.s.setProgressColor(j6c.v0(null, i2, false));
        this.n.addView(this.s, zdf.e(32, 32, 17));
        hn1 hn1Var = new hn1(context);
        this.Q = hn1Var;
        hn1Var.setAlpha(0.0f);
        this.Q.setImportantForAccessibility(2);
        this.b0.addView(this.Q, zdf.d(-2, -2.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        this.b0.addView(this.actionBar);
        f6c f6cVar = this.resourceProvider;
        gx1 gx1Var = new gx1(context, f6cVar, pfe.b(f6cVar), jn0Var);
        this.K = gx1Var;
        gx1Var.setTotalVisibilityFactor(1.0f);
        this.K.setTranslationY(-cm.n);
        this.K.c(4, true, false);
        gx1 gx1Var2 = this.K;
        hn0 c = gx1Var2.n.c(gx1Var2, null, false);
        c.q(gx1Var2.r);
        wz8.s(c, cm.M(22.0f), 6.0f);
        gx1Var2.w = c;
        this.b0.addView(this.K, zdf.d(-1, 56.0f, 80, 54.0f, 0.0f, 0.0f, 3.0f));
        TextView textView = new TextView(context);
        this.J = textView;
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final ci1 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                ci1 ci1Var = this.b;
                switch (b) {
                    case 0:
                        if (ci1Var.getParentActivity() != null) {
                            mb mbVar = new mb(ci1Var, ci1Var.z0, ci1Var.B0, ci1Var.f.megagroup);
                            mbVar.U0(ci1Var.y0);
                            mbVar.a2 = new ih1(ci1Var);
                            ci1Var.showDialog(mbVar);
                            return;
                        }
                        return;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ci1Var.getParentActivity());
                        boolean z = ci1Var.f.megagroup;
                        ee eeVar = alertDialog$Builder.a;
                        if (z) {
                            eeVar.X = cm.V2(on6.M0(2131750936, null));
                        } else {
                            eeVar.X = cm.V2(on6.M0(2131750935, null));
                        }
                        alertDialog$Builder.j(on6.M0(2131747437, null), null);
                        eeVar.V = on6.M0(2131750934, null);
                        ci1Var.showDialog(eeVar);
                        return;
                    default:
                        if (ci1Var.getParentActivity() != null) {
                            cm.w1(ci1Var.R.getSearchField());
                            ci1Var.showDialog((jz0) ek.o(ci1Var.getParentActivity(), new gh1(ci1Var, (byte) 0), null).b);
                            return;
                        }
                        return;
                }
            }
        });
        this.J.setTextSize(1, 15.0f);
        this.J.setTypeface(cm.o());
        m7c.X(this.J, j6c.mf, null);
        this.J.setText(on6.M0(2131745587, null));
        this.J.setPadding(cm.M(24.0f), 0, cm.M(24.0f), 0);
        this.K.getContainer().addView(this.J, zdf.e(-2, -2, 17));
        this.K.f.add(this.J);
        this.K.d(false);
        this.K.b[4] = new View.OnClickListener(this) {
            public final ci1 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                ci1 ci1Var = this.b;
                switch (b) {
                    case 0:
                        if (ci1Var.getParentActivity() != null) {
                            mb mbVar = new mb(ci1Var, ci1Var.z0, ci1Var.B0, ci1Var.f.megagroup);
                            mbVar.U0(ci1Var.y0);
                            mbVar.a2 = new ih1(ci1Var);
                            ci1Var.showDialog(mbVar);
                            return;
                        }
                        return;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ci1Var.getParentActivity());
                        boolean z = ci1Var.f.megagroup;
                        ee eeVar = alertDialog$Builder.a;
                        if (z) {
                            eeVar.X = cm.V2(on6.M0(2131750936, null));
                        } else {
                            eeVar.X = cm.V2(on6.M0(2131750935, null));
                        }
                        alertDialog$Builder.j(on6.M0(2131747437, null), null);
                        eeVar.V = on6.M0(2131750934, null);
                        ci1Var.showDialog(eeVar);
                        return;
                    default:
                        if (ci1Var.getParentActivity() != null) {
                            cm.w1(ci1Var.R.getSearchField());
                            ci1Var.showDialog((jz0) ek.o(ci1Var.getParentActivity(), new gh1(ci1Var, (byte) 0), null).b);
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
        this.e0.setPadding(0, cm.M(3.0f), 0, 0);
        this.b0.addView(this.e0, zdf.e(-1, 51, 80));
        ImageView imageView2 = new ImageView(context);
        this.f0 = imageView2;
        imageView2.setScaleType(scaleType);
        this.f0.setImageResource(2131232090);
        m7c.s(this.f0, j6c.jf, null, PorterDuff.Mode.MULTIPLY);
        this.e0.addView(this.f0, zdf.e(48, 48, 53));
        this.f0.setOnClickListener(new View.OnClickListener(this) {
            public final ci1 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                ci1 ci1Var = this.b;
                switch (b) {
                    case 0:
                        if (ci1Var.getParentActivity() != null) {
                            mb mbVar = new mb(ci1Var, ci1Var.z0, ci1Var.B0, ci1Var.f.megagroup);
                            mbVar.U0(ci1Var.y0);
                            mbVar.a2 = new ih1(ci1Var);
                            ci1Var.showDialog(mbVar);
                            return;
                        }
                        return;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ci1Var.getParentActivity());
                        boolean z = ci1Var.f.megagroup;
                        ee eeVar = alertDialog$Builder.a;
                        if (z) {
                            eeVar.X = cm.V2(on6.M0(2131750936, null));
                        } else {
                            eeVar.X = cm.V2(on6.M0(2131750935, null));
                        }
                        alertDialog$Builder.j(on6.M0(2131747437, null), null);
                        eeVar.V = on6.M0(2131750934, null);
                        ci1Var.showDialog(eeVar);
                        return;
                    default:
                        if (ci1Var.getParentActivity() != null) {
                            cm.w1(ci1Var.R.getSearchField());
                            ci1Var.showDialog((jz0) ek.o(ci1Var.getParentActivity(), new gh1(ci1Var, (byte) 0), null).b);
                            return;
                        }
                        return;
                }
            }
        });
        t3b t3bVar = new t3b(context);
        this.g0 = t3bVar;
        m7c.W(t3bVar, j6c.kf, null);
        this.g0.setTextSize(15);
        this.g0.setTypeface(cm.o());
        this.e0.addView(this.g0, zdf.d(-1, -2.0f, 19, 108.0f, 0.0f, 0.0f, 0.0f));
        this.I.D(true);
        if (this.w0 && this.s0.isEmpty()) {
            cm.W3(this.n, true, 0.3f, true, true);
            this.w.setEmptyView(null);
        } else {
            cm.W3(this.n, false, 0.3f, true, true);
            this.w.setEmptyView(this.L);
        }
        ev evVar5 = this.w;
        evVar5.a2 = true;
        evVar5.b2 = true;
        UndoView undoView = new UndoView(context);
        this.x = undoView;
        undoView.setAdditionalTranslationY(cm.M(51.0f));
        this.b0.addView(this.x, zdf.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        o1();
        return this.fragmentView;
    }

    public final void d1(TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults) {
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        ug7 ug7Var;
        int i = 0;
        this.H0.N = false;
        i1(false);
        ep7.s1(this.currentAccount).k4(tL_channels_adminLogResults.users, false);
        ep7.s1(this.currentAccount).d4(tL_channels_adminLogResults.chats, false);
        ArrayList arrayList = this.s0;
        boolean z = false;
        for (int i2 = 0; i2 < tL_channels_adminLogResults.events.size(); i2++) {
            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = tL_channels_adminLogResults.events.get(i2);
            long j = tL_channelAdminLogEvent.id;
            cu6 cu6Var = this.p0;
            if (cu6Var.h(j) < 0) {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent.action;
                if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) {
                    TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin tL_channelAdminLogEventActionParticipantToggleAdmin = (TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) channelAdminLogEventAction;
                    if ((tL_channelAdminLogEventActionParticipantToggleAdmin.prev_participant instanceof TLRPC.TL_channelParticipantCreator) && !(tL_channelAdminLogEventActionParticipantToggleAdmin.new_participant instanceof TLRPC.TL_channelParticipantCreator)) {
                    }
                }
                this.S = Math.min(this.S, tL_channelAdminLogEvent.id);
                ug7 ug7Var2 = new ug7(this.currentAccount, tL_channelAdminLogEvent, arrayList, this.r0, this.f, this.X, false);
                if (ug7Var2.U != ed2.y) {
                    cu6Var.k(tL_channelAdminLogEvent.id, ug7Var2);
                }
                z = true;
            }
        }
        arrayList.size();
        ArrayList arrayList2 = new ArrayList();
        for (int size = arrayList.size(); size < arrayList.size(); size++) {
            ug7 ug7Var3 = (ug7) arrayList.get(size);
            if (ug7Var3 != null && ug7Var3.U != ed2.a && ug7Var3.M1() >= 0) {
                this.q0.k(ug7Var3.M1(), ug7Var3);
            }
            if (ug7Var3 != null && (message = ug7Var3.k) != null && (messageReplyHeader = message.reply_to) != null) {
                if (messageReplyHeader.reply_to_peer_id == null) {
                    int i3 = 0;
                    while (true) {
                        if (i3 < arrayList.size()) {
                            if (size != i3) {
                                ug7Var = (ug7) arrayList.get(i3);
                                if (ug7Var.U != ed2.b && ug7Var.M1() == messageReplyHeader.reply_to_msg_id) {
                                    break;
                                }
                            }
                            i3++;
                        } else {
                            ug7Var = null;
                            break;
                        }
                    }
                    if (ug7Var != null) {
                        ug7Var3.C = ug7Var;
                    }
                }
                arrayList2.add(ug7Var3);
            }
        }
        if (!arrayList2.isEmpty()) {
            l47.d0(this.currentAccount).Z0(arrayList2, -this.f.id, 0, 0L, new lh1(this, (byte) 1), getClassGuid(), null);
        }
        W0();
        this.w0 = false;
        if (!z) {
            this.v0 = true;
        }
        cm.W3(this.n, false, 0.3f, true, true);
        this.w.setEmptyView(this.L);
        zh1 zh1Var = this.I;
        if (zh1Var != null) {
            zh1Var.f();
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
        bf2 bf2Var;
        ug7 messageObject;
        bf2 bf2Var2;
        ug7 messageObject2;
        bf2 bf2Var3;
        ug7 messageObject3;
        boolean z;
        if (i == v18.n4) {
            ev evVar = this.w;
            if (evVar != null) {
                evVar.m1();
                return;
            }
            return;
        }
        if (i == v18.j2) {
            if (((ug7) objArr[0]).l4()) {
                MediaController.x().o0(V0(true), this.i0, this.h0, true);
                int childCount = this.w.getChildCount();
                int i3 = 0;
                while (true) {
                    if (i3 < childCount) {
                        View childAt = this.w.getChildAt(i3);
                        if (childAt instanceof bf2) {
                            bf2 bf2Var4 = (bf2) childAt;
                            ug7 messageObject4 = bf2Var4.getMessageObject();
                            if (this.h0 != null && messageObject4.l4() && MediaController.x().H(messageObject4)) {
                                ImageReceiver photoImage = bf2Var4.getPhotoImage();
                                this.h0.setTranslationX(photoImage.O0);
                                this.h0.setTranslationY(bf2Var4.getTop() + this.fragmentView.getPaddingTop() + photoImage.P0);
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
                    ug7 ug7Var = MediaController.x().y0;
                    if (!z) {
                        this.h0.setTranslationY((-cm.u) - 100);
                        this.fragmentView.invalidate();
                        if (ug7Var != null && ug7Var.l4() && (this.Z || MediaController.x().L0 != null)) {
                            MediaController.x().i0(false);
                        }
                    } else {
                        MediaController.x().i0(true);
                    }
                }
            }
            ev evVar2 = this.w;
            if (evVar2 != null) {
                int childCount2 = evVar2.getChildCount();
                for (int i4 = 0; i4 < childCount2; i4++) {
                    View childAt2 = this.w.getChildAt(i4);
                    if ((childAt2 instanceof bf2) && (messageObject3 = (bf2Var3 = (bf2) childAt2).getMessageObject()) != null) {
                        if (!ug7.W4(messageObject3.k) && !messageObject3.N3()) {
                            if (messageObject3.l4()) {
                                bf2Var3.n0(null, false);
                                if (!MediaController.x().H(messageObject3) && messageObject3.b0 != 0.0f) {
                                    messageObject3.M5();
                                    bf2Var3.invalidate();
                                }
                            }
                        } else {
                            bf2Var3.Y3(false, true, false);
                        }
                    }
                }
            }
        } else if (i != v18.h2 && i != v18.i2) {
            if (i == v18.g2) {
                Integer num = (Integer) objArr[0];
                ev evVar3 = this.w;
                if (evVar3 != null) {
                    int childCount3 = evVar3.getChildCount();
                    for (int i5 = 0; i5 < childCount3; i5++) {
                        View childAt3 = this.w.getChildAt(i5);
                        if ((childAt3 instanceof bf2) && (messageObject2 = (bf2Var2 = (bf2) childAt3).getMessageObject()) != null && messageObject2.f1() == num.intValue()) {
                            ug7 ug7Var2 = MediaController.x().y0;
                            if (ug7Var2 != null) {
                                messageObject2.b0 = ug7Var2.b0;
                                messageObject2.i0 = ug7Var2.i0;
                                messageObject2.j0 = ug7Var2.j0;
                                bf2Var2.d4();
                                return;
                            }
                            return;
                        }
                    }
                }
            } else if (i == v18.E4 && this.fragmentView != null) {
                this.b0.O(j6c.p0());
                this.r.invalidate();
                ac acVar = this.P;
                if (acVar != null) {
                    acVar.invalidate();
                }
                this.w.m1();
            }
        } else {
            ev evVar4 = this.w;
            if (evVar4 != null) {
                int childCount4 = evVar4.getChildCount();
                for (int i6 = 0; i6 < childCount4; i6++) {
                    View childAt4 = this.w.getChildAt(i6);
                    if ((childAt4 instanceof bf2) && (messageObject = (bf2Var = (bf2) childAt4).getMessageObject()) != null) {
                        if (!ug7.W4(messageObject.k) && !messageObject.N3()) {
                            if (messageObject.l4() && !MediaController.x().H(messageObject)) {
                                bf2Var.n0(null, true);
                            }
                        } else {
                            bf2Var.Y3(false, true, false);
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

    public final void e1(TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults) {
        TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent;
        this.x0 = false;
        this.H0.N = false;
        i1(false);
        ep7.s1(this.currentAccount).k4(tL_channels_adminLogResults.users, false);
        ep7.s1(this.currentAccount).d4(tL_channels_adminLogResults.chats, false);
        ArrayList arrayList = new ArrayList();
        HashMap hashMap = new HashMap();
        boolean z = false;
        for (int i = 0; i < tL_channels_adminLogResults.events.size(); i++) {
            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent2 = tL_channels_adminLogResults.events.get(i);
            long j = tL_channelAdminLogEvent2.id;
            cu6 cu6Var = this.p0;
            if (cu6Var.h(j) < 0) {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent2.action;
                if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) {
                    TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin tL_channelAdminLogEventActionParticipantToggleAdmin = (TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) channelAdminLogEventAction;
                    if ((tL_channelAdminLogEventActionParticipantToggleAdmin.prev_participant instanceof TLRPC.TL_channelParticipantCreator) && !(tL_channelAdminLogEventActionParticipantToggleAdmin.new_participant instanceof TLRPC.TL_channelParticipantCreator)) {
                    }
                }
                this.S = Math.min(this.S, tL_channelAdminLogEvent2.id);
                ug7 ug7Var = new ug7(this.currentAccount, tL_channelAdminLogEvent2, arrayList, hashMap, this.f, this.X, false);
                if (ug7Var.U != ed2.y && (((tL_channelAdminLogEvent = ug7Var.L1) == null || !(tL_channelAdminLogEvent.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) && !cu6Var.d(tL_channelAdminLogEvent2.id))) {
                    this.s0.add(0, ug7Var);
                    cu6Var.k(tL_channelAdminLogEvent2.id, ug7Var);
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
        zh1 zh1Var;
        if (!this.w0) {
            ArrayList arrayList = this.s0;
            if (z) {
                this.S = Long.MAX_VALUE;
                FrameLayout frameLayout = this.n;
                if (frameLayout != null) {
                    cm.W3(frameLayout, true, 0.3f, true, true);
                    this.L.setVisibility(4);
                    this.w.setEmptyView(null);
                }
                this.p0.b();
                arrayList.clear();
                this.r0.clear();
                W0();
            }
            this.w0 = true;
            TLRPC.TL_channels_getAdminLog tL_channels_getAdminLog = new TLRPC.TL_channels_getAdminLog();
            tL_channels_getAdminLog.channel = ep7.i1(this.f);
            tL_channels_getAdminLog.q = this.A0;
            tL_channels_getAdminLog.limit = 50;
            if (!z && !arrayList.isEmpty()) {
                tL_channels_getAdminLog.max_id = this.S;
            } else {
                tL_channels_getAdminLog.max_id = 0L;
            }
            tL_channels_getAdminLog.min_id = 0L;
            TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter = this.z0;
            if (tL_channelAdminLogEventsFilter != null) {
                tL_channels_getAdminLog.flags |= 1;
                tL_channels_getAdminLog.events_filter = tL_channelAdminLogEventsFilter;
            }
            if (this.B0 != null) {
                tL_channels_getAdminLog.flags |= 2;
                for (int i = 0; i < this.B0.m(); i++) {
                    tL_channels_getAdminLog.admins.add(ep7.s1(this.currentAccount).q1((TLRPC.User) this.B0.n(i)));
                }
            }
            o1();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_getAdminLog, new hh1(this, (byte) 3));
            if (z && (zh1Var = this.I) != null) {
                zh1Var.f();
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
        arrayList.add(new o7c(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.ye));
        arrayList.add(new o7c(this.actionBar, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.A8));
        arrayList.add(new o7c(this.actionBar, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.y8));
        arrayList.add(new o7c(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.z8));
        arrayList.add(new o7c(this.M.getTitleTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.u8));
        arrayList.add(new o7c(this.w, 0, new Class[]{bf2.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Mb));
        arrayList.add(new o7c(this.w, 0, new Class[]{bf2.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Hd));
        arrayList.add(new o7c(this.w, 0, new Class[]{bf2.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Nb));
        arrayList.add(new o7c(this.w, 0, new Class[]{bf2.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Pd));
        arrayList.add(new o7c(this.w, 0, new Class[]{bf2.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Tb));
        arrayList.add(new o7c(this.w, 0, new Class[]{bf2.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Qd));
        arrayList.add(new o7c(this.w, 0, new Class[]{bf2.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Ub));
        arrayList.add(new o7c(this.w, 0, new Class[]{bf2.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.hc));
        arrayList.add(new o7c(this.w, 0, new Class[]{bf2.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.jc));
        arrayList.add(new o7c(this.w, 0, new Class[]{bf2.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.ic));
        arrayList.add(new o7c(this.w, 0, new Class[]{bf2.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.af));
        arrayList.add(new o7c(this.w, 131072, new Class[]{mi2.class}, new String[]{"backgroundLayout"}, (Drawable[]) null, (n7c) null, j6c.rf));
        View view = this.r;
        int i = j6c.Wc;
        arrayList.add(new o7c(view, 536870912, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i));
        arrayList.add(new o7c(this.P, 536870912, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i));
        return arrayList;
    }

    public final void h1() {
        if (this.x0) {
            return;
        }
        this.x0 = true;
        TLRPC.TL_channels_getAdminLog tL_channels_getAdminLog = new TLRPC.TL_channels_getAdminLog();
        tL_channels_getAdminLog.channel = ep7.i1(this.f);
        tL_channels_getAdminLog.q = this.A0;
        tL_channels_getAdminLog.limit = 10;
        tL_channels_getAdminLog.max_id = 0L;
        tL_channels_getAdminLog.min_id = 0L;
        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter = this.z0;
        if (tL_channelAdminLogEventsFilter != null) {
            tL_channels_getAdminLog.flags |= 1;
            tL_channels_getAdminLog.events_filter = tL_channelAdminLogEventsFilter;
        }
        if (this.B0 != null) {
            tL_channels_getAdminLog.flags |= 2;
            for (int i = 0; i < this.B0.m(); i++) {
                tL_channels_getAdminLog.admins.add(ep7.s1(this.currentAccount).q1((TLRPC.User) this.B0.n(i)));
            }
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_getAdminLog, new hh1(this, (byte) 0));
    }

    public final void i1(boolean z) {
        int i;
        long j;
        ev evVar = this.w;
        if (evVar != null && this.y != null && evVar.getChildCount() > 0) {
            if (z) {
                i = Integer.MAX_VALUE;
            } else {
                i = Integer.MIN_VALUE;
            }
            bf2 bf2Var = null;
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
                        bf2Var = childAt;
                        i2 = U;
                    } else {
                        if (top <= i) {
                        }
                        i = childAt.getTop();
                        bf2Var = childAt;
                        i2 = U;
                    }
                }
            }
            if (bf2Var != null) {
                if (bf2Var instanceof bf2) {
                    j = bf2Var.getMessageObject().T;
                } else if (bf2Var instanceof hn1) {
                    j = bf2Var.getMessageObject().T;
                } else {
                    j = 0;
                }
                this.Q0 = j;
                this.R0 = i2;
                this.S0 = (this.w.getMeasuredHeight() - bf2Var.getBottom()) - this.w.getPaddingBottom();
            }
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final int j1(ug7 ug7Var) {
        bf2 bf2Var = this.N0;
        if (bf2Var != null) {
            bf2Var.Yd = 0;
            bf2Var.Zd = null;
        }
        return 0;
    }

    public final void k1(defpackage.ug7 r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ci1.k1(ug7):void");
    }

    public final void m1(TLRPC.TL_messages_exportedChatInvite tL_messages_exportedChatInvite, HashMap hashMap) {
        ep7 messagesController = getMessagesController();
        TLRPC.Chat chat = this.f;
        TLRPC.ChatFull N0 = messagesController.N0(chat.id);
        r46 r46Var = new r46(this.b0.getContext(), (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInvite.invite, N0, hashMap, this, N0.id, false, dg2.T(chat));
        r46Var.c2 = new sh1(this);
        r46Var.show();
    }

    public final void o1() {
        if (this.P == null) {
            return;
        }
        if (!TextUtils.isEmpty(this.A0)) {
            this.O.setVisibility(8);
            this.P.setPadding(cm.M(8.0f), cm.M(3.0f), cm.M(8.0f), cm.M(3.0f));
            this.P.setText(cm.V2(on6.M0(2131747811, null)));
        } else if (this.B0 == null && this.z0 == null) {
            this.O.setVisibility(0);
            this.P.setPadding(cm.M(16.0f), cm.M(16.0f), cm.M(16.0f), cm.M(16.0f));
            boolean z = this.f.megagroup;
            ac acVar = this.P;
            if (z) {
                SpannableStringBuilder V2 = cm.V2(on6.M0(2131750971, null));
                n1(V2);
                acVar.setText(V2);
                return;
            }
            SpannableStringBuilder V22 = cm.V2(on6.M0(2131750970, null));
            n1(V22);
            acVar.setText(V22);
        } else {
            this.O.setVisibility(8);
            this.P.setPadding(cm.M(8.0f), cm.M(3.0f), cm.M(8.0f), cm.M(3.0f));
            this.P.setText(cm.V2(on6.M0(2131747810, null)));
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
        v18.e().b(this, v18.n4);
        v18.f(this.currentAccount).b(this, v18.j2);
        v18.f(this.currentAccount).b(this, v18.i2);
        v18.f(this.currentAccount).b(this, v18.h2);
        v18.f(this.currentAccount).b(this, v18.g2);
        v18.e().b(this, v18.E4);
        f1(true);
        TLRPC.TL_channels_getParticipants tL_channels_getParticipants = new TLRPC.TL_channels_getParticipants();
        tL_channels_getParticipants.channel = ep7.i1(this.f);
        tL_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsAdmins();
        tL_channels_getParticipants.offset = 0;
        tL_channels_getParticipants.limit = 200;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_getParticipants, new hh1(this, (byte) 4)), this.classGuid);
        setBulletinDelegate(new f00((byte) 4));
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        v18.e().n(this, v18.n4);
        v18.f(this.currentAccount).n(this, v18.j2);
        v18.f(this.currentAccount).n(this, v18.i2);
        v18.f(this.currentAccount).n(this, v18.h2);
        v18.f(this.currentAccount).n(this, v18.g2);
        v18.e().n(this, v18.E4);
        this.C0.e();
    }

    @Override
    public final void onPause() {
        super.onPause();
        ai1 ai1Var = this.b0;
        if (ai1Var != null) {
            bhd bhdVar = ai1Var.w;
            if (bhdVar != null) {
                bhdVar.b(false);
            }
            ai1Var.J = true;
        }
        UndoView undoView = this.x;
        if (undoView != null) {
            undoView.d(0, true);
        }
        this.n0 = true;
        this.o0 = true;
        pp4 pp4Var = pp4.f;
        if (pp4Var != null && pp4Var.a) {
            pp4 p = pp4.p();
            if (p.a) {
                int i = xd0.J;
                ((nd0) p.d).b(false);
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
        ai1 ai1Var = this.b0;
        if (ai1Var != null) {
            bhd bhdVar = ai1Var.w;
            if (bhdVar != null) {
                bhdVar.b(true);
            }
            ai1Var.J = false;
        }
        this.n0 = false;
        T0(false);
        if (this.o0) {
            this.o0 = false;
            zh1 zh1Var = this.I;
            if (zh1Var != null) {
                zh1Var.f();
            }
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            RadialProgressView radialProgressView = this.s;
            if (radialProgressView != null) {
                radialProgressView.setProgressColor(j6c.v0(null, j6c.Tc, false));
            }
        } catch (Exception e) {
            pj4.g(e, true);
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
        hn1 hn1Var;
        ug7 messageObject;
        int i;
        ev evVar = this.w;
        if (evVar == null) {
            return;
        }
        int childCount = evVar.getChildCount();
        int measuredHeight = this.w.getMeasuredHeight();
        int i2 = Integer.MAX_VALUE;
        boolean z = false;
        int i3 = Integer.MAX_VALUE;
        boolean z2 = false;
        bf2 bf2Var = null;
        View view = null;
        View view2 = null;
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = this.w.getChildAt(i4);
            if (childAt instanceof jf2) {
                jf2 jf2Var = (jf2) childAt;
                float y = (childAt.getY() + this.actionBar.getMeasuredHeight()) - this.b0.getBackgroundTranslationY();
                int backgroundSizeY = this.b0.getBackgroundSizeY();
                jf2Var.f = y;
                jf2Var.h = backgroundSizeY;
            } else if (childAt instanceof bf2) {
                bf2 bf2Var2 = (bf2) childAt;
                int top = bf2Var2.getTop();
                bf2Var2.getBottom();
                if (top >= 0) {
                    i = 0;
                } else {
                    i = -top;
                }
                int measuredHeight2 = bf2Var2.getMeasuredHeight();
                if (measuredHeight2 > measuredHeight) {
                    measuredHeight2 = i + measuredHeight;
                }
                bf2Var2.K3(i, measuredHeight2 - i, (this.b0.getHeightWithKeyboard() - cm.M(48.0f)) - this.w.getTop(), 0.0f, (childAt.getY() + this.actionBar.getMeasuredHeight()) - this.b0.getBackgroundTranslationY(), this.b0.getMeasuredWidth(), this.b0.getBackgroundSizeY(), 0, 0, 0);
                ug7 messageObject2 = bf2Var2.getMessageObject();
                if (this.h0 != null && messageObject2.l4() && MediaController.x().H(messageObject2)) {
                    ImageReceiver photoImage = bf2Var2.getPhotoImage();
                    this.h0.setTranslationX(photoImage.O0);
                    this.h0.setTranslationY(this.fragmentView.getPaddingTop() + top + photoImage.P0);
                    this.fragmentView.invalidate();
                    this.h0.invalidate();
                    z2 = true;
                }
            } else if (childAt instanceof hn1) {
                hn1 hn1Var2 = (hn1) childAt;
                hn1Var2.g0((childAt.getY() + this.actionBar.getMeasuredHeight()) - this.b0.getBackgroundTranslationY(), this.b0.getBackgroundSizeY());
                if (hn1Var2.V()) {
                    hn1Var2.invalidate();
                }
            }
            if (childAt.getBottom() > this.w.getPaddingTop()) {
                int bottom = childAt.getBottom();
                if (bottom < i2) {
                    if ((childAt instanceof bf2) || (childAt instanceof hn1)) {
                        bf2Var = childAt;
                    }
                    i2 = bottom;
                    view2 = childAt;
                }
                uh1 uh1Var = this.H0;
                if ((uh1Var == null || (!uh1Var.Z(childAt) && !this.H0.Y(childAt))) && (childAt instanceof hn1) && ((hn1) childAt).getMessageObject().l0) {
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
        ld ldVar = this.h0;
        if (ldVar != null) {
            if (!z2) {
                ldVar.setTranslationY((-cm.u) - 100);
                this.fragmentView.invalidate();
                ug7 ug7Var = MediaController.x().y0;
                if (ug7Var != null && ug7Var.l4() && this.Z) {
                    MediaController.x().i0(false);
                }
            } else {
                MediaController.x().i0(true);
            }
        }
        if (bf2Var != null) {
            if (bf2Var instanceof bf2) {
                messageObject = bf2Var.getMessageObject();
            } else {
                messageObject = ((hn1) bf2Var).getMessageObject();
            }
            this.Q.c0(messageObject.k.date, false, true);
        }
        this.T = false;
        if (!(view2 instanceof bf2) && !(view2 instanceof hn1)) {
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
                this.Q.setTranslationY(((-hn1Var.getMeasuredHeight()) << 1) + bottom2);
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
        ev evVar = this.w;
        if (evVar != null) {
            int childCount = evVar.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.w.getChildAt(i);
                boolean z2 = true;
                if (childAt instanceof bf2) {
                    bf2 bf2Var = (bf2) childAt;
                    ug7 messageObject = bf2Var.getMessageObject();
                    if (messageObject != null) {
                        if (!this.actionBar.B()) {
                            bf2Var.setDrawSelectionBackground(false);
                            bf2Var.q3(false, true);
                            bf2Var.s3(false, false, true);
                        }
                        if (this.L0 != Integer.MAX_VALUE && messageObject.M1() == this.L0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        bf2Var.setHighlighted(z);
                        if (this.L0 != Integer.MAX_VALUE) {
                            lh1 lh1Var = this.M0;
                            if (lh1Var != null) {
                                cm.r(lh1Var);
                            }
                            lh1 lh1Var2 = new lh1(this, (byte) 0);
                            this.M0 = lh1Var2;
                            cm.g3(lh1Var2, 1000L);
                        }
                        if (!TextUtils.isEmpty(this.A0)) {
                            bf2Var.z3(this.A0);
                        } else {
                            bf2Var.z3(null);
                        }
                        if (this.w.getScrollState() == 0) {
                            z2 = false;
                        }
                        bf2Var.setSpoilersSuppressed(z2);
                    }
                } else if (childAt instanceof hn1) {
                    hn1 hn1Var = (hn1) childAt;
                    hn1Var.setMessageObject(hn1Var.getMessageObject());
                    if (this.w.getScrollState() == 0) {
                        z2 = false;
                    }
                    hn1Var.setSpoilersSuppressed(z2);
                }
            }
        }
    }
}
