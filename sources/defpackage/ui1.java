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
public final class ui1 extends e implements a38 {
    public static int U0 = 10;
    public static final int[] V0 = {e38.V, e38.r, e38.s, e38.C, e38.I0};
    public String A0;
    public fv6 B0;
    public final pp C0;
    public final HashMap D0;
    public HashMap E0;
    public boolean F0;
    public final ji1 G0;
    public j97 H;
    public mi1 H0;
    public ri1 I;
    public final ArrayList I0;
    public TextView J;
    public final fv6 J0;
    public yx1 K;
    public hi1 K0;
    public FrameLayout L;
    public int L0;
    public wb2 M;
    public ci1 M0;
    public LinearLayout N;
    public wf2 N0;
    public ImageView O;
    public int O0;
    public ac P;
    public final ti1 P0;
    public zn1 Q;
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
    public final gb5 a;
    public i22 a0;
    public final go0 b;
    public si1 b0;
    public final go0 c;
    public vh7 c0;
    public final kx3 d;
    public TLRPC.ChannelParticipant d0;
    public final int e;
    public FrameLayout e0;
    public final TLRPC.Chat f;
    public ImageView f0;
    public i5b g0;
    public final ArrayList h;
    public me h0;
    public gz i0;
    public TextureView j0;
    private Path k0;
    public int l0;
    public int m0;
    public FrameLayout n;
    public boolean n0;
    public boolean o0;
    public final fv6 p0;
    public final fv6 q0;
    public View r;
    public final HashMap r0;
    public RadialProgressView s;
    public final ArrayList s0;
    public final ArrayList t0;
    public final HashSet u0;
    public boolean v0;
    public cw w;
    public boolean w0;
    public UndoView x;
    public boolean x0;
    public yt y;
    public ArrayList y0;
    public z1c z0;

    public ui1(TLRPC.Chat chat) {
        super(null);
        int M;
        int M2;
        this.h = new ArrayList();
        this.X = new int[]{2};
        this.l0 = -1;
        this.m0 = 0;
        this.n0 = true;
        this.o0 = false;
        this.p0 = new fv6();
        this.q0 = new fv6();
        this.r0 = new HashMap();
        this.s0 = new ArrayList();
        this.t0 = new ArrayList();
        this.u0 = new HashSet();
        this.z0 = null;
        this.A0 = "";
        this.C0 = new pp(V0);
        this.D0 = new HashMap();
        this.G0 = new ji1(this);
        this.I0 = new ArrayList();
        this.J0 = new fv6();
        this.L0 = Integer.MAX_VALUE;
        this.P0 = new ti1(this);
        this.R0 = -1;
        this.T0 = new RectF();
        ea5 ea5Var = this.glassEngine;
        ea5Var.a = new ai1(this);
        ?? obj = new Object();
        this.a = obj;
        go0 go0Var = new go0(obj, obj, obj);
        this.b = go0Var;
        go0Var.j = ea5Var;
        if (Build.VERSION.SDK_INT >= 31 && pxa.f()) {
            kx3 kx3Var = new kx3(false);
            this.d = kx3Var;
            this.glassEngine.a(kx3Var);
            fb5 fb5Var = new fb5(obj);
            fb5Var.d = kx3Var;
            fb5Var.e = -3;
            fb5Var.f = obj;
            if (il6.e(262144)) {
                fb5 fb5Var2 = new fb5(obj);
                fb5Var2.d = kx3Var;
                fb5Var2.e = -2;
                fb5Var2.f = obj;
                go0 go0Var2 = new go0(fb5Var2, fb5Var2, fb5Var2);
                this.c = go0Var2;
                go0Var2.j = this.glassEngine;
                if (il6.e(262144)) {
                    M2 = an.M(8.0f);
                } else {
                    M2 = an.M(48.0f);
                }
                go0Var2.d = M2;
                go0Var2.e = M2;
                go0Var2.k = true;
                this.e = 0;
            } else {
                go0 go0Var3 = new go0(fb5Var, fb5Var, fb5Var);
                this.c = go0Var3;
                go0Var3.j = this.glassEngine;
                if (il6.e(262144)) {
                    M = an.M(8.0f);
                } else {
                    M = an.M(48.0f);
                }
                go0Var3.d = M;
                go0Var3.e = M;
                this.e = an.M(48.0f);
            }
        } else {
            this.d = null;
            this.e = 0;
            go0 go0Var4 = new go0(obj, obj, obj);
            this.c = go0Var4;
            go0Var4.j = this.glassEngine;
        }
        this.f = chat;
    }

    public static a D0(ui1 ui1Var) {
        return ui1Var.actionBar;
    }

    public static a E0(ui1 ui1Var) {
        return ui1Var.actionBar;
    }

    public static a F0(ui1 ui1Var) {
        return ui1Var.actionBar;
    }

    public static a G0(ui1 ui1Var) {
        return ui1Var.actionBar;
    }

    public static a K0(ui1 ui1Var) {
        return ui1Var.actionBar;
    }

    public static a L0(ui1 ui1Var) {
        return ui1Var.actionBar;
    }

    public static a M0(ui1 ui1Var) {
        return ui1Var.actionBar;
    }

    public static a N0(ui1 ui1Var) {
        return ui1Var.actionBar;
    }

    public static a O0(ui1 ui1Var) {
        return ui1Var.actionBar;
    }

    public static a P0(ui1 ui1Var) {
        return ui1Var.actionBar;
    }

    public static n99 X0(CharSequence charSequence) {
        hr2[] hr2VarArr;
        if (charSequence instanceof Spannable) {
            for (hr2 hr2Var : (hr2[]) ((Spannable) charSequence).getSpans(0, charSequence.length(), hr2.class)) {
                if (hr2Var != null) {
                    Drawable drawable = hr2Var.c;
                    if (drawable instanceof n99) {
                        return (n99) drawable;
                    }
                }
            }
            return null;
        }
        return null;
    }

    public static a h0(ui1 ui1Var) {
        return ui1Var.actionBar;
    }

    public static a i0(ui1 ui1Var) {
        return ui1Var.actionBar;
    }

    public static int k0(ui1 ui1Var) {
        return ui1Var.currentAccount;
    }

    public static int l0(ui1 ui1Var) {
        return ui1Var.currentAccount;
    }

    public static void l1(int i, vh7 vh7Var) {
        if (vh7Var == null) {
            return;
        }
        if (i <= 0) {
            TLRPC.ReplyMarkup replyMarkup = vh7Var.k.reply_markup;
            if (replyMarkup instanceof TLRPC.TL_replyInlineMarkup) {
                ((TLRPC.TL_replyInlineMarkup) replyMarkup).rows.clear();
            }
            TLRPC.ReplyMarkup replyMarkup2 = vh7Var.k.reply_markup;
            if (replyMarkup2 instanceof TLRPC.TL_replyKeyboardMarkup) {
                ((TLRPC.TL_replyKeyboardMarkup) replyMarkup2).rows.clear();
            }
        } else {
            TLRPC.TL_replyInlineMarkup tL_replyInlineMarkup = new TLRPC.TL_replyInlineMarkup();
            vh7Var.k.reply_markup = tL_replyInlineMarkup;
            TL_keyboard.TL_keyboardInlineButtonRow tL_keyboardInlineButtonRow = new TL_keyboard.TL_keyboardInlineButtonRow();
            tL_replyInlineMarkup.rows.add(tL_keyboardInlineButtonRow);
            TL_keyboard.TL_keyboardInlineButton tL_keyboardInlineButton = new TL_keyboard.TL_keyboardInlineButton();
            tL_keyboardInlineButton.text = qo6.G(i, "EventLogExpandMore", new Object[0]);
            tL_keyboardInlineButtonRow.buttons.add(tL_keyboardInlineButton);
        }
        vh7Var.w5();
    }

    public static int m0(ui1 ui1Var) {
        return ui1Var.currentAccount;
    }

    public static int n0(ui1 ui1Var) {
        return ui1Var.classGuid;
    }

    public static CharSequence n1(SpannableStringBuilder spannableStringBuilder) {
        int t = an.t(spannableStringBuilder, "\n\n");
        if (t >= 0 && Build.VERSION.SDK_INT >= 29) {
            tx1.p();
            spannableStringBuilder.setSpan(tx1.g(an.M(8.0f)), t + 1, t + 2, 33);
        }
        return spannableStringBuilder;
    }

    public static int o0(ui1 ui1Var) {
        return ui1Var.currentAccount;
    }

    public static int p0(ui1 ui1Var) {
        return ui1Var.currentAccount;
    }

    public static int q0(ui1 ui1Var) {
        return ui1Var.currentAccount;
    }

    public static int r0(ui1 ui1Var) {
        return ui1Var.currentAccount;
    }

