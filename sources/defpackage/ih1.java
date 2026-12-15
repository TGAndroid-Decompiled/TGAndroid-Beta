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
public final class ih1 extends e implements qv7 {
    public static int R0 = 10;
    public static final int[] S0 = {uv7.V, uv7.r, uv7.s, uv7.C, uv7.I0};
    public final HashMap A0;
    public HashMap B0;
    public boolean C0;
    public final xg1 D0;
    public n27 E;
    public ah1 E0;
    public fh1 F;
    public final ArrayList F0;
    public TextView G;
    public final wo6 G0;
    public nw1 H;
    public vg1 H0;
    public FrameLayout I;
    public int I0;
    public aa2 J;
    public rg1 J0;
    public LinearLayout K;
    public yd2 K0;
    public ImageView L;
    public int L0;
    public ac M;
    public final hh1 M0;
    public lm1 N;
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
    public gh1 Y;
    public db7 Z;
    public final q55 a;
    public TLRPC.ChannelParticipant a0;
    public final tm0 b;
    public FrameLayout b0;
    public final tm0 c;
    public ImageView c0;
    public final tt3 d;
    public yva d0;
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
    public final wo6 m0;
    public FrameLayout n;
    public final wo6 n0;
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
    public wo6 y0;
    public final qo z0;

