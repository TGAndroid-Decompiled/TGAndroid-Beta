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
public final class kh1 extends e implements ax7 {
    public static int U0 = 10;
    public static final int[] V0 = {ex7.V, ex7.r, ex7.s, ex7.C, ex7.I0};
    public String A0;
    public sp6 B0;
    public final cp C0;
    public final HashMap D0;
    public HashMap E0;
    public boolean F0;
    public final bh1 G0;
    public t37 H;
    public dh1 H0;
    public ih1 I;
    public final ArrayList I0;
    public TextView J;
    public final sp6 J0;
    public fw1 K;
    public zg1 K0;
    public FrameLayout L;
    public int L0;
    public v92 M;
    public vg1 M0;
    public LinearLayout N;
    public pd2 N0;
    public ImageView O;
    public int O0;
    public yb P;
    public final jh1 P0;
    public pm1 Q;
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
    public final f75 a;
    public o02 a0;
    public final kn0 b;
    public ch1 b0;
    public final kn0 c;
    public dc7 c0;
    public final ju3 d;
    public TLRPC.ChannelParticipant d0;
    public final int e;
    public FrameLayout e0;
    public final bxb f;
    public ImageView f0;
    public bwa g0;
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
    public final sp6 p0;
    public final sp6 q0;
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
    public pwb z0;