    public static a s0(ui1 ui1Var) {
        return ui1Var.actionBar;
    }

    public static int t0(ui1 ui1Var) {
        return ui1Var.currentAccount;
    }

    public static int u0(ui1 ui1Var) {
        return ui1Var.currentAccount;
    }

    public static int v0(ui1 ui1Var) {
        return ui1Var.currentAccount;
    }

    public static int w0(ui1 ui1Var) {
        return ui1Var.currentAccount;
    }

    public static int x0(ui1 ui1Var) {
        return ui1Var.classGuid;
    }

    public final vh7 Q0(long j, long j2, ArrayList arrayList, boolean z, boolean z2) {
        vh7 vh7Var;
        vh7 vh7Var2;
        String str;
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.t0;
            vh7Var = null;
            if (i < arrayList2.size()) {
                vh7Var2 = (vh7) arrayList2.get(i);
                if (vh7Var2 != null && vh7Var2.U == xd2.b && vh7Var2.J0 == j) {
                    break;
                }
                i++;
            } else {
                vh7Var2 = null;
                break;
            }
        }
        if (vh7Var2 == null) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.dialog_id = -this.f.id;
            tL_message.id = -1;
            try {
                tL_message.date = ((vh7) arrayList.get(0)).k.date;
            } catch (Exception e) {
                mk4.g(e, true);
            }
            vh7Var2 = new vh7(this.currentAccount, tL_message, false, false);
        }
        TLRPC.User b2 = getMessagesController().b2(Long.valueOf(j2));
        vh7Var2.U = xd2.b;
        if (z2 && arrayList.size() > 1) {
            vh7Var2.J0 = j;
        } else {
            vh7Var2.J0 = -1L;
        }
        String join = TextUtils.join(", ", Collection.EL.stream(arrayList).map(new k20((byte) 2)).distinct().map(new bi1(this, (byte) 0)).filter(new yi((byte) 2)).limit(4L).toArray());
        if (z2) {
            str = "EventLogDeletedMultipleMessagesToExpand";
        } else {
            str = "EventLogDeletedMultipleMessages";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(vh7.R5(qo6.G(arrayList.size(), str, join), "un1", b2));
        if (z2 && arrayList.size() > 1) {
            n99 X0 = X0(vh7Var2.v);
            int i2 = 2131750958;
            if (X0 == null) {
                if (z) {
                    i2 = 2131750959;
                }
                X0 = new n99(qo6.M0(i2, null));
                Typeface o = an.o();
                hp hpVar = X0.a;
                hpVar.x(o);
                hpVar.w(an.M(10.0f));
                if (X0.c != -1) {
                    X0.c = -1;
                    X0.invalidateSelf();
                }
                X0.a(503316480);
            } else {
                hp hpVar2 = X0.a;
                if (z) {
                    i2 = 2131750959;
                }
                hpVar2.t(qo6.M0(i2, null), false, true);
            }
            X0.setBounds(0, 0, X0.getIntrinsicWidth(), an.M(17.33f));
            spannableStringBuilder.append((CharSequence) " S");
            spannableStringBuilder.setSpan(new hr2(0, X0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        vh7Var2.v = spannableStringBuilder;
        if (arrayList.size() > 0) {
            vh7Var = (vh7) w50.g(1, arrayList);
        }
        if (vh7Var != null) {
            long j3 = vh7Var.T;
            fv6 fv6Var = this.J0;
            if (!fv6Var.d(j3)) {
                long j4 = vh7Var.T;
                int i3 = U0;
                U0 = i3 + 1;
                fv6Var.k(j4, Integer.valueOf(i3));
            }
            vh7Var2.m1 = ((Integer) fv6Var.f(vh7Var.T)).intValue();
        }
        return vh7Var2;
    }

    public final void R0(android.os.Bundle r6, long r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ui1.R0(android.os.Bundle, long):void");
    }

    public final void S0(vh7 vh7Var) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = qo6.M0(2131689472, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        alertDialog$Builder.j(qo6.M0(2131747396, null), null);
        if (vh7Var.D == 3) {
            dfVar.X = qo6.M0(2131747747, null);
        } else {
            dfVar.X = qo6.a0(null, null, 2131747774, vh7Var.I0().mime_type);
        }
        showDialog(dfVar);
    }

    public final void T0(boolean z) {
        int abs;
        yt ytVar = this.y;
        if (ytVar != null && !this.n0) {
            int K0 = ytVar.K0();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ui1.U0(android.view.View, float, float):boolean");
    }

    public final TextureView V0(boolean z) {
        if (this.parentLayout == null) {
            return null;
        }
        if (this.h0 == null) {
            me meVar = new me((byte) 7, getParentActivity(), this);
            this.h0 = meVar;
            meVar.setOutlineProvider(new sk((byte) 2));
            this.h0.setClipToOutline(true);
            this.h0.setWillNotDraw(false);
            this.h0.setVisibility(4);
            gz gzVar = new gz(getParentActivity());
            this.i0 = gzVar;
            gzVar.setBackgroundColor(0);
            if (z) {
                this.h0.addView(this.i0, tzg.c(-1.0f, -1));
            }
            TextureView textureView = new TextureView(getParentActivity());
            this.j0 = textureView;
            textureView.setOpaque(false);
            this.i0.addView(this.j0, tzg.c(-1.0f, -1));
        }
        if (this.h0.getParent() == null) {
            si1 si1Var = this.b0;
            me meVar2 = this.h0;
            int i = an.u;
            si1Var.addView(meVar2, 1, new FrameLayout.LayoutParams(i, i));
        }
        this.h0.setVisibility(4);
        this.i0.setDrawingReady(false);
        return this.j0;
    }

    public final void W0() {
        long j;
        vh7 vh7Var;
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
                vh7 vh7Var2 = (vh7) arrayList4.get(i3);
                if (vh7Var2 != null && (tL_channelAdminLogEvent2 = vh7Var2.L1) != null && (tL_channelAdminLogEvent2.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) {
                    j = tL_channelAdminLogEvent2.user_id;
                } else {
                    j = 0;
                }
                if (vh7Var2.m1 <= 0) {
                    int i4 = U0;
                    U0 = i4 + 1;
                    vh7Var2.m1 = i4;
                }
                int i5 = i3 + 1;
                if (i5 < arrayList4.size()) {
                    vh7Var = (vh7) arrayList4.get(i5);
                } else {
                    vh7Var = null;
                }
                if (vh7Var != null && (tL_channelAdminLogEvent = vh7Var.L1) != null && (tL_channelAdminLogEvent.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) {
                    j2 = tL_channelAdminLogEvent.user_id;
                } else {
                    j2 = 0;
                }
                if (j != 0) {
                    arrayList3.add(vh7Var2);
                } else {
                    arrayList2.add(vh7Var2);
                }
                if (j != j2 && !arrayList3.isEmpty()) {
                    TLRPC.ReplyMarkup replyMarkup = vh7Var2.k.reply_markup;
                    if ((replyMarkup instanceof TLRPC.TL_replyInlineMarkup) && !((TLRPC.TL_replyInlineMarkup) replyMarkup).rows.isEmpty()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    int size = arrayList2.size();
                    ArrayList arrayList5 = new ArrayList();
                    for (int size2 = arrayList3.size() - 1; size2 >= 0 && ((vh7) arrayList3.get(size2)).U == xd2.b; size2--) {
                        arrayList5.add((vh7) arrayList3.remove(size2));
                    }
                    if (!arrayList3.isEmpty()) {
                        vh7 vh7Var3 = (vh7) w50.g(1, arrayList3);
                        if (TextUtils.isEmpty(this.A0) && arrayList3.size() > 3) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        Long valueOf = Long.valueOf(vh7Var3.T);
                        HashSet hashSet = this.u0;
                        if (!hashSet.contains(valueOf) && z2) {
                            l1(arrayList3.size() - 1, vh7Var3);
                            arrayList2.add(vh7Var3);
                        } else {
                            for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                                l1(0, (vh7) arrayList3.get(i6));
                            }
                            arrayList2.addAll(arrayList3);
                        }
                        TLRPC.ReplyMarkup replyMarkup2 = vh7Var3.k.reply_markup;
                        if ((replyMarkup2 instanceof TLRPC.TL_replyInlineMarkup) && !((TLRPC.TL_replyInlineMarkup) replyMarkup2).rows.isEmpty()) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (z != z3) {
                            vh7Var3.M1 = true;
                            ri1 ri1Var = this.I;
                            if (z) {
                                i = arrayList3.size() - 1;
                            } else {
                                i = 0;
                            }
                            ri1Var.g(i + size);
                            ri1 ri1Var2 = this.I;
                            if (z) {
                                i2 = arrayList3.size() - 1;
                            } else {
                                i2 = 0;
                            }
                            ri1Var2.g(size + i2 + 1);
                        }
                        long j3 = vh7Var2.T;
                        arrayList = arrayList3;
                        arrayList2.add(Q0(j3, vh7Var2.L1.user_id, arrayList3, hashSet.contains(Long.valueOf(j3)), z2));
                    } else {
                        arrayList = arrayList3;
                    }
                    if (!arrayList5.isEmpty()) {
                        vh7 vh7Var4 = (vh7) w50.g(1, arrayList5);
                        arrayList2.addAll(arrayList5);
                        arrayList2.add(Q0(vh7Var4.T, vh7Var4.L1.user_id, arrayList5, true, false));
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
                    this.V.addListener(new k01(this, (byte) 6));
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
        kx3 kx3Var;
        if (Build.VERSION.SDK_INT >= 31 && (kx3Var = this.d) != null) {
            if (e1g.a(i, 4)) {
                oa5 e = this.glassEngine.e();
                e.b(this.w.getY(), this.b0.getWidth(), this.w.getY() + this.w.getHeight());
                kx3Var.h(e);
            }
            si1 si1Var = this.b0;
            Objects.requireNonNull(si1Var);
            kx3Var.e(new sd0(si1Var, (byte) 3), this.b0.getWidth(), this.b0.getHeight());
        }
    }

    public final void a1(int r21, java.util.ArrayList r22, java.lang.Integer r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ui1.a1(int, java.util.ArrayList, java.lang.Integer):void");
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ord.qj));
        hashSet.add(Integer.valueOf(ord.pj));
        hashSet.add(Integer.valueOf(ord.oj));
        hashSet.add(Integer.valueOf(ord.qf));
        hashSet.add(Integer.valueOf(ord.pf));
        hashSet.add(Integer.valueOf(ord.Ac));
        hashSet.add(Integer.valueOf(ord.bf));
        hashSet.add(Integer.valueOf(ord.Cc));
        hashSet.add(Integer.valueOf(ord.Bc));
        hashSet.add(Integer.valueOf(ord.df));
        hashSet.add(Integer.valueOf(ord.cf));
        hashSet.add(Integer.valueOf(ord.gd));
        hashSet.add(Integer.valueOf(ord.Ue));
        hashSet.add(Integer.valueOf(ord.fd));
        hashSet.add(Integer.valueOf(ord.Te));
        hashSet.add(Integer.valueOf(ord.Bb));
        hashSet.add(Integer.valueOf(ord.zc));
        hashSet.add(Integer.valueOf(ord.Ab));
        hashSet.add(Integer.valueOf(ord.yc));
        hashSet.add(Integer.valueOf(ord.Lb));
        hashSet.add(Integer.valueOf(ord.Fd));
        hashSet.add(Integer.valueOf(ord.ve));
        hashSet.add(Integer.valueOf(ord.wc));
        hashSet.add(Integer.valueOf(ord.ue));
        hashSet.add(Integer.valueOf(ord.vc));
        hashSet.add(Integer.valueOf(ord.te));
        hashSet.add(Integer.valueOf(ord.uc));
        hashSet.add(Integer.valueOf(ord.se));
        hashSet.add(Integer.valueOf(ord.tc));
        hashSet.add(Integer.valueOf(ord.re));
        hashSet.add(Integer.valueOf(ord.sc));
        hashSet.add(Integer.valueOf(ord.qe));
        hashSet.add(Integer.valueOf(ord.rc));
        hashSet.add(Integer.valueOf(ord.pe));
        hashSet.add(Integer.valueOf(ord.qc));
        hashSet.add(Integer.valueOf(ord.oe));
        hashSet.add(Integer.valueOf(ord.pc));
        hashSet.add(Integer.valueOf(ord.ne));
        hashSet.add(Integer.valueOf(ord.oc));
        hashSet.add(Integer.valueOf(ord.me));
        hashSet.add(Integer.valueOf(ord.nc));
        hashSet.add(Integer.valueOf(ord.le));
        hashSet.add(Integer.valueOf(ord.mc));
        hashSet.add(Integer.valueOf(ord.ke));
        hashSet.add(Integer.valueOf(ord.lc));
        hashSet.add(Integer.valueOf(ord.je));
        hashSet.add(Integer.valueOf(ord.kc));
        hashSet.add(Integer.valueOf(ord.ge));
        hashSet.add(Integer.valueOf(ord.ie));
        hashSet.add(Integer.valueOf(ord.he));
        hashSet.add(Integer.valueOf(ord.fe));
        hashSet.add(Integer.valueOf(ord.gc));
        hashSet.add(Integer.valueOf(ord.ee));
        hashSet.add(Integer.valueOf(ord.fc));
        hashSet.add(Integer.valueOf(ord.de));
        hashSet.add(Integer.valueOf(ord.ec));
        hashSet.add(Integer.valueOf(ord.ce));
        hashSet.add(Integer.valueOf(ord.Wb));
        hashSet.add(Integer.valueOf(ord.ae));
        hashSet.add(Integer.valueOf(ord.Yb));
        hashSet.add(Integer.valueOf(ord.Zd));
        hashSet.add(Integer.valueOf(ord.dc));
        hashSet.add(Integer.valueOf(ord.Yd));
        hashSet.add(Integer.valueOf(ord.Vd));
        hashSet.add(Integer.valueOf(ord.cc));
        hashSet.add(Integer.valueOf(ord.Ud));
        hashSet.add(Integer.valueOf(ord.bc));
        hashSet.add(Integer.valueOf(ord.Td));
        hashSet.add(Integer.valueOf(ord.Sd));
        hashSet.add(Integer.valueOf(ord.Sb));
        hashSet.add(Integer.valueOf(ord.Od));
        hashSet.add(Integer.valueOf(ord.Rb));
        hashSet.add(Integer.valueOf(ord.Nd));
        hashSet.add(Integer.valueOf(ord.Md));
        hashSet.add(Integer.valueOf(ord.Qb));
        hashSet.add(Integer.valueOf(ord.Ld));
        hashSet.add(Integer.valueOf(ord.Pb));
        hashSet.add(Integer.valueOf(ord.Kd));
        hashSet.add(Integer.valueOf(ord.Ob));
        hashSet.add(Integer.valueOf(ord.Jd));
        hashSet.add(Integer.valueOf(ord.Id));
        hashSet.add(Integer.valueOf(ord.Gd));
        hashSet.add(Integer.valueOf(ord.Cd));
        hashSet.add(Integer.valueOf(ord.Kb));
        hashSet.add(Integer.valueOf(ord.Bd));
        hashSet.add(Integer.valueOf(ord.Jb));
        hashSet.add(Integer.valueOf(ord.zd));
        hashSet.add(Integer.valueOf(ord.yd));
        hashSet.add(Integer.valueOf(ord.xd));
        hashSet.add(Integer.valueOf(ord.wd));
        hashSet.add(Integer.valueOf(ord.Ib));
        hashSet.add(Integer.valueOf(ord.vd));
        hashSet.add(Integer.valueOf(ord.ud));
        hashSet.add(Integer.valueOf(ord.td));
        hashSet.add(Integer.valueOf(ord.rd));
        hashSet.add(Integer.valueOf(ord.qd));
        hashSet.add(Integer.valueOf(ord.ka));
        hashSet.add(Integer.valueOf(ord.l7));
        hashSet.add(Integer.valueOf(ord.tb));
        hashSet.add(Integer.valueOf(ord.pd));
        hashSet.add(Integer.valueOf(ord.od));
        hashSet.add(Integer.valueOf(ord.Hb));
        hashSet.add(Integer.valueOf(ord.Gb));
        hashSet.add(Integer.valueOf(ord.nd));
        hashSet.add(Integer.valueOf(ord.md));
        hashSet.add(Integer.valueOf(ord.ld));
        hashSet.add(Integer.valueOf(ord.Fb));
        hashSet.add(Integer.valueOf(ord.Eb));
        hashSet.add(Integer.valueOf(ord.kd));
        hashSet.add(Integer.valueOf(ord.jd));
        hashSet.add(Integer.valueOf(ord.id));
        hashSet.add(Integer.valueOf(ord.Db));
        hashSet.add(Integer.valueOf(ord.Cb));
        hashSet.add(Integer.valueOf(ord.dd));
        hashSet.add(Integer.valueOf(ord.xb));
        hashSet.add(Integer.valueOf(ord.wb));
        hashSet.add(Integer.valueOf(ord.vb));
        hashSet.add(Integer.valueOf(ord.ub));
        hashSet.add(Integer.valueOf(ord.Sc));
        hashSet.add(Integer.valueOf(ord.Rc));
        hashSet.add(Integer.valueOf(ord.Qc));
        hashSet.add(Integer.valueOf(ord.Pc));
        hashSet.add(Integer.valueOf(ord.Xc));
        hashSet.add(Integer.valueOf(ord.Wc));
        hashSet.add(Integer.valueOf(ord.Vc));
        hashSet.add(Integer.valueOf(ord.Uc));
        hashSet.add(Integer.valueOf(ord.mb));
        hashSet.add(Integer.valueOf(ord.qb));
        hashSet.add(Integer.valueOf(ord.pb));
        hashSet.add(Integer.valueOf(ord.ob));
        hashSet.add(Integer.valueOf(ord.lb));
        hashSet.add(Integer.valueOf(ord.nb));
        hashSet.add(Integer.valueOf(ord.na));
        hashSet.add(Integer.valueOf(ord.Oc));
        hashSet.add(Integer.valueOf(ord.la));
        hashSet.add(Integer.valueOf(ord.i8));
        hashSet.add(Integer.valueOf(ord.h8));
        hashSet.add(Integer.valueOf(ord.g8));
        hashSet.add(Integer.valueOf(ord.f8));
        hashSet.add(Integer.valueOf(ord.e8));
        hashSet.add(Integer.valueOf(ord.d8));
        hashSet.add(Integer.valueOf(ord.c8));
        hashSet.add(Integer.valueOf(ord.O7));
        hashSet.add(Integer.valueOf(ord.N7));
        hashSet.add(Integer.valueOf(ord.M7));
        hashSet.add(Integer.valueOf(ord.L7));
        hashSet.add(Integer.valueOf(ord.K7));
        hashSet.add(Integer.valueOf(ord.J7));
        hashSet.add(Integer.valueOf(ord.I7));
        hashSet.add(Integer.valueOf(ord.D7));
        hashSet.add(Integer.valueOf(ord.n8));
        hashSet.add(Integer.valueOf(ord.v8));
        hashSet.add(Integer.valueOf(ord.p8));
        hashSet.add(Integer.valueOf(ord.m8));
    }

    public final void b1(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, View view, float f, float f2) {
        int i;
        boolean z;
        boolean z2;
        ArrayList arrayList4 = arrayList;
        if (!arrayList4.isEmpty() && getParentActivity() != null) {
            int i2 = 0;
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232595, 0, getResourceProvider(), getParentActivity());
            actionBarPopupWindow$ActionBarPopupWindowLayout.setMinimumWidth(an.M(200.0f));
            Rect rect = new Rect();
            getParentActivity().getResources().getDrawable(2131232595).mutate().getPadding(rect);
            qsd.h(ord.A8, getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                if (arrayList4.get(i3) == null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(new l8(getParentActivity(), getResourceProvider()), tzg.o(-1, 8));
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
                    c8Var.setMinimumWidth(an.M(200.0f));
                    c8Var.k((CharSequence) arrayList2.get(i3), ((Integer) arrayList3.get(i3)).intValue(), null);
                    if (((Integer) arrayList4.get(i3)).intValue() == 35) {
                        c8Var.d(getThemedColor(ord.k7), getThemedColor(ord.j7));
                    }
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                    c8Var.setOnClickListener(new dh(this, i3, arrayList4, (Integer) arrayList4.get(i3), (byte) 1));
                }
                i3++;
                arrayList4 = arrayList;
            }
            gi1 gi1Var = new gi1(this, this.b0.getContext(), (byte) 0);
            gi1Var.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, tzg.u(-2.0f, -2.0f, 3, 0.0f, 0.0f, 0.0f, 0.0f));
            gi1Var.setPopupWindowLayout(actionBarPopupWindow$ActionBarPopupWindowLayout);
            hi1 hi1Var = new hi1(this, gi1Var);
            this.K0 = hi1Var;
            hi1Var.e = true;
            hi1Var.c = (short) 220;
            hi1Var.setOutsideTouchable(true);
            this.K0.setClippingEnabled(true);
            this.K0.setAnimationStyle(2131755192);
            this.K0.setFocusable(true);
            gi1Var.measure(View.MeasureSpec.makeMeasureSpec(an.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(an.M(1000.0f), Integer.MIN_VALUE));
            this.K0.setInputMethodMode(2);
            this.K0.setSoftInputMode(48);
            this.K0.getContentView().setFocusableInTouchMode(true);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
            int left = (((view.getLeft() + ((int) f)) - gi1Var.getMeasuredWidth()) + rect.left) - an.M(28.0f);
            if (left < an.M(6.0f)) {
                left = an.M(6.0f);
            } else if (left > (this.w.getMeasuredWidth() - an.M(6.0f)) - gi1Var.getMeasuredWidth()) {
                left = (this.w.getMeasuredWidth() - an.M(6.0f)) - gi1Var.getMeasuredWidth();
            }
            if (an.S1()) {
                int[] iArr = new int[2];
                this.fragmentView.getLocationInWindow(iArr);
                left += iArr[0];
            }
            int height = this.b0.getHeight();
            int M = an.M(48.0f) + gi1Var.getMeasuredHeight();
            int J = this.b0.J();
            if (J > an.M(20.0f)) {
                height += J;
            }
            if (M < height) {
                i = (int) (this.w.getY() + view.getTop() + f2);
                if ((M - rect.top) - rect.bottom > an.M(240.0f)) {
                    i += an.M(240.0f) - M;
                }
                if (i < this.w.getY() + an.M(24.0f)) {
                    i = (int) (this.w.getY() + an.M(24.0f));
                } else {
                    int i4 = height - M;
                    if (i > i4 - an.M(8.0f)) {
                        i = i4 - an.M(8.0f);
                    }
                }
            } else {
                if (!this.inBubbleMode) {
                    i2 = an.m;
                }
                i = i2;
            }
            gi1Var.setMaxHeight(height - i);
            this.K0.showAtLocation(this.w, 51, left, i);
            this.K0.b();
        }
    }

    public final void c1(TLObject tLObject, TLRPC.TL_error tL_error) {
        TLRPC.ChatFull P0;
        if (tL_error == null) {
            pic picVar = (pic) tLObject;
            getMessagesController().q4(picVar.users, false);
            getMessagesController().j4(picVar.chats, false);
            this.y0 = picVar.participants;
            TLRPC.Chat chat = this.f;
            if (chat != null && (P0 = getMessagesController().P0(chat.id)) != null && P0.antispam) {
                TLRPC.ChannelParticipant channelParticipant = new TLRPC.ChannelParticipant();
                channelParticipant.user_id = getMessagesController().R3;
                channelParticipant.peer = getMessagesController().C1(channelParticipant.user_id);
                long j = getMessagesController().R3;
                if (getMessagesController().b2(Long.valueOf(j)) == null) {
                    ujd ujdVar = new ujd();
                    TLRPC.TL_inputUser tL_inputUser = new TLRPC.TL_inputUser();
                    tL_inputUser.user_id = j;
                    ujdVar.id.add(tL_inputUser);
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(ujdVar, new zh1(this, (byte) 1));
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
                arrayList.add(new wf2(context, this.currentAccount));
            }
        }
        this.Y = false;
        this.hasOwnBackground = true;
        ord.H(context, false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setCastShadows(false);
        this.actionBar.setBackground(null);
        this.actionBar.setOccupyStatusBar(!an.S1());
        this.actionBar.setBackButtonDrawable(new yf0(false));
        this.actionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 21));
        wb2 wb2Var = new wb2(context, null, false, null);
        this.M = wb2Var;
        dv1 dv1Var = wb2Var.h;
        if (dv1Var != null) {
            dv1Var.setTextSizePx(an.M(17.5f));
        }
        dv1 dv1Var2 = wb2Var.r;
        if (dv1Var2 != null) {
            dv1Var2.setTextSizePx(an.M(13.5f));
        }
        wb2Var.p0 = true;
        this.M.setOccupyStatusBar(!an.S1());
        this.actionBar.addView(this.M, 0, tzg.d(-2, -1.0f, 51, 54.0f, 0.0f, 52.0f, 0.0f));
        t7 a = this.actionBar.y().a(0, 2131232517);
        a.N();
        a.L = new h40(this, (byte) 1);
        this.R = a;
        a.setSearchFieldHint(qo6.M0(2131745398, null));
        this.R.setSearchPaddingStart(7);
        this.M.setEnabled(false);
        wb2 wb2Var2 = this.M;
        TLRPC.Chat chat = this.f;
        wb2Var2.setTitle(chat.title);
        this.M.setSubtitle(qo6.M0(2131750997, null));
        this.M.setChatAvatar(chat);
        li1 li1Var = new li1(this, context);
        this.fragmentView = li1Var;
        this.b0 = li1Var;
        li1Var.setOccupyStatusBar(!an.S1());
        this.b0.O(ord.q0());
        a aVar = this.actionBar;
        mo0 p = r1g.p(this.resourceProvider);
        go0 go0Var = this.c;
        aVar.U(go0Var, p, false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.L = frameLayout;
        frameLayout.setVisibility(4);
        this.b0.addView(this.L, tzg.e(-1, -2, 17));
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
        this.N.addView(this.O, tzg.t(54, 54, 17, 16, 20, 16, -4));
        this.P = new ac(context, (byte) 14);
        this.N.setBackground(ord.f0(an.M(12.0f), this.P, this.b0, null));
        this.P.setTextSize(1, 14.0f);
        this.P.setGravity(17);
        ac acVar = this.P;
        int i2 = ord.Tc;
        qsd.X(acVar, i2, null);
        this.P.setPadding(an.M(8.0f), an.M(5.0f), an.M(8.0f), an.M(5.0f));
        this.N.addView(this.P, tzg.t(-2, -2, 17, 0, 0, 0, 0));
        this.L.addView(this.N, tzg.d(-2, -2.0f, 17, 20.0f, 0.0f, 20.0f, 0.0f));
        cw cwVar = new cw((byte) 5, context, this);
        this.w = cwVar;
        cwVar.setOnItemClickListener(new xv6(this));
        this.w.setTag(1);
        this.w.setVerticalScrollBarEnabled(true);
        cw cwVar2 = this.w;
        ri1 ri1Var = new ri1(this, context);
        this.I = ri1Var;
        cwVar2.setAdapter(ri1Var);
        this.w.setClipToPadding(false);
        cw cwVar3 = this.w;
        int i3 = an.m;
        int i4 = this.e;
        cwVar3.setPadding(0, an.M(4.0f) + a.getCurrentActionBarHeight() + i3 + i4, 0, an.M(60.0f) + i4 + an.n);
        cw cwVar4 = this.w;
        mi1 mi1Var = new mi1(this, this.w, this.resourceProvider);
        this.H0 = mi1Var;
        cwVar4.setItemAnimator(mi1Var);
        this.H0.Q = true;
        this.w.setLayoutAnimation(null);
        yt ytVar = new yt(this);
        this.y = ytVar;
        ytVar.i1(1);
        this.y.k1(true);
        this.w.setLayoutManager(this.y);
        j97 j97Var = new j97(this.w, this.y);
        this.H = j97Var;
        j97Var.h = new ai1(this);
        j97Var.i = this.P0;
        this.b0.addView(this.w, tzg.c(-1.0f, -1));
        this.w.setOnScrollListener(new x(this));
        this.glassEngine.b(this.w);
        int i5 = this.l0;
        if (i5 != -1) {
            this.y.g1(i5, this.m0);
            this.l0 = -1;
        }
        i22 i22Var = new i22(context);
        this.a0 = i22Var;
        i22Var.setup(this.b);
        this.a0.setFadeZoneTop(an.M(2.0f) + a.getCurrentActionBarHeight() + an.m);
        this.a0.setFadeHeightTop(an.M(60.0f));
        this.a0.setFadeZoneBottom(an.M(7.0f) + an.M(44.0f) + an.M(9.0f) + an.n);
        this.a0.setFadeHeightBottom(an.M(60.0f));
        this.b0.addView(this.a0, tzg.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.n = frameLayout2;
        frameLayout2.setVisibility(4);
        this.b0.addView(this.n, tzg.e(-1, -1, 51));
        View view = new View(context);
        this.r = view;
        view.setBackground(ord.f0(an.M(18.0f), this.r, this.b0, null));
        this.n.addView(this.r, tzg.e(36, 36, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.s = radialProgressView;
        radialProgressView.setSize(an.M(28.0f));
        this.s.setProgressColor(ord.v0(null, i2, false));
        this.n.addView(this.s, tzg.e(32, 32, 17));
        zn1 zn1Var = new zn1(context);
        this.Q = zn1Var;
        zn1Var.setAlpha(0.0f);
        this.Q.setImportantForAccessibility(2);
        this.b0.addView(this.Q, tzg.d(-2, -2.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        this.b0.addView(this.actionBar);
        krd krdVar = this.resourceProvider;
        yx1 yx1Var = new yx1(context, krdVar, r1g.b(krdVar), go0Var);
        this.K = yx1Var;
        yx1Var.setTotalVisibilityFactor(1.0f);
        this.K.setTranslationY(-an.n);
        this.K.c(4, true, false);
        yx1 yx1Var2 = this.K;
        eo0 c = yx1Var2.n.c(yx1Var2, null, false);
        c.q(yx1Var2.r);
        g19.s(c, an.M(22.0f), 6.0f);
        yx1Var2.w = c;
        this.b0.addView(this.K, tzg.d(-1, 56.0f, 80, 54.0f, 0.0f, 0.0f, 3.0f));
        TextView textView = new TextView(context);
        this.J = textView;
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final ui1 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                ui1 ui1Var = this.b;
                switch (b) {
                    case 0:
                        if (ui1Var.getParentActivity() != null) {
                            mb mbVar = new mb(ui1Var, ui1Var.z0, ui1Var.B0, ui1Var.f.megagroup);
                            mbVar.V0(ui1Var.y0);
                            mbVar.a2 = new ai1(ui1Var);
                            ui1Var.showDialog(mbVar);
                            return;
                        }
                        return;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ui1Var.getParentActivity());
                        boolean z = ui1Var.f.megagroup;
                        df dfVar = alertDialog$Builder.a;
                        if (z) {
                            dfVar.X = an.X2(qo6.M0(2131750900, null));
                        } else {
                            dfVar.X = an.X2(qo6.M0(2131750899, null));
                        }
                        alertDialog$Builder.j(qo6.M0(2131747396, null), null);
                        dfVar.V = qo6.M0(2131750898, null);
                        ui1Var.showDialog(dfVar);
                        return;
                    default:
                        if (ui1Var.getParentActivity() != null) {
                            an.x1(ui1Var.R.getSearchField());
                            ui1Var.showDialog((d01) dl.o(ui1Var.getParentActivity(), new yh1(ui1Var, (byte) 0), null).b);
                            return;
                        }
                        return;
                }
            }
        });
        this.J.setTextSize(1, 15.0f);
        this.J.setTypeface(an.o());
        qsd.X(this.J, ord.mf, null);
        this.J.setText(qo6.M0(2131745545, null));
        this.J.setPadding(an.M(24.0f), 0, an.M(24.0f), 0);
        this.K.getContainer().addView(this.J, tzg.e(-2, -2, 17));
        this.K.f.add(this.J);
        this.K.d(false);
        this.K.b[4] = new View.OnClickListener(this) {
            public final ui1 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                ui1 ui1Var = this.b;
                switch (b) {
                    case 0:
                        if (ui1Var.getParentActivity() != null) {
                            mb mbVar = new mb(ui1Var, ui1Var.z0, ui1Var.B0, ui1Var.f.megagroup);
                            mbVar.V0(ui1Var.y0);
                            mbVar.a2 = new ai1(ui1Var);
                            ui1Var.showDialog(mbVar);
                            return;
                        }
                        return;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ui1Var.getParentActivity());
                        boolean z = ui1Var.f.megagroup;
                        df dfVar = alertDialog$Builder.a;
                        if (z) {
                            dfVar.X = an.X2(qo6.M0(2131750900, null));
                        } else {
                            dfVar.X = an.X2(qo6.M0(2131750899, null));
                        }
                        alertDialog$Builder.j(qo6.M0(2131747396, null), null);
                        dfVar.V = qo6.M0(2131750898, null);
                        ui1Var.showDialog(dfVar);
                        return;
                    default:
                        if (ui1Var.getParentActivity() != null) {
                            an.x1(ui1Var.R.getSearchField());
                            ui1Var.showDialog((d01) dl.o(ui1Var.getParentActivity(), new yh1(ui1Var, (byte) 0), null).b);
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
        this.e0.setPadding(0, an.M(3.0f), 0, 0);
        this.b0.addView(this.e0, tzg.e(-1, 51, 80));
        ImageView imageView2 = new ImageView(context);
        this.f0 = imageView2;
        imageView2.setScaleType(scaleType);
        this.f0.setImageResource(2131232091);
        qsd.s(this.f0, ord.jf, null, PorterDuff.Mode.MULTIPLY);
        this.e0.addView(this.f0, tzg.e(48, 48, 53));
        this.f0.setOnClickListener(new View.OnClickListener(this) {
            public final ui1 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                ui1 ui1Var = this.b;
                switch (b) {
                    case 0:
                        if (ui1Var.getParentActivity() != null) {
                            mb mbVar = new mb(ui1Var, ui1Var.z0, ui1Var.B0, ui1Var.f.megagroup);
                            mbVar.V0(ui1Var.y0);
                            mbVar.a2 = new ai1(ui1Var);
                            ui1Var.showDialog(mbVar);
                            return;
                        }
                        return;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ui1Var.getParentActivity());
                        boolean z = ui1Var.f.megagroup;
                        df dfVar = alertDialog$Builder.a;
                        if (z) {
                            dfVar.X = an.X2(qo6.M0(2131750900, null));
                        } else {
                            dfVar.X = an.X2(qo6.M0(2131750899, null));
                        }
                        alertDialog$Builder.j(qo6.M0(2131747396, null), null);
                        dfVar.V = qo6.M0(2131750898, null);
                        ui1Var.showDialog(dfVar);
                        return;
                    default:
                        if (ui1Var.getParentActivity() != null) {
                            an.x1(ui1Var.R.getSearchField());
                            ui1Var.showDialog((d01) dl.o(ui1Var.getParentActivity(), new yh1(ui1Var, (byte) 0), null).b);
                            return;
                        }
                        return;
                }
            }
        });
        i5b i5bVar = new i5b(context);
        this.g0 = i5bVar;
        qsd.W(i5bVar, ord.kf, null);
        this.g0.setTextSize(15);
        this.g0.setTypeface(an.o());
        this.e0.addView(this.g0, tzg.d(-1, -2.0f, 19, 108.0f, 0.0f, 0.0f, 0.0f));
        this.I.D(true);
        if (this.w0 && this.s0.isEmpty()) {
            an.Y3(this.n, true, 0.3f, true, true);
            this.w.setEmptyView(null);
        } else {
            an.Y3(this.n, false, 0.3f, true, true);
            this.w.setEmptyView(this.L);
        }
        cw cwVar5 = this.w;
        cwVar5.a2 = true;
        cwVar5.b2 = true;
        UndoView undoView = new UndoView(context);
        this.x = undoView;
        undoView.setAdditionalTranslationY(an.M(51.0f));
        this.b0.addView(this.x, tzg.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        o1();
        return this.fragmentView;
    }

    public final void d1(nic nicVar) {
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        vh7 vh7Var;
        int i = 0;
        this.H0.N = false;
        i1(false);
        kq7.w1(this.currentAccount).q4(nicVar.users, false);
        kq7.w1(this.currentAccount).j4(nicVar.chats, false);
        ArrayList arrayList = this.s0;
        boolean z = false;
        for (int i2 = 0; i2 < nicVar.events.size(); i2++) {
            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = nicVar.events.get(i2);
            long j = tL_channelAdminLogEvent.id;
            fv6 fv6Var = this.p0;
            if (fv6Var.h(j) < 0) {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent.action;
                if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) {
                    TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin tL_channelAdminLogEventActionParticipantToggleAdmin = (TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) channelAdminLogEventAction;
                    if ((tL_channelAdminLogEventActionParticipantToggleAdmin.prev_participant instanceof TLRPC.TL_channelParticipantCreator) && !(tL_channelAdminLogEventActionParticipantToggleAdmin.new_participant instanceof TLRPC.TL_channelParticipantCreator)) {
                    }
                }
                this.S = Math.min(this.S, tL_channelAdminLogEvent.id);
                vh7 vh7Var2 = new vh7(this.currentAccount, tL_channelAdminLogEvent, arrayList, this.r0, this.f, this.X, false);
                if (vh7Var2.U != xd2.y) {
                    fv6Var.k(tL_channelAdminLogEvent.id, vh7Var2);
                }
                z = true;
            }
        }
        arrayList.size();
        ArrayList arrayList2 = new ArrayList();
        for (int size = arrayList.size(); size < arrayList.size(); size++) {
            vh7 vh7Var3 = (vh7) arrayList.get(size);
            if (vh7Var3 != null && vh7Var3.U != xd2.a && vh7Var3.P1() >= 0) {
                this.q0.k(vh7Var3.P1(), vh7Var3);
            }
            if (vh7Var3 != null && (message = vh7Var3.k) != null && (messageReplyHeader = message.reply_to) != null) {
                if (messageReplyHeader.reply_to_peer_id == null) {
                    int i3 = 0;
                    while (true) {
                        if (i3 < arrayList.size()) {
                            if (size != i3) {
                                vh7Var = (vh7) arrayList.get(i3);
                                if (vh7Var.U != xd2.b && vh7Var.P1() == messageReplyHeader.reply_to_msg_id) {
                                    break;
                                }
                            }
                            i3++;
                        } else {
                            vh7Var = null;
                            break;
                        }
                    }
                    if (vh7Var != null) {
                        vh7Var3.C = vh7Var;
                    }
                }
                arrayList2.add(vh7Var3);
            }
        }
        if (!arrayList2.isEmpty()) {
            q57.e0(this.currentAccount).a1(arrayList2, -this.f.id, 0, 0L, new ci1(this, (byte) 0), getClassGuid(), null);
        }
        W0();
        this.w0 = false;
        if (!z) {
            this.v0 = true;
        }
        an.Y3(this.n, false, 0.3f, true, true);
        this.w.setEmptyView(this.L);
        ri1 ri1Var = this.I;
        if (ri1Var != null) {
            ri1Var.f();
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
        wf2 wf2Var;
        vh7 messageObject;
        wf2 wf2Var2;
        vh7 messageObject2;
        wf2 wf2Var3;
        vh7 messageObject3;
        boolean z;
        if (i == e38.r4) {
            cw cwVar = this.w;
            if (cwVar != null) {
                cwVar.n1();
                return;
            }
            return;
        }
        if (i == e38.j2) {
            if (((vh7) objArr[0]).s4()) {
                MediaController.x().o0(V0(true), this.i0, this.h0, true);
                int childCount = this.w.getChildCount();
                int i3 = 0;
                while (true) {
                    if (i3 < childCount) {
                        View childAt = this.w.getChildAt(i3);
                        if (childAt instanceof wf2) {
                            wf2 wf2Var4 = (wf2) childAt;
                            vh7 messageObject4 = wf2Var4.getMessageObject();
                            if (this.h0 != null && messageObject4.s4() && MediaController.x().H(messageObject4)) {
                                ImageReceiver photoImage = wf2Var4.getPhotoImage();
                                this.h0.setTranslationX(photoImage.O0);
                                this.h0.setTranslationY(wf2Var4.getTop() + this.fragmentView.getPaddingTop() + photoImage.P0);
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
                    vh7 vh7Var = MediaController.x().y0;
                    if (!z) {
                        this.h0.setTranslationY((-an.u) - 100);
                        this.fragmentView.invalidate();
                        if (vh7Var != null && vh7Var.s4() && (this.Z || MediaController.x().L0 != null)) {
                            MediaController.x().i0(false);
                        }
                    } else {
                        MediaController.x().i0(true);
                    }
                }
            }
            cw cwVar2 = this.w;
            if (cwVar2 != null) {
                int childCount2 = cwVar2.getChildCount();
                for (int i4 = 0; i4 < childCount2; i4++) {
                    View childAt2 = this.w.getChildAt(i4);
                    if ((childAt2 instanceof wf2) && (messageObject3 = (wf2Var3 = (wf2) childAt2).getMessageObject()) != null) {
                        if (!vh7.d5(messageObject3.k) && !messageObject3.U3()) {
                            if (messageObject3.s4()) {
                                wf2Var3.p0(null, false);
                                if (!MediaController.x().H(messageObject3) && messageObject3.b0 != 0.0f) {
                                    messageObject3.T5();
                                    wf2Var3.invalidate();
                                }
                            }
                        } else {
                            wf2Var3.i4(false, true, false);
                        }
                    }
                }
            }
        } else if (i != e38.h2 && i != e38.i2) {
            if (i == e38.g2) {
                Integer num = (Integer) objArr[0];
                cw cwVar3 = this.w;
                if (cwVar3 != null) {
                    int childCount3 = cwVar3.getChildCount();
                    for (int i5 = 0; i5 < childCount3; i5++) {
                        View childAt3 = this.w.getChildAt(i5);
                        if ((childAt3 instanceof wf2) && (messageObject2 = (wf2Var2 = (wf2) childAt3).getMessageObject()) != null && messageObject2.i1() == num.intValue()) {
                            vh7 vh7Var2 = MediaController.x().y0;
                            if (vh7Var2 != null) {
                                messageObject2.b0 = vh7Var2.b0;
                                messageObject2.i0 = vh7Var2.i0;
                                messageObject2.j0 = vh7Var2.j0;
                                wf2Var2.o4();
                                return;
                            }
                            return;
                        }
                    }
                }
            } else if (i == e38.I4 && this.fragmentView != null) {
                this.b0.O(ord.q0());
                this.r.invalidate();
                ac acVar = this.P;
                if (acVar != null) {
                    acVar.invalidate();
                }
                this.w.n1();
            }
        } else {
            cw cwVar4 = this.w;
            if (cwVar4 != null) {
                int childCount4 = cwVar4.getChildCount();
                for (int i6 = 0; i6 < childCount4; i6++) {
                    View childAt4 = this.w.getChildAt(i6);
                    if ((childAt4 instanceof wf2) && (messageObject = (wf2Var = (wf2) childAt4).getMessageObject()) != null) {
                        if (!vh7.d5(messageObject.k) && !messageObject.U3()) {
                            if (messageObject.s4() && !MediaController.x().H(messageObject)) {
                                wf2Var.p0(null, true);
                            }
                        } else {
                            wf2Var.i4(false, true, false);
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

    public final void e1(nic nicVar) {
        TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent;
        this.x0 = false;
        this.H0.N = false;
        i1(false);
        kq7.w1(this.currentAccount).q4(nicVar.users, false);
        kq7.w1(this.currentAccount).j4(nicVar.chats, false);
        ArrayList arrayList = new ArrayList();
        HashMap hashMap = new HashMap();
        boolean z = false;
        for (int i = 0; i < nicVar.events.size(); i++) {
            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent2 = nicVar.events.get(i);
            long j = tL_channelAdminLogEvent2.id;
            fv6 fv6Var = this.p0;
            if (fv6Var.h(j) < 0) {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent2.action;
                if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) {
                    TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin tL_channelAdminLogEventActionParticipantToggleAdmin = (TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) channelAdminLogEventAction;
                    if ((tL_channelAdminLogEventActionParticipantToggleAdmin.prev_participant instanceof TLRPC.TL_channelParticipantCreator) && !(tL_channelAdminLogEventActionParticipantToggleAdmin.new_participant instanceof TLRPC.TL_channelParticipantCreator)) {
                    }
                }
                this.S = Math.min(this.S, tL_channelAdminLogEvent2.id);
                vh7 vh7Var = new vh7(this.currentAccount, tL_channelAdminLogEvent2, arrayList, hashMap, this.f, this.X, false);
                if (vh7Var.U != xd2.y && (((tL_channelAdminLogEvent = vh7Var.L1) == null || !(tL_channelAdminLogEvent.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) && !fv6Var.d(tL_channelAdminLogEvent2.id))) {
                    this.s0.add(0, vh7Var);
                    fv6Var.k(tL_channelAdminLogEvent2.id, vh7Var);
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
        ri1 ri1Var;
        if (!this.w0) {
            ArrayList arrayList = this.s0;
            if (z) {
                this.S = Long.MAX_VALUE;
                FrameLayout frameLayout = this.n;
                if (frameLayout != null) {
                    an.Y3(frameLayout, true, 0.3f, true, true);
                    this.L.setVisibility(4);
                    this.w.setEmptyView(null);
                }
                this.p0.b();
                arrayList.clear();
                this.r0.clear();
                W0();
            }
            this.w0 = true;
            oyc oycVar = new oyc();
            oycVar.channel = kq7.k1(this.f);
            oycVar.q = this.A0;
            oycVar.limit = 50;
            if (!z && !arrayList.isEmpty()) {
                oycVar.max_id = this.S;
            } else {
                oycVar.max_id = 0L;
            }
            oycVar.min_id = 0L;
            z1c z1cVar = this.z0;
            if (z1cVar != null) {
                oycVar.events_filter = z1cVar;
            }
            if (this.B0 != null) {
                oycVar.flags |= 2;
                for (int i = 0; i < this.B0.m(); i++) {
                    oycVar.admins.add(kq7.w1(this.currentAccount).u1((TLRPC.User) this.B0.n(i)));
                }
            }
            o1();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(oycVar, new zh1(this, (byte) 3));
            if (z && (ri1Var = this.I) != null) {
                ri1Var.f();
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
        arrayList.add(new ssd(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.ye));
        arrayList.add(new ssd(this.actionBar, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.A8));
        arrayList.add(new ssd(this.actionBar, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.y8));
        arrayList.add(new ssd(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.z8));
        arrayList.add(new ssd(this.M.getTitleTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.u8));
        arrayList.add(new ssd(this.w, 0, new Class[]{wf2.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.Mb));
        arrayList.add(new ssd(this.w, 0, new Class[]{wf2.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.Hd));
        arrayList.add(new ssd(this.w, 0, new Class[]{wf2.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.Nb));
        arrayList.add(new ssd(this.w, 0, new Class[]{wf2.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.Pd));
        arrayList.add(new ssd(this.w, 0, new Class[]{wf2.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.Tb));
        arrayList.add(new ssd(this.w, 0, new Class[]{wf2.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.Qd));
        arrayList.add(new ssd(this.w, 0, new Class[]{wf2.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.Ub));
        arrayList.add(new ssd(this.w, 0, new Class[]{wf2.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.hc));
        arrayList.add(new ssd(this.w, 0, new Class[]{wf2.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.jc));
        arrayList.add(new ssd(this.w, 0, new Class[]{wf2.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.ic));
        arrayList.add(new ssd(this.w, 0, new Class[]{wf2.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.af));
        arrayList.add(new ssd(this.w, 131072, new Class[]{hj2.class}, new String[]{"backgroundLayout"}, (Drawable[]) null, (rsd) null, ord.rf));
        View view = this.r;
        int i = ord.Wc;
        arrayList.add(new ssd(view, 536870912, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i));
        arrayList.add(new ssd(this.P, 536870912, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i));
        return arrayList;
    }

    public final void h1() {
        if (this.x0) {
            return;
        }
        this.x0 = true;
        oyc oycVar = new oyc();
        oycVar.channel = kq7.k1(this.f);
        oycVar.q = this.A0;
        oycVar.limit = 10;
        oycVar.max_id = 0L;
        oycVar.min_id = 0L;
        z1c z1cVar = this.z0;
        if (z1cVar != null) {
            oycVar.events_filter = z1cVar;
        }
        if (this.B0 != null) {
            oycVar.flags |= 2;
            for (int i = 0; i < this.B0.m(); i++) {
                oycVar.admins.add(kq7.w1(this.currentAccount).u1((TLRPC.User) this.B0.n(i)));
            }
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(oycVar, new zh1(this, (byte) 0));
    }

    public final void i1(boolean z) {
        int i;
        long j;
        cw cwVar = this.w;
        if (cwVar != null && this.y != null && cwVar.getChildCount() > 0) {
            if (z) {
                i = Integer.MAX_VALUE;
            } else {
                i = Integer.MIN_VALUE;
            }
            wf2 wf2Var = null;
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
                        wf2Var = childAt;
                        i2 = U;
                    } else {
                        if (top <= i) {
                        }
                        i = childAt.getTop();
                        wf2Var = childAt;
                        i2 = U;
                    }
                }
            }
            if (wf2Var != null) {
                if (wf2Var instanceof wf2) {
                    j = wf2Var.getMessageObject().T;
                } else if (wf2Var instanceof zn1) {
                    j = wf2Var.getMessageObject().T;
                } else {
                    j = 0;
                }
                this.Q0 = j;
                this.R0 = i2;
                this.S0 = (this.w.getMeasuredHeight() - wf2Var.getBottom()) - this.w.getPaddingBottom();
            }
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final int j1(vh7 vh7Var) {
        wf2 wf2Var = this.N0;
        if (wf2Var != null) {
            wf2Var.ie = 0;
            wf2Var.je = null;
        }
        return 0;
    }

    public final void k1(defpackage.vh7 r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ui1.k1(vh7):void");
    }

    public final void m1(slc slcVar, HashMap hashMap) {
        kq7 messagesController = getMessagesController();
        TLRPC.Chat chat = this.f;
        TLRPC.ChatFull P0 = messagesController.P0(chat.id);
        s56 s56Var = new s56(this.b0.getContext(), slcVar.invite, P0, hashMap, this, P0.id, false, yg2.T(chat));
        s56Var.c2 = new ki1(this);
        s56Var.show();
    }

    public final void o1() {
        if (this.P == null) {
            return;
        }
        if (!TextUtils.isEmpty(this.A0)) {
            this.O.setVisibility(8);
            this.P.setPadding(an.M(8.0f), an.M(3.0f), an.M(8.0f), an.M(3.0f));
            this.P.setText(an.X2(qo6.M0(2131747770, null)));
        } else if (this.B0 == null && this.z0 == null) {
            this.O.setVisibility(0);
            this.P.setPadding(an.M(16.0f), an.M(16.0f), an.M(16.0f), an.M(16.0f));
            boolean z = this.f.megagroup;
            ac acVar = this.P;
            if (z) {
                SpannableStringBuilder X2 = an.X2(qo6.M0(2131750935, null));
                n1(X2);
                acVar.setText(X2);
                return;
            }
            SpannableStringBuilder X22 = an.X2(qo6.M0(2131750934, null));
            n1(X22);
            acVar.setText(X22);
        } else {
            this.O.setVisibility(8);
            this.P.setPadding(an.M(8.0f), an.M(3.0f), an.M(8.0f), an.M(3.0f));
            this.P.setText(an.X2(qo6.M0(2131747769, null)));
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
        e38.e().b(this, e38.r4);
        e38.f(this.currentAccount).b(this, e38.j2);
        e38.f(this.currentAccount).b(this, e38.i2);
        e38.f(this.currentAccount).b(this, e38.h2);
        e38.f(this.currentAccount).b(this, e38.g2);
        e38.e().b(this, e38.I4);
        f1(true);
        ?? tLMethod = new TLMethod();
        tLMethod.channel = kq7.k1(this.f);
        tLMethod.filter = new TLRPC.TL_channelParticipantsAdmins();
        tLMethod.offset = 0;
        tLMethod.limit = 200;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new zh1(this, (byte) 4)), this.classGuid);
        setBulletinDelegate(new d10((byte) 3));
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        e38.e().n(this, e38.r4);
        e38.f(this.currentAccount).n(this, e38.j2);
        e38.f(this.currentAccount).n(this, e38.i2);
        e38.f(this.currentAccount).n(this, e38.h2);
        e38.f(this.currentAccount).n(this, e38.g2);
        e38.e().n(this, e38.I4);
        this.C0.e();
    }

    @Override
    public final void onPause() {
        super.onPause();
        si1 si1Var = this.b0;
        if (si1Var != null) {
            x2f x2fVar = si1Var.w;
            if (x2fVar != null) {
                x2fVar.b(false);
            }
            si1Var.J = true;
        }
        UndoView undoView = this.x;
        if (undoView != null) {
            undoView.d(0, true);
        }
        this.n0 = true;
        this.o0 = true;
        mq4 mq4Var = mq4.f;
        if (mq4Var != null && mq4Var.a) {
            mq4 p = mq4.p();
            if (p.a) {
                int i = ve0.J;
                ((le0) p.d).b(false);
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
        si1 si1Var = this.b0;
        if (si1Var != null) {
            x2f x2fVar = si1Var.w;
            if (x2fVar != null) {
                x2fVar.b(true);
            }
            si1Var.J = false;
        }
        this.n0 = false;
        T0(false);
        if (this.o0) {
            this.o0 = false;
            ri1 ri1Var = this.I;
            if (ri1Var != null) {
                ri1Var.f();
            }
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            RadialProgressView radialProgressView = this.s;
            if (radialProgressView != null) {
                radialProgressView.setProgressColor(ord.v0(null, ord.Tc, false));
            }
        } catch (Exception e) {
            mk4.g(e, true);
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
        zn1 zn1Var;
        vh7 messageObject;
        int i;
        cw cwVar = this.w;
        if (cwVar == null) {
            return;
        }
        int childCount = cwVar.getChildCount();
        int measuredHeight = this.w.getMeasuredHeight();
        int i2 = Integer.MAX_VALUE;
        boolean z = false;
        int i3 = Integer.MAX_VALUE;
        boolean z2 = false;
        wf2 wf2Var = null;
        View view = null;
        View view2 = null;
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = this.w.getChildAt(i4);
            if (childAt instanceof eg2) {
                eg2 eg2Var = (eg2) childAt;
                float y = (childAt.getY() + this.actionBar.getMeasuredHeight()) - this.b0.getBackgroundTranslationY();
                int backgroundSizeY = this.b0.getBackgroundSizeY();
                eg2Var.f = y;
                eg2Var.h = backgroundSizeY;
            } else if (childAt instanceof wf2) {
                wf2 wf2Var2 = (wf2) childAt;
                int top = wf2Var2.getTop();
                wf2Var2.getBottom();
                if (top >= 0) {
                    i = 0;
                } else {
                    i = -top;
                }
                int measuredHeight2 = wf2Var2.getMeasuredHeight();
                if (measuredHeight2 > measuredHeight) {
                    measuredHeight2 = i + measuredHeight;
                }
                wf2Var2.U3(i, measuredHeight2 - i, (this.b0.getHeightWithKeyboard() - an.M(48.0f)) - this.w.getTop(), 0.0f, (childAt.getY() + this.actionBar.getMeasuredHeight()) - this.b0.getBackgroundTranslationY(), this.b0.getMeasuredWidth(), this.b0.getBackgroundSizeY(), 0, 0, 0);
                vh7 messageObject2 = wf2Var2.getMessageObject();
                if (this.h0 != null && messageObject2.s4() && MediaController.x().H(messageObject2)) {
                    ImageReceiver photoImage = wf2Var2.getPhotoImage();
                    this.h0.setTranslationX(photoImage.O0);
                    this.h0.setTranslationY(this.fragmentView.getPaddingTop() + top + photoImage.P0);
                    this.fragmentView.invalidate();
                    this.h0.invalidate();
                    z2 = true;
                }
            } else if (childAt instanceof zn1) {
                zn1 zn1Var2 = (zn1) childAt;
                zn1Var2.g0((childAt.getY() + this.actionBar.getMeasuredHeight()) - this.b0.getBackgroundTranslationY(), this.b0.getBackgroundSizeY());
                if (zn1Var2.T()) {
                    zn1Var2.invalidate();
                }
            }
            if (childAt.getBottom() > this.w.getPaddingTop()) {
                int bottom = childAt.getBottom();
                if (bottom < i2) {
                    if ((childAt instanceof wf2) || (childAt instanceof zn1)) {
                        wf2Var = childAt;
                    }
                    i2 = bottom;
                    view2 = childAt;
                }
                mi1 mi1Var = this.H0;
                if ((mi1Var == null || (!mi1Var.a0(childAt) && !this.H0.Z(childAt))) && (childAt instanceof zn1) && ((zn1) childAt).getMessageObject().l0) {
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
        me meVar = this.h0;
        if (meVar != null) {
            if (!z2) {
                meVar.setTranslationY((-an.u) - 100);
                this.fragmentView.invalidate();
                vh7 vh7Var = MediaController.x().y0;
                if (vh7Var != null && vh7Var.s4() && this.Z) {
                    MediaController.x().i0(false);
                }
            } else {
                MediaController.x().i0(true);
            }
        }
        if (wf2Var != null) {
            if (wf2Var instanceof wf2) {
                messageObject = wf2Var.getMessageObject();
            } else {
                messageObject = ((zn1) wf2Var).getMessageObject();
            }
            this.Q.b0(messageObject.k.date, false, true);
        }
        this.T = false;
        if (!(view2 instanceof wf2) && !(view2 instanceof zn1)) {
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
                this.Q.setTranslationY(((-zn1Var.getMeasuredHeight()) << 1) + bottom2);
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
        cw cwVar = this.w;
        if (cwVar != null) {
            int childCount = cwVar.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.w.getChildAt(i);
                boolean z2 = true;
                if (childAt instanceof wf2) {
                    wf2 wf2Var = (wf2) childAt;
                    vh7 messageObject = wf2Var.getMessageObject();
                    if (messageObject != null) {
                        if (!this.actionBar.D()) {
                            wf2Var.setDrawSelectionBackground(false);
                            wf2Var.z3(false, true);
                            wf2Var.B3(false, false, true);
                        }
                        if (this.L0 != Integer.MAX_VALUE && messageObject.P1() == this.L0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        wf2Var.setHighlighted(z);
                        if (this.L0 != Integer.MAX_VALUE) {
                            ci1 ci1Var = this.M0;
                            if (ci1Var != null) {
                                an.r(ci1Var);
                            }
                            ci1 ci1Var2 = new ci1(this, (byte) 1);
                            this.M0 = ci1Var2;
                            an.i3(ci1Var2, 1000L);
                        }
                        if (!TextUtils.isEmpty(this.A0)) {
                            wf2Var.I3(this.A0);
                        } else {
                            wf2Var.I3(null);
                        }
                        if (this.w.getScrollState() == 0) {
                            z2 = false;
                        }
                        wf2Var.setSpoilersSuppressed(z2);
                    }
                } else if (childAt instanceof zn1) {
                    zn1 zn1Var = (zn1) childAt;
                    zn1Var.setMessageObject(zn1Var.getMessageObject());
                    if (this.w.getScrollState() == 0) {
                        z2 = false;
                    }
                    zn1Var.setSpoilersSuppressed(z2);
                }
            }
        }
    }
}
