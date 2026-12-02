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
public final class kg1 extends e implements kr7 {
    public static int R0 = 10;
    public static final int[] S0 = {or7.T, or7.r, or7.s, or7.C, or7.G0};
    public final HashMap A0;
    public HashMap B0;
    public boolean C0;
    public final yf1 D0;
    public kz6 E;
    public bg1 E0;
    public hg1 F;
    public final ArrayList F0;
    public TextView G;
    public final fl6 G0;
    public uv1 H;
    public wf1 H0;
    public FrameLayout I;
    public int I0;
    public g92 J;
    public sf1 J0;
    public LinearLayout K;
    public yc2 K0;
    public ImageView L;
    public int L0;
    public wb M;
    public final jg1 M0;
    public rl1 N;
    public long N0;
    public r7 O;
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
    public xz1 X;
    public ig1 Y;
    public z77 Z;
    public final h25 a;
    public TLRPC.ChannelParticipant a0;
    public final wl0 b;
    public FrameLayout b0;
    public final wl0 c;
    public ImageView c0;
    public final as3 d;
    public era d0;
    public final int e;
    public yc e0;
    public final TLRPC.Chat f;
    public hx f0;
    public TextureView g0;
    public final ArrayList h;
    private Path h0;
    public int i0;
    public int j0;
    public boolean k0;
    public boolean l0;
    public final fl6 m0;
    public FrameLayout n;
    public final fl6 n0;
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
    public eu w;
    public TLRPC.TL_channelAdminLogEventsFilter w0;
    public UndoView x;
    public String x0;
    public yr y;
    public fl6 y0;
    public final on z0;

    public kg1(TLRPC.Chat chat) {
        super(null);
        int M;
        int M2;
        this.h = new ArrayList();
        this.U = new int[]{2};
        this.i0 = -1;
        this.j0 = 0;
        this.k0 = true;
        this.l0 = false;
        this.m0 = new fl6();
        this.n0 = new fl6();
        this.o0 = new HashMap();
        this.p0 = new ArrayList();
        this.q0 = new ArrayList();
        this.r0 = new HashSet();
        this.w0 = null;
        this.x0 = "";
        this.z0 = new on(S0);
        this.A0 = new HashMap();
        this.D0 = new yf1(this);
        this.F0 = new ArrayList();
        this.G0 = new fl6();
        this.I0 = Integer.MAX_VALUE;
        this.M0 = new jg1(this);
        this.O0 = -1;
        this.Q0 = new RectF();
        j15 j15Var = this.glassEngine;
        j15Var.a = new pf1(this);
        ?? obj = new Object();
        this.a = obj;
        wl0 wl0Var = new wl0(obj, obj, obj);
        this.b = wl0Var;
        wl0Var.j = j15Var;
        if (Build.VERSION.SDK_INT >= 31 && wja.f()) {
            as3 as3Var = new as3(false);
            this.d = as3Var;
            this.glassEngine.a(as3Var);
            g25 g25Var = new g25(obj);
            g25Var.d = as3Var;
            g25Var.e = -3;
            g25Var.f = obj;
            if (mb6.e(262144)) {
                g25 g25Var2 = new g25(obj);
                g25Var2.d = as3Var;
                g25Var2.e = -2;
                g25Var2.f = obj;
                wl0 wl0Var2 = new wl0(g25Var2, g25Var2, g25Var2);
                this.c = wl0Var2;
                wl0Var2.j = this.glassEngine;
                if (mb6.e(262144)) {
                    M2 = gl.M(8.0f);
                } else {
                    M2 = gl.M(48.0f);
                }
                wl0Var2.d = M2;
                wl0Var2.e = M2;
                wl0Var2.k = true;
                this.e = 0;
            } else {
                wl0 wl0Var3 = new wl0(g25Var, g25Var, g25Var);
                this.c = wl0Var3;
                wl0Var3.j = this.glassEngine;
                if (mb6.e(262144)) {
                    M = gl.M(8.0f);
                } else {
                    M = gl.M(48.0f);
                }
                wl0Var3.d = M;
                wl0Var3.e = M;
                this.e = gl.M(48.0f);
            }
        } else {
            this.d = null;
            this.e = 0;
            wl0 wl0Var4 = new wl0(obj, obj, obj);
            this.c = wl0Var4;
            wl0Var4.j = this.glassEngine;
        }
        this.f = chat;
    }

    public static zw8 P0(CharSequence charSequence) {
        zn2[] zn2VarArr;
        if (charSequence instanceof Spannable) {
            for (zn2 zn2Var : (zn2[]) ((Spannable) charSequence).getSpans(0, charSequence.length(), zn2.class)) {
                if (zn2Var != null) {
                    Drawable drawable = zn2Var.c;
                    if (drawable instanceof zw8) {
                        return (zw8) drawable;
                    }
                }
            }
            return null;
        }
        return null;
    }

    public static int c0(kg1 kg1Var) {
        return kg1Var.currentAccount;
    }

    public static int d0(kg1 kg1Var) {
        return kg1Var.currentAccount;
    }