    public kh1(bxb bxbVar) {
        super(null);
        int M;
        int M2;
        this.h = new ArrayList();
        this.X = new int[]{2};
        this.l0 = -1;
        this.m0 = 0;
        this.n0 = true;
        this.o0 = false;
        this.p0 = new sp6();
        this.q0 = new sp6();
        this.r0 = new HashMap();
        this.s0 = new ArrayList();
        this.t0 = new ArrayList();
        this.u0 = new HashSet();
        this.z0 = null;
        this.A0 = "";
        this.C0 = new cp(V0);
        this.D0 = new HashMap();
        this.G0 = new bh1(this);
        this.I0 = new ArrayList();
        this.J0 = new sp6();
        this.L0 = Integer.MAX_VALUE;
        this.P0 = new jh1(this);
        this.R0 = -1;
        this.T0 = new RectF();
        d65 d65Var = this.glassEngine;
        d65Var.a = new tg1(this);
        ?? obj = new Object();
        this.a = obj;
        kn0 kn0Var = new kn0(obj, obj, obj);
        this.b = kn0Var;
        kn0Var.j = d65Var;
        if (Build.VERSION.SDK_INT >= 31 && apa.f()) {
            ju3 ju3Var = new ju3(false);
            this.d = ju3Var;
            this.glassEngine.a(ju3Var);
            e75 e75Var = new e75(obj);
            e75Var.d = ju3Var;
            e75Var.e = -3;
            e75Var.f = obj;
            if (tuh.e(262144)) {
                e75 e75Var2 = new e75(obj);
                e75Var2.d = ju3Var;
                e75Var2.e = -2;
                e75Var2.f = obj;
                kn0 kn0Var2 = new kn0(e75Var2, e75Var2, e75Var2);
                this.c = kn0Var2;
                kn0Var2.j = this.glassEngine;
                if (tuh.e(262144)) {
                    M2 = nm.M(8.0f);
                } else {
                    M2 = nm.M(48.0f);
                }
                kn0Var2.d = M2;
                kn0Var2.e = M2;
                kn0Var2.k = true;
                this.e = 0;
            } else {
                kn0 kn0Var3 = new kn0(e75Var, e75Var, e75Var);
                this.c = kn0Var3;
                kn0Var3.j = this.glassEngine;
                if (tuh.e(262144)) {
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
        this.f = bxbVar;
    }

    public static a E0(kh1 kh1Var) {
        return kh1Var.actionBar;
    }

    public static a F0(kh1 kh1Var) {
        return kh1Var.actionBar;
    }

    public static a G0(kh1 kh1Var) {
        return kh1Var.actionBar;
    }

    public static k29 X0(CharSequence charSequence) {
        to2[] to2VarArr;
        if (charSequence instanceof Spannable) {
            for (to2 to2Var : (to2[]) ((Spannable) charSequence).getSpans(0, charSequence.length(), to2.class)) {
                if (to2Var != null) {
                    Drawable drawable = to2Var.c;
                    if (drawable instanceof k29) {
                        return (k29) drawable;
                    }
                }
            }
            return null;
        }
        return null;
    }

    public static int k0(kh1 kh1Var) {
        return kh1Var.currentAccount;
    }

    public static int l0(kh1 kh1Var) {
        return kh1Var.currentAccount;
    }

    public static void l1(int i, dc7 dc7Var) {
        if (dc7Var == null) {
            return;
        }
        if (i <= 0) {
            TLRPC.ReplyMarkup replyMarkup = dc7Var.k.reply_markup;
            if (replyMarkup instanceof TLRPC.TL_replyInlineMarkup) {
                ((TLRPC.TL_replyInlineMarkup) replyMarkup).rows.clear();
            }
            TLRPC.ReplyMarkup replyMarkup2 = dc7Var.k.reply_markup;
            if (replyMarkup2 instanceof TLRPC.TL_replyKeyboardMarkup) {
                ((TLRPC.TL_replyKeyboardMarkup) replyMarkup2).rows.clear();
            }
        } else {
            TLRPC.TL_replyInlineMarkup tL_replyInlineMarkup = new TLRPC.TL_replyInlineMarkup();
            dc7Var.k.reply_markup = tL_replyInlineMarkup;
            TL_keyboard.TL_keyboardInlineButtonRow tL_keyboardInlineButtonRow = new TL_keyboard.TL_keyboardInlineButtonRow();
            tL_replyInlineMarkup.rows.add(tL_keyboardInlineButtonRow);
            TL_keyboard.TL_keyboardInlineButton tL_keyboardInlineButton = new TL_keyboard.TL_keyboardInlineButton();
            tL_keyboardInlineButton.text = fj6.G(i, "EventLogExpandMore", new Object[0]);
            tL_keyboardInlineButtonRow.buttons.add(tL_keyboardInlineButton);
        }
        dc7Var.y5();
    }

    public static int m0(kh1 kh1Var) {
        return kh1Var.currentAccount;
    }

    public static int n0(kh1 kh1Var) {
        return kh1Var.classGuid;
    }

    public static CharSequence n1(SpannableStringBuilder spannableStringBuilder) {
        int t = nm.t(spannableStringBuilder, "\n\n");
        if (t >= 0 && Build.VERSION.SDK_INT >= 29) {
            aw1.p();
            spannableStringBuilder.setSpan(aw1.g(nm.M(8.0f)), t + 1, t + 2, 33);
        }
        return spannableStringBuilder;
    }

    public static int o0(kh1 kh1Var) {
        return kh1Var.currentAccount;
    }

    public static int p0(kh1 kh1Var) {
        return kh1Var.currentAccount;
    }

    public static int q0(kh1 kh1Var) {
        return kh1Var.currentAccount;
    }

    public static int r0(kh1 kh1Var) {
        return kh1Var.currentAccount;
    }

    public static int t0(kh1 kh1Var) {
        return kh1Var.currentAccount;
    }

    public static int u0(kh1 kh1Var) {
        return kh1Var.currentAccount;
    }

    public static int v0(kh1 kh1Var) {
        return kh1Var.currentAccount;
    }

    public static int w0(kh1 kh1Var) {
        return kh1Var.currentAccount;
    }

    public static int x0(kh1 kh1Var) {
        return kh1Var.classGuid;
    }

    public final dc7 Q0(long j, long j2, ArrayList arrayList, boolean z, boolean z2) {
        dc7 dc7Var;
        dc7 dc7Var2;
        String str;
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.t0;
            dc7Var = null;
            if (i < arrayList2.size()) {
                dc7Var2 = (dc7) arrayList2.get(i);
                if (dc7Var2 != null && dc7Var2.U == vb2.b && dc7Var2.J0 == j) {
                    break;
                }
                i++;
            } else {
                dc7Var2 = null;
                break;
            }
        }
        if (dc7Var2 == null) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.dialog_id = -this.f.id;
            tL_message.id = -1;
            try {
                tL_message.date = ((dc7) arrayList.get(0)).k.date;
            } catch (Exception e) {
                ug4.g(e, true);
            }
            dc7Var2 = new dc7(this.currentAccount, tL_message, false, false);
        }
        k2d b2 = getMessagesController().b2(Long.valueOf(j2));
        dc7Var2.U = vb2.b;
        if (z2 && arrayList.size() > 1) {
            dc7Var2.J0 = j;
        } else {
            dc7Var2.J0 = -1L;
        }
        String join = TextUtils.join(", ", Collection.EL.stream(arrayList).map(new v10((byte) 2)).distinct().map(new ug1(this, (byte) 0)).filter(new nf((byte) 2)).limit(4L).toArray());
        if (z2) {
            str = "EventLogDeletedMultipleMessagesToExpand";
        } else {
            str = "EventLogDeletedMultipleMessages";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(dc7.T5(fj6.G(arrayList.size(), str, join), "un1", b2));
        if (z2 && arrayList.size() > 1) {
            k29 X0 = X0(dc7Var2.v);
            int i2 = 2131750958;
            if (X0 == null) {
                if (z) {
                    i2 = 2131750959;
                }
                X0 = new k29(fj6.M0(i2, null));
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
                uoVar2.t(fj6.M0(i2, null), false, true);
            }
            X0.setBounds(0, 0, X0.getIntrinsicWidth(), nm.M(17.33f));
            spannableStringBuilder.append((CharSequence) " S");
            spannableStringBuilder.setSpan(new to2(0, X0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        dc7Var2.v = spannableStringBuilder;
        if (arrayList.size() > 0) {
            dc7Var = (dc7) h50.g(1, arrayList);
        }
        if (dc7Var != null) {
            long j3 = dc7Var.T;
            sp6 sp6Var = this.J0;
            if (!sp6Var.d(j3)) {
                long j4 = dc7Var.T;
                int i3 = U0;
                U0 = i3 + 1;
                sp6Var.k(j4, Integer.valueOf(i3));
            }
            dc7Var2.m1 = ((Integer) sp6Var.f(dc7Var.T)).intValue();
        }
        return dc7Var2;
    }

    public final void R0(android.os.Bundle r6, long r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kh1.R0(android.os.Bundle, long):void");
    }

    public final void S0(dc7 dc7Var) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = fj6.M0(2131689472, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        alertDialog$Builder.j(fj6.M0(2131747363, null), null);
        if (dc7Var.D == 3) {
            zeVar.X = fj6.M0(2131747714, null);
        } else {
            zeVar.X = fj6.a0(null, null, 2131747741, dc7Var.I0().mime_type);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kh1.U0(android.view.View, float, float):boolean");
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
                this.h0.addView(this.i0, euh.c(-1.0f, -1));
            }
            TextureView textureView = new TextureView(getParentActivity());
            this.j0 = textureView;
            textureView.setOpaque(false);
            this.i0.addView(this.j0, euh.c(-1.0f, -1));
        }
        if (this.h0.getParent() == null) {
            ch1 ch1Var = this.b0;
            ie ieVar2 = this.h0;
            int i = nm.u;
            ch1Var.addView(ieVar2, 1, new FrameLayout.LayoutParams(i, i));
        }
        this.h0.setVisibility(4);
        this.i0.setDrawingReady(false);
        return this.j0;
    }

    public final void W0() {
        long j;
        dc7 dc7Var;
        long j2;
        ArrayList arrayList;
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        int i2;
        lub lubVar;
        lub lubVar2;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        this.I0.clear();
        int i3 = 0;
        while (true) {
            ArrayList arrayList4 = this.s0;
            if (i3 < arrayList4.size()) {
                dc7 dc7Var2 = (dc7) arrayList4.get(i3);
                if (dc7Var2 != null && (lubVar2 = dc7Var2.L1) != null && (lubVar2.action instanceof gvb)) {
                    j = lubVar2.user_id;
                } else {
                    j = 0;
                }
                if (dc7Var2.m1 <= 0) {
                    int i4 = U0;
                    U0 = i4 + 1;
                    dc7Var2.m1 = i4;
                }
                int i5 = i3 + 1;
                if (i5 < arrayList4.size()) {
                    dc7Var = (dc7) arrayList4.get(i5);
                } else {
                    dc7Var = null;
                }
                if (dc7Var != null && (lubVar = dc7Var.L1) != null && (lubVar.action instanceof gvb)) {
                    j2 = lubVar.user_id;
                } else {
                    j2 = 0;
                }
                if (j != 0) {
                    arrayList3.add(dc7Var2);
                } else {
                    arrayList2.add(dc7Var2);
                }
                if (j != j2 && !arrayList3.isEmpty()) {
                    TLRPC.ReplyMarkup replyMarkup = dc7Var2.k.reply_markup;
                    if ((replyMarkup instanceof TLRPC.TL_replyInlineMarkup) && !((TLRPC.TL_replyInlineMarkup) replyMarkup).rows.isEmpty()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    int size = arrayList2.size();
                    ArrayList arrayList5 = new ArrayList();
                    for (int size2 = arrayList3.size() - 1; size2 >= 0 && ((dc7) arrayList3.get(size2)).U == vb2.b; size2--) {
                        arrayList5.add((dc7) arrayList3.remove(size2));
                    }
                    if (!arrayList3.isEmpty()) {
                        dc7 dc7Var3 = (dc7) h50.g(1, arrayList3);
                        if (TextUtils.isEmpty(this.A0) && arrayList3.size() > 3) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        Long valueOf = Long.valueOf(dc7Var3.T);
                        HashSet hashSet = this.u0;
                        if (!hashSet.contains(valueOf) && z2) {
                            l1(arrayList3.size() - 1, dc7Var3);
                            arrayList2.add(dc7Var3);
                        } else {
                            for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                                l1(0, (dc7) arrayList3.get(i6));
                            }
                            arrayList2.addAll(arrayList3);
                        }
                        TLRPC.ReplyMarkup replyMarkup2 = dc7Var3.k.reply_markup;
                        if ((replyMarkup2 instanceof TLRPC.TL_replyInlineMarkup) && !((TLRPC.TL_replyInlineMarkup) replyMarkup2).rows.isEmpty()) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (z != z3) {
                            dc7Var3.M1 = true;
                            ih1 ih1Var = this.I;
                            if (z) {
                                i = arrayList3.size() - 1;
                            } else {
                                i = 0;
                            }
                            ih1Var.g(i + size);
                            ih1 ih1Var2 = this.I;
                            if (z) {
                                i2 = arrayList3.size() - 1;
                            } else {
                                i2 = 0;
                            }
                            ih1Var2.g(size + i2 + 1);
                        }
                        long j3 = dc7Var2.T;
                        arrayList = arrayList3;
                        arrayList2.add(Q0(j3, dc7Var2.L1.user_id, arrayList3, hashSet.contains(Long.valueOf(j3)), z2));
                    } else {
                        arrayList = arrayList3;
                    }
                    if (!arrayList5.isEmpty()) {
                        dc7 dc7Var4 = (dc7) h50.g(1, arrayList5);
                        arrayList2.addAll(arrayList5);
                        arrayList2.add(Q0(dc7Var4.T, dc7Var4.L1.user_id, arrayList5, true, false));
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
        ju3 ju3Var;
        if (Build.VERSION.SDK_INT >= 31 && (ju3Var = this.d) != null) {
            if (uvg.a(i, 4)) {
                n65 e = this.glassEngine.e();
                e.b(this.w.getY(), this.b0.getWidth(), this.w.getY() + this.w.getHeight());
                ju3Var.h(e);
            }
            ch1 ch1Var = this.b0;
            Objects.requireNonNull(ch1Var);
            ju3Var.e(new cd0(ch1Var, (byte) 3), this.b0.getWidth(), this.b0.getHeight());
        }
    }

    public final void a1(int r21, java.util.ArrayList r22, java.lang.Integer r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kh1.a1(int, java.util.ArrayList, java.lang.Integer):void");
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(yle.qj));
        hashSet.add(Integer.valueOf(yle.pj));
        hashSet.add(Integer.valueOf(yle.oj));
        hashSet.add(Integer.valueOf(yle.qf));
        hashSet.add(Integer.valueOf(yle.pf));
        hashSet.add(Integer.valueOf(yle.Ac));
        hashSet.add(Integer.valueOf(yle.bf));
        hashSet.add(Integer.valueOf(yle.Cc));
        hashSet.add(Integer.valueOf(yle.Bc));
        hashSet.add(Integer.valueOf(yle.df));
        hashSet.add(Integer.valueOf(yle.cf));
        hashSet.add(Integer.valueOf(yle.gd));
        hashSet.add(Integer.valueOf(yle.Ue));
        hashSet.add(Integer.valueOf(yle.fd));
        hashSet.add(Integer.valueOf(yle.Te));
        hashSet.add(Integer.valueOf(yle.Bb));
        hashSet.add(Integer.valueOf(yle.zc));
        hashSet.add(Integer.valueOf(yle.Ab));
        hashSet.add(Integer.valueOf(yle.yc));
        hashSet.add(Integer.valueOf(yle.Lb));
        hashSet.add(Integer.valueOf(yle.Fd));
        hashSet.add(Integer.valueOf(yle.ve));
        hashSet.add(Integer.valueOf(yle.wc));
        hashSet.add(Integer.valueOf(yle.ue));
        hashSet.add(Integer.valueOf(yle.vc));
        hashSet.add(Integer.valueOf(yle.te));
        hashSet.add(Integer.valueOf(yle.uc));
        hashSet.add(Integer.valueOf(yle.se));
        hashSet.add(Integer.valueOf(yle.tc));
        hashSet.add(Integer.valueOf(yle.re));
        hashSet.add(Integer.valueOf(yle.sc));
        hashSet.add(Integer.valueOf(yle.qe));
        hashSet.add(Integer.valueOf(yle.rc));
        hashSet.add(Integer.valueOf(yle.pe));
        hashSet.add(Integer.valueOf(yle.qc));
        hashSet.add(Integer.valueOf(yle.oe));
        hashSet.add(Integer.valueOf(yle.pc));
        hashSet.add(Integer.valueOf(yle.ne));
        hashSet.add(Integer.valueOf(yle.oc));
        hashSet.add(Integer.valueOf(yle.me));
        hashSet.add(Integer.valueOf(yle.nc));
        hashSet.add(Integer.valueOf(yle.le));
        hashSet.add(Integer.valueOf(yle.mc));
        hashSet.add(Integer.valueOf(yle.ke));
        hashSet.add(Integer.valueOf(yle.lc));
        hashSet.add(Integer.valueOf(yle.je));
        hashSet.add(Integer.valueOf(yle.kc));
        hashSet.add(Integer.valueOf(yle.ge));
        hashSet.add(Integer.valueOf(yle.ie));
        hashSet.add(Integer.valueOf(yle.he));
        hashSet.add(Integer.valueOf(yle.fe));
        hashSet.add(Integer.valueOf(yle.gc));
        hashSet.add(Integer.valueOf(yle.ee));
        hashSet.add(Integer.valueOf(yle.fc));
        hashSet.add(Integer.valueOf(yle.de));
        hashSet.add(Integer.valueOf(yle.ec));
        hashSet.add(Integer.valueOf(yle.ce));
        hashSet.add(Integer.valueOf(yle.Wb));
        hashSet.add(Integer.valueOf(yle.ae));
        hashSet.add(Integer.valueOf(yle.Yb));
        hashSet.add(Integer.valueOf(yle.Zd));
        hashSet.add(Integer.valueOf(yle.dc));
        hashSet.add(Integer.valueOf(yle.Yd));
        hashSet.add(Integer.valueOf(yle.Vd));
        hashSet.add(Integer.valueOf(yle.cc));
        hashSet.add(Integer.valueOf(yle.Ud));
        hashSet.add(Integer.valueOf(yle.bc));
        hashSet.add(Integer.valueOf(yle.Td));
        hashSet.add(Integer.valueOf(yle.Sd));
        hashSet.add(Integer.valueOf(yle.Sb));
        hashSet.add(Integer.valueOf(yle.Od));
        hashSet.add(Integer.valueOf(yle.Rb));
        hashSet.add(Integer.valueOf(yle.Nd));
        hashSet.add(Integer.valueOf(yle.Md));
        hashSet.add(Integer.valueOf(yle.Qb));
        hashSet.add(Integer.valueOf(yle.Ld));
        hashSet.add(Integer.valueOf(yle.Pb));
        hashSet.add(Integer.valueOf(yle.Kd));
        hashSet.add(Integer.valueOf(yle.Ob));
        hashSet.add(Integer.valueOf(yle.Jd));
        hashSet.add(Integer.valueOf(yle.Id));
        hashSet.add(Integer.valueOf(yle.Gd));
        hashSet.add(Integer.valueOf(yle.Cd));
        hashSet.add(Integer.valueOf(yle.Kb));
        hashSet.add(Integer.valueOf(yle.Bd));
        hashSet.add(Integer.valueOf(yle.Jb));
        hashSet.add(Integer.valueOf(yle.zd));
        hashSet.add(Integer.valueOf(yle.yd));
        hashSet.add(Integer.valueOf(yle.xd));
        hashSet.add(Integer.valueOf(yle.wd));
        hashSet.add(Integer.valueOf(yle.Ib));
        hashSet.add(Integer.valueOf(yle.vd));
        hashSet.add(Integer.valueOf(yle.ud));
        hashSet.add(Integer.valueOf(yle.td));
        hashSet.add(Integer.valueOf(yle.rd));
        hashSet.add(Integer.valueOf(yle.qd));
        hashSet.add(Integer.valueOf(yle.ka));
        hashSet.add(Integer.valueOf(yle.l7));
        hashSet.add(Integer.valueOf(yle.tb));
        hashSet.add(Integer.valueOf(yle.pd));
        hashSet.add(Integer.valueOf(yle.od));
        hashSet.add(Integer.valueOf(yle.Hb));
        hashSet.add(Integer.valueOf(yle.Gb));
        hashSet.add(Integer.valueOf(yle.nd));
        hashSet.add(Integer.valueOf(yle.md));
        hashSet.add(Integer.valueOf(yle.ld));
        hashSet.add(Integer.valueOf(yle.Fb));
        hashSet.add(Integer.valueOf(yle.Eb));
        hashSet.add(Integer.valueOf(yle.kd));
        hashSet.add(Integer.valueOf(yle.jd));
        hashSet.add(Integer.valueOf(yle.id));
        hashSet.add(Integer.valueOf(yle.Db));
        hashSet.add(Integer.valueOf(yle.Cb));
        hashSet.add(Integer.valueOf(yle.dd));
        hashSet.add(Integer.valueOf(yle.xb));
        hashSet.add(Integer.valueOf(yle.wb));
        hashSet.add(Integer.valueOf(yle.vb));
        hashSet.add(Integer.valueOf(yle.ub));
        hashSet.add(Integer.valueOf(yle.Sc));
        hashSet.add(Integer.valueOf(yle.Rc));
        hashSet.add(Integer.valueOf(yle.Qc));
        hashSet.add(Integer.valueOf(yle.Pc));
        hashSet.add(Integer.valueOf(yle.Xc));
        hashSet.add(Integer.valueOf(yle.Wc));
        hashSet.add(Integer.valueOf(yle.Vc));
        hashSet.add(Integer.valueOf(yle.Uc));
        hashSet.add(Integer.valueOf(yle.mb));
        hashSet.add(Integer.valueOf(yle.qb));
        hashSet.add(Integer.valueOf(yle.pb));
        hashSet.add(Integer.valueOf(yle.ob));
        hashSet.add(Integer.valueOf(yle.lb));
        hashSet.add(Integer.valueOf(yle.nb));
        hashSet.add(Integer.valueOf(yle.na));
        hashSet.add(Integer.valueOf(yle.Oc));
        hashSet.add(Integer.valueOf(yle.la));
        hashSet.add(Integer.valueOf(yle.i8));
        hashSet.add(Integer.valueOf(yle.h8));
        hashSet.add(Integer.valueOf(yle.g8));
        hashSet.add(Integer.valueOf(yle.f8));
        hashSet.add(Integer.valueOf(yle.e8));
        hashSet.add(Integer.valueOf(yle.d8));
        hashSet.add(Integer.valueOf(yle.c8));
        hashSet.add(Integer.valueOf(yle.O7));
        hashSet.add(Integer.valueOf(yle.N7));
        hashSet.add(Integer.valueOf(yle.M7));
        hashSet.add(Integer.valueOf(yle.L7));
        hashSet.add(Integer.valueOf(yle.K7));
        hashSet.add(Integer.valueOf(yle.J7));
        hashSet.add(Integer.valueOf(yle.I7));
        hashSet.add(Integer.valueOf(yle.D7));
        hashSet.add(Integer.valueOf(yle.n8));
        hashSet.add(Integer.valueOf(yle.v8));
        hashSet.add(Integer.valueOf(yle.p8));
        hashSet.add(Integer.valueOf(yle.m8));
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
            ane.h(yle.A8, getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                if (arrayList4.get(i3) == null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(new j8(getParentActivity(), getResourceProvider()), euh.o(-1, 8));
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
                        a8Var.d(getThemedColor(yle.k7), getThemedColor(yle.j7));
                    }
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
                    a8Var.setOnClickListener(new ah(this, i3, arrayList4, (Integer) arrayList4.get(i3), (byte) 1));
                }
                i3++;
                arrayList4 = arrayList;
            }
            yg1 yg1Var = new yg1(this, this.b0.getContext(), (byte) 0);
            yg1Var.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, euh.u(-2.0f, -2.0f, 3, 0.0f, 0.0f, 0.0f, 0.0f));
            yg1Var.setPopupWindowLayout(actionBarPopupWindow$ActionBarPopupWindowLayout);
            zg1 zg1Var = new zg1(this, yg1Var);
            this.K0 = zg1Var;
            zg1Var.e = true;
            zg1Var.c = (short) 220;
            zg1Var.setOutsideTouchable(true);
            this.K0.setClippingEnabled(true);
            this.K0.setAnimationStyle(2131755192);
            this.K0.setFocusable(true);
            yg1Var.measure(View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), Integer.MIN_VALUE));
            this.K0.setInputMethodMode(2);
            this.K0.setSoftInputMode(48);
            this.K0.getContentView().setFocusableInTouchMode(true);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
            int left = (((view.getLeft() + ((int) f)) - yg1Var.getMeasuredWidth()) + rect.left) - nm.M(28.0f);
            if (left < nm.M(6.0f)) {
                left = nm.M(6.0f);
            } else if (left > (this.w.getMeasuredWidth() - nm.M(6.0f)) - yg1Var.getMeasuredWidth()) {
                left = (this.w.getMeasuredWidth() - nm.M(6.0f)) - yg1Var.getMeasuredWidth();
            }
            if (nm.S1()) {
                int[] iArr = new int[2];
                this.fragmentView.getLocationInWindow(iArr);
                left += iArr[0];
            }
            int height = this.b0.getHeight();
            int M = nm.M(48.0f) + yg1Var.getMeasuredHeight();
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
            yg1Var.setMaxHeight(height - i);
            this.K0.showAtLocation(this.w, 51, left, i);
            this.K0.b();
        }
    }

    public final void c1(TLObject tLObject, TLRPC.TL_error tL_error) {
        dxb P0;
        if (tL_error == null) {
            g9d g9dVar = (g9d) tLObject;
            getMessagesController().o4(g9dVar.users, false);
            getMessagesController().h4(g9dVar.chats, false);
            this.y0 = g9dVar.participants;
            bxb bxbVar = this.f;
            if (bxbVar != null && (P0 = getMessagesController().P0(bxbVar.id)) != null && P0.antispam) {
                TLRPC.ChannelParticipant channelParticipant = new TLRPC.ChannelParticipant();
                channelParticipant.user_id = getMessagesController().R3;
                channelParticipant.peer = getMessagesController().C1(channelParticipant.user_id);
                long j = getMessagesController().R3;
                if (getMessagesController().b2(Long.valueOf(j)) == null) {
                    nee neeVar = new nee();
                    ?? tLObject2 = new TLObject();
                    tLObject2.user_id = j;
                    neeVar.id.add(tLObject2);
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(neeVar, new sg1(this, (byte) 1));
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
                arrayList.add(new pd2(context, this.currentAccount));
            }
        }
        this.Y = false;
        this.hasOwnBackground = true;
        yle.H(context, false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setCastShadows(false);
        this.actionBar.setBackground(null);
        this.actionBar.setOccupyStatusBar(!nm.S1());
        this.actionBar.setBackButtonDrawable(new ff0(false));
        this.actionBar.setActionBarMenuOnItemClick(new s8(this, (byte) 21));
        v92 v92Var = new v92(context, null, false, null);
        this.M = v92Var;
        rt1 rt1Var = v92Var.h;
        if (rt1Var != null) {
            rt1Var.setTextSizePx(nm.M(17.5f));
        }
        rt1 rt1Var2 = v92Var.r;
        if (rt1Var2 != null) {
            rt1Var2.setTextSizePx(nm.M(13.5f));
        }
        v92Var.p0 = true;
        this.M.setOccupyStatusBar(!nm.S1());
        this.actionBar.addView(this.M, 0, euh.d(-2, -1.0f, 51, 54.0f, 0.0f, 52.0f, 0.0f));
        r7 a = this.actionBar.y().a(0, 2131232517);
        a.O();
        a.L = new s30(this, (byte) 1);
        this.R = a;
        a.setSearchFieldHint(fj6.M0(2131745365, null));
        this.R.setSearchPaddingStart(7);
        this.M.setEnabled(false);
        v92 v92Var2 = this.M;
        bxb bxbVar = this.f;
        v92Var2.setTitle(bxbVar.title);
        this.M.setSubtitle(fj6.M0(2131750997, null));
        this.M.setChatAvatar(bxbVar);
        ch1 ch1Var = new ch1(this, context);
        this.fragmentView = ch1Var;
        this.b0 = ch1Var;
        ch1Var.setOccupyStatusBar(!nm.S1());
        this.b0.O(yle.q0());
        a aVar = this.actionBar;
        qn0 p = awg.p(this.resourceProvider);
        kn0 kn0Var = this.c;
        aVar.U(kn0Var, p, false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.L = frameLayout;
        frameLayout.setVisibility(4);
        this.b0.addView(this.L, euh.e(-1, -2, 17));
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
        this.N.addView(this.O, euh.t(54, 54, 17, 16, 20, 16, -4));
        this.P = new yb(context, (byte) 18);
        this.N.setBackground(yle.f0(nm.M(12.0f), this.P, this.b0, null));
        this.P.setTextSize(1, 14.0f);
        this.P.setGravity(17);
        yb ybVar = this.P;
        int i2 = yle.Tc;
        ane.X(ybVar, i2, null);
        this.P.setPadding(nm.M(8.0f), nm.M(5.0f), nm.M(8.0f), nm.M(5.0f));
        this.N.addView(this.P, euh.t(-2, -2, 17, 0, 0, 0, 0));
        this.L.addView(this.N, euh.d(-2, -2.0f, 17, 20.0f, 0.0f, 20.0f, 0.0f));
        ov ovVar = new ov((byte) 5, context, this);
        this.w = ovVar;
        ovVar.setOnItemClickListener(new kq6(this, (byte) 14));
        this.w.setTag(1);
        this.w.setVerticalScrollBarEnabled(true);
        ov ovVar2 = this.w;
        ih1 ih1Var = new ih1(this, context);
        this.I = ih1Var;
        ovVar2.setAdapter(ih1Var);
        this.w.setClipToPadding(false);
        ov ovVar3 = this.w;
        int i3 = nm.m;
        int i4 = this.e;
        ovVar3.setPadding(0, nm.M(4.0f) + a.getCurrentActionBarHeight() + i3 + i4, 0, nm.M(60.0f) + i4 + nm.n);
        ov ovVar4 = this.w;
        dh1 dh1Var = new dh1(this, this.w, this.resourceProvider);
        this.H0 = dh1Var;
        ovVar4.setItemAnimator(dh1Var);
        this.H0.Q = true;
        this.w.setLayoutAnimation(null);
        lt ltVar = new lt(this);
        this.y = ltVar;
        ltVar.i1(1);
        this.y.k1(true);
        this.w.setLayoutManager(this.y);
        t37 t37Var = new t37(this.w, this.y);
        this.H = t37Var;
        t37Var.h = new tg1(this);
        t37Var.i = this.P0;
        this.b0.addView(this.w, euh.c(-1.0f, -1));
        this.w.setOnScrollListener(new x(this));
        this.glassEngine.b(this.w);
        int i5 = this.l0;
        if (i5 != -1) {
            this.y.g1(i5, this.m0);
            this.l0 = -1;
        }
        o02 o02Var = new o02(context);
        this.a0 = o02Var;
        o02Var.setup(this.b);
        this.a0.setFadeZoneTop(nm.M(2.0f) + a.getCurrentActionBarHeight() + nm.m);
        this.a0.setFadeHeightTop(nm.M(60.0f));
        this.a0.setFadeZoneBottom(nm.M(7.0f) + nm.M(44.0f) + nm.M(9.0f) + nm.n);
        this.a0.setFadeHeightBottom(nm.M(60.0f));
        this.b0.addView(this.a0, euh.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.n = frameLayout2;
        frameLayout2.setVisibility(4);
        this.b0.addView(this.n, euh.e(-1, -1, 51));
        View view = new View(context);
        this.r = view;
        view.setBackground(yle.f0(nm.M(18.0f), this.r, this.b0, null));
        this.n.addView(this.r, euh.e(36, 36, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.s = radialProgressView;
        radialProgressView.setSize(nm.M(28.0f));
        this.s.setProgressColor(yle.v0(null, i2, false));
        this.n.addView(this.s, euh.e(32, 32, 17));
        pm1 pm1Var = new pm1(context);
        this.Q = pm1Var;
        pm1Var.setAlpha(0.0f);
        this.Q.setImportantForAccessibility(2);
        this.b0.addView(this.Q, euh.d(-2, -2.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        this.b0.addView(this.actionBar);
        ule uleVar = this.resourceProvider;
        fw1 fw1Var = new fw1(context, uleVar, awg.b(uleVar), kn0Var);
        this.K = fw1Var;
        fw1Var.setTotalVisibilityFactor(1.0f);
        this.K.setTranslationY(-nm.n);
        this.K.c(4, true, false);
        fw1 fw1Var2 = this.K;
        in0 c = fw1Var2.n.c(fw1Var2, null, false);
        c.q(fw1Var2.r);
        nu8.s(c, nm.M(22.0f), 6.0f);
        fw1Var2.w = c;
        this.b0.addView(this.K, euh.d(-1, 56.0f, 80, 54.0f, 0.0f, 0.0f, 3.0f));
        TextView textView = new TextView(context);
        this.J = textView;
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final kh1 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                kh1 kh1Var = this.b;
                switch (b) {
                    case 0:
                        if (kh1Var.getParentActivity() != null) {
                            kb kbVar = new kb(kh1Var, kh1Var.z0, kh1Var.B0, kh1Var.f.megagroup);
                            kbVar.V0(kh1Var.y0);
                            kbVar.a2 = new tg1(kh1Var);
                            kh1Var.showDialog(kbVar);
                            return;
                        }
                        return;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(kh1Var.getParentActivity());
                        boolean z = kh1Var.f.megagroup;
                        ze zeVar = alertDialog$Builder.a;
                        if (z) {
                            zeVar.X = nm.X2(fj6.M0(2131750900, null));
                        } else {
                            zeVar.X = nm.X2(fj6.M0(2131750899, null));
                        }
                        alertDialog$Builder.j(fj6.M0(2131747363, null), null);
                        zeVar.V = fj6.M0(2131750898, null);
                        kh1Var.showDialog(zeVar);
                        return;
                    default:
                        if (kh1Var.getParentActivity() != null) {
                            nm.x1(kh1Var.R.getSearchField());
                            kh1Var.showDialog((dz0) qk.o(kh1Var.getParentActivity(), new rg1(kh1Var, (byte) 0), null).b);
                            return;
                        }
                        return;
                }
            }
        });
        this.J.setTextSize(1, 15.0f);
        this.J.setTypeface(nm.o());
        ane.X(this.J, yle.mf, null);
        this.J.setText(fj6.M0(2131745512, null));
        this.J.setPadding(nm.M(24.0f), 0, nm.M(24.0f), 0);
        this.K.getContainer().addView(this.J, euh.e(-2, -2, 17));
        this.K.f.add(this.J);
        this.K.d(false);
        this.K.b[4] = new View.OnClickListener(this) {
            public final kh1 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                kh1 kh1Var = this.b;
                switch (b) {
                    case 0:
                        if (kh1Var.getParentActivity() != null) {
                            kb kbVar = new kb(kh1Var, kh1Var.z0, kh1Var.B0, kh1Var.f.megagroup);
                            kbVar.V0(kh1Var.y0);
                            kbVar.a2 = new tg1(kh1Var);
                            kh1Var.showDialog(kbVar);
                            return;
                        }
                        return;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(kh1Var.getParentActivity());
                        boolean z = kh1Var.f.megagroup;
                        ze zeVar = alertDialog$Builder.a;
                        if (z) {
                            zeVar.X = nm.X2(fj6.M0(2131750900, null));
                        } else {
                            zeVar.X = nm.X2(fj6.M0(2131750899, null));
                        }
                        alertDialog$Builder.j(fj6.M0(2131747363, null), null);
                        zeVar.V = fj6.M0(2131750898, null);
                        kh1Var.showDialog(zeVar);
                        return;
                    default:
                        if (kh1Var.getParentActivity() != null) {
                            nm.x1(kh1Var.R.getSearchField());
                            kh1Var.showDialog((dz0) qk.o(kh1Var.getParentActivity(), new rg1(kh1Var, (byte) 0), null).b);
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
        this.b0.addView(this.e0, euh.e(-1, 51, 80));
        ImageView imageView2 = new ImageView(context);
        this.f0 = imageView2;
        imageView2.setScaleType(scaleType);
        this.f0.setImageResource(2131232091);
        ane.s(this.f0, yle.jf, null, PorterDuff.Mode.MULTIPLY);
        this.e0.addView(this.f0, euh.e(48, 48, 53));
        this.f0.setOnClickListener(new View.OnClickListener(this) {
            public final kh1 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                kh1 kh1Var = this.b;
                switch (b) {
                    case 0:
                        if (kh1Var.getParentActivity() != null) {
                            kb kbVar = new kb(kh1Var, kh1Var.z0, kh1Var.B0, kh1Var.f.megagroup);
                            kbVar.V0(kh1Var.y0);
                            kbVar.a2 = new tg1(kh1Var);
                            kh1Var.showDialog(kbVar);
                            return;
                        }
                        return;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(kh1Var.getParentActivity());
                        boolean z = kh1Var.f.megagroup;
                        ze zeVar = alertDialog$Builder.a;
                        if (z) {
                            zeVar.X = nm.X2(fj6.M0(2131750900, null));
                        } else {
                            zeVar.X = nm.X2(fj6.M0(2131750899, null));
                        }
                        alertDialog$Builder.j(fj6.M0(2131747363, null), null);
                        zeVar.V = fj6.M0(2131750898, null);
                        kh1Var.showDialog(zeVar);
                        return;
                    default:
                        if (kh1Var.getParentActivity() != null) {
                            nm.x1(kh1Var.R.getSearchField());
                            kh1Var.showDialog((dz0) qk.o(kh1Var.getParentActivity(), new rg1(kh1Var, (byte) 0), null).b);
                            return;
                        }
                        return;
                }
            }
        });
        bwa bwaVar = new bwa(context);
        this.g0 = bwaVar;
        ane.W(bwaVar, yle.kf, null);
        this.g0.setTextSize(15);
        this.g0.setTypeface(nm.o());
        this.e0.addView(this.g0, euh.d(-1, -2.0f, 19, 108.0f, 0.0f, 0.0f, 0.0f));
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
        this.b0.addView(this.x, euh.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        o1();
        return this.fragmentView;
    }

    public final void d1(d9d d9dVar) {
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        dc7 dc7Var;
        int i = 0;
        this.H0.N = false;
        i1(false);
        mk7.w1(this.currentAccount).o4(d9dVar.users, false);
        mk7.w1(this.currentAccount).h4(d9dVar.chats, false);
        ArrayList arrayList = this.s0;
        boolean z = false;
        for (int i2 = 0; i2 < d9dVar.events.size(); i2++) {
            lub lubVar = d9dVar.events.get(i2);
            long j = lubVar.id;
            sp6 sp6Var = this.p0;
            if (sp6Var.h(j) < 0) {
                mub mubVar = lubVar.action;
                if (mubVar instanceof wvb) {
                    wvb wvbVar = (wvb) mubVar;
                    if ((wvbVar.prev_participant instanceof TLRPC.TL_channelParticipantCreator) && !(wvbVar.new_participant instanceof TLRPC.TL_channelParticipantCreator)) {
                    }
                }
                this.S = Math.min(this.S, lubVar.id);
                dc7 dc7Var2 = new dc7(this.currentAccount, lubVar, arrayList, this.r0, this.f, this.X, false);
                if (dc7Var2.U != vb2.y) {
                    sp6Var.k(lubVar.id, dc7Var2);
                }
                z = true;
            }
        }
        arrayList.size();
        ArrayList arrayList2 = new ArrayList();
        for (int size = arrayList.size(); size < arrayList.size(); size++) {
            dc7 dc7Var3 = (dc7) arrayList.get(size);
            if (dc7Var3 != null && dc7Var3.U != vb2.a && dc7Var3.Q1() >= 0) {
                this.q0.k(dc7Var3.Q1(), dc7Var3);
            }
            if (dc7Var3 != null && (message = dc7Var3.k) != null && (messageReplyHeader = message.reply_to) != null) {
                if (messageReplyHeader.reply_to_peer_id == null) {
                    int i3 = 0;
                    while (true) {
                        if (i3 < arrayList.size()) {
                            if (size != i3) {
                                dc7Var = (dc7) arrayList.get(i3);
                                if (dc7Var.U != vb2.b && dc7Var.Q1() == messageReplyHeader.reply_to_msg_id) {
                                    break;
                                }
                            }
                            i3++;
                        } else {
                            dc7Var = null;
                            break;
                        }
                    }
                    if (dc7Var != null) {
                        dc7Var3.C = dc7Var;
                    }
                }
                arrayList2.add(dc7Var3);
            }
        }
        if (!arrayList2.isEmpty()) {
            zz6.e0(this.currentAccount).a1(arrayList2, -this.f.id, 0, 0L, new vg1(this, (byte) 0), getClassGuid(), null);
        }
        W0();
        this.w0 = false;
        if (!z) {
            this.v0 = true;
        }
        nm.Y3(this.n, false, 0.3f, true, true);
        this.w.setEmptyView(this.L);
        ih1 ih1Var = this.I;
        if (ih1Var != null) {
            ih1Var.f();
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
        pd2 pd2Var;
        dc7 messageObject;
        pd2 pd2Var2;
        dc7 messageObject2;
        pd2 pd2Var3;
        dc7 messageObject3;
        boolean z;
        if (i == ex7.r4) {
            ov ovVar = this.w;
            if (ovVar != null) {
                ovVar.n1();
                return;
            }
            return;
        }
        if (i == ex7.j2) {
            if (((dc7) objArr[0]).u4()) {
                MediaController.x().o0(V0(true), this.i0, this.h0, true);
                int childCount = this.w.getChildCount();
                int i3 = 0;
                while (true) {
                    if (i3 < childCount) {
                        View childAt = this.w.getChildAt(i3);
                        if (childAt instanceof pd2) {
                            pd2 pd2Var4 = (pd2) childAt;
                            dc7 messageObject4 = pd2Var4.getMessageObject();
                            if (this.h0 != null && messageObject4.u4() && MediaController.x().H(messageObject4)) {
                                ImageReceiver photoImage = pd2Var4.getPhotoImage();
                                this.h0.setTranslationX(photoImage.O0);
                                this.h0.setTranslationY(pd2Var4.getTop() + this.fragmentView.getPaddingTop() + photoImage.P0);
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
                    dc7 dc7Var = MediaController.x().y0;
                    if (!z) {
                        this.h0.setTranslationY((-nm.u) - 100);
                        this.fragmentView.invalidate();
                        if (dc7Var != null && dc7Var.u4() && (this.Z || MediaController.x().L0 != null)) {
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
                    if ((childAt2 instanceof pd2) && (messageObject3 = (pd2Var3 = (pd2) childAt2).getMessageObject()) != null) {
                        if (!dc7.f5(messageObject3.k) && !messageObject3.W3()) {
                            if (messageObject3.u4()) {
                                pd2Var3.q0(null, false);
                                if (!MediaController.x().H(messageObject3) && messageObject3.b0 != 0.0f) {
                                    messageObject3.V5();
                                    pd2Var3.invalidate();
                                }
                            }
                        } else {
                            pd2Var3.m4(false, true, false);
                        }
                    }
                }
            }
        } else if (i != ex7.h2 && i != ex7.i2) {
            if (i == ex7.g2) {
                Integer num = (Integer) objArr[0];
                ov ovVar3 = this.w;
                if (ovVar3 != null) {
                    int childCount3 = ovVar3.getChildCount();
                    for (int i5 = 0; i5 < childCount3; i5++) {
                        View childAt3 = this.w.getChildAt(i5);
                        if ((childAt3 instanceof pd2) && (messageObject2 = (pd2Var2 = (pd2) childAt3).getMessageObject()) != null && messageObject2.j1() == num.intValue()) {
                            dc7 dc7Var2 = MediaController.x().y0;
                            if (dc7Var2 != null) {
                                messageObject2.b0 = dc7Var2.b0;
                                messageObject2.i0 = dc7Var2.i0;
                                messageObject2.j0 = dc7Var2.j0;
                                pd2Var2.s4();
                                return;
                            }
                            return;
                        }
                    }
                }
            } else if (i == ex7.I4 && this.fragmentView != null) {
                this.b0.O(yle.q0());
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
                    if ((childAt4 instanceof pd2) && (messageObject = (pd2Var = (pd2) childAt4).getMessageObject()) != null) {
                        if (!dc7.f5(messageObject.k) && !messageObject.W3()) {
                            if (messageObject.u4() && !MediaController.x().H(messageObject)) {
                                pd2Var.q0(null, true);
                            }
                        } else {
                            pd2Var.m4(false, true, false);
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

    public final void e1(d9d d9dVar) {
        lub lubVar;
        this.x0 = false;
        this.H0.N = false;
        i1(false);
        mk7.w1(this.currentAccount).o4(d9dVar.users, false);
        mk7.w1(this.currentAccount).h4(d9dVar.chats, false);
        ArrayList arrayList = new ArrayList();
        HashMap hashMap = new HashMap();
        boolean z = false;
        for (int i = 0; i < d9dVar.events.size(); i++) {
            lub lubVar2 = d9dVar.events.get(i);
            long j = lubVar2.id;
            sp6 sp6Var = this.p0;
            if (sp6Var.h(j) < 0) {
                mub mubVar = lubVar2.action;
                if (mubVar instanceof wvb) {
                    wvb wvbVar = (wvb) mubVar;
                    if ((wvbVar.prev_participant instanceof TLRPC.TL_channelParticipantCreator) && !(wvbVar.new_participant instanceof TLRPC.TL_channelParticipantCreator)) {
                    }
                }
                this.S = Math.min(this.S, lubVar2.id);
                dc7 dc7Var = new dc7(this.currentAccount, lubVar2, arrayList, hashMap, this.f, this.X, false);
                if (dc7Var.U != vb2.y && (((lubVar = dc7Var.L1) == null || !(lubVar.action instanceof gvb)) && !sp6Var.d(lubVar2.id))) {
                    this.s0.add(0, dc7Var);
                    sp6Var.k(lubVar2.id, dc7Var);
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
        ih1 ih1Var;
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
            mtd mtdVar = new mtd();
            mtdVar.channel = mk7.k1(this.f);
            mtdVar.q = this.A0;
            mtdVar.limit = 50;
            if (!z && !arrayList.isEmpty()) {
                mtdVar.max_id = this.S;
            } else {
                mtdVar.max_id = 0L;
            }
            mtdVar.min_id = 0L;
            pwb pwbVar = this.z0;
            if (pwbVar != null) {
                mtdVar.events_filter = pwbVar;
            }
            if (this.B0 != null) {
                mtdVar.flags |= 2;
                for (int i = 0; i < this.B0.m(); i++) {
                    mtdVar.admins.add(mk7.w1(this.currentAccount).u1((k2d) this.B0.n(i)));
                }
            }
            o1();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(mtdVar, new sg1(this, (byte) 3));
            if (z && (ih1Var = this.I) != null) {
                ih1Var.f();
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
        arrayList.add(new cne(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.ye));
        arrayList.add(new cne(this.actionBar, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.A8));
        arrayList.add(new cne(this.actionBar, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.y8));
        arrayList.add(new cne(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.z8));
        arrayList.add(new cne(this.M.getTitleTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.u8));
        arrayList.add(new cne(this.w, 0, new Class[]{pd2.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.Mb));
        arrayList.add(new cne(this.w, 0, new Class[]{pd2.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.Hd));
        arrayList.add(new cne(this.w, 0, new Class[]{pd2.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.Nb));
        arrayList.add(new cne(this.w, 0, new Class[]{pd2.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.Pd));
        arrayList.add(new cne(this.w, 0, new Class[]{pd2.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.Tb));
        arrayList.add(new cne(this.w, 0, new Class[]{pd2.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.Qd));
        arrayList.add(new cne(this.w, 0, new Class[]{pd2.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.Ub));
        arrayList.add(new cne(this.w, 0, new Class[]{pd2.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.hc));
        arrayList.add(new cne(this.w, 0, new Class[]{pd2.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.jc));
        arrayList.add(new cne(this.w, 0, new Class[]{pd2.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.ic));
        arrayList.add(new cne(this.w, 0, new Class[]{pd2.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.af));
        arrayList.add(new cne(this.w, 131072, new Class[]{vg2.class}, new String[]{"backgroundLayout"}, (Drawable[]) null, (bne) null, yle.rf));
        View view = this.r;
        int i = yle.Wc;
        arrayList.add(new cne(view, 536870912, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i));
        arrayList.add(new cne(this.P, 536870912, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i));
        return arrayList;
    }

    public final void h1() {
        if (this.x0) {
            return;
        }
        this.x0 = true;
        mtd mtdVar = new mtd();
        mtdVar.channel = mk7.k1(this.f);
        mtdVar.q = this.A0;
        mtdVar.limit = 10;
        mtdVar.max_id = 0L;
        mtdVar.min_id = 0L;
        pwb pwbVar = this.z0;
        if (pwbVar != null) {
            mtdVar.events_filter = pwbVar;
        }
        if (this.B0 != null) {
            mtdVar.flags |= 2;
            for (int i = 0; i < this.B0.m(); i++) {
                mtdVar.admins.add(mk7.w1(this.currentAccount).u1((k2d) this.B0.n(i)));
            }
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(mtdVar, new sg1(this, (byte) 0));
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
            pd2 pd2Var = null;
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
                        pd2Var = childAt;
                        i2 = U;
                    } else {
                        if (top <= i) {
                        }
                        i = childAt.getTop();
                        pd2Var = childAt;
                        i2 = U;
                    }
                }
            }
            if (pd2Var != null) {
                if (pd2Var instanceof pd2) {
                    j = pd2Var.getMessageObject().T;
                } else if (pd2Var instanceof pm1) {
                    j = pd2Var.getMessageObject().T;
                } else {
                    j = 0;
                }
                this.Q0 = j;
                this.R0 = i2;
                this.S0 = (this.w.getMeasuredHeight() - pd2Var.getBottom()) - this.w.getPaddingBottom();
            }
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final int j1(dc7 dc7Var) {
        pd2 pd2Var = this.N0;
        if (pd2Var != null) {
            pd2Var.we = 0;
            pd2Var.xe = null;
        }
        return 0;
    }

    public final void k1(defpackage.dc7 r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kh1.k1(dc7):void");
    }

    public final void m1(led ledVar, HashMap hashMap) {
        mk7 messagesController = getMessagesController();
        bxb bxbVar = this.f;
        dxb P0 = messagesController.P0(bxbVar.id);
        c06 c06Var = new c06(this.b0.getContext(), ledVar.invite, P0, hashMap, this, P0.id, false, qe2.T(bxbVar));
        c06Var.c2 = new j75(this, (byte) 18);
        c06Var.show();
    }

    public final void o1() {
        if (this.P == null) {
            return;
        }
        if (!TextUtils.isEmpty(this.A0)) {
            this.O.setVisibility(8);
            this.P.setPadding(nm.M(8.0f), nm.M(3.0f), nm.M(8.0f), nm.M(3.0f));
            this.P.setText(nm.X2(fj6.M0(2131747737, null)));
        } else if (this.B0 == null && this.z0 == null) {
            this.O.setVisibility(0);
            this.P.setPadding(nm.M(16.0f), nm.M(16.0f), nm.M(16.0f), nm.M(16.0f));
            boolean z = this.f.megagroup;
            yb ybVar = this.P;
            if (z) {
                SpannableStringBuilder X2 = nm.X2(fj6.M0(2131750935, null));
                n1(X2);
                ybVar.setText(X2);
                return;
            }
            SpannableStringBuilder X22 = nm.X2(fj6.M0(2131750934, null));
            n1(X22);
            ybVar.setText(X22);
        } else {
            this.O.setVisibility(8);
            this.P.setPadding(nm.M(8.0f), nm.M(3.0f), nm.M(8.0f), nm.M(3.0f));
            this.P.setText(nm.X2(fj6.M0(2131747736, null)));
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
        ex7.e().b(this, ex7.r4);
        ex7.f(this.currentAccount).b(this, ex7.j2);
        ex7.f(this.currentAccount).b(this, ex7.i2);
        ex7.f(this.currentAccount).b(this, ex7.h2);
        ex7.f(this.currentAccount).b(this, ex7.g2);
        ex7.e().b(this, ex7.I4);
        f1(true);
        ?? tLMethod = new TLMethod();
        tLMethod.channel = mk7.k1(this.f);
        tLMethod.filter = new wwb((byte) 0);
        tLMethod.offset = 0;
        tLMethod.limit = 200;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new sg1(this, (byte) 4)), this.classGuid);
        setBulletinDelegate(new o00((byte) 3));
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ex7.e().n(this, ex7.r4);
        ex7.f(this.currentAccount).n(this, ex7.j2);
        ex7.f(this.currentAccount).n(this, ex7.i2);
        ex7.f(this.currentAccount).n(this, ex7.h2);
        ex7.f(this.currentAccount).n(this, ex7.g2);
        ex7.e().n(this, ex7.I4);
        this.C0.e();
    }

    @Override
    public final void onPause() {
        super.onPause();
        ch1 ch1Var = this.b0;
        if (ch1Var != null) {
            dxf dxfVar = ch1Var.w;
            if (dxfVar != null) {
                dxfVar.b(false);
            }
            ch1Var.J = true;
        }
        UndoView undoView = this.x;
        if (undoView != null) {
            undoView.d(0, true);
        }
        this.n0 = true;
        this.o0 = true;
        tm4 tm4Var = tm4.h;
        if (tm4Var != null && tm4Var.b) {
            tm4 t = tm4.t();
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
        ch1 ch1Var = this.b0;
        if (ch1Var != null) {
            dxf dxfVar = ch1Var.w;
            if (dxfVar != null) {
                dxfVar.b(true);
            }
            ch1Var.J = false;
        }
        this.n0 = false;
        T0(false);
        if (this.o0) {
            this.o0 = false;
            ih1 ih1Var = this.I;
            if (ih1Var != null) {
                ih1Var.f();
            }
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            RadialProgressView radialProgressView = this.s;
            if (radialProgressView != null) {
                radialProgressView.setProgressColor(yle.v0(null, yle.Tc, false));
            }
        } catch (Exception e) {
            ug4.g(e, true);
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
        pm1 pm1Var;
        dc7 messageObject;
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
        pd2 pd2Var = null;
        View view = null;
        View view2 = null;
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = this.w.getChildAt(i4);
            if (childAt instanceof xd2) {
                xd2 xd2Var = (xd2) childAt;
                float y = (childAt.getY() + this.actionBar.getMeasuredHeight()) - this.b0.getBackgroundTranslationY();
                int backgroundSizeY = this.b0.getBackgroundSizeY();
                xd2Var.f = y;
                xd2Var.h = backgroundSizeY;
            } else if (childAt instanceof pd2) {
                pd2 pd2Var2 = (pd2) childAt;
                int top = pd2Var2.getTop();
                pd2Var2.getBottom();
                if (top >= 0) {
                    i = 0;
                } else {
                    i = -top;
                }
                int measuredHeight2 = pd2Var2.getMeasuredHeight();
                if (measuredHeight2 > measuredHeight) {
                    measuredHeight2 = i + measuredHeight;
                }
                pd2Var2.X3(i, measuredHeight2 - i, (this.b0.getHeightWithKeyboard() - nm.M(48.0f)) - this.w.getTop(), 0.0f, (childAt.getY() + this.actionBar.getMeasuredHeight()) - this.b0.getBackgroundTranslationY(), this.b0.getMeasuredWidth(), this.b0.getBackgroundSizeY(), 0, 0, 0);
                dc7 messageObject2 = pd2Var2.getMessageObject();
                if (this.h0 != null && messageObject2.u4() && MediaController.x().H(messageObject2)) {
                    ImageReceiver photoImage = pd2Var2.getPhotoImage();
                    this.h0.setTranslationX(photoImage.O0);
                    this.h0.setTranslationY(this.fragmentView.getPaddingTop() + top + photoImage.P0);
                    this.fragmentView.invalidate();
                    this.h0.invalidate();
                    z2 = true;
                }
            } else if (childAt instanceof pm1) {
                pm1 pm1Var2 = (pm1) childAt;
                pm1Var2.h0((childAt.getY() + this.actionBar.getMeasuredHeight()) - this.b0.getBackgroundTranslationY(), this.b0.getBackgroundSizeY());
                if (pm1Var2.W()) {
                    pm1Var2.invalidate();
                }
            }
            if (childAt.getBottom() > this.w.getPaddingTop()) {
                int bottom = childAt.getBottom();
                if (bottom < i2) {
                    if ((childAt instanceof pd2) || (childAt instanceof pm1)) {
                        pd2Var = childAt;
                    }
                    i2 = bottom;
                    view2 = childAt;
                }
                dh1 dh1Var = this.H0;
                if ((dh1Var == null || (!dh1Var.a0(childAt) && !this.H0.Z(childAt))) && (childAt instanceof pm1) && ((pm1) childAt).getMessageObject().l0) {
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
                dc7 dc7Var = MediaController.x().y0;
                if (dc7Var != null && dc7Var.u4() && this.Z) {
                    MediaController.x().i0(false);
                }
            } else {
                MediaController.x().i0(true);
            }
        }
        if (pd2Var != null) {
            if (pd2Var instanceof pd2) {
                messageObject = pd2Var.getMessageObject();
            } else {
                messageObject = ((pm1) pd2Var).getMessageObject();
            }
            this.Q.d0(messageObject.k.date, false, true);
        }
        this.T = false;
        if (!(view2 instanceof pd2) && !(view2 instanceof pm1)) {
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
                this.Q.setTranslationY(((-pm1Var.getMeasuredHeight()) << 1) + bottom2);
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
                if (childAt instanceof pd2) {
                    pd2 pd2Var = (pd2) childAt;
                    dc7 messageObject = pd2Var.getMessageObject();
                    if (messageObject != null) {
                        if (!this.actionBar.D()) {
                            pd2Var.setDrawSelectionBackground(false);
                            pd2Var.B3(false, true);
                            pd2Var.D3(false, false, true);
                        }
                        if (this.L0 != Integer.MAX_VALUE && messageObject.Q1() == this.L0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        pd2Var.setHighlighted(z);
                        if (this.L0 != Integer.MAX_VALUE) {
                            vg1 vg1Var = this.M0;
                            if (vg1Var != null) {
                                nm.r(vg1Var);
                            }
                            vg1 vg1Var2 = new vg1(this, (byte) 1);
                            this.M0 = vg1Var2;
                            nm.i3(vg1Var2, 1000L);
                        }
                        if (!TextUtils.isEmpty(this.A0)) {
                            pd2Var.K3(this.A0);
                        } else {
                            pd2Var.K3(null);
                        }
                        if (this.w.getScrollState() == 0) {
                            z2 = false;
                        }
                        pd2Var.setSpoilersSuppressed(z2);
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
}