    public ih1(TLRPC.Chat chat) {
        super(null);
        int M;
        int M2;
        this.h = new ArrayList();
        this.U = new int[]{2};
        this.i0 = -1;
        this.j0 = 0;
        this.k0 = true;
        this.l0 = false;
        this.m0 = new wo6();
        this.n0 = new wo6();
        this.o0 = new HashMap();
        this.p0 = new ArrayList();
        this.q0 = new ArrayList();
        this.r0 = new HashSet();
        this.w0 = null;
        this.x0 = "";
        this.z0 = new qo(S0);
        this.A0 = new HashMap();
        this.D0 = new xg1(this);
        this.F0 = new ArrayList();
        this.G0 = new wo6();
        this.I0 = Integer.MAX_VALUE;
        this.M0 = new hh1(this);
        this.O0 = -1;
        this.Q0 = new RectF();
        o45 o45Var = this.glassEngine;
        o45Var.a = new og1(this);
        ?? obj = new Object();
        this.a = obj;
        tm0 tm0Var = new tm0(obj, obj, obj);
        this.b = tm0Var;
        tm0Var.j = o45Var;
        if (Build.VERSION.SDK_INT >= 31 && joa.f()) {
            tt3 tt3Var = new tt3(false);
            this.d = tt3Var;
            this.glassEngine.a(tt3Var);
            p55 p55Var = new p55(obj);
            p55Var.d = tt3Var;
            p55Var.e = -3;
            p55Var.f = obj;
            if (bf6.e(262144)) {
                p55 p55Var2 = new p55(obj);
                p55Var2.d = tt3Var;
                p55Var2.e = -2;
                p55Var2.f = obj;
                tm0 tm0Var2 = new tm0(p55Var2, p55Var2, p55Var2);
                this.c = tm0Var2;
                tm0Var2.j = this.glassEngine;
                if (bf6.e(262144)) {
                    M2 = bm.M(8.0f);
                } else {
                    M2 = bm.M(48.0f);
                }
                tm0Var2.d = M2;
                tm0Var2.e = M2;
                tm0Var2.k = true;
                this.e = 0;
            } else {
                tm0 tm0Var3 = new tm0(p55Var, p55Var, p55Var);
                this.c = tm0Var3;
                tm0Var3.j = this.glassEngine;
                if (bf6.e(262144)) {
                    M = bm.M(8.0f);
                } else {
                    M = bm.M(48.0f);
                }
                tm0Var3.d = M;
                tm0Var3.e = M;
                this.e = bm.M(48.0f);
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

    public static int B0(ih1 ih1Var) {
        return ih1Var.currentAccount;
    }

    public static n19 Q0(CharSequence charSequence) {
        ip2[] ip2VarArr;
        if (charSequence instanceof Spannable) {
            for (ip2 ip2Var : (ip2[]) ((Spannable) charSequence).getSpans(0, charSequence.length(), ip2.class)) {
                if (ip2Var != null) {
                    Drawable drawable = ip2Var.c;
                    if (drawable instanceof n19) {
                        return (n19) drawable;
                    }
                }
            }
            return null;
        }
        return null;
    }

    public static int d0(ih1 ih1Var) {
        return ih1Var.currentAccount;
    }

    public static int e0(ih1 ih1Var) {
        return ih1Var.currentAccount;
    }

    public static void e1(int i, db7 db7Var) {
        if (db7Var == null) {
            return;
        }
        if (i <= 0) {
            TLRPC.ReplyMarkup replyMarkup = db7Var.k.reply_markup;
            if (replyMarkup instanceof TLRPC.TL_replyInlineMarkup) {
                ((TLRPC.TL_replyInlineMarkup) replyMarkup).rows.clear();
            }
            TLRPC.ReplyMarkup replyMarkup2 = db7Var.k.reply_markup;
            if (replyMarkup2 instanceof TLRPC.TL_replyKeyboardMarkup) {
                ((TLRPC.TL_replyKeyboardMarkup) replyMarkup2).rows.clear();
            }
        } else {
            TLRPC.TL_replyInlineMarkup tL_replyInlineMarkup = new TLRPC.TL_replyInlineMarkup();
            db7Var.k.reply_markup = tL_replyInlineMarkup;
            TL_keyboard.TL_keyboardInlineButtonRow tL_keyboardInlineButtonRow = new TL_keyboard.TL_keyboardInlineButtonRow();
            tL_replyInlineMarkup.rows.add(tL_keyboardInlineButtonRow);
            TL_keyboard.TL_keyboardInlineButton tL_keyboardInlineButton = new TL_keyboard.TL_keyboardInlineButton();
            tL_keyboardInlineButton.text = ki6.G(i, "EventLogExpandMore", new Object[0]);
            tL_keyboardInlineButtonRow.buttons.add(tL_keyboardInlineButton);
        }
        db7Var.m5();
    }

    public static int f0(ih1 ih1Var) {
        return ih1Var.currentAccount;
    }

    public static int g0(ih1 ih1Var) {
        return ih1Var.classGuid;
    }

    public static CharSequence g1(SpannableStringBuilder spannableStringBuilder) {
        int t = bm.t(spannableStringBuilder, "\n\n");
        if (t >= 0 && Build.VERSION.SDK_INT >= 29) {
            iw1.p();
            spannableStringBuilder.setSpan(iw1.g(bm.M(8.0f)), t + 1, t + 2, 33);
        }
        return spannableStringBuilder;
    }

    public static int h0(ih1 ih1Var) {
        return ih1Var.currentAccount;
    }

    public static int i0(ih1 ih1Var) {
        return ih1Var.currentAccount;
    }

    public static int j0(ih1 ih1Var) {
        return ih1Var.currentAccount;
    }

    public static int k0(ih1 ih1Var) {
        return ih1Var.currentAccount;
    }

    public static int m0(ih1 ih1Var) {
        return ih1Var.currentAccount;
    }

    public static int n0(ih1 ih1Var) {
        return ih1Var.currentAccount;
    }

    public static int o0(ih1 ih1Var) {
        return ih1Var.currentAccount;
    }

    public static int p0(ih1 ih1Var) {
        return ih1Var.currentAccount;
    }

    public static int q0(ih1 ih1Var) {
        return ih1Var.classGuid;
    }

    public static a x0(ih1 ih1Var) {
        return ih1Var.actionBar;
    }

    public static a y0(ih1 ih1Var) {
        return ih1Var.actionBar;
    }

    public static a z0(ih1 ih1Var) {
        return ih1Var.actionBar;
    }

    public final db7 J0(long j, long j2, ArrayList arrayList, boolean z, boolean z2) {
        db7 db7Var;
        db7 db7Var2;
        String str;
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.q0;
            db7Var = null;
            if (i < arrayList2.size()) {
                db7Var2 = (db7) arrayList2.get(i);
                if (db7Var2 != null && db7Var2.U == bc2.b && db7Var2.J0 == j) {
                    break;
                }
                i++;
            } else {
                db7Var2 = null;
                break;
            }
        }
        if (db7Var2 == null) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.dialog_id = -this.f.id;
            tL_message.id = -1;
            try {
                tL_message.date = ((db7) arrayList.get(0)).k.date;
            } catch (Exception e) {
                cg4.g(e, true);
            }
            db7Var2 = new db7(this.currentAccount, tL_message, false, false);
        }
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j2));
        db7Var2.U = bc2.b;
        if (z2 && arrayList.size() > 1) {
            db7Var2.J0 = j;
        } else {
            db7Var2.J0 = -1L;
        }
        String join = TextUtils.join(", ", Collection.EL.stream(arrayList).map(new h10((byte) 2)).distinct().map(new pg1(this, (byte) 0)).filter(new yh((byte) 2)).limit(4L).toArray());
        if (z2) {
            str = "EventLogDeletedMultipleMessagesToExpand";
        } else {
            str = "EventLogDeletedMultipleMessages";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(db7.H5(ki6.G(arrayList.size(), str, join), "un1", X1));
        if (z2 && arrayList.size() > 1) {
            n19 Q0 = Q0(db7Var2.v);
            int i2 = 2131750994;
            if (Q0 == null) {
                if (z) {
                    i2 = 2131750995;
                }
                Q0 = new n19(ki6.M0(i2, null));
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
                    i2 = 2131750995;
                }
                ioVar2.t(ki6.M0(i2, null), false, true);
            }
            Q0.setBounds(0, 0, Q0.getIntrinsicWidth(), bm.M(17.33f));
            spannableStringBuilder.append((CharSequence) " S");
            spannableStringBuilder.setSpan(new ip2(0, Q0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        db7Var2.v = spannableStringBuilder;
        if (arrayList.size() > 0) {
            db7Var = (db7) o40.h(1, arrayList);
        }
        if (db7Var != null) {
            long j3 = db7Var.T;
            wo6 wo6Var = this.G0;
            if (!wo6Var.d(j3)) {
                long j4 = db7Var.T;
                int i3 = R0;
                R0 = i3 + 1;
                wo6Var.k(j4, Integer.valueOf(i3));
            }
            db7Var2.m1 = ((Integer) wo6Var.f(db7Var.T)).intValue();
        }
        return db7Var2;
    }

    public final void K0(android.os.Bundle r6, long r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ih1.K0(android.os.Bundle, long):void");
    }

    public final void L0(db7 db7Var) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = ki6.M0(2131689472, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        alertDialog$Builder.j(ki6.M0(2131747473, null), null);
        if (db7Var.D == 3) {
            deVar.U = ki6.M0(2131747824, null);
        } else {
            deVar.U = ki6.a0(null, null, 2131747851, db7Var.F0().mime_type);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ih1.N0(android.view.View, float, float):boolean");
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
                this.e0.addView(this.f0, l3f.c(-1.0f, -1));
            }
            TextureView textureView = new TextureView(getParentActivity());
            this.g0 = textureView;
            textureView.setOpaque(false);
            this.f0.addView(this.g0, l3f.c(-1.0f, -1));
        }
        if (this.e0.getParent() == null) {
            gh1 gh1Var = this.Y;
            kd kdVar2 = this.e0;
            int i = bm.u;
            gh1Var.addView(kdVar2, 1, new FrameLayout.LayoutParams(i, i));
        }
        this.e0.setVisibility(4);
        this.f0.setDrawingReady(false);
        return this.g0;
    }

    public final void P0() {
        long j;
        db7 db7Var;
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
                db7 db7Var2 = (db7) arrayList4.get(i3);
                if (db7Var2 != null && (tL_channelAdminLogEvent2 = db7Var2.L1) != null && (tL_channelAdminLogEvent2.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) {
                    j = tL_channelAdminLogEvent2.user_id;
                } else {
                    j = 0;
                }
                if (db7Var2.m1 <= 0) {
                    int i4 = R0;
                    R0 = i4 + 1;
                    db7Var2.m1 = i4;
                }
                int i5 = i3 + 1;
                if (i5 < arrayList4.size()) {
                    db7Var = (db7) arrayList4.get(i5);
                } else {
                    db7Var = null;
                }
                if (db7Var != null && (tL_channelAdminLogEvent = db7Var.L1) != null && (tL_channelAdminLogEvent.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) {
                    j2 = tL_channelAdminLogEvent.user_id;
                } else {
                    j2 = 0;
                }
                if (j != 0) {
                    arrayList3.add(db7Var2);
                } else {
                    arrayList2.add(db7Var2);
                }
                if (j != j2 && !arrayList3.isEmpty()) {
                    TLRPC.ReplyMarkup replyMarkup = db7Var2.k.reply_markup;
                    if ((replyMarkup instanceof TLRPC.TL_replyInlineMarkup) && !((TLRPC.TL_replyInlineMarkup) replyMarkup).rows.isEmpty()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    int size = arrayList2.size();
                    ArrayList arrayList5 = new ArrayList();
                    for (int size2 = arrayList3.size() - 1; size2 >= 0 && ((db7) arrayList3.get(size2)).U == bc2.b; size2--) {
                        arrayList5.add((db7) arrayList3.remove(size2));
                    }
                    if (!arrayList3.isEmpty()) {
                        db7 db7Var3 = (db7) o40.h(1, arrayList3);
                        if (TextUtils.isEmpty(this.x0) && arrayList3.size() > 3) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        Long valueOf = Long.valueOf(db7Var3.T);
                        HashSet hashSet = this.r0;
                        if (!hashSet.contains(valueOf) && z2) {
                            e1(arrayList3.size() - 1, db7Var3);
                            arrayList2.add(db7Var3);
                        } else {
                            for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                                e1(0, (db7) arrayList3.get(i6));
                            }
                            arrayList2.addAll(arrayList3);
                        }
                        TLRPC.ReplyMarkup replyMarkup2 = db7Var3.k.reply_markup;
                        if ((replyMarkup2 instanceof TLRPC.TL_replyInlineMarkup) && !((TLRPC.TL_replyInlineMarkup) replyMarkup2).rows.isEmpty()) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (z != z3) {
                            db7Var3.M1 = true;
                            fh1 fh1Var = this.F;
                            if (z) {
                                i = arrayList3.size() - 1;
                            } else {
                                i = 0;
                            }
                            fh1Var.g(i + size);
                            fh1 fh1Var2 = this.F;
                            if (z) {
                                i2 = arrayList3.size() - 1;
                            } else {
                                i2 = 0;
                            }
                            fh1Var2.g(size + i2 + 1);
                        }
                        long j3 = db7Var2.T;
                        arrayList = arrayList3;
                        arrayList2.add(J0(j3, db7Var2.L1.user_id, arrayList3, hashSet.contains(Long.valueOf(j3)), z2));
                    } else {
                        arrayList = arrayList3;
                    }
                    if (!arrayList5.isEmpty()) {
                        db7 db7Var4 = (db7) o40.h(1, arrayList5);
                        arrayList2.addAll(arrayList5);
                        arrayList2.add(J0(db7Var4.T, db7Var4.L1.user_id, arrayList5, true, false));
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
                    this.S.addListener(new o91(this, (byte) 4));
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
        tt3 tt3Var;
        if (Build.VERSION.SDK_INT >= 31 && (tt3Var = this.d) != null) {
            if (n4e.a(i, 4)) {
                y45 e = this.glassEngine.e();
                e.b(this.w.getY(), this.Y.getWidth(), this.w.getY() + this.w.getHeight());
                tt3Var.h(e);
            }
            gh1 gh1Var = this.Y;
            Objects.requireNonNull(gh1Var);
            tt3Var.e(new jc0(gh1Var, (byte) 3), this.Y.getWidth(), this.Y.getHeight());
        }
    }

    public final void T0(int r21, java.util.ArrayList r22, java.lang.Integer r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ih1.T0(int, java.util.ArrayList, java.lang.Integer):void");
    }

    public final void U0(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, View view, float f, float f2) {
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
            izb.h(gyb.A8, getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                if (arrayList4.get(i3) == null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(new l8(getParentActivity(), getResourceProvider()), l3f.o(-1, 8));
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
                        c8Var.d(getThemedColor(gyb.k7), getThemedColor(gyb.j7));
                    }
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                    c8Var.setOnClickListener(new dg(this, i3, arrayList4, (Integer) arrayList4.get(i3), (byte) 1));
                }
                i3++;
                arrayList4 = arrayList;
            }
            ug1 ug1Var = new ug1(this, this.Y.getContext(), (byte) 0);
            ug1Var.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, l3f.u(-2.0f, -2.0f, 3, 0.0f, 0.0f, 0.0f, 0.0f));
            ug1Var.setPopupWindowLayout(actionBarPopupWindow$ActionBarPopupWindowLayout);
            vg1 vg1Var = new vg1(this, ug1Var);
            this.H0 = vg1Var;
            vg1Var.e = true;
            vg1Var.c = (short) 220;
            vg1Var.setOutsideTouchable(true);
            this.H0.setClippingEnabled(true);
            this.H0.setAnimationStyle(2131755192);
            this.H0.setFocusable(true);
            ug1Var.measure(View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), Integer.MIN_VALUE));
            this.H0.setInputMethodMode(2);
            this.H0.setSoftInputMode(48);
            this.H0.getContentView().setFocusableInTouchMode(true);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
            int left = (((view.getLeft() + ((int) f)) - ug1Var.getMeasuredWidth()) + rect.left) - bm.M(28.0f);
            if (left < bm.M(6.0f)) {
                left = bm.M(6.0f);
            } else if (left > (this.w.getMeasuredWidth() - bm.M(6.0f)) - ug1Var.getMeasuredWidth()) {
                left = (this.w.getMeasuredWidth() - bm.M(6.0f)) - ug1Var.getMeasuredWidth();
            }
            if (bm.R1()) {
                int[] iArr = new int[2];
                this.fragmentView.getLocationInWindow(iArr);
                left += iArr[0];
            }
            int height = this.Y.getHeight();
            int M = bm.M(48.0f) + ug1Var.getMeasuredHeight();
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
            ug1Var.setMaxHeight(height - i);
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
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_users_getUsers, new ng1(this, (byte) 1));
                }
                this.v0.add(0, channelParticipant);
            }
            Dialog dialog = this.visibleDialog;
            if (dialog instanceof mb) {
                ((mb) dialog).U0(this.v0);
            }
        }
    }

    public final void W0(TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults) {
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        db7 db7Var;
        int i = 0;
        this.E0.N = false;
        b1(false);
        oj7.s1(this.currentAccount).k4(tL_channels_adminLogResults.users, false);
        oj7.s1(this.currentAccount).d4(tL_channels_adminLogResults.chats, false);
        ArrayList arrayList = this.p0;
        boolean z = false;
        for (int i2 = 0; i2 < tL_channels_adminLogResults.events.size(); i2++) {
            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = tL_channels_adminLogResults.events.get(i2);
            long j = tL_channelAdminLogEvent.id;
            wo6 wo6Var = this.m0;
            if (wo6Var.h(j) < 0) {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent.action;
                if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) {
                    TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin tL_channelAdminLogEventActionParticipantToggleAdmin = (TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) channelAdminLogEventAction;
                    if ((tL_channelAdminLogEventActionParticipantToggleAdmin.prev_participant instanceof TLRPC.TL_channelParticipantCreator) && !(tL_channelAdminLogEventActionParticipantToggleAdmin.new_participant instanceof TLRPC.TL_channelParticipantCreator)) {
                    }
                }
                this.P = Math.min(this.P, tL_channelAdminLogEvent.id);
                db7 db7Var2 = new db7(this.currentAccount, tL_channelAdminLogEvent, arrayList, this.o0, this.f, this.U, false);
                if (db7Var2.U != bc2.y) {
                    wo6Var.k(tL_channelAdminLogEvent.id, db7Var2);
                }
                z = true;
            }
        }
        arrayList.size();
        ArrayList arrayList2 = new ArrayList();
        for (int size = arrayList.size(); size < arrayList.size(); size++) {
            db7 db7Var3 = (db7) arrayList.get(size);
            if (db7Var3 != null && db7Var3.U != bc2.a && db7Var3.M1() >= 0) {
                this.n0.k(db7Var3.M1(), db7Var3);
            }
            if (db7Var3 != null && (message = db7Var3.k) != null && (messageReplyHeader = message.reply_to) != null) {
                if (messageReplyHeader.reply_to_peer_id == null) {
                    int i3 = 0;
                    while (true) {
                        if (i3 < arrayList.size()) {
                            if (size != i3) {
                                db7Var = (db7) arrayList.get(i3);
                                if (db7Var.U != bc2.b && db7Var.M1() == messageReplyHeader.reply_to_msg_id) {
                                    break;
                                }
                            }
                            i3++;
                        } else {
                            db7Var = null;
                            break;
                        }
                    }
                    if (db7Var != null) {
                        db7Var3.C = db7Var;
                    }
                }
                arrayList2.add(db7Var3);
            }
        }
        if (!arrayList2.isEmpty()) {
            sy6.d0(this.currentAccount).Z0(arrayList2, -this.f.id, 0, 0L, new rg1(this, (byte) 1), getClassGuid(), null);
        }
        P0();
        this.t0 = false;
        if (!z) {
            this.s0 = true;
        }
        bm.W3(this.n, false, 0.3f, true, true);
        this.w.setEmptyView(this.I);
        fh1 fh1Var = this.F;
        if (fh1Var != null) {
            fh1Var.f();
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
        oj7.s1(this.currentAccount).k4(tL_channels_adminLogResults.users, false);
        oj7.s1(this.currentAccount).d4(tL_channels_adminLogResults.chats, false);
        ArrayList arrayList = new ArrayList();
        HashMap hashMap = new HashMap();
        boolean z = false;
        for (int i = 0; i < tL_channels_adminLogResults.events.size(); i++) {
            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent2 = tL_channels_adminLogResults.events.get(i);
            long j = tL_channelAdminLogEvent2.id;
            wo6 wo6Var = this.m0;
            if (wo6Var.h(j) < 0) {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent2.action;
                if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) {
                    TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin tL_channelAdminLogEventActionParticipantToggleAdmin = (TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) channelAdminLogEventAction;
                    if ((tL_channelAdminLogEventActionParticipantToggleAdmin.prev_participant instanceof TLRPC.TL_channelParticipantCreator) && !(tL_channelAdminLogEventActionParticipantToggleAdmin.new_participant instanceof TLRPC.TL_channelParticipantCreator)) {
                    }
                }
                this.P = Math.min(this.P, tL_channelAdminLogEvent2.id);
                db7 db7Var = new db7(this.currentAccount, tL_channelAdminLogEvent2, arrayList, hashMap, this.f, this.U, false);
                if (db7Var.U != bc2.y && (((tL_channelAdminLogEvent = db7Var.L1) == null || !(tL_channelAdminLogEvent.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) && !wo6Var.d(tL_channelAdminLogEvent2.id))) {
                    this.p0.add(0, db7Var);
                    wo6Var.k(tL_channelAdminLogEvent2.id, db7Var);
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
        fh1 fh1Var;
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
                P0();
            }
            this.t0 = true;
            TLRPC.TL_channels_getAdminLog tL_channels_getAdminLog = new TLRPC.TL_channels_getAdminLog();
            tL_channels_getAdminLog.channel = oj7.i1(this.f);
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
                    tL_channels_getAdminLog.admins.add(oj7.s1(this.currentAccount).q1((TLRPC.User) this.y0.n(i)));
                }
            }
            h1();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_getAdminLog, new ng1(this, (byte) 3));
            if (z && (fh1Var = this.F) != null) {
                fh1Var.f();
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
        tL_channels_getAdminLog.channel = oj7.i1(this.f);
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
                tL_channels_getAdminLog.admins.add(oj7.s1(this.currentAccount).q1((TLRPC.User) this.y0.n(i)));
            }
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_getAdminLog, new ng1(this, (byte) 0));
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(gyb.qj));
        hashSet.add(Integer.valueOf(gyb.pj));
        hashSet.add(Integer.valueOf(gyb.oj));
        hashSet.add(Integer.valueOf(gyb.qf));
        hashSet.add(Integer.valueOf(gyb.pf));
        hashSet.add(Integer.valueOf(gyb.Ac));
        hashSet.add(Integer.valueOf(gyb.bf));
        hashSet.add(Integer.valueOf(gyb.Cc));
        hashSet.add(Integer.valueOf(gyb.Bc));
        hashSet.add(Integer.valueOf(gyb.df));
        hashSet.add(Integer.valueOf(gyb.cf));
        hashSet.add(Integer.valueOf(gyb.gd));
        hashSet.add(Integer.valueOf(gyb.Ue));
        hashSet.add(Integer.valueOf(gyb.fd));
        hashSet.add(Integer.valueOf(gyb.Te));
        hashSet.add(Integer.valueOf(gyb.Bb));
        hashSet.add(Integer.valueOf(gyb.zc));
        hashSet.add(Integer.valueOf(gyb.Ab));
        hashSet.add(Integer.valueOf(gyb.yc));
        hashSet.add(Integer.valueOf(gyb.Lb));
        hashSet.add(Integer.valueOf(gyb.Fd));
        hashSet.add(Integer.valueOf(gyb.ve));
        hashSet.add(Integer.valueOf(gyb.wc));
        hashSet.add(Integer.valueOf(gyb.ue));
        hashSet.add(Integer.valueOf(gyb.vc));
        hashSet.add(Integer.valueOf(gyb.te));
        hashSet.add(Integer.valueOf(gyb.uc));
        hashSet.add(Integer.valueOf(gyb.se));
        hashSet.add(Integer.valueOf(gyb.tc));
        hashSet.add(Integer.valueOf(gyb.re));
        hashSet.add(Integer.valueOf(gyb.sc));
        hashSet.add(Integer.valueOf(gyb.qe));
        hashSet.add(Integer.valueOf(gyb.rc));
        hashSet.add(Integer.valueOf(gyb.pe));
        hashSet.add(Integer.valueOf(gyb.qc));
        hashSet.add(Integer.valueOf(gyb.oe));
        hashSet.add(Integer.valueOf(gyb.pc));
        hashSet.add(Integer.valueOf(gyb.ne));
        hashSet.add(Integer.valueOf(gyb.oc));
        hashSet.add(Integer.valueOf(gyb.me));
        hashSet.add(Integer.valueOf(gyb.nc));
        hashSet.add(Integer.valueOf(gyb.le));
        hashSet.add(Integer.valueOf(gyb.mc));
        hashSet.add(Integer.valueOf(gyb.ke));
        hashSet.add(Integer.valueOf(gyb.lc));
        hashSet.add(Integer.valueOf(gyb.je));
        hashSet.add(Integer.valueOf(gyb.kc));
        hashSet.add(Integer.valueOf(gyb.ge));
        hashSet.add(Integer.valueOf(gyb.ie));
        hashSet.add(Integer.valueOf(gyb.he));
        hashSet.add(Integer.valueOf(gyb.fe));
        hashSet.add(Integer.valueOf(gyb.gc));
        hashSet.add(Integer.valueOf(gyb.ee));
        hashSet.add(Integer.valueOf(gyb.fc));
        hashSet.add(Integer.valueOf(gyb.de));
        hashSet.add(Integer.valueOf(gyb.ec));
        hashSet.add(Integer.valueOf(gyb.ce));
        hashSet.add(Integer.valueOf(gyb.Wb));
        hashSet.add(Integer.valueOf(gyb.ae));
        hashSet.add(Integer.valueOf(gyb.Yb));
        hashSet.add(Integer.valueOf(gyb.Zd));
        hashSet.add(Integer.valueOf(gyb.dc));
        hashSet.add(Integer.valueOf(gyb.Yd));
        hashSet.add(Integer.valueOf(gyb.Vd));
        hashSet.add(Integer.valueOf(gyb.cc));
        hashSet.add(Integer.valueOf(gyb.Ud));
        hashSet.add(Integer.valueOf(gyb.bc));
        hashSet.add(Integer.valueOf(gyb.Td));
        hashSet.add(Integer.valueOf(gyb.Sd));
        hashSet.add(Integer.valueOf(gyb.Sb));
        hashSet.add(Integer.valueOf(gyb.Od));
        hashSet.add(Integer.valueOf(gyb.Rb));
        hashSet.add(Integer.valueOf(gyb.Nd));
        hashSet.add(Integer.valueOf(gyb.Md));
        hashSet.add(Integer.valueOf(gyb.Qb));
        hashSet.add(Integer.valueOf(gyb.Ld));
        hashSet.add(Integer.valueOf(gyb.Pb));
        hashSet.add(Integer.valueOf(gyb.Kd));
        hashSet.add(Integer.valueOf(gyb.Ob));
        hashSet.add(Integer.valueOf(gyb.Jd));
        hashSet.add(Integer.valueOf(gyb.Id));
        hashSet.add(Integer.valueOf(gyb.Gd));
        hashSet.add(Integer.valueOf(gyb.Cd));
        hashSet.add(Integer.valueOf(gyb.Kb));
        hashSet.add(Integer.valueOf(gyb.Bd));
        hashSet.add(Integer.valueOf(gyb.Jb));
        hashSet.add(Integer.valueOf(gyb.zd));
        hashSet.add(Integer.valueOf(gyb.yd));
        hashSet.add(Integer.valueOf(gyb.xd));
        hashSet.add(Integer.valueOf(gyb.wd));
        hashSet.add(Integer.valueOf(gyb.Ib));
        hashSet.add(Integer.valueOf(gyb.vd));
        hashSet.add(Integer.valueOf(gyb.ud));
        hashSet.add(Integer.valueOf(gyb.td));
        hashSet.add(Integer.valueOf(gyb.rd));
        hashSet.add(Integer.valueOf(gyb.qd));
        hashSet.add(Integer.valueOf(gyb.ka));
        hashSet.add(Integer.valueOf(gyb.l7));
        hashSet.add(Integer.valueOf(gyb.tb));
        hashSet.add(Integer.valueOf(gyb.pd));
        hashSet.add(Integer.valueOf(gyb.od));
        hashSet.add(Integer.valueOf(gyb.Hb));
        hashSet.add(Integer.valueOf(gyb.Gb));
        hashSet.add(Integer.valueOf(gyb.nd));
        hashSet.add(Integer.valueOf(gyb.md));
        hashSet.add(Integer.valueOf(gyb.ld));
        hashSet.add(Integer.valueOf(gyb.Fb));
        hashSet.add(Integer.valueOf(gyb.Eb));
        hashSet.add(Integer.valueOf(gyb.kd));
        hashSet.add(Integer.valueOf(gyb.jd));
        hashSet.add(Integer.valueOf(gyb.id));
        hashSet.add(Integer.valueOf(gyb.Db));
        hashSet.add(Integer.valueOf(gyb.Cb));
        hashSet.add(Integer.valueOf(gyb.dd));
        hashSet.add(Integer.valueOf(gyb.xb));
        hashSet.add(Integer.valueOf(gyb.wb));
        hashSet.add(Integer.valueOf(gyb.vb));
        hashSet.add(Integer.valueOf(gyb.ub));
        hashSet.add(Integer.valueOf(gyb.Sc));
        hashSet.add(Integer.valueOf(gyb.Rc));
        hashSet.add(Integer.valueOf(gyb.Qc));
        hashSet.add(Integer.valueOf(gyb.Pc));
        hashSet.add(Integer.valueOf(gyb.Xc));
        hashSet.add(Integer.valueOf(gyb.Wc));
        hashSet.add(Integer.valueOf(gyb.Vc));
        hashSet.add(Integer.valueOf(gyb.Uc));
        hashSet.add(Integer.valueOf(gyb.mb));
        hashSet.add(Integer.valueOf(gyb.qb));
        hashSet.add(Integer.valueOf(gyb.pb));
        hashSet.add(Integer.valueOf(gyb.ob));
        hashSet.add(Integer.valueOf(gyb.lb));
        hashSet.add(Integer.valueOf(gyb.nb));
        hashSet.add(Integer.valueOf(gyb.na));
        hashSet.add(Integer.valueOf(gyb.Oc));
        hashSet.add(Integer.valueOf(gyb.la));
        hashSet.add(Integer.valueOf(gyb.i8));
        hashSet.add(Integer.valueOf(gyb.h8));
        hashSet.add(Integer.valueOf(gyb.g8));
        hashSet.add(Integer.valueOf(gyb.f8));
        hashSet.add(Integer.valueOf(gyb.e8));
        hashSet.add(Integer.valueOf(gyb.d8));
        hashSet.add(Integer.valueOf(gyb.c8));
        hashSet.add(Integer.valueOf(gyb.O7));
        hashSet.add(Integer.valueOf(gyb.N7));
        hashSet.add(Integer.valueOf(gyb.M7));
        hashSet.add(Integer.valueOf(gyb.L7));
        hashSet.add(Integer.valueOf(gyb.K7));
        hashSet.add(Integer.valueOf(gyb.J7));
        hashSet.add(Integer.valueOf(gyb.I7));
        hashSet.add(Integer.valueOf(gyb.D7));
        hashSet.add(Integer.valueOf(gyb.n8));
        hashSet.add(Integer.valueOf(gyb.v8));
        hashSet.add(Integer.valueOf(gyb.p8));
        hashSet.add(Integer.valueOf(gyb.m8));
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
                int T = RecyclerView.T(childAt);
                if (T >= 0) {
                    int top = childAt.getTop();
                    if (z) {
                        if (top >= i) {
                        }
                        i = childAt.getTop();
                        yd2Var = childAt;
                        i2 = T;
                    } else {
                        if (top <= i) {
                        }
                        i = childAt.getTop();
                        yd2Var = childAt;
                        i2 = T;
                    }
                }
            }
            if (yd2Var != null) {
                if (yd2Var instanceof yd2) {
                    j = yd2Var.getMessageObject().T;
                } else if (yd2Var instanceof lm1) {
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

    public final int c1(db7 db7Var) {
        yd2 yd2Var = this.K0;
        if (yd2Var != null) {
            yd2Var.Rd = 0;
            yd2Var.Sd = null;
        }
        return 0;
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
        gyb.G(context, false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setCastShadows(false);
        this.actionBar.setBackground(null);
        this.actionBar.setOccupyStatusBar(!bm.R1());
        this.actionBar.setBackButtonDrawable(new pe0(false));
        this.actionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 21));
        aa2 aa2Var = new aa2(context, null, false, null);
        this.J = aa2Var;
        ut1 ut1Var = aa2Var.h;
        if (ut1Var != null) {
            ut1Var.setTextSizePx(bm.M(17.5f));
        }
        ut1 ut1Var2 = aa2Var.r;
        if (ut1Var2 != null) {
            ut1Var2.setTextSizePx(bm.M(13.5f));
        }
        aa2Var.m0 = true;
        this.J.setOccupyStatusBar(!bm.R1());
        this.actionBar.addView(this.J, 0, l3f.d(-2, -1.0f, 51, 54.0f, 0.0f, 52.0f, 0.0f));
        t7 a = this.actionBar.x().a(0, 2131232512);
        a.N();
        a.I = new y20(this, (byte) 1);
        this.O = a;
        a.setSearchFieldHint(ki6.M0(2131745476, null));
        this.O.setSearchPaddingStart(7);
        this.J.setEnabled(false);
        aa2 aa2Var2 = this.J;
        TLRPC.Chat chat = this.f;
        aa2Var2.setTitle(chat.title);
        this.J.setSubtitle(ki6.M0(2131751033, null));
        this.J.setChatAvatar(chat);
        zg1 zg1Var = new zg1(this, context);
        this.fragmentView = zg1Var;
        this.Y = zg1Var;
        zg1Var.setOccupyStatusBar(!bm.R1());
        this.Y.P(gyb.p0());
        a aVar = this.actionBar;
        zm0 o = u4e.o(this.resourceProvider);
        tm0 tm0Var = this.c;
        aVar.T(tm0Var, o, false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.I = frameLayout;
        frameLayout.setVisibility(4);
        this.Y.addView(this.I, l3f.e(-1, -2, 17));
        this.I.setOnTouchListener(new s8((byte) 22));
        LinearLayout linearLayout = new LinearLayout(context);
        this.K = linearLayout;
        linearLayout.setOrientation(1);
        ImageView imageView = new ImageView(context);
        this.L = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        this.L.setImageResource(2131231618);
        this.L.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        this.L.setVisibility(8);
        this.K.addView(this.L, l3f.t(54, 54, 17, 16, 20, 16, -4));
        this.M = new ac(context, (byte) 14);
        this.K.setBackground(gyb.e0(bm.M(12.0f), this.M, this.Y, null));
        this.M.setTextSize(1, 14.0f);
        this.M.setGravity(17);
        ac acVar = this.M;
        int i2 = gyb.Tc;
        izb.X(acVar, i2, null);
        this.M.setPadding(bm.M(8.0f), bm.M(5.0f), bm.M(8.0f), bm.M(5.0f));
        this.K.addView(this.M, l3f.t(-2, -2, 17, 0, 0, 0, 0));
        this.I.addView(this.K, l3f.d(-2, -2.0f, 17, 20.0f, 0.0f, 20.0f, 0.0f));
        cv cvVar = new cv((byte) 5, context, this);
        this.w = cvVar;
        cvVar.setOnItemClickListener(new aj9(this));
        this.w.setTag(1);
        this.w.setVerticalScrollBarEnabled(true);
        cv cvVar2 = this.w;
        fh1 fh1Var = new fh1(this, context);
        this.F = fh1Var;
        cvVar2.setAdapter(fh1Var);
        this.w.setClipToPadding(false);
        cv cvVar3 = this.w;
        int i3 = bm.m;
        int i4 = this.e;
        cvVar3.setPadding(0, bm.M(4.0f) + a.getCurrentActionBarHeight() + i3 + i4, 0, bm.M(60.0f) + i4 + bm.n);
        cv cvVar4 = this.w;
        ah1 ah1Var = new ah1(this, this.w, this.resourceProvider);
        this.E0 = ah1Var;
        cvVar4.setItemAnimator(ah1Var);
        this.E0.Q = true;
        this.w.setLayoutAnimation(null);
        ys ysVar = new ys(this);
        this.y = ysVar;
        ysVar.i1(1);
        this.y.k1(true);
        this.w.setLayoutManager(this.y);
        n27 n27Var = new n27(this.w, this.y);
        this.E = n27Var;
        n27Var.h = new og1(this);
        n27Var.i = this.M0;
        this.Y.addView(this.w, l3f.c(-1.0f, -1));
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
        this.X.setFadeZoneTop(bm.M(2.0f) + a.getCurrentActionBarHeight() + bm.m);
        this.X.setFadeHeightTop(bm.M(60.0f));
        this.X.setFadeZoneBottom(bm.M(7.0f) + bm.M(44.0f) + bm.M(9.0f) + bm.n);
        this.X.setFadeHeightBottom(bm.M(60.0f));
        this.Y.addView(this.X, l3f.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.n = frameLayout2;
        frameLayout2.setVisibility(4);
        this.Y.addView(this.n, l3f.e(-1, -1, 51));
        View view = new View(context);
        this.r = view;
        view.setBackground(gyb.e0(bm.M(18.0f), this.r, this.Y, null));
        this.n.addView(this.r, l3f.e(36, 36, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.s = radialProgressView;
        radialProgressView.setSize(bm.M(28.0f));
        this.s.setProgressColor(gyb.v0(null, i2, false));
        this.n.addView(this.s, l3f.e(32, 32, 17));
        lm1 lm1Var = new lm1(context);
        this.N = lm1Var;
        lm1Var.setAlpha(0.0f);
        this.N.setImportantForAccessibility(2);
        this.Y.addView(this.N, l3f.d(-2, -2.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        this.Y.addView(this.actionBar);
        cyb cybVar = this.resourceProvider;
        nw1 nw1Var = new nw1(context, cybVar, u4e.b(cybVar), tm0Var);
        this.H = nw1Var;
        nw1Var.setTotalVisibilityFactor(1.0f);
        this.H.setTranslationY(-bm.n);
        this.H.c(4, true, false);
        nw1 nw1Var2 = this.H;
        rm0 c = nw1Var2.n.c(nw1Var2, null, false);
        c.q(nw1Var2.r);
        ft8.s(c, bm.M(22.0f), 6.0f);
        nw1Var2.w = c;
        this.Y.addView(this.H, l3f.d(-1, 56.0f, 80, 54.0f, 0.0f, 0.0f, 3.0f));
        TextView textView = new TextView(context);
        this.G = textView;
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final ih1 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                ih1 ih1Var = this.b;
                switch (b) {
                    case 0:
                        if (ih1Var.getParentActivity() != null) {
                            mb mbVar = new mb(ih1Var, ih1Var.w0, ih1Var.y0, ih1Var.f.megagroup);
                            mbVar.U0(ih1Var.v0);
                            mbVar.X1 = new og1(ih1Var);
                            ih1Var.showDialog(mbVar);
                            return;
                        }
                        return;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ih1Var.getParentActivity());
                        boolean z = ih1Var.f.megagroup;
                        de deVar = alertDialog$Builder.a;
                        if (z) {
                            deVar.U = bm.V2(ki6.M0(2131750936, null));
                        } else {
                            deVar.U = bm.V2(ki6.M0(2131750935, null));
                        }
                        alertDialog$Builder.j(ki6.M0(2131747473, null), null);
                        deVar.S = ki6.M0(2131750934, null);
                        ih1Var.showDialog(deVar);
                        return;
                    default:
                        if (ih1Var.getParentActivity() != null) {
                            bm.w1(ih1Var.O.getSearchField());
                            ih1Var.showDialog((vy0) dk.o(ih1Var.getParentActivity(), new mg1(ih1Var, (byte) 0), null).a);
                            return;
                        }
                        return;
                }
            }
        });
        this.G.setTextSize(1, 15.0f);
        this.G.setTypeface(bm.o());
        izb.X(this.G, gyb.mf, null);
        this.G.setText(ki6.M0(2131745623, null));
        this.G.setPadding(bm.M(24.0f), 0, bm.M(24.0f), 0);
        this.H.getContainer().addView(this.G, l3f.e(-2, -2, 17));
        this.H.f.add(this.G);
        this.H.d(false);
        this.H.b[4] = new View.OnClickListener(this) {
            public final ih1 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                ih1 ih1Var = this.b;
                switch (b) {
                    case 0:
                        if (ih1Var.getParentActivity() != null) {
                            mb mbVar = new mb(ih1Var, ih1Var.w0, ih1Var.y0, ih1Var.f.megagroup);
                            mbVar.U0(ih1Var.v0);
                            mbVar.X1 = new og1(ih1Var);
                            ih1Var.showDialog(mbVar);
                            return;
                        }
                        return;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ih1Var.getParentActivity());
                        boolean z = ih1Var.f.megagroup;
                        de deVar = alertDialog$Builder.a;
                        if (z) {
                            deVar.U = bm.V2(ki6.M0(2131750936, null));
                        } else {
                            deVar.U = bm.V2(ki6.M0(2131750935, null));
                        }
                        alertDialog$Builder.j(ki6.M0(2131747473, null), null);
                        deVar.S = ki6.M0(2131750934, null);
                        ih1Var.showDialog(deVar);
                        return;
                    default:
                        if (ih1Var.getParentActivity() != null) {
                            bm.w1(ih1Var.O.getSearchField());
                            ih1Var.showDialog((vy0) dk.o(ih1Var.getParentActivity(), new mg1(ih1Var, (byte) 0), null).a);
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
        this.Y.addView(this.b0, l3f.e(-1, 51, 80));
        ImageView imageView2 = new ImageView(context);
        this.c0 = imageView2;
        imageView2.setScaleType(scaleType);
        this.c0.setImageResource(2131232086);
        izb.s(this.c0, gyb.jf, null, PorterDuff.Mode.MULTIPLY);
        this.b0.addView(this.c0, l3f.e(48, 48, 53));
        this.c0.setOnClickListener(new View.OnClickListener(this) {
            public final ih1 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                ih1 ih1Var = this.b;
                switch (b) {
                    case 0:
                        if (ih1Var.getParentActivity() != null) {
                            mb mbVar = new mb(ih1Var, ih1Var.w0, ih1Var.y0, ih1Var.f.megagroup);
                            mbVar.U0(ih1Var.v0);
                            mbVar.X1 = new og1(ih1Var);
                            ih1Var.showDialog(mbVar);
                            return;
                        }
                        return;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ih1Var.getParentActivity());
                        boolean z = ih1Var.f.megagroup;
                        de deVar = alertDialog$Builder.a;
                        if (z) {
                            deVar.U = bm.V2(ki6.M0(2131750936, null));
                        } else {
                            deVar.U = bm.V2(ki6.M0(2131750935, null));
                        }
                        alertDialog$Builder.j(ki6.M0(2131747473, null), null);
                        deVar.S = ki6.M0(2131750934, null);
                        ih1Var.showDialog(deVar);
                        return;
                    default:
                        if (ih1Var.getParentActivity() != null) {
                            bm.w1(ih1Var.O.getSearchField());
                            ih1Var.showDialog((vy0) dk.o(ih1Var.getParentActivity(), new mg1(ih1Var, (byte) 0), null).a);
                            return;
                        }
                        return;
                }
            }
        });
        yva yvaVar = new yva(context);
        this.d0 = yvaVar;
        izb.W(yvaVar, gyb.kf, null);
        this.d0.setTextSize(15);
        this.d0.setTypeface(bm.o());
        this.b0.addView(this.d0, l3f.d(-1, -2.0f, 19, 108.0f, 0.0f, 0.0f, 0.0f));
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
        this.Y.addView(this.x, l3f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        h1();
        return this.fragmentView;
    }

    public final void d1(defpackage.db7 r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ih1.d1(db7):void");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        yd2 yd2Var;
        db7 messageObject;
        yd2 yd2Var2;
        db7 messageObject2;
        yd2 yd2Var3;
        db7 messageObject3;
        boolean z;
        if (i == uv7.n4) {
            cv cvVar = this.w;
            if (cvVar != null) {
                cvVar.m1();
                return;
            }
            return;
        }
        if (i == uv7.j2) {
            if (((db7) objArr[0]).i4()) {
                MediaController.y().o0(O0(true), this.f0, this.e0, true);
                int childCount = this.w.getChildCount();
                int i3 = 0;
                while (true) {
                    if (i3 < childCount) {
                        View childAt = this.w.getChildAt(i3);
                        if (childAt instanceof yd2) {
                            yd2 yd2Var4 = (yd2) childAt;
                            db7 messageObject4 = yd2Var4.getMessageObject();
                            if (this.e0 != null && messageObject4.i4() && MediaController.y().H(messageObject4)) {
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
                    db7 db7Var = MediaController.y().v0;
                    if (!z) {
                        this.e0.setTranslationY((-bm.u) - 100);
                        this.fragmentView.invalidate();
                        if (db7Var != null && db7Var.i4() && (this.W || MediaController.y().I0 != null)) {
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
                        if (!db7.T4(messageObject3.k) && !messageObject3.K3()) {
                            if (messageObject3.i4()) {
                                yd2Var3.o0(null, false);
                                if (!MediaController.y().H(messageObject3) && messageObject3.b0 != 0.0f) {
                                    messageObject3.J5();
                                    yd2Var3.invalidate();
                                }
                            }
                        } else {
                            yd2Var3.W3(false, true, false);
                        }
                    }
                }
            }
        } else if (i != uv7.h2 && i != uv7.i2) {
            if (i == uv7.g2) {
                Integer num = (Integer) objArr[0];
                cv cvVar3 = this.w;
                if (cvVar3 != null) {
                    int childCount3 = cvVar3.getChildCount();
                    for (int i5 = 0; i5 < childCount3; i5++) {
                        View childAt3 = this.w.getChildAt(i5);
                        if ((childAt3 instanceof yd2) && (messageObject2 = (yd2Var2 = (yd2) childAt3).getMessageObject()) != null && messageObject2.f1() == num.intValue()) {
                            db7 db7Var2 = MediaController.y().v0;
                            if (db7Var2 != null) {
                                messageObject2.b0 = db7Var2.b0;
                                messageObject2.i0 = db7Var2.i0;
                                messageObject2.j0 = db7Var2.j0;
                                yd2Var2.b4();
                                return;
                            }
                            return;
                        }
                    }
                }
            } else if (i == uv7.E4 && this.fragmentView != null) {
                this.Y.P(gyb.p0());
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
                    if ((childAt4 instanceof yd2) && (messageObject = (yd2Var = (yd2) childAt4).getMessageObject()) != null) {
                        if (!db7.T4(messageObject.k) && !messageObject.K3()) {
                            if (messageObject.i4() && !MediaController.y().H(messageObject)) {
                                yd2Var.o0(null, true);
                            }
                        } else {
                            yd2Var.W3(false, true, false);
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
        oj7 messagesController = getMessagesController();
        TLRPC.Chat chat = this.f;
        TLRPC.ChatFull N0 = messagesController.N0(chat.id);
        oz5 oz5Var = new oz5(this.Y.getContext(), (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInvite.invite, N0, hashMap, this, N0.id, false, bf2.T(chat));
        oz5Var.Z1 = new yg1(this);
        oz5Var.show();
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new kzb(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.ye));
        arrayList.add(new kzb(this.actionBar, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.A8));
        arrayList.add(new kzb(this.actionBar, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.y8));
        arrayList.add(new kzb(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.z8));
        arrayList.add(new kzb(this.J.getTitleTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.u8));
        arrayList.add(new kzb(this.w, 0, new Class[]{yd2.class}, (Paint) null, (Drawable[]) null, (jzb) null, gyb.Mb));
        arrayList.add(new kzb(this.w, 0, new Class[]{yd2.class}, (Paint) null, (Drawable[]) null, (jzb) null, gyb.Hd));
        arrayList.add(new kzb(this.w, 0, new Class[]{yd2.class}, (Paint) null, (Drawable[]) null, (jzb) null, gyb.Nb));
        arrayList.add(new kzb(this.w, 0, new Class[]{yd2.class}, (Paint) null, (Drawable[]) null, (jzb) null, gyb.Pd));
        arrayList.add(new kzb(this.w, 0, new Class[]{yd2.class}, (Paint) null, (Drawable[]) null, (jzb) null, gyb.Tb));
        arrayList.add(new kzb(this.w, 0, new Class[]{yd2.class}, (Paint) null, (Drawable[]) null, (jzb) null, gyb.Qd));
        arrayList.add(new kzb(this.w, 0, new Class[]{yd2.class}, (Paint) null, (Drawable[]) null, (jzb) null, gyb.Ub));
        arrayList.add(new kzb(this.w, 0, new Class[]{yd2.class}, (Paint) null, (Drawable[]) null, (jzb) null, gyb.hc));
        arrayList.add(new kzb(this.w, 0, new Class[]{yd2.class}, (Paint) null, (Drawable[]) null, (jzb) null, gyb.jc));
        arrayList.add(new kzb(this.w, 0, new Class[]{yd2.class}, (Paint) null, (Drawable[]) null, (jzb) null, gyb.ic));
        arrayList.add(new kzb(this.w, 0, new Class[]{yd2.class}, (Paint) null, (Drawable[]) null, (jzb) null, gyb.af));
        arrayList.add(new kzb(this.w, 131072, new Class[]{jh2.class}, new String[]{"backgroundLayout"}, (Drawable[]) null, (jzb) null, gyb.rf));
        View view = this.r;
        int i = gyb.Wc;
        arrayList.add(new kzb(view, 536870912, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, i));
        arrayList.add(new kzb(this.M, 536870912, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, i));
        return arrayList;
    }

    public final void h1() {
        if (this.M == null) {
            return;
        }
        if (!TextUtils.isEmpty(this.x0)) {
            this.L.setVisibility(8);
            this.M.setPadding(bm.M(8.0f), bm.M(3.0f), bm.M(8.0f), bm.M(3.0f));
            this.M.setText(bm.V2(ki6.M0(2131747847, null)));
        } else if (this.y0 == null && this.w0 == null) {
            this.L.setVisibility(0);
            this.M.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
            boolean z = this.f.megagroup;
            ac acVar = this.M;
            if (z) {
                SpannableStringBuilder V2 = bm.V2(ki6.M0(2131750971, null));
                g1(V2);
                acVar.setText(V2);
                return;
            }
            SpannableStringBuilder V22 = bm.V2(ki6.M0(2131750970, null));
            g1(V22);
            acVar.setText(V22);
        } else {
            this.L.setVisibility(8);
            this.M.setPadding(bm.M(8.0f), bm.M(3.0f), bm.M(8.0f), bm.M(3.0f));
            this.M.setText(bm.V2(ki6.M0(2131747846, null)));
        }
    }

    public final void i1() {
        lm1 lm1Var;
        db7 messageObject;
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
                yd2Var2.I3(i, measuredHeight2 - i, (this.Y.getHeightWithKeyboard() - bm.M(48.0f)) - this.w.getTop(), 0.0f, (childAt.getY() + this.actionBar.getMeasuredHeight()) - this.Y.getBackgroundTranslationY(), this.Y.getMeasuredWidth(), this.Y.getBackgroundSizeY(), 0, 0, 0);
                db7 messageObject2 = yd2Var2.getMessageObject();
                if (this.e0 != null && messageObject2.i4() && MediaController.y().H(messageObject2)) {
                    ImageReceiver photoImage = yd2Var2.getPhotoImage();
                    this.e0.setTranslationX(photoImage.L0);
                    this.e0.setTranslationY(this.fragmentView.getPaddingTop() + top + photoImage.M0);
                    this.fragmentView.invalidate();
                    this.e0.invalidate();
                    z2 = true;
                }
            } else if (childAt instanceof lm1) {
                lm1 lm1Var2 = (lm1) childAt;
                lm1Var2.g0((childAt.getY() + this.actionBar.getMeasuredHeight()) - this.Y.getBackgroundTranslationY(), this.Y.getBackgroundSizeY());
                if (lm1Var2.W()) {
                    lm1Var2.invalidate();
                }
            }
            if (childAt.getBottom() > this.w.getPaddingTop()) {
                int bottom = childAt.getBottom();
                if (bottom < i2) {
                    if ((childAt instanceof yd2) || (childAt instanceof lm1)) {
                        yd2Var = childAt;
                    }
                    i2 = bottom;
                    view2 = childAt;
                }
                ah1 ah1Var = this.E0;
                if ((ah1Var == null || (!ah1Var.Z(childAt) && !this.E0.Y(childAt))) && (childAt instanceof lm1) && ((lm1) childAt).getMessageObject().l0) {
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
                db7 db7Var = MediaController.y().v0;
                if (db7Var != null && db7Var.i4() && this.W) {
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
                messageObject = ((lm1) yd2Var).getMessageObject();
            }
            this.N.d0(messageObject.k.date, false, true);
        }
        this.Q = false;
        if (!(view2 instanceof yd2) && !(view2 instanceof lm1)) {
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
                this.N.setTranslationY(((-lm1Var.getMeasuredHeight()) << 1) + bottom2);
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
        cv cvVar = this.w;
        if (cvVar != null) {
            int childCount = cvVar.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.w.getChildAt(i);
                boolean z2 = true;
                if (childAt instanceof yd2) {
                    yd2 yd2Var = (yd2) childAt;
                    db7 messageObject = yd2Var.getMessageObject();
                    if (messageObject != null) {
                        if (!this.actionBar.C()) {
                            yd2Var.setDrawSelectionBackground(false);
                            yd2Var.o3(false, true);
                            yd2Var.q3(false, false, true);
                        }
                        if (this.I0 != Integer.MAX_VALUE && messageObject.M1() == this.I0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        yd2Var.setHighlighted(z);
                        if (this.I0 != Integer.MAX_VALUE) {
                            rg1 rg1Var = this.J0;
                            if (rg1Var != null) {
                                bm.r(rg1Var);
                            }
                            rg1 rg1Var2 = new rg1(this, (byte) 0);
                            this.J0 = rg1Var2;
                            bm.g3(rg1Var2, 1000L);
                        }
                        if (!TextUtils.isEmpty(this.x0)) {
                            yd2Var.x3(this.x0);
                        } else {
                            yd2Var.x3(null);
                        }
                        if (this.w.getScrollState() == 0) {
                            z2 = false;
                        }
                        yd2Var.setSpoilersSuppressed(z2);
                    }
                } else if (childAt instanceof lm1) {
                    lm1 lm1Var = (lm1) childAt;
                    lm1Var.setMessageObject(lm1Var.getMessageObject());
                    if (this.w.getScrollState() == 0) {
                        z2 = false;
                    }
                    lm1Var.setSpoilersSuppressed(z2);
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
        uv7.e().b(this, uv7.n4);
        uv7.f(this.currentAccount).b(this, uv7.j2);
        uv7.f(this.currentAccount).b(this, uv7.i2);
        uv7.f(this.currentAccount).b(this, uv7.h2);
        uv7.f(this.currentAccount).b(this, uv7.g2);
        uv7.e().b(this, uv7.E4);
        Y0(true);
        TLRPC.TL_channels_getParticipants tL_channels_getParticipants = new TLRPC.TL_channels_getParticipants();
        tL_channels_getParticipants.channel = oj7.i1(this.f);
        tL_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsAdmins();
        tL_channels_getParticipants.offset = 0;
        tL_channels_getParticipants.limit = 200;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_getParticipants, new ng1(this, (byte) 4)), this.classGuid);
        setBulletinDelegate(new zz((byte) 4));
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        uv7.e().n(this, uv7.n4);
        uv7.f(this.currentAccount).n(this, uv7.j2);
        uv7.f(this.currentAccount).n(this, uv7.i2);
        uv7.f(this.currentAccount).n(this, uv7.h2);
        uv7.f(this.currentAccount).n(this, uv7.g2);
        uv7.e().n(this, uv7.E4);
        this.z0.e();
    }

    @Override
    public final void onPause() {
        super.onPause();
        gh1 gh1Var = this.Y;
        if (gh1Var != null) {
            t6d t6dVar = gh1Var.w;
            if (t6dVar != null) {
                t6dVar.b(false);
            }
            gh1Var.G = true;
        }
        UndoView undoView = this.x;
        if (undoView != null) {
            undoView.d(0, true);
        }
        this.k0 = true;
        this.l0 = true;
        wl4 wl4Var = wl4.f;
        if (wl4Var != null && wl4Var.a) {
            wl4 t = wl4.t();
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
        gh1 gh1Var = this.Y;
        if (gh1Var != null) {
            t6d t6dVar = gh1Var.w;
            if (t6dVar != null) {
                t6dVar.b(true);
            }
            gh1Var.G = false;
        }
        this.k0 = false;
        M0(false);
        if (this.l0) {
            this.l0 = false;
            fh1 fh1Var = this.F;
            if (fh1Var != null) {
                fh1Var.f();
            }
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            RadialProgressView radialProgressView = this.s;
            if (radialProgressView != null) {
                radialProgressView.setProgressColor(gyb.v0(null, gyb.Tc, false));
            }
        } catch (Exception e) {
            cg4.g(e, true);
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