    public static void d1(int i, z77 z77Var) {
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
            tL_keyboardInlineButton.text = ue6.G(i, "EventLogExpandMore", new Object[0]);
            tL_keyboardInlineButtonRow.buttons.add(tL_keyboardInlineButton);
        }
        z77Var.h5();
    }

    public static int e0(kg1 kg1Var) {
        return kg1Var.currentAccount;
    }

    public static int f0(kg1 kg1Var) {
        return kg1Var.classGuid;
    }

    public static CharSequence f1(SpannableStringBuilder spannableStringBuilder) {
        int t = gl.t(spannableStringBuilder, "\n\n");
        if (t >= 0 && Build.VERSION.SDK_INT >= 29) {
            jl1.j();
            spannableStringBuilder.setSpan(jl1.g(gl.M(8.0f)), t + 1, t + 2, 33);
        }
        return spannableStringBuilder;
    }

    public static int g0(kg1 kg1Var) {
        return kg1Var.currentAccount;
    }

    public static int h0(kg1 kg1Var) {
        return kg1Var.currentAccount;
    }

    public static int i0(kg1 kg1Var) {
        return kg1Var.currentAccount;
    }

    public static int j0(kg1 kg1Var) {
        return kg1Var.currentAccount;
    }

    public static int l0(kg1 kg1Var) {
        return kg1Var.currentAccount;
    }

    public static int m0(kg1 kg1Var) {
        return kg1Var.currentAccount;
    }

    public static int n0(kg1 kg1Var) {
        return kg1Var.currentAccount;
    }

    public static int o0(kg1 kg1Var) {
        return kg1Var.currentAccount;
    }

    public static int p0(kg1 kg1Var) {
        return kg1Var.classGuid;
    }

    public static a w0(kg1 kg1Var) {
        return kg1Var.actionBar;
    }

    public static a x0(kg1 kg1Var) {
        return kg1Var.actionBar;
    }

    public static a y0(kg1 kg1Var) {
        return kg1Var.actionBar;
    }

    public final z77 I0(long j, long j2, ArrayList arrayList, boolean z, boolean z2) {
        z77 z77Var;
        z77 z77Var2;
        String str;
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.q0;
            z77Var = null;
            if (i < arrayList2.size()) {
                z77Var2 = (z77) arrayList2.get(i);
                if (z77Var2 != null && z77Var2.U == 1 && z77Var2.J0 == j) {
                    break;
                }
                i++;
            } else {
                z77Var2 = null;
                break;
            }
        }
        if (z77Var2 == null) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.dialog_id = -this.f.id;
            tL_message.id = -1;
            try {
                tL_message.date = ((z77) arrayList.get(0)).k.date;
            } catch (Exception e) {
                zd4.g(e, true);
            }
            z77Var2 = new z77(this.currentAccount, tL_message, false, false);
        }
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j2));
        z77Var2.U = 1;
        if (z2 && arrayList.size() > 1) {
            z77Var2.J0 = j;
        } else {
            z77Var2.J0 = -1L;
        }
        String join = TextUtils.join(", ", Collection.EL.stream(arrayList).map(new j00((byte) 2)).distinct().map(new qf1(this, (byte) 0)).filter(new dh((byte) 2)).limit(4L).toArray());
        if (z2) {
            str = "EventLogDeletedMultipleMessagesToExpand";
        } else {
            str = "EventLogDeletedMultipleMessages";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(z77.D5(ue6.G(arrayList.size(), str, join), "un1", X1));
        if (z2 && arrayList.size() > 1) {
            zw8 P0 = P0(z77Var2.v);
            int i2 = 2131750992;
            if (P0 == null) {
                if (z) {
                    i2 = 2131750993;
                }
                P0 = new zw8(ue6.M0(i2, null));
                Typeface o = gl.o();
                gn gnVar = P0.a;
                gnVar.x(o);
                gnVar.w(gl.M(10.0f));
                if (P0.c != -1) {
                    P0.c = -1;
                    P0.invalidateSelf();
                }
                P0.a(503316480);
            } else {
                gn gnVar2 = P0.a;
                if (z) {
                    i2 = 2131750993;
                }
                gnVar2.t(ue6.M0(i2, null), false, true);
            }
            P0.setBounds(0, 0, P0.getIntrinsicWidth(), gl.M(17.33f));
            spannableStringBuilder.append((CharSequence) " S");
            spannableStringBuilder.setSpan(new zn2(0, P0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        z77Var2.v = spannableStringBuilder;
        if (arrayList.size() > 0) {
            z77Var = (z77) m00.g(1, arrayList);
        }
        if (z77Var != null) {
            long j3 = z77Var.T;
            fl6 fl6Var = this.G0;
            if (!fl6Var.d(j3)) {
                long j4 = z77Var.T;
                int i3 = R0;
                R0 = i3 + 1;
                fl6Var.k(j4, Integer.valueOf(i3));
            }
            z77Var2.m1 = ((Integer) fl6Var.f(z77Var.T)).intValue();
        }
        return z77Var2;
    }

    public final void J0(android.os.Bundle r6, long r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kg1.J0(android.os.Bundle, long):void");
    }

    public final void K0(z77 z77Var) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = ue6.M0(2131689472, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        alertDialog$Builder.j(ue6.M0(2131747545, null), null);
        if (z77Var.D == 3) {
            hdVar.U = ue6.M0(2131747896, null);
        } else {
            hdVar.U = ue6.a0(null, null, 2131747923, z77Var.F0().mime_type);
        }
        showDialog(hdVar);
    }

    public final void L0(boolean z) {
        int abs;
        yr yrVar = this.y;
        if (yrVar != null && !this.k0) {
            int K0 = yrVar.K0();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kg1.M0(android.view.View, float, float):boolean");
    }

    public final TextureView N0(boolean z) {
        if (this.parentLayout == null) {
            return null;
        }
        if (this.e0 == null) {
            yc ycVar = new yc((byte) 7, getParentActivity(), this);
            this.e0 = ycVar;
            ycVar.setOutlineProvider(new xi((byte) 2));
            this.e0.setClipToOutline(true);
            this.e0.setWillNotDraw(false);
            this.e0.setVisibility(4);
            hx hxVar = new hx(getParentActivity());
            this.f0 = hxVar;
            hxVar.setBackgroundColor(0);
            if (z) {
                this.e0.addView(this.f0, vxe.c(-1.0f, -1));
            }
            TextureView textureView = new TextureView(getParentActivity());
            this.g0 = textureView;
            textureView.setOpaque(false);
            this.f0.addView(this.g0, vxe.c(-1.0f, -1));
        }
        if (this.e0.getParent() == null) {
            ig1 ig1Var = this.Y;
            yc ycVar2 = this.e0;
            int i = gl.u;
            ig1Var.addView(ycVar2, 1, new FrameLayout.LayoutParams(i, i));
        }
        this.e0.setVisibility(4);
        this.f0.setDrawingReady(false);
        return this.g0;
    }

    public final void O0() {
        long j;
        z77 z77Var;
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
                z77 z77Var2 = (z77) arrayList4.get(i3);
                if (z77Var2 != null && (tL_channelAdminLogEvent2 = z77Var2.L1) != null && (tL_channelAdminLogEvent2.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) {
                    j = tL_channelAdminLogEvent2.user_id;
                } else {
                    j = 0;
                }
                if (z77Var2.m1 <= 0) {
                    int i4 = R0;
                    R0 = i4 + 1;
                    z77Var2.m1 = i4;
                }
                int i5 = i3 + 1;
                if (i5 < arrayList4.size()) {
                    z77Var = (z77) arrayList4.get(i5);
                } else {
                    z77Var = null;
                }
                if (z77Var != null && (tL_channelAdminLogEvent = z77Var.L1) != null && (tL_channelAdminLogEvent.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) {
                    j2 = tL_channelAdminLogEvent.user_id;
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
                    for (int size2 = arrayList3.size() - 1; size2 >= 0 && ((z77) arrayList3.get(size2)).U == 1; size2--) {
                        arrayList5.add((z77) arrayList3.remove(size2));
                    }
                    if (!arrayList3.isEmpty()) {
                        z77 z77Var3 = (z77) m00.g(1, arrayList3);
                        if (TextUtils.isEmpty(this.x0) && arrayList3.size() > 3) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        Long valueOf = Long.valueOf(z77Var3.T);
                        HashSet hashSet = this.r0;
                        if (!hashSet.contains(valueOf) && z2) {
                            d1(arrayList3.size() - 1, z77Var3);
                            arrayList2.add(z77Var3);
                        } else {
                            for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                                d1(0, (z77) arrayList3.get(i6));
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
                            hg1 hg1Var = this.F;
                            if (z) {
                                i = arrayList3.size() - 1;
                            } else {
                                i = 0;
                            }
                            hg1Var.g(i + size);
                            hg1 hg1Var2 = this.F;
                            if (z) {
                                i2 = arrayList3.size() - 1;
                            } else {
                                i2 = 0;
                            }
                            hg1Var2.g(size + i2 + 1);
                        }
                        long j3 = z77Var2.T;
                        arrayList = arrayList3;
                        arrayList2.add(I0(j3, z77Var2.L1.user_id, arrayList3, hashSet.contains(Long.valueOf(j3)), z2));
                    } else {
                        arrayList = arrayList3;
                    }
                    if (!arrayList5.isEmpty()) {
                        z77 z77Var4 = (z77) m00.g(1, arrayList5);
                        arrayList2.addAll(arrayList5);
                        arrayList2.add(I0(z77Var4.T, z77Var4.L1.user_id, arrayList5, true, false));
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
                    this.S.addListener(new n81(this, (byte) 4));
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
        as3 as3Var;
        if (Build.VERSION.SDK_INT >= 31 && (as3Var = this.d) != null) {
            if (bzd.a(i, 4)) {
                t15 e = this.glassEngine.e();
                e.b(this.w.getY(), this.Y.getWidth(), this.w.getY() + this.w.getHeight());
                as3Var.h(e);
            }
            ig1 ig1Var = this.Y;
            Objects.requireNonNull(ig1Var);
            as3Var.e(new xr0(ig1Var, (byte) 2), this.Y.getWidth(), this.Y.getHeight());
        }
    }

    public final void S0(int r21, java.util.ArrayList r22, java.lang.Integer r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kg1.S0(int, java.util.ArrayList, java.lang.Integer):void");
    }

    public final void T0(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, View view, float f, float f2) {
        int i;
        boolean z;
        boolean z2;
        ArrayList arrayList4 = arrayList;
        if (!arrayList4.isEmpty() && getParentActivity() != null) {
            int i2 = 0;
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232584, 0, getResourceProvider(), getParentActivity());
            actionBarPopupWindow$ActionBarPopupWindowLayout.setMinimumWidth(gl.M(200.0f));
            Rect rect = new Rect();
            getParentActivity().getResources().getDrawable(2131232584).mutate().getPadding(rect);
            cub.h(etb.G8, getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                if (arrayList4.get(i3) == null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(new j8(getParentActivity(), getResourceProvider()), vxe.o(-1, 8));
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
                    a8Var.setMinimumWidth(gl.M(200.0f));
                    a8Var.j((CharSequence) arrayList2.get(i3), ((Integer) arrayList3.get(i3)).intValue(), null);
                    if (((Integer) arrayList4.get(i3)).intValue() == 35) {
                        a8Var.d(getThemedColor(etb.q7), getThemedColor(etb.p7));
                    }
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
                    a8Var.setOnClickListener(new hf(this, i3, arrayList4, (Integer) arrayList4.get(i3), (byte) 1));
                }
                i3++;
                arrayList4 = arrayList;
            }
            vf1 vf1Var = new vf1(this, this.Y.getContext(), (byte) 0);
            vf1Var.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, vxe.u(-2.0f, -2.0f, 3, 0.0f, 0.0f, 0.0f, 0.0f));
            vf1Var.setPopupWindowLayout(actionBarPopupWindow$ActionBarPopupWindowLayout);
            wf1 wf1Var = new wf1(this, vf1Var);
            this.H0 = wf1Var;
            wf1Var.e = true;
            wf1Var.c = (short) 220;
            wf1Var.setOutsideTouchable(true);
            this.H0.setClippingEnabled(true);
            this.H0.setAnimationStyle(2131755192);
            this.H0.setFocusable(true);
            vf1Var.measure(View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), Integer.MIN_VALUE));
            this.H0.setInputMethodMode(2);
            this.H0.setSoftInputMode(48);
            this.H0.getContentView().setFocusableInTouchMode(true);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
            int left = (((view.getLeft() + ((int) f)) - vf1Var.getMeasuredWidth()) + rect.left) - gl.M(28.0f);
            if (left < gl.M(6.0f)) {
                left = gl.M(6.0f);
            } else if (left > (this.w.getMeasuredWidth() - gl.M(6.0f)) - vf1Var.getMeasuredWidth()) {
                left = (this.w.getMeasuredWidth() - gl.M(6.0f)) - vf1Var.getMeasuredWidth();
            }
            if (gl.P1()) {
                int[] iArr = new int[2];
                this.fragmentView.getLocationInWindow(iArr);
                left += iArr[0];
            }
            int height = this.Y.getHeight();
            int M = gl.M(48.0f) + vf1Var.getMeasuredHeight();
            int Q = this.Y.Q();
            if (Q > gl.M(20.0f)) {
                height += Q;
            }
            if (M < height) {
                i = (int) (this.w.getY() + view.getTop() + f2);
                if ((M - rect.top) - rect.bottom > gl.M(240.0f)) {
                    i += gl.M(240.0f) - M;
                }
                if (i < this.w.getY() + gl.M(24.0f)) {
                    i = (int) (this.w.getY() + gl.M(24.0f));
                } else {
                    int i4 = height - M;
                    if (i > i4 - gl.M(8.0f)) {
                        i = i4 - gl.M(8.0f);
                    }
                }
            } else {
                if (!this.inBubbleMode) {
                    i2 = gl.m;
                }
                i = i2;
            }
            vf1Var.setMaxHeight(height - i);
            this.H0.showAtLocation(this.w, 51, left, i);
            this.H0.b();
        }
    }

    public final void U0(TLObject tLObject, TLRPC.TL_error tL_error) {
        TLRPC.ChatFull N0;
        if (tL_error == null) {
            TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject;
            getMessagesController().j4(tL_channels_channelParticipants.users, false);
            getMessagesController().c4(tL_channels_channelParticipants.chats, false);
            this.v0 = tL_channels_channelParticipants.participants;
            TLRPC.Chat chat = this.f;
            if (chat != null && (N0 = getMessagesController().N0(chat.id)) != null && N0.antispam) {
                TLRPC.ChannelParticipant channelParticipant = new TLRPC.ChannelParticipant();
                channelParticipant.user_id = getMessagesController().M3;
                channelParticipant.peer = getMessagesController().y1(channelParticipant.user_id);
                long j = getMessagesController().M3;
                if (getMessagesController().X1(Long.valueOf(j)) == null) {
                    TLRPC.TL_users_getUsers tL_users_getUsers = new TLRPC.TL_users_getUsers();
                    TLRPC.TL_inputUser tL_inputUser = new TLRPC.TL_inputUser();
                    tL_inputUser.user_id = j;
                    tL_users_getUsers.id.add(tL_inputUser);
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_users_getUsers, new of1(this, (byte) 1));
                }
                this.v0.add(0, channelParticipant);
            }
            Dialog dialog = this.visibleDialog;
            if (dialog instanceof ib) {
                ((ib) dialog).U0(this.v0);
            }
        }
    }

    public final void V0(TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults) {
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        z77 z77Var;
        int i = 0;
        this.E0.N = false;
        a1(false);
        fg7.s1(this.currentAccount).j4(tL_channels_adminLogResults.users, false);
        fg7.s1(this.currentAccount).c4(tL_channels_adminLogResults.chats, false);
        ArrayList arrayList = this.p0;
        boolean z = false;
        for (int i2 = 0; i2 < tL_channels_adminLogResults.events.size(); i2++) {
            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = tL_channels_adminLogResults.events.get(i2);
            long j = tL_channelAdminLogEvent.id;
            fl6 fl6Var = this.m0;
            if (fl6Var.h(j) < 0) {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent.action;
                if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) {
                    TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin tL_channelAdminLogEventActionParticipantToggleAdmin = (TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) channelAdminLogEventAction;
                    if ((tL_channelAdminLogEventActionParticipantToggleAdmin.prev_participant instanceof TLRPC.TL_channelParticipantCreator) && !(tL_channelAdminLogEventActionParticipantToggleAdmin.new_participant instanceof TLRPC.TL_channelParticipantCreator)) {
                    }
                }
                this.P = Math.min(this.P, tL_channelAdminLogEvent.id);
                z77 z77Var2 = new z77(this.currentAccount, tL_channelAdminLogEvent, arrayList, this.o0, this.f, this.U, false);
                if (z77Var2.U >= 0) {
                    fl6Var.k(tL_channelAdminLogEvent.id, z77Var2);
                }
                z = true;
            }
        }
        arrayList.size();
        ArrayList arrayList2 = new ArrayList();
        for (int size = arrayList.size(); size < arrayList.size(); size++) {
            z77 z77Var3 = (z77) arrayList.get(size);
            if (z77Var3 != null && z77Var3.U != 0 && z77Var3.L1() >= 0) {
                this.n0.k(z77Var3.L1(), z77Var3);
            }
            if (z77Var3 != null && (message = z77Var3.k) != null && (messageReplyHeader = message.reply_to) != null) {
                if (messageReplyHeader.reply_to_peer_id == null) {
                    int i3 = 0;
                    while (true) {
                        if (i3 < arrayList.size()) {
                            if (size != i3) {
                                z77Var = (z77) arrayList.get(i3);
                                if (z77Var.U != 1 && z77Var.L1() == messageReplyHeader.reply_to_msg_id) {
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
            nv6.d0(this.currentAccount).Z0(arrayList2, -this.f.id, 0, 0L, new sf1(this, (byte) 1), getClassGuid(), null);
        }
        O0();
        this.t0 = false;
        if (!z) {
            this.s0 = true;
        }
        gl.U3(this.n, false, 0.3f, true, true);
        this.w.setEmptyView(this.I);
        hg1 hg1Var = this.F;
        if (hg1Var != null) {
            hg1Var.f();
        }
        r7 r7Var = this.O;
        if (r7Var != null) {
            if (this.q0.isEmpty() && TextUtils.isEmpty(this.x0)) {
                i = 8;
            }
            r7Var.setVisibility(i);
        }
    }

    public final void W0(TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults) {
        TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent;
        this.u0 = false;
        this.E0.N = false;
        a1(false);
        fg7.s1(this.currentAccount).j4(tL_channels_adminLogResults.users, false);
        fg7.s1(this.currentAccount).c4(tL_channels_adminLogResults.chats, false);
        ArrayList arrayList = new ArrayList();
        HashMap hashMap = new HashMap();
        boolean z = false;
        for (int i = 0; i < tL_channels_adminLogResults.events.size(); i++) {
            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent2 = tL_channels_adminLogResults.events.get(i);
            long j = tL_channelAdminLogEvent2.id;
            fl6 fl6Var = this.m0;
            if (fl6Var.h(j) < 0) {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent2.action;
                if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) {
                    TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin tL_channelAdminLogEventActionParticipantToggleAdmin = (TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) channelAdminLogEventAction;
                    if ((tL_channelAdminLogEventActionParticipantToggleAdmin.prev_participant instanceof TLRPC.TL_channelParticipantCreator) && !(tL_channelAdminLogEventActionParticipantToggleAdmin.new_participant instanceof TLRPC.TL_channelParticipantCreator)) {
                    }
                }
                this.P = Math.min(this.P, tL_channelAdminLogEvent2.id);
                z77 z77Var = new z77(this.currentAccount, tL_channelAdminLogEvent2, arrayList, hashMap, this.f, this.U, false);
                if (z77Var.U >= 0 && (((tL_channelAdminLogEvent = z77Var.L1) == null || !(tL_channelAdminLogEvent.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) && !fl6Var.d(tL_channelAdminLogEvent2.id))) {
                    this.p0.add(0, z77Var);
                    fl6Var.k(tL_channelAdminLogEvent2.id, z77Var);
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
        hg1 hg1Var;
        if (!this.t0) {
            ArrayList arrayList = this.p0;
            if (z) {
                this.P = Long.MAX_VALUE;
                FrameLayout frameLayout = this.n;
                if (frameLayout != null) {
                    gl.U3(frameLayout, true, 0.3f, true, true);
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
            tL_channels_getAdminLog.channel = fg7.i1(this.f);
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
                    tL_channels_getAdminLog.admins.add(fg7.s1(this.currentAccount).q1((TLRPC.User) this.y0.n(i)));
                }
            }
            g1();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_getAdminLog, new of1(this, (byte) 3));
            if (z && (hg1Var = this.F) != null) {
                hg1Var.f();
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
        tL_channels_getAdminLog.channel = fg7.i1(this.f);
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
                tL_channels_getAdminLog.admins.add(fg7.s1(this.currentAccount).q1((TLRPC.User) this.y0.n(i)));
            }
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_getAdminLog, new of1(this, (byte) 0));
    }

    public final void a1(boolean z) {
        int i;
        long j;
        eu euVar = this.w;
        if (euVar != null && this.y != null && euVar.getChildCount() > 0) {
            if (z) {
                i = Integer.MAX_VALUE;
            } else {
                i = Integer.MIN_VALUE;
            }
            yc2 yc2Var = null;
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
                        yc2Var = childAt;
                        i2 = S;
                    } else {
                        if (top <= i) {
                        }
                        i = childAt.getTop();
                        yc2Var = childAt;
                        i2 = S;
                    }
                }
            }
            if (yc2Var != null) {
                if (yc2Var instanceof yc2) {
                    j = yc2Var.getMessageObject().T;
                } else if (yc2Var instanceof rl1) {
                    j = yc2Var.getMessageObject().T;
                } else {
                    j = 0;
                }
                this.N0 = j;
                this.O0 = i2;
                this.P0 = (this.w.getMeasuredHeight() - yc2Var.getBottom()) - this.w.getPaddingBottom();
            }
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(etb.yj));
        hashSet.add(Integer.valueOf(etb.xj));
        hashSet.add(Integer.valueOf(etb.wj));
        hashSet.add(Integer.valueOf(etb.wf));
        hashSet.add(Integer.valueOf(etb.vf));
        hashSet.add(Integer.valueOf(etb.Gc));
        hashSet.add(Integer.valueOf(etb.hf));
        hashSet.add(Integer.valueOf(etb.Ic));
        hashSet.add(Integer.valueOf(etb.Hc));
        hashSet.add(Integer.valueOf(etb.kf));
        hashSet.add(Integer.valueOf(etb.jf));
        hashSet.add(Integer.valueOf(etb.md));
        hashSet.add(Integer.valueOf(etb.af));
        hashSet.add(Integer.valueOf(etb.ld));
        hashSet.add(Integer.valueOf(etb.Ze));
        hashSet.add(Integer.valueOf(etb.Hb));
        hashSet.add(Integer.valueOf(etb.Fc));
        hashSet.add(Integer.valueOf(etb.Gb));
        hashSet.add(Integer.valueOf(etb.Ec));
        hashSet.add(Integer.valueOf(etb.Rb));
        hashSet.add(Integer.valueOf(etb.Ld));
        hashSet.add(Integer.valueOf(etb.Be));
        hashSet.add(Integer.valueOf(etb.Cc));
        hashSet.add(Integer.valueOf(etb.Ae));
        hashSet.add(Integer.valueOf(etb.Bc));
        hashSet.add(Integer.valueOf(etb.ze));
        hashSet.add(Integer.valueOf(etb.Ac));
        hashSet.add(Integer.valueOf(etb.ye));
        hashSet.add(Integer.valueOf(etb.zc));
        hashSet.add(Integer.valueOf(etb.xe));
        hashSet.add(Integer.valueOf(etb.yc));
        hashSet.add(Integer.valueOf(etb.we));
        hashSet.add(Integer.valueOf(etb.xc));
        hashSet.add(Integer.valueOf(etb.ve));
        hashSet.add(Integer.valueOf(etb.wc));
        hashSet.add(Integer.valueOf(etb.ue));
        hashSet.add(Integer.valueOf(etb.vc));
        hashSet.add(Integer.valueOf(etb.te));
        hashSet.add(Integer.valueOf(etb.uc));
        hashSet.add(Integer.valueOf(etb.se));
        hashSet.add(Integer.valueOf(etb.tc));
        hashSet.add(Integer.valueOf(etb.re));
        hashSet.add(Integer.valueOf(etb.sc));
        hashSet.add(Integer.valueOf(etb.qe));
        hashSet.add(Integer.valueOf(etb.rc));
        hashSet.add(Integer.valueOf(etb.pe));
        hashSet.add(Integer.valueOf(etb.qc));
        hashSet.add(Integer.valueOf(etb.me));
        hashSet.add(Integer.valueOf(etb.oe));
        hashSet.add(Integer.valueOf(etb.ne));
        hashSet.add(Integer.valueOf(etb.le));
        hashSet.add(Integer.valueOf(etb.mc));
        hashSet.add(Integer.valueOf(etb.ke));
        hashSet.add(Integer.valueOf(etb.lc));
        hashSet.add(Integer.valueOf(etb.je));
        hashSet.add(Integer.valueOf(etb.kc));
        hashSet.add(Integer.valueOf(etb.ie));
        hashSet.add(Integer.valueOf(etb.cc));
        hashSet.add(Integer.valueOf(etb.ge));
        hashSet.add(Integer.valueOf(etb.ec));
        hashSet.add(Integer.valueOf(etb.fe));
        hashSet.add(Integer.valueOf(etb.jc));
        hashSet.add(Integer.valueOf(etb.ee));
        hashSet.add(Integer.valueOf(etb.be));
        hashSet.add(Integer.valueOf(etb.ic));
        hashSet.add(Integer.valueOf(etb.ae));
        hashSet.add(Integer.valueOf(etb.hc));
        hashSet.add(Integer.valueOf(etb.Zd));
        hashSet.add(Integer.valueOf(etb.Yd));
        hashSet.add(Integer.valueOf(etb.Yb));
        hashSet.add(Integer.valueOf(etb.Ud));
        hashSet.add(Integer.valueOf(etb.Xb));
        hashSet.add(Integer.valueOf(etb.Td));
        hashSet.add(Integer.valueOf(etb.Sd));
        hashSet.add(Integer.valueOf(etb.Wb));
        hashSet.add(Integer.valueOf(etb.Rd));
        hashSet.add(Integer.valueOf(etb.Vb));
        hashSet.add(Integer.valueOf(etb.Qd));
        hashSet.add(Integer.valueOf(etb.Ub));
        hashSet.add(Integer.valueOf(etb.Pd));
        hashSet.add(Integer.valueOf(etb.Od));
        hashSet.add(Integer.valueOf(etb.Md));
        hashSet.add(Integer.valueOf(etb.Id));
        hashSet.add(Integer.valueOf(etb.Qb));
        hashSet.add(Integer.valueOf(etb.Hd));
        hashSet.add(Integer.valueOf(etb.Pb));
        hashSet.add(Integer.valueOf(etb.Fd));
        hashSet.add(Integer.valueOf(etb.Ed));
        hashSet.add(Integer.valueOf(etb.Dd));
        hashSet.add(Integer.valueOf(etb.Cd));
        hashSet.add(Integer.valueOf(etb.Ob));
        hashSet.add(Integer.valueOf(etb.Bd));
        hashSet.add(Integer.valueOf(etb.Ad));
        hashSet.add(Integer.valueOf(etb.zd));
        hashSet.add(Integer.valueOf(etb.xd));
        hashSet.add(Integer.valueOf(etb.wd));
        hashSet.add(Integer.valueOf(etb.qa));
        hashSet.add(Integer.valueOf(etb.r7));
        hashSet.add(Integer.valueOf(etb.zb));
        hashSet.add(Integer.valueOf(etb.vd));
        hashSet.add(Integer.valueOf(etb.ud));
        hashSet.add(Integer.valueOf(etb.Nb));
        hashSet.add(Integer.valueOf(etb.Mb));
        hashSet.add(Integer.valueOf(etb.td));
        hashSet.add(Integer.valueOf(etb.sd));
        hashSet.add(Integer.valueOf(etb.rd));
        hashSet.add(Integer.valueOf(etb.Lb));
        hashSet.add(Integer.valueOf(etb.Kb));
        hashSet.add(Integer.valueOf(etb.qd));
        hashSet.add(Integer.valueOf(etb.pd));
        hashSet.add(Integer.valueOf(etb.od));
        hashSet.add(Integer.valueOf(etb.Jb));
        hashSet.add(Integer.valueOf(etb.Ib));
        hashSet.add(Integer.valueOf(etb.jd));
        hashSet.add(Integer.valueOf(etb.Db));
        hashSet.add(Integer.valueOf(etb.Cb));
        hashSet.add(Integer.valueOf(etb.Bb));
        hashSet.add(Integer.valueOf(etb.Ab));
        hashSet.add(Integer.valueOf(etb.Yc));
        hashSet.add(Integer.valueOf(etb.Xc));
        hashSet.add(Integer.valueOf(etb.Wc));
        hashSet.add(Integer.valueOf(etb.Vc));
        hashSet.add(Integer.valueOf(etb.dd));
        hashSet.add(Integer.valueOf(etb.cd));
        hashSet.add(Integer.valueOf(etb.bd));
        hashSet.add(Integer.valueOf(etb.ad));
        hashSet.add(Integer.valueOf(etb.sb));
        hashSet.add(Integer.valueOf(etb.wb));
        hashSet.add(Integer.valueOf(etb.vb));
        hashSet.add(Integer.valueOf(etb.ub));
        hashSet.add(Integer.valueOf(etb.rb));
        hashSet.add(Integer.valueOf(etb.tb));
        hashSet.add(Integer.valueOf(etb.ta));
        hashSet.add(Integer.valueOf(etb.Uc));
        hashSet.add(Integer.valueOf(etb.ra));
        hashSet.add(Integer.valueOf(etb.o8));
        hashSet.add(Integer.valueOf(etb.n8));
        hashSet.add(Integer.valueOf(etb.m8));
        hashSet.add(Integer.valueOf(etb.l8));
        hashSet.add(Integer.valueOf(etb.k8));
        hashSet.add(Integer.valueOf(etb.j8));
        hashSet.add(Integer.valueOf(etb.i8));
        hashSet.add(Integer.valueOf(etb.U7));
        hashSet.add(Integer.valueOf(etb.T7));
        hashSet.add(Integer.valueOf(etb.S7));
        hashSet.add(Integer.valueOf(etb.R7));
        hashSet.add(Integer.valueOf(etb.Q7));
        hashSet.add(Integer.valueOf(etb.P7));
        hashSet.add(Integer.valueOf(etb.O7));
        hashSet.add(Integer.valueOf(etb.J7));
        hashSet.add(Integer.valueOf(etb.t8));
        hashSet.add(Integer.valueOf(etb.B8));
        hashSet.add(Integer.valueOf(etb.v8));
        hashSet.add(Integer.valueOf(etb.s8));
    }

    public final int b1(z77 z77Var) {
        yc2 yc2Var = this.K0;
        if (yc2Var != null) {
            yc2Var.ud = 0;
            yc2Var.vd = null;
        }
        return 0;
    }

    public final void c1(defpackage.z77 r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kg1.c1(z77):void");
    }

    @Override
    public final View createView(Context context) {
        ArrayList arrayList = this.h;
        if (arrayList.isEmpty()) {
            for (int i = 0; i < 8; i++) {
                arrayList.add(new yc2(context, this.currentAccount));
            }
        }
        this.V = false;
        this.hasOwnBackground = true;
        etb.J(context, false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setCastShadows(false);
        this.actionBar.setBackground(null);
        this.actionBar.setOccupyStatusBar(!gl.P1());
        this.actionBar.setBackButtonDrawable(new qd0(false));
        this.actionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 20));
        g92 g92Var = new g92(context, null, false, null);
        this.J = g92Var;
        bt1 bt1Var = g92Var.h;
        if (bt1Var != null) {
            bt1Var.setTextSizePx(gl.M(17.5f));
        }
        bt1 bt1Var2 = g92Var.r;
        if (bt1Var2 != null) {
            bt1Var2.setTextSizePx(gl.M(13.5f));
        }
        g92Var.m0 = true;
        this.J.setOccupyStatusBar(!gl.P1());
        this.actionBar.addView(this.J, 0, vxe.d(-2, -1.0f, 51, 54.0f, 0.0f, 52.0f, 0.0f));
        r7 a = this.actionBar.x().a(0, 2131232506);
        a.N();
        a.I = new b20(this, (byte) 1);
        this.O = a;
        a.setSearchFieldHint(ue6.M0(2131745551, null));
        this.O.setSearchPaddingStart(7);
        this.J.setEnabled(false);
        g92 g92Var2 = this.J;
        TLRPC.Chat chat = this.f;
        g92Var2.setTitle(chat.title);
        this.J.setSubtitle(ue6.M0(2131751031, null));
        this.J.setChatAvatar(chat);
        ag1 ag1Var = new ag1(this, context);
        this.fragmentView = ag1Var;
        this.Y = ag1Var;
        ag1Var.setOccupyStatusBar(!gl.P1());
        this.Y.U(etb.r0());
        a aVar = this.actionBar;
        bm0 o = izd.o(this.resourceProvider);
        wl0 wl0Var = this.c;
        aVar.T(wl0Var, o, false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.I = frameLayout;
        frameLayout.setVisibility(4);
        this.Y.addView(this.I, vxe.e(-1, -2, 17));
        this.I.setOnTouchListener(new p8((byte) 24));
        LinearLayout linearLayout = new LinearLayout(context);
        this.K = linearLayout;
        linearLayout.setBackground(new ez9(this.M, this.Y, gl.M(12.0f), etb.f2));
        this.K.setOrientation(1);
        ImageView imageView = new ImageView(context);
        this.L = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        this.L.setImageResource(2131231618);
        this.L.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        this.L.setVisibility(8);
        this.K.addView(this.L, vxe.t(54, 54, 17, 16, 20, 16, -4));
        wb wbVar = new wb(context, (byte) 14);
        this.M = wbVar;
        wbVar.setTextSize(1, 14.0f);
        this.M.setGravity(17);
        wb wbVar2 = this.M;
        int i2 = etb.Zc;
        cub.X(wbVar2, i2, null);
        this.M.setPadding(gl.M(8.0f), gl.M(5.0f), gl.M(8.0f), gl.M(5.0f));
        this.K.addView(this.M, vxe.t(-2, -2, 17, 0, 0, 0, 0));
        this.I.addView(this.K, vxe.d(-2, -2.0f, 17, 20.0f, 0.0f, 20.0f, 0.0f));
        eu euVar = new eu((byte) 5, context, this);
        this.w = euVar;
        euVar.setOnItemClickListener(new xl6(this, (byte) 15));
        this.w.setTag(1);
        this.w.setVerticalScrollBarEnabled(true);
        eu euVar2 = this.w;
        hg1 hg1Var = new hg1(this, context);
        this.F = hg1Var;
        euVar2.setAdapter(hg1Var);
        this.w.setClipToPadding(false);
        eu euVar3 = this.w;
        int i3 = gl.m;
        int i4 = this.e;
        euVar3.setPadding(0, gl.M(4.0f) + a.getCurrentActionBarHeight() + i3 + i4, 0, gl.M(60.0f) + i4 + gl.n);
        eu euVar4 = this.w;
        bg1 bg1Var = new bg1(this, this.w, this.resourceProvider);
        this.E0 = bg1Var;
        euVar4.setItemAnimator(bg1Var);
        this.E0.Q = true;
        this.w.setLayoutAnimation(null);
        yr yrVar = new yr(this);
        this.y = yrVar;
        yrVar.i1(1);
        this.y.k1(true);
        this.w.setLayoutManager(this.y);
        kz6 kz6Var = new kz6(this.w, this.y);
        this.E = kz6Var;
        kz6Var.n = new pf1(this);
        kz6Var.r = this.M0;
        this.Y.addView(this.w, vxe.c(-1.0f, -1));
        this.w.setOnScrollListener(new y(this));
        this.glassEngine.b(this.w);
        int i5 = this.i0;
        if (i5 != -1) {
            this.y.g1(i5, this.j0);
            this.i0 = -1;
        }
        xz1 xz1Var = new xz1(context);
        this.X = xz1Var;
        xz1Var.setup(this.b);
        this.X.setFadeZoneTop(gl.M(2.0f) + a.getCurrentActionBarHeight() + gl.m);
        this.X.setFadeHeightTop(gl.M(60.0f));
        this.X.setFadeZoneBottom(gl.M(7.0f) + gl.M(44.0f) + gl.M(9.0f) + gl.n);
        this.X.setFadeHeightBottom(gl.M(60.0f));
        this.Y.addView(this.X, vxe.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.n = frameLayout2;
        frameLayout2.setVisibility(4);
        this.Y.addView(this.n, vxe.e(-1, -1, 51));
        View view = new View(context);
        this.r = view;
        view.setBackground(new ez9(this.r, this.Y, gl.M(18.0f), etb.f2));
        this.n.addView(this.r, vxe.e(36, 36, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.s = radialProgressView;
        radialProgressView.setSize(gl.M(28.0f));
        this.s.setProgressColor(etb.w0(null, i2, false));
        this.n.addView(this.s, vxe.e(32, 32, 17));
        rl1 rl1Var = new rl1(context);
        this.N = rl1Var;
        rl1Var.setAlpha(0.0f);
        this.N.setImportantForAccessibility(2);
        this.Y.addView(this.N, vxe.d(-2, -2.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        this.Y.addView(this.actionBar);
        atb atbVar = this.resourceProvider;
        uv1 uv1Var = new uv1(context, atbVar, izd.b(atbVar), wl0Var);
        this.H = uv1Var;
        uv1Var.setTotalVisibilityFactor(1.0f);
        this.H.setTranslationY(-gl.n);
        this.H.c(4, true, false);
        uv1 uv1Var2 = this.H;
        ul0 c = uv1Var2.n.c(uv1Var2, null, false);
        c.q(uv1Var2.r);
        zo8.r(c, gl.M(22.0f), 6.0f);
        uv1Var2.w = c;
        this.Y.addView(this.H, vxe.d(-1, 56.0f, 80, 54.0f, 0.0f, 0.0f, 3.0f));
        TextView textView = new TextView(context);
        this.G = textView;
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final kg1 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                kg1 kg1Var = this.b;
                switch (b) {
                    case 0:
                        if (kg1Var.getParentActivity() != null) {
                            ib ibVar = new ib(kg1Var, kg1Var.w0, kg1Var.y0, kg1Var.f.megagroup);
                            ibVar.U0(kg1Var.v0);
                            ibVar.X1 = new pf1(kg1Var);
                            kg1Var.showDialog(ibVar);
                            return;
                        }
                        return;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(kg1Var.getParentActivity());
                        boolean z = kg1Var.f.megagroup;
                        hd hdVar = alertDialog$Builder.a;
                        if (z) {
                            hdVar.U = gl.T2(ue6.M0(2131750934, null));
                        } else {
                            hdVar.U = gl.T2(ue6.M0(2131750933, null));
                        }
                        alertDialog$Builder.j(ue6.M0(2131747545, null), null);
                        hdVar.S = ue6.M0(2131750932, null);
                        kg1Var.showDialog(hdVar);
                        return;
                    default:
                        if (kg1Var.getParentActivity() != null) {
                            gl.u1(kg1Var.O.getSearchField());
                            kg1Var.showDialog((yx0) ij.o(kg1Var.getParentActivity(), new nf1(kg1Var, (byte) 0), null).a);
                            return;
                        }
                        return;
                }
            }
        });
        this.G.setTextSize(1, 15.0f);
        this.G.setTypeface(gl.o());
        cub.X(this.G, etb.sf, null);
        this.G.setText(ue6.M0(2131745698, null));
        this.G.setPadding(gl.M(24.0f), 0, gl.M(24.0f), 0);
        this.H.getContainer().addView(this.G, vxe.e(-2, -2, 17));
        this.H.f.add(this.G);
        this.H.d(false);
        this.H.b[4] = new View.OnClickListener(this) {
            public final kg1 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                kg1 kg1Var = this.b;
                switch (b) {
                    case 0:
                        if (kg1Var.getParentActivity() != null) {
                            ib ibVar = new ib(kg1Var, kg1Var.w0, kg1Var.y0, kg1Var.f.megagroup);
                            ibVar.U0(kg1Var.v0);
                            ibVar.X1 = new pf1(kg1Var);
                            kg1Var.showDialog(ibVar);
                            return;
                        }
                        return;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(kg1Var.getParentActivity());
                        boolean z = kg1Var.f.megagroup;
                        hd hdVar = alertDialog$Builder.a;
                        if (z) {
                            hdVar.U = gl.T2(ue6.M0(2131750934, null));
                        } else {
                            hdVar.U = gl.T2(ue6.M0(2131750933, null));
                        }
                        alertDialog$Builder.j(ue6.M0(2131747545, null), null);
                        hdVar.S = ue6.M0(2131750932, null);
                        kg1Var.showDialog(hdVar);
                        return;
                    default:
                        if (kg1Var.getParentActivity() != null) {
                            gl.u1(kg1Var.O.getSearchField());
                            kg1Var.showDialog((yx0) ij.o(kg1Var.getParentActivity(), new nf1(kg1Var, (byte) 0), null).a);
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
        this.b0.setPadding(0, gl.M(3.0f), 0, 0);
        this.Y.addView(this.b0, vxe.e(-1, 51, 80));
        ImageView imageView2 = new ImageView(context);
        this.c0 = imageView2;
        imageView2.setScaleType(scaleType);
        this.c0.setImageResource(2131232084);
        cub.s(this.c0, etb.pf, null, PorterDuff.Mode.MULTIPLY);
        this.b0.addView(this.c0, vxe.e(48, 48, 53));
        this.c0.setOnClickListener(new View.OnClickListener(this) {
            public final kg1 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                kg1 kg1Var = this.b;
                switch (b) {
                    case 0:
                        if (kg1Var.getParentActivity() != null) {
                            ib ibVar = new ib(kg1Var, kg1Var.w0, kg1Var.y0, kg1Var.f.megagroup);
                            ibVar.U0(kg1Var.v0);
                            ibVar.X1 = new pf1(kg1Var);
                            kg1Var.showDialog(ibVar);
                            return;
                        }
                        return;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(kg1Var.getParentActivity());
                        boolean z = kg1Var.f.megagroup;
                        hd hdVar = alertDialog$Builder.a;
                        if (z) {
                            hdVar.U = gl.T2(ue6.M0(2131750934, null));
                        } else {
                            hdVar.U = gl.T2(ue6.M0(2131750933, null));
                        }
                        alertDialog$Builder.j(ue6.M0(2131747545, null), null);
                        hdVar.S = ue6.M0(2131750932, null);
                        kg1Var.showDialog(hdVar);
                        return;
                    default:
                        if (kg1Var.getParentActivity() != null) {
                            gl.u1(kg1Var.O.getSearchField());
                            kg1Var.showDialog((yx0) ij.o(kg1Var.getParentActivity(), new nf1(kg1Var, (byte) 0), null).a);
                            return;
                        }
                        return;
                }
            }
        });
        era eraVar = new era(context);
        this.d0 = eraVar;
        cub.W(eraVar, etb.qf, null);
        this.d0.setTextSize(15);
        this.d0.setTypeface(gl.o());
        this.b0.addView(this.d0, vxe.d(-1, -2.0f, 19, 108.0f, 0.0f, 0.0f, 0.0f));
        this.F.D(true);
        if (this.t0 && this.p0.isEmpty()) {
            gl.U3(this.n, true, 0.3f, true, true);
            this.w.setEmptyView(null);
        } else {
            gl.U3(this.n, false, 0.3f, true, true);
            this.w.setEmptyView(this.I);
        }
        eu euVar5 = this.w;
        euVar5.X1 = true;
        euVar5.Y1 = true;
        UndoView undoView = new UndoView(context);
        this.x = undoView;
        undoView.setAdditionalTranslationY(gl.M(51.0f));
        this.Y.addView(this.x, vxe.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        g1();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        yc2 yc2Var;
        z77 messageObject;
        yc2 yc2Var2;
        z77 messageObject2;
        yc2 yc2Var3;
        z77 messageObject3;
        boolean z;
        if (i == or7.l4) {
            eu euVar = this.w;
            if (euVar != null) {
                euVar.l1();
                return;
            }
            return;
        }
        if (i == or7.h2) {
            if (((z77) objArr[0]).g4()) {
                MediaController.z().s0(N0(true), this.f0, this.e0, true);
                int childCount = this.w.getChildCount();
                int i3 = 0;
                while (true) {
                    if (i3 < childCount) {
                        View childAt = this.w.getChildAt(i3);
                        if (childAt instanceof yc2) {
                            yc2 yc2Var4 = (yc2) childAt;
                            z77 messageObject4 = yc2Var4.getMessageObject();
                            if (this.e0 != null && messageObject4.g4() && MediaController.z().H(messageObject4)) {
                                ImageReceiver photoImage = yc2Var4.getPhotoImage();
                                this.e0.setTranslationX(photoImage.L0);
                                this.e0.setTranslationY(yc2Var4.getTop() + this.fragmentView.getPaddingTop() + photoImage.M0);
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
                    z77 z77Var = MediaController.z().v0;
                    if (!z) {
                        this.e0.setTranslationY((-gl.u) - 100);
                        this.fragmentView.invalidate();
                        if (z77Var != null && z77Var.g4() && (this.W || MediaController.z().I0 != null)) {
                            MediaController.z().m0(false);
                        }
                    } else {
                        MediaController.z().m0(true);
                    }
                }
            }
            eu euVar2 = this.w;
            if (euVar2 != null) {
                int childCount2 = euVar2.getChildCount();
                for (int i4 = 0; i4 < childCount2; i4++) {
                    View childAt2 = this.w.getChildAt(i4);
                    if ((childAt2 instanceof yc2) && (messageObject3 = (yc2Var3 = (yc2) childAt2).getMessageObject()) != null) {
                        if (!z77.Q4(messageObject3.k) && !messageObject3.I3()) {
                            if (messageObject3.g4()) {
                                yc2Var3.o0(null, false);
                                if (!MediaController.z().H(messageObject3) && messageObject3.b0 != 0.0f) {
                                    messageObject3.F5();
                                    yc2Var3.invalidate();
                                }
                            }
                        } else {
                            yc2Var3.R3(false, true, false);
                        }
                    }
                }
            }
        } else if (i != or7.f2 && i != or7.g2) {
            if (i == or7.e2) {
                Integer num = (Integer) objArr[0];
                eu euVar3 = this.w;
                if (euVar3 != null) {
                    int childCount3 = euVar3.getChildCount();
                    for (int i5 = 0; i5 < childCount3; i5++) {
                        View childAt3 = this.w.getChildAt(i5);
                        if ((childAt3 instanceof yc2) && (messageObject2 = (yc2Var2 = (yc2) childAt3).getMessageObject()) != null && messageObject2.e1() == num.intValue()) {
                            z77 z77Var2 = MediaController.z().v0;
                            if (z77Var2 != null) {
                                messageObject2.b0 = z77Var2.b0;
                                messageObject2.i0 = z77Var2.i0;
                                messageObject2.j0 = z77Var2.j0;
                                yc2Var2.W3();
                                return;
                            }
                            return;
                        }
                    }
                }
            } else if (i == or7.C4 && this.fragmentView != null) {
                this.Y.U(etb.r0());
                this.r.invalidate();
                wb wbVar = this.M;
                if (wbVar != null) {
                    wbVar.invalidate();
                }
                this.w.l1();
            }
        } else {
            eu euVar4 = this.w;
            if (euVar4 != null) {
                int childCount4 = euVar4.getChildCount();
                for (int i6 = 0; i6 < childCount4; i6++) {
                    View childAt4 = this.w.getChildAt(i6);
                    if ((childAt4 instanceof yc2) && (messageObject = (yc2Var = (yc2) childAt4).getMessageObject()) != null) {
                        if (!z77.Q4(messageObject.k) && !messageObject.I3()) {
                            if (messageObject.g4() && !MediaController.z().H(messageObject)) {
                                yc2Var.o0(null, true);
                            }
                        } else {
                            yc2Var.R3(false, true, false);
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
        fg7 messagesController = getMessagesController();
        TLRPC.Chat chat = this.f;
        TLRPC.ChatFull N0 = messagesController.N0(chat.id);
        cw5 cw5Var = new cw5(this.Y.getContext(), (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInvite.invite, N0, hashMap, this, N0.id, false, ae2.T(chat));
        cw5Var.Z1 = new zf1(this);
        cw5Var.show();
    }

    public final void g1() {
        if (this.M == null) {
            return;
        }
        if (!TextUtils.isEmpty(this.x0)) {
            this.L.setVisibility(8);
            this.M.setPadding(gl.M(8.0f), gl.M(3.0f), gl.M(8.0f), gl.M(3.0f));
            this.M.setText(gl.T2(ue6.M0(2131747919, null)));
        } else if (this.y0 == null && this.w0 == null) {
            this.L.setVisibility(0);
            this.M.setPadding(gl.M(16.0f), gl.M(16.0f), gl.M(16.0f), gl.M(16.0f));
            boolean z = this.f.megagroup;
            wb wbVar = this.M;
            if (z) {
                SpannableStringBuilder T2 = gl.T2(ue6.M0(2131750969, null));
                f1(T2);
                wbVar.setText(T2);
                return;
            }
            SpannableStringBuilder T22 = gl.T2(ue6.M0(2131750968, null));
            f1(T22);
            wbVar.setText(T22);
        } else {
            this.L.setVisibility(8);
            this.M.setPadding(gl.M(8.0f), gl.M(3.0f), gl.M(8.0f), gl.M(3.0f));
            this.M.setText(gl.T2(ue6.M0(2131747918, null)));
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new eub(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.Ee));
        arrayList.add(new eub(this.actionBar, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.G8));
        arrayList.add(new eub(this.actionBar, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.E8));
        arrayList.add(new eub(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.F8));
        arrayList.add(new eub(this.J.getTitleTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.A8));
        arrayList.add(new eub(this.w, 0, new Class[]{yc2.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.Sb));
        arrayList.add(new eub(this.w, 0, new Class[]{yc2.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.Nd));
        arrayList.add(new eub(this.w, 0, new Class[]{yc2.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.Tb));
        arrayList.add(new eub(this.w, 0, new Class[]{yc2.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.Vd));
        arrayList.add(new eub(this.w, 0, new Class[]{yc2.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.Zb));
        arrayList.add(new eub(this.w, 0, new Class[]{yc2.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.Wd));
        arrayList.add(new eub(this.w, 0, new Class[]{yc2.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.ac));
        arrayList.add(new eub(this.w, 0, new Class[]{yc2.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.nc));
        arrayList.add(new eub(this.w, 0, new Class[]{yc2.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.pc));
        arrayList.add(new eub(this.w, 0, new Class[]{yc2.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.oc));
        arrayList.add(new eub(this.w, 0, new Class[]{yc2.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.gf));
        arrayList.add(new eub(this.w, 131072, new Class[]{eg2.class}, new String[]{"backgroundLayout"}, (Drawable[]) null, (dub) null, etb.xf));
        View view = this.r;
        int i = etb.cd;
        arrayList.add(new eub(view, 536870912, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i));
        arrayList.add(new eub(this.M, 536870912, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i));
        return arrayList;
    }

    public final void h1() {
        rl1 rl1Var;
        z77 messageObject;
        int i;
        eu euVar = this.w;
        if (euVar == null) {
            return;
        }
        int childCount = euVar.getChildCount();
        int measuredHeight = this.w.getMeasuredHeight();
        int i2 = Integer.MAX_VALUE;
        boolean z = false;
        int i3 = Integer.MAX_VALUE;
        boolean z2 = false;
        yc2 yc2Var = null;
        View view = null;
        View view2 = null;
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = this.w.getChildAt(i4);
            if (childAt instanceof gd2) {
                gd2 gd2Var = (gd2) childAt;
                float y = (childAt.getY() + this.actionBar.getMeasuredHeight()) - this.Y.getBackgroundTranslationY();
                int backgroundSizeY = this.Y.getBackgroundSizeY();
                gd2Var.f = y;
                gd2Var.h = backgroundSizeY;
            } else if (childAt instanceof yc2) {
                yc2 yc2Var2 = (yc2) childAt;
                int top = yc2Var2.getTop();
                yc2Var2.getBottom();
                if (top >= 0) {
                    i = 0;
                } else {
                    i = -top;
                }
                int measuredHeight2 = yc2Var2.getMeasuredHeight();
                if (measuredHeight2 > measuredHeight) {
                    measuredHeight2 = i + measuredHeight;
                }
                yc2Var2.D3(i, measuredHeight2 - i, (this.Y.getHeightWithKeyboard() - gl.M(48.0f)) - this.w.getTop(), 0.0f, (childAt.getY() + this.actionBar.getMeasuredHeight()) - this.Y.getBackgroundTranslationY(), this.Y.getMeasuredWidth(), this.Y.getBackgroundSizeY(), 0, 0, 0);
                z77 messageObject2 = yc2Var2.getMessageObject();
                if (this.e0 != null && messageObject2.g4() && MediaController.z().H(messageObject2)) {
                    ImageReceiver photoImage = yc2Var2.getPhotoImage();
                    this.e0.setTranslationX(photoImage.L0);
                    this.e0.setTranslationY(this.fragmentView.getPaddingTop() + top + photoImage.M0);
                    this.fragmentView.invalidate();
                    this.e0.invalidate();
                    z2 = true;
                }
            } else if (childAt instanceof rl1) {
                rl1 rl1Var2 = (rl1) childAt;
                rl1Var2.j0((childAt.getY() + this.actionBar.getMeasuredHeight()) - this.Y.getBackgroundTranslationY(), this.Y.getBackgroundSizeY());
                if (rl1Var2.R()) {
                    rl1Var2.invalidate();
                }
            }
            if (childAt.getBottom() > this.w.getPaddingTop()) {
                int bottom = childAt.getBottom();
                if (bottom < i2) {
                    if ((childAt instanceof yc2) || (childAt instanceof rl1)) {
                        yc2Var = childAt;
                    }
                    i2 = bottom;
                    view2 = childAt;
                }
                bg1 bg1Var = this.E0;
                if ((bg1Var == null || (!bg1Var.Z(childAt) && !this.E0.Y(childAt))) && (childAt instanceof rl1) && ((rl1) childAt).getMessageObject().l0) {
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
        yc ycVar = this.e0;
        if (ycVar != null) {
            if (!z2) {
                ycVar.setTranslationY((-gl.u) - 100);
                this.fragmentView.invalidate();
                z77 z77Var = MediaController.z().v0;
                if (z77Var != null && z77Var.g4() && this.W) {
                    MediaController.z().m0(false);
                }
            } else {
                MediaController.z().m0(true);
            }
        }
        if (yc2Var != null) {
            if (yc2Var instanceof yc2) {
                messageObject = yc2Var.getMessageObject();
            } else {
                messageObject = ((rl1) yc2Var).getMessageObject();
            }
            this.N.h0(messageObject.k.date, false, true);
        }
        this.Q = false;
        if (!(view2 instanceof yc2) && !(view2 instanceof rl1)) {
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
                this.N.setTranslationY(((-rl1Var.getMeasuredHeight()) << 1) + bottom2);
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
        eu euVar = this.w;
        if (euVar != null) {
            int childCount = euVar.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.w.getChildAt(i);
                boolean z2 = true;
                if (childAt instanceof yc2) {
                    yc2 yc2Var = (yc2) childAt;
                    z77 messageObject = yc2Var.getMessageObject();
                    if (messageObject != null) {
                        if (!this.actionBar.C()) {
                            yc2Var.setDrawSelectionBackground(false);
                            yc2Var.m3(false, true);
                            yc2Var.o3(false, false, true);
                        }
                        if (this.I0 != Integer.MAX_VALUE && messageObject.L1() == this.I0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        yc2Var.setHighlighted(z);
                        if (this.I0 != Integer.MAX_VALUE) {
                            sf1 sf1Var = this.J0;
                            if (sf1Var != null) {
                                gl.r(sf1Var);
                            }
                            sf1 sf1Var2 = new sf1(this, (byte) 0);
                            this.J0 = sf1Var2;
                            gl.e3(sf1Var2, 1000L);
                        }
                        if (!TextUtils.isEmpty(this.x0)) {
                            yc2Var.v3(this.x0);
                        } else {
                            yc2Var.v3(null);
                        }
                        if (this.w.getScrollState() == 0) {
                            z2 = false;
                        }
                        yc2Var.setSpoilersSuppressed(z2);
                    }
                } else if (childAt instanceof rl1) {
                    rl1 rl1Var = (rl1) childAt;
                    rl1Var.setMessageObject(rl1Var.getMessageObject());
                    if (this.w.getScrollState() == 0) {
                        z2 = false;
                    }
                    rl1Var.setSpoilersSuppressed(z2);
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
        or7.e().b(this, or7.l4);
        or7.f(this.currentAccount).b(this, or7.h2);
        or7.f(this.currentAccount).b(this, or7.g2);
        or7.f(this.currentAccount).b(this, or7.f2);
        or7.f(this.currentAccount).b(this, or7.e2);
        or7.e().b(this, or7.C4);
        X0(true);
        TLRPC.TL_channels_getParticipants tL_channels_getParticipants = new TLRPC.TL_channels_getParticipants();
        tL_channels_getParticipants.channel = fg7.i1(this.f);
        tL_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsAdmins();
        tL_channels_getParticipants.offset = 0;
        tL_channels_getParticipants.limit = 200;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_getParticipants, new of1(this, (byte) 4)), this.classGuid);
        setBulletinDelegate(new az((byte) 4));
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        or7.e().n(this, or7.l4);
        or7.f(this.currentAccount).n(this, or7.h2);
        or7.f(this.currentAccount).n(this, or7.g2);
        or7.f(this.currentAccount).n(this, or7.f2);
        or7.f(this.currentAccount).n(this, or7.e2);
        or7.e().n(this, or7.C4);
        this.z0.e();
    }

    @Override
    public final void onPause() {
        super.onPause();
        ig1 ig1Var = this.Y;
        if (ig1Var != null) {
            g1d g1dVar = ig1Var.w;
            if (g1dVar != null) {
                g1dVar.b(false);
            }
            ig1Var.G = true;
        }
        UndoView undoView = this.x;
        if (undoView != null) {
            undoView.d(0, true);
        }
        this.k0 = true;
        this.l0 = true;
        wj4 wj4Var = wj4.f;
        if (wj4Var != null && wj4Var.a) {
            wj4 t = wj4.t();
            if (t.a) {
                int i = nc0.G;
                ((dc0) t.d).b(false);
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
        ig1 ig1Var = this.Y;
        if (ig1Var != null) {
            g1d g1dVar = ig1Var.w;
            if (g1dVar != null) {
                g1dVar.b(true);
            }
            ig1Var.G = false;
        }
        this.k0 = false;
        L0(false);
        if (this.l0) {
            this.l0 = false;
            hg1 hg1Var = this.F;
            if (hg1Var != null) {
                hg1Var.f();
            }
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            RadialProgressView radialProgressView = this.s;
            if (radialProgressView != null) {
                radialProgressView.setProgressColor(etb.w0(null, etb.Zc, false));
            }
        } catch (Exception e) {
            zd4.g(e, true);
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
