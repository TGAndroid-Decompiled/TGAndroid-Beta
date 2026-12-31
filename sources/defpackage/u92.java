package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Intent;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Vibrator;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
public class u92 extends e implements gr5, ss7 {
    public long A0;
    public iqb B0;
    public lqb C0;
    public jqb D0;
    public TLRPC.TL_chatBannedRights E0;
    public TLRPC.TL_chatBannedRights F0;
    public final long G0;
    public LinearLayout H;
    public s8d H0;
    public EditTextBoldCursor I;
    public t8d I0;
    public LinearLayout J;
    public boolean J0;
    public iga K;
    public boolean K0;
    public rre L;
    public boolean L0;
    public rre M;
    public boolean M0;
    public rre N;
    public boolean N0;
    public rre O;
    public boolean O0;
    public rre P;
    public zsb P0;
    public b98 Q;
    public osd Q0;
    public rre R;
    public boolean R0;
    public rre S;
    public boolean S0;
    public rre T;
    public boolean T0;
    public hse U;
    public final ArrayList U0;
    public rre V;
    public final q92 V0;
    public LinearLayout W;
    public a79 W0;
    public LinearLayout X;
    public ValueAnimator X0;
    public rre Y;
    public rre Z;
    public soa a;
    public rre a0;
    public bf b;
    public rre b0;
    public UndoView c;
    public rre c0;
    public LinearLayout d;
    public rre d0;
    public jd0 e;
    public rre e0;
    public i91 f;
    public rre f0;
    public r92 g0;
    public AnimatorSet h;
    public FrameLayout h0;
    public pte i0;
    public rre j0;
    public rre k0;
    public io2 l0;
    public hse m0;
    public RadialProgressView n;
    public rre n0;
    public hse o0;
    public rre p0;
    public rre q0;
    public final nd0 r;
    public rre r0;
    public final hr5 s;
    public rre s0;
    public rre t0;
    public rre u0;
    public rre v0;
    public jw3 w;
    public hse w0;
    public t1 x;
    public hse x0;
    public l2a y;
    public rre y0;
    public TLRPC.FileLocation z0;

    public u92(Bundle bundle) {
        super(bundle);
        int i;
        this.U0 = new ArrayList();
        this.V0 = new q92(this);
        this.r = new nd0((wue) null);
        this.A0 = bundle.getLong("chat_id", 0L);
        this.G0 = bundle.getLong("user_id", 0L);
        if (this.A0 != 0) {
            iqb O0 = getMessagesController().O0(Long.valueOf(this.A0));
            if (O0 != null && gd2.V(O0)) {
                i = 1;
            } else {
                i = 2;
            }
            this.s = new hr5(i, true, true);
            return;
        }
        this.s = new hr5(0, false, false);
    }

    public static poa e0(u92 u92Var) {
        return u92Var.simpleActionBar;
    }

    public static poa f0(u92 u92Var) {
        return u92Var.simpleActionBar;
    }

    public static SpannableStringBuilder i0(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.append((CharSequence) "  d");
        wh4 wh4Var = new wh4(10);
        wh4Var.a.setTypeface(pm.r1("fonts/num.otf"));
        wh4Var.f = ave.v0(null, ave.uk, false);
        wh4Var.n = false;
        spannableStringBuilder.setSpan(wh4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        return spannableStringBuilder;
    }

    public static String l0(s8d s8dVar) {
        String str = s8dVar.username;
        if (str != null) {
            return str;
        }
        ArrayList<sad> arrayList = s8dVar.usernames;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            sad sadVar = arrayList.get(i);
            i++;
            sad sadVar2 = sadVar;
            if (sadVar2.active) {
                return sadVar2.username;
            }
        }
        return null;
    }

    @Override
    public final boolean A() {
        return false;
    }

    public final void A0() {
        rre rreVar;
        rre rreVar2;
        boolean z;
        p98 p98Var;
        int u0;
        boolean o;
        int i;
        ArrayList<Integer> arrayList;
        int i2;
        int i3;
        b98 b98Var = this.Q;
        if (b98Var != null) {
            iqb iqbVar = this.B0;
            rre rreVar3 = this.S;
            if ((rreVar3 != null && rreVar3.getVisibility() == 0) || (((rreVar = this.V) != null && rreVar.getVisibility() == 0) || ((gd2.n0(this.B0) && gd2.N(this.B0)) || ((rreVar2 = this.R) != null && rreVar2.getVisibility() == 0)))) {
                z = true;
            } else {
                z = false;
            }
            Paint paint = b98Var.n;
            int i4 = b98Var.a;
            wue wueVar = b98Var.d;
            if (iqbVar != null) {
                b98Var.w = z;
                wf7 wf7Var = null;
                b98Var.r = new ore(wx3.m(iqbVar.title, ave.i2.getFontMetricsInt(), false, null, 0), 13.0f, pm.o());
                p98 p98Var2 = b98Var.x;
                if (p98Var2 != null) {
                    p98Var2.e(null);
                }
                rwb rwbVar = iqbVar.emoji_status;
                if (rwbVar instanceof twb) {
                    twb twbVar = (twb) rwbVar;
                    int i5 = p98.j;
                    int i6 = twbVar.center_color | (-16777216);
                    p98Var = new p98(i6, i6, i6, twbVar.document_id);
                    b98Var.x = p98Var;
                } else {
                    if (gd2.I(iqbVar) >= 0) {
                        p98 c = p98.c(i4, gd2.I(iqbVar));
                        c.a = pm.M(11.0f);
                        c.d();
                        p98Var = c;
                    } else {
                        p98Var = null;
                    }
                    b98Var.x = p98Var;
                }
                if (p98Var != null) {
                    p98Var.e(b98Var);
                }
                dnc dncVar = iqbVar.color;
                if (dncVar instanceof gnc) {
                    gnc gncVar = (gnc) dncVar;
                    if (wueVar != null) {
                        o = wueVar.a();
                    } else {
                        o = ave.I.o();
                    }
                    if (o && (gncVar.flags & 1) != 0) {
                        i = gncVar.dark_accent_color;
                    } else {
                        i = gncVar.accent_color;
                    }
                    if (!o || (arrayList = gncVar.dark_colors) == null) {
                        arrayList = gncVar.colors;
                    }
                    int intValue = arrayList.get(0).intValue() | (-16777216);
                    if (arrayList.size() >= 2) {
                        i2 = arrayList.get(1).intValue() | (-16777216);
                    } else {
                        i2 = intValue;
                    }
                    if (arrayList.size() >= 3) {
                        i3 = arrayList.get(2).intValue() | (-16777216);
                    } else {
                        i3 = intValue;
                    }
                    b98Var.r.m(i);
                    paint.setColor(ave.q1(0.1f, i));
                    p98 p98Var3 = new p98(intValue, i2, i3, gncVar.gift_emoji_id);
                    p98Var3.a = pm.M(11.0f);
                    p98Var3.d();
                    b98Var.y = p98Var3;
                    p98Var3.e(b98Var);
                    return;
                }
                int F = gd2.F(iqbVar);
                if (F < 7) {
                    int i7 = ave.l8[F];
                    b98Var.s = i7;
                    u0 = ave.u0(i7, wueVar);
                } else {
                    a01 a01Var = gg7.w1(zhf.w0).K3;
                    if (a01Var != null) {
                        wf7Var = a01Var.g(F);
                    }
                    if (wf7Var != null) {
                        b98Var.s = -1;
                        u0 = wf7Var.f();
                    } else {
                        int i8 = ave.l8[0];
                        b98Var.s = i8;
                        u0 = ave.u0(i8, wueVar);
                    }
                }
                b98Var.r.m(u0);
                paint.setColor(ave.q1(0.1f, u0));
                p98 a = p98.a(i4, F);
                a.a = pm.M(11.0f);
                a.d();
                b98Var.y = a;
                a.e(b98Var);
            }
        }
    }

    public final void B0(boolean z, boolean z2) {
        boolean z3;
        int i;
        boolean z4;
        boolean z5;
        boolean z6;
        int i2;
        boolean z7;
        int i3;
        int i4;
        int i5;
        boolean z8;
        boolean z9;
        int i6;
        boolean z10;
        int i7;
        String str;
        int i8;
        boolean z11;
        boolean z12;
        float f;
        float f2;
        int i9;
        rre rreVar;
        lqb lqbVar;
        String str2;
        int i10;
        String M0;
        rre rreVar2;
        rre rreVar3;
        boolean z13;
        rre rreVar4;
        rre rreVar5;
        boolean z14;
        String str3;
        int i11;
        String format;
        rre rreVar6;
        rre rreVar7;
        boolean z15;
        boolean z16;
        boolean z17;
        int i12;
        int i13;
        rre rreVar8;
        rre rreVar9;
        rre rreVar10;
        iqb O0;
        if (z && (O0 = getMessagesController().O0(Long.valueOf(this.A0))) != null) {
            this.B0 = O0;
        }
        boolean t0 = gd2.t0(this.B0);
        hse hseVar = this.U;
        if (hseVar != null) {
            if (this.M == null && this.N == null && (((rreVar8 = this.O) == null || rreVar8.getVisibility() != 0) && (((rreVar9 = this.S) == null || rreVar9.getVisibility() != 0) && ((rreVar10 = this.L) == null || rreVar10.getVisibility() != 0)))) {
                i13 = 8;
            } else {
                i13 = 0;
            }
            hseVar.setVisibility(i13);
        }
        rre rreVar11 = this.d0;
        if (rreVar11 != null) {
            if (gd2.T(this.B0)) {
                i12 = 0;
            } else {
                i12 = 8;
            }
            rreVar11.setVisibility(i12);
        }
        rre rreVar12 = this.O;
        if (rreVar12 != null) {
            lqb lqbVar2 = this.C0;
            if (lqbVar2 != null && (this.N0 || lqbVar2.linked_chat_id != 0)) {
                rreVar12.setVisibility(0);
                if (this.C0.linked_chat_id == 0) {
                    this.O.u(rf6.M0(2131751312, "Discussion"), rf6.M0(2131751304, "DiscussionInfoShort"), false, 2131232127, true);
                } else {
                    iqb O02 = getMessagesController().O0(Long.valueOf(this.C0.linked_chat_id));
                    if (O02 == null) {
                        this.O.setVisibility(8);
                    } else if (this.N0) {
                        String K = gd2.K(false, O02);
                        boolean isEmpty = TextUtils.isEmpty(K);
                        rre rreVar13 = this.O;
                        if (isEmpty) {
                            rreVar13.u(rf6.M0(2131751312, "Discussion"), O02.title, false, 2131232127, true);
                        } else {
                            rreVar13.u(rf6.M0(2131751312, "Discussion"), c50.i("@", K), false, 2131232127, true);
                        }
                    } else {
                        String K2 = gd2.K(false, O02);
                        boolean isEmpty2 = TextUtils.isEmpty(K2);
                        rre rreVar14 = this.O;
                        if (isEmpty2) {
                            String M02 = rf6.M0(2131748519, "LinkedChannel");
                            String str4 = O02.title;
                            rre rreVar15 = this.V;
                            if (rreVar15 != null && rreVar15.getVisibility() == 0) {
                                z17 = true;
                            } else {
                                z17 = false;
                            }
                            rreVar14.u(M02, str4, false, 2131232103, z17);
                        } else {
                            String M03 = rf6.M0(2131748519, "LinkedChannel");
                            String i14 = c50.i("@", K2);
                            rre rreVar16 = this.V;
                            if (rreVar16 != null && rreVar16.getVisibility() == 0) {
                                z16 = true;
                            } else {
                                z16 = false;
                            }
                            rreVar14.u(M03, i14, false, 2131232103, z16);
                        }
                    }
                }
            } else {
                rreVar12.setVisibility(8);
            }
        }
        rre rreVar17 = this.L;
        if (rreVar17 != null) {
            lqb lqbVar3 = this.C0;
            if (lqbVar3 != null && lqbVar3.can_set_location) {
                rreVar17.setVisibility(0);
                xpb xpbVar = this.C0.location;
                boolean z18 = xpbVar instanceof ypb;
                rre rreVar18 = this.L;
                if (z18) {
                    rreVar18.q(rf6.M0(2131753914, "AttachLocation"), ((ypb) xpbVar).address, z2, true);
                } else {
                    rreVar18.q(rf6.M0(2131753914, "AttachLocation"), "Unknown address", z2, true);
                }
            } else {
                rreVar17.setVisibility(8);
            }
        }
        if (this.M != null) {
            lqb lqbVar4 = this.C0;
            if (lqbVar4 != null && (lqbVar4.location instanceof ypb)) {
                if (!t0) {
                    format = rf6.M0(2131743342, "TypeLocationGroupEdit");
                } else {
                    format = String.format(c50.k(new StringBuilder("https://"), getMessagesController().S2, "/%s"), gd2.K(false, this.B0));
                }
                String str5 = format;
                rre rreVar19 = this.M;
                String M04 = rf6.M0(2131743343, "TypeLocationGroup");
                rre rreVar20 = this.S;
                if ((rreVar20 != null && rreVar20.getVisibility() == 0) || (((rreVar6 = this.O) != null && rreVar6.getVisibility() == 0) || ((rreVar7 = this.V) != null && rreVar7.getVisibility() == 0))) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                rreVar19.u(M04, str5, false, 2131232103, z15);
            } else {
                boolean z19 = this.B0.noforwards;
                if (this.N0) {
                    if (!t0) {
                        if (z19) {
                            str3 = "TypePrivateRestrictedForwards";
                            i11 = 2131743334;
                        } else {
                            str3 = "TypePrivate";
                            i11 = 2131743337;
                        }
                    } else {
                        str3 = "TypePublic";
                        i11 = 2131743333;
                    }
                    M0 = rf6.M0(i11, str3);
                } else {
                    if (!t0) {
                        if (z19) {
                            str2 = "TypePrivateGroupRestrictedForwards";
                            i10 = 2131743335;
                        } else {
                            str2 = "TypePrivateGroup";
                            i10 = 2131743336;
                        }
                    } else {
                        str2 = "TypePublicGroup";
                        i10 = 2131743332;
                    }
                    M0 = rf6.M0(i10, str2);
                }
                String str6 = M0;
                boolean z20 = this.N0;
                rre rreVar21 = this.M;
                if (z20) {
                    String M05 = rf6.M0(2131752201, "ChannelType");
                    rre rreVar22 = this.S;
                    if ((rreVar22 != null && rreVar22.getVisibility() == 0) || (((rreVar4 = this.O) != null && rreVar4.getVisibility() == 0) || ((rreVar5 = this.V) != null && rreVar5.getVisibility() == 0))) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    rreVar21.u(M05, str6, false, 2131232103, z14);
                } else {
                    String M06 = rf6.M0(2131749034, "GroupType");
                    rre rreVar23 = this.S;
                    if ((rreVar23 != null && rreVar23.getVisibility() == 0) || (((rreVar2 = this.O) != null && rreVar2.getVisibility() == 0) || ((rreVar3 = this.V) != null && rreVar3.getVisibility() == 0))) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    rreVar21.u(M06, str6, false, 2131232190, z13);
                }
            }
        }
        if (this.S != null) {
            if (this.O0 && !this.J0) {
                str = "ChatHistoryHidden";
                i8 = 2131752156;
            } else {
                str = "ChatHistoryVisible";
                i8 = 2131752152;
            }
            String M07 = rf6.M0(i8, str);
            rre rreVar24 = this.S;
            String M08 = rf6.M0(2131752153, "ChatHistoryShort");
            if (this.V != null) {
                z11 = true;
            } else {
                z11 = false;
            }
            rreVar24.u(M08, M07, z2, 2131232127, z11);
            this.S.setEnabled(!this.J0);
            if (!this.J0 && !t0 && ((lqbVar = this.C0) == null || (lqbVar.linked_chat_id == 0 && !(lqbVar.location instanceof ypb)))) {
                z12 = true;
            } else {
                z12 = false;
            }
            ValueAnimator valueAnimator = this.X0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            float f3 = 0.0f;
            if (this.S.getAlpha() <= 0.0f && !z12) {
                this.S.setVisibility(8);
                A0();
            } else {
                float f4 = 1.0f;
                if (this.S.getVisibility() != 0 || this.S.getAlpha() < 1.0f || !z12) {
                    ArrayList arrayList = new ArrayList();
                    int i15 = 0;
                    boolean z21 = false;
                    while (i15 < this.J.getChildCount()) {
                        LinearLayout linearLayout = this.J;
                        if (!z21) {
                            if (linearLayout.getChildAt(i15) == this.S) {
                                z21 = true;
                            }
                        } else {
                            arrayList.add(linearLayout.getChildAt(i15));
                        }
                        i15++;
                        z21 = z21;
                    }
                    int i16 = 0;
                    boolean z22 = false;
                    while (i16 < this.x.getChildCount()) {
                        t1 t1Var = this.x;
                        if (!z22) {
                            if (t1Var.getChildAt(i16) == this.J) {
                                z22 = true;
                            }
                        } else {
                            arrayList.add(t1Var.getChildAt(i16));
                        }
                        i16++;
                        z22 = z22;
                    }
                    if (this.S.getVisibility() != 0) {
                        this.S.setAlpha(0.0f);
                        this.S.setTranslationY((-rreVar.getHeight()) / 2.0f);
                    }
                    this.S.setVisibility(0);
                    for (int i17 = 0; i17 < arrayList.size(); i17++) {
                        ((View) arrayList.get(i17)).setTranslationY((1.0f - this.S.getAlpha()) * (-this.S.getHeight()));
                    }
                    rre rreVar25 = this.S;
                    if (z2) {
                        float alpha = rreVar25.getAlpha();
                        if (z12) {
                            f3 = 1.0f;
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(alpha, f3);
                        this.X0 = ofFloat;
                        ofFloat.addUpdateListener(new tl(this, arrayList, (byte) 9));
                        this.X0.addListener(new ux(this, z12, arrayList, (byte) 2));
                        this.X0.setDuration(320L);
                        this.X0.setInterpolator(t43.h);
                        this.X0.start();
                    } else {
                        if (z12) {
                            f = 1.0f;
                        } else {
                            f = 0.0f;
                        }
                        rreVar25.setAlpha(f);
                        rre rreVar26 = this.S;
                        float f5 = (-rreVar26.getHeight()) / 2.0f;
                        if (z12) {
                            f2 = 0.0f;
                        } else {
                            f2 = 1.0f;
                        }
                        rreVar26.setTranslationY(f5 * f2);
                        rre rreVar27 = this.S;
                        if (!z12) {
                            f4 = 0.0f;
                        }
                        rreVar27.setScaleY((f4 * 0.8f) + 0.2f);
                        rre rreVar28 = this.S;
                        if (z12) {
                            i9 = 0;
                        } else {
                            i9 = 8;
                        }
                        rreVar28.setVisibility(i9);
                        for (int i18 = 0; i18 < arrayList.size(); i18++) {
                            ((View) arrayList.get(i18)).setTranslationY(0.0f);
                        }
                        this.X0 = null;
                    }
                }
            }
        }
        if (this.Y != null) {
            if (this.C0 != null) {
                rre rreVar29 = this.Z;
                if (rreVar29 != null) {
                    if (rreVar29.getParent() == null) {
                        i = 0;
                        this.W.addView(this.Z, this.W.indexOfChild(this.Y) + 1, g2i.o(-1, -2));
                    } else {
                        i = 0;
                    }
                    rre rreVar30 = this.Z;
                    if (this.C0.requests_pending > 0) {
                        i7 = i;
                    } else {
                        i7 = 8;
                    }
                    rreVar30.setVisibility(i7);
                } else {
                    i = 0;
                }
                if (this.N0 && !gd2.Y(this.B0)) {
                    rre rreVar31 = this.Y;
                    String M09 = rf6.M0(2131752214, "ChannelSubscribers");
                    Object[] objArr = new Object[1];
                    objArr[i] = Integer.valueOf(this.C0.participants_count);
                    rreVar31.u(M09, String.format("%d", objArr), false, 2131232190, true);
                    rre rreVar32 = this.c0;
                    CharSequence M010 = rf6.M0(2131752389, null);
                    lqb lqbVar5 = this.C0;
                    Object[] objArr2 = new Object[1];
                    objArr2[i] = Integer.valueOf(Math.max(lqbVar5.banned_count, lqbVar5.kicked_count));
                    CharSequence format2 = String.format("%d", objArr2);
                    rre rreVar33 = this.d0;
                    if (rreVar33 != null && rreVar33.getVisibility() == 0) {
                        z10 = 1;
                    } else {
                        z10 = i;
                    }
                    rreVar32.u(M010, format2, false, 2131232430, z10);
                    z3 = z2;
                } else {
                    boolean T = gd2.T(this.B0);
                    rre rreVar34 = this.Y;
                    if (T) {
                        CharSequence M011 = rf6.M0(2131752308, "ChannelMembers");
                        Object[] objArr3 = new Object[1];
                        objArr3[i] = Integer.valueOf(this.C0.participants_count);
                        rreVar34.u(M011, String.format("%d", objArr3), false, 2131232190, true);
                    } else {
                        CharSequence M012 = rf6.M0(2131752308, "ChannelMembers");
                        Object[] objArr4 = new Object[1];
                        objArr4[i] = Integer.valueOf(this.C0.participants.participants.size());
                        CharSequence format3 = String.format("%d", objArr4);
                        if (this.Z.getVisibility() == 0) {
                            z7 = 1;
                        } else {
                            z7 = i;
                        }
                        rreVar34.u(M012, format3, false, 2131232190, z7);
                    }
                    iqb iqbVar = this.B0;
                    if (iqbVar.gigagroup && !gd2.Y(iqbVar)) {
                        rre rreVar35 = this.c0;
                        CharSequence M013 = rf6.M0(2131752389, null);
                        lqb lqbVar6 = this.C0;
                        Object[] objArr5 = new Object[1];
                        objArr5[i] = Integer.valueOf(Math.max(lqbVar6.banned_count, lqbVar6.kicked_count));
                        CharSequence format4 = String.format("%d", objArr5);
                        rre rreVar36 = this.d0;
                        if (rreVar36 != null && rreVar36.getVisibility() == 0) {
                            z9 = 1;
                        } else {
                            z9 = i;
                        }
                        rreVar35.u(M013, format4, false, 2131232430, z9);
                        z3 = z2;
                    } else {
                        if (this.J0) {
                            i3 = 16;
                        } else {
                            i3 = 15;
                        }
                        TLRPC.TL_chatBannedRights tL_chatBannedRights = this.B0.default_banned_rights;
                        if (tL_chatBannedRights != null) {
                            int i19 = !tL_chatBannedRights.send_plain ? 1 : 0;
                            if (!tL_chatBannedRights.edit_rank) {
                                i19++;
                            }
                            i4 = ig2.v0(tL_chatBannedRights) + i19;
                            TLRPC.TL_chatBannedRights tL_chatBannedRights2 = this.B0.default_banned_rights;
                            if (!tL_chatBannedRights2.pin_messages) {
                                i4++;
                            }
                            if (!tL_chatBannedRights2.invite_users) {
                                i4++;
                            }
                            if (this.J0 && !tL_chatBannedRights2.manage_topics) {
                                i4++;
                            }
                            if (!tL_chatBannedRights2.change_info) {
                                i4++;
                            }
                            i5 = i3;
                        } else {
                            i4 = i3;
                            i5 = i4;
                        }
                        rre rreVar37 = this.c0;
                        String M014 = rf6.M0(2131752262, null);
                        Integer valueOf = Integer.valueOf(i4);
                        Integer valueOf2 = Integer.valueOf(i5);
                        Object[] objArr6 = new Object[2];
                        objArr6[i] = valueOf;
                        objArr6[1] = valueOf2;
                        rreVar37.u(M014, String.format("%d/%d", objArr6), z2, 2131232291, true);
                        z3 = z2;
                    }
                    rre rreVar38 = this.Z;
                    if (rreVar38 != null) {
                        CharSequence M015 = rf6.M0(2131748241, "MemberRequests");
                        Object[] objArr7 = new Object[1];
                        objArr7[i] = Integer.valueOf(this.C0.requests_pending);
                        CharSequence format5 = String.format("%d", objArr7);
                        rre rreVar39 = this.d0;
                        if (rreVar39 != null && rreVar39.getVisibility() == 0) {
                            z8 = 1;
                        } else {
                            z8 = i;
                        }
                        rreVar38.u(M015, format5, false, 2131232355, z8);
                    }
                }
                rre rreVar40 = this.b0;
                String M016 = rf6.M0(2131752454, "ChannelAdministrators");
                boolean T2 = gd2.T(this.B0);
                lqb lqbVar7 = this.C0;
                if (T2) {
                    i6 = lqbVar7.admins_count;
                } else if (lqbVar7 == null) {
                    i6 = 1;
                } else {
                    int size = lqbVar7.participants.participants.size();
                    int i20 = i;
                    int i21 = i20;
                    while (i20 < size) {
                        ksb ksbVar = this.C0.participants.participants.get(i20);
                        if ((ksbVar instanceof msb) || (ksbVar instanceof osb)) {
                            i21++;
                        }
                        i20++;
                    }
                    i6 = i21;
                }
                Object[] objArr8 = new Object[1];
                objArr8[i] = Integer.valueOf(i6);
                rreVar40.u(M016, String.format("%d", objArr8), false, 2131232064, true);
            } else {
                z3 = z2;
                i = 0;
                if (this.N0 && !gd2.Y(this.B0)) {
                    this.Y.o(2131232190, rf6.M0(2131752214, "ChannelSubscribers"), true);
                    rre rreVar41 = this.c0;
                    String M017 = rf6.M0(2131752389, null);
                    rre rreVar42 = this.d0;
                    if (rreVar42 != null && rreVar42.getVisibility() == 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    rreVar41.o(2131232105, M017, z6);
                } else {
                    rre rreVar43 = this.Y;
                    String M018 = rf6.M0(2131752308, "ChannelMembers");
                    rre rreVar44 = this.d0;
                    if (rreVar44 != null && rreVar44.getVisibility() == 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    rreVar43.o(2131232190, M018, z4);
                    boolean z23 = this.B0.gigagroup;
                    rre rreVar45 = this.c0;
                    if (z23) {
                        String M019 = rf6.M0(2131752389, null);
                        rre rreVar46 = this.d0;
                        if (rreVar46 != null && rreVar46.getVisibility() == 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        rreVar45.o(2131232105, M019, z5);
                    } else {
                        rreVar45.o(2131232291, rf6.M0(2131752262, null), true);
                    }
                }
                this.b0.o(2131232064, rf6.M0(2131752454, "ChannelAdministrators"), true);
            }
            rre rreVar47 = this.T;
            if (gd2.w(1, this.B0)) {
                i2 = i;
            } else {
                i2 = 8;
            }
            rreVar47.setVisibility(i2);
            E0(z3);
            if (this.C0 != null && gd2.y(3, this.B0) && (!t0 || !this.B0.creator)) {
                int i22 = this.C0.invitesCount;
                rre rreVar48 = this.a0;
                if (i22 > 0) {
                    rreVar48.u(rf6.M0(2131748782, "InviteLinks"), Integer.toString(this.C0.invitesCount), false, 2131232219, true);
                } else {
                    rreVar48.u(rf6.M0(2131748782, "InviteLinks"), "1", false, 2131232219, true);
                }
            } else {
                this.a0.setVisibility(8);
            }
        }
        if (this.P != null) {
            F0(null);
        }
    }

    public final void C0(boolean z) {
        jl3 jl3Var;
        ek3 ek3Var;
        if (getParentLayout() != null) {
            List fragmentStack = getParentLayout().getFragmentStack();
            int i = 0;
            while (i < fragmentStack.size()) {
                if (fragmentStack.get(i) instanceof wu1) {
                    wu1 wu1Var = (wu1) fragmentStack.get(i);
                    if (wu1Var.getArguments().getLong("chat_id") == this.A0) {
                        ((ActionBarLayout) getParentLayout()).c0(wu1Var, false);
                        wu1Var.clearViews();
                        if (((ActionBarLayout) getParentLayout()).b(i, wu1Var)) {
                            ws7.e().j(wu1Var.pa);
                        }
                        if (z && !this.L0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", this.A0);
                            ((ActionBarLayout) getParentLayout()).b(i, new l6f(bundle));
                            i++;
                        }
                    }
                } else if (z && this.L0 && (fragmentStack.get(i) instanceof l6f)) {
                    l6f l6fVar = (l6f) fragmentStack.get(i);
                    if (l6fVar.g() != null && l6fVar.g().id == this.A0) {
                        ((ActionBarLayout) getParentLayout()).c0(l6fVar, false);
                        i--;
                    }
                } else if (z && this.L0 && (fragmentStack.get(i) instanceof jl3) && (jl3Var = (jl3) fragmentStack.get(i)) != null && (ek3Var = jl3Var.K3) != null && ek3Var.c()) {
                    jl3Var.K3.a();
                }
                i++;
            }
        }
    }

    @Override
    public final void D(k1c k1cVar, k1c k1cVar2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, dbd dbdVar) {
        pm.h3(new ui1(this, photoSize2, k1cVar, k1cVar2, dbdVar, photoSize, d, str));
    }

    public final void D0() {
        if (this.p0 == null) {
            return;
        }
        if (this.H0.usernames.size() > 1) {
            ArrayList<sad> arrayList = this.H0.usernames;
            int size = arrayList.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                sad sadVar = arrayList.get(i2);
                i2++;
                if (sadVar.active) {
                    i++;
                }
            }
            this.p0.u(rf6.M0(2131752947, null), rf6.a0(null, null, 2131752946, Integer.valueOf(i), Integer.valueOf(this.H0.usernames.size())), false, 2131232219, true);
            return;
        }
        this.p0.u(rf6.M0(2131752948, null), "t.me/" + this.H0.username, false, 2131232219, true);
    }

    public final void E0(boolean z) {
        String str;
        String str2;
        lqb P0 = getMessagesController().P0(this.A0);
        boolean V = gd2.V(this.B0);
        zsb zsbVar = this.P0;
        if (zsbVar != null && !(zsbVar instanceof btb)) {
            if (zsbVar instanceof ctb) {
                ctb ctbVar = (ctb) zsbVar;
                int i = 0;
                for (int i2 = 0; i2 < ctbVar.reactions.size(); i2++) {
                    qqc qqcVar = ctbVar.reactions.get(i2);
                    if (qqcVar instanceof vqc) {
                        blb blbVar = (blb) getMediaDataController().r.get(((vqc) qqcVar).emoticon);
                        if (blbVar != null) {
                            if (blbVar.inactive) {
                            }
                            i++;
                        }
                    } else {
                        if (!(qqcVar instanceof uqc)) {
                        }
                        i++;
                    }
                }
                if (V) {
                    if (P0 != null && P0.paid_reactions_available) {
                        i++;
                    }
                    if (i == 0) {
                        str2 = rf6.M0(2131745910, null);
                    } else {
                        str2 = String.valueOf(i);
                    }
                } else {
                    int min = Math.min(getMediaDataController().n.size(), i);
                    if (min == 0) {
                        str2 = rf6.M0(2131745910, null);
                    } else {
                        str2 = rf6.a0(null, null, 2131745915, Integer.valueOf(min), Integer.valueOf(getMediaDataController().n.size()));
                    }
                }
            } else {
                str2 = rf6.M0(2131745917, null);
            }
        } else {
            String M0 = rf6.M0(2131745910, null);
            if (P0 != null && P0.paid_reactions_available) {
                str2 = "1";
            } else {
                str = M0;
                this.T.u(rf6.M0(2131745918, null), str, z, 2131232339, true);
            }
        }
        str = str2;
        this.T.u(rf6.M0(2131745918, null), str, z, 2131232339, true);
    }

    public final void F0(Long l) {
        boolean z;
        iqb iqbVar = this.B0;
        if (iqbVar != null && this.P != null) {
            long j = 0;
            if (l != null) {
                if (l.longValue() >= 0) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = iqbVar.broadcast_messages_allowed;
            }
            if (z) {
                iqb O0 = getMessagesController().O0(Long.valueOf(this.B0.linked_monoforum_id));
                if (l != null) {
                    j = l.longValue();
                } else if (O0 != null) {
                    j = O0.send_paid_messages_stars;
                }
                this.P.u(rf6.M0(2131746627, null), n2b.j1(false, rf6.a0(null, null, 2131746601, Long.valueOf(j)), 0.66f, null), false, 2131232231, true);
                return;
            }
            this.P.u(rf6.M0(2131746627, null), rf6.M0(2131746617, null), false, 2131232231, true);
        }
    }

    @Override
    public final void M(float f) {
        RadialProgressView radialProgressView = this.n;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(f);
    }

    @Override
    public final void V(boolean z, boolean z2) {
        RadialProgressView radialProgressView = this.n;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(0.0f);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ave.g6));
        hashSet.add(Integer.valueOf(ave.qj));
        hashSet.add(Integer.valueOf(ave.pj));
        hashSet.add(Integer.valueOf(ave.oj));
        hashSet.add(Integer.valueOf(ave.O7));
        hashSet.add(Integer.valueOf(ave.N7));
        hashSet.add(Integer.valueOf(ave.M7));
        hashSet.add(Integer.valueOf(ave.L7));
        hashSet.add(Integer.valueOf(ave.K7));
        hashSet.add(Integer.valueOf(ave.J7));
        hashSet.add(Integer.valueOf(ave.I7));
        hashSet.add(Integer.valueOf(ave.D7));
        hashSet.add(Integer.valueOf(ave.v6));
        hashSet.add(Integer.valueOf(ave.V6));
        hashSet.add(Integer.valueOf(ave.t6));
        hashSet.add(Integer.valueOf(ave.n8));
        hashSet.add(Integer.valueOf(ave.u8));
        hashSet.add(Integer.valueOf(ave.p8));
    }

    @Override
    public final android.view.View createView(android.content.Context r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u92.createView(android.content.Context):android.view.View");
    }

    @Override
    public final void didReceivedNotification(int r13, int r14, java.lang.Object... r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u92.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    @Override
    public final void dismissCurrentDialog() {
        if (this.s.f(this.visibleDialog)) {
            return;
        }
        super.dismissCurrentDialog();
    }

    @Override
    public final boolean dismissDialogOnPause(Dialog dialog) {
        if (dialog != this.s.c && super.dismissDialogOnPause(dialog)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean e() {
        return true;
    }

    @Override
    public final li8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return this.w.getText().toString();
    }

    @Override
    public final l2a getScrollViewForSimpleGlass() {
        return this.y;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        r92 r92Var = this.g0;
        int i = ave.c6;
        arrayList.add(new dwe(r92Var, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i));
        arrayList.add(new dwe(this.g0, 4, new Class[]{rre.class}, new String[]{"textView"}, (Drawable[]) null, (cwe) null, ave.o6));
        arrayList.add(new dwe(this.g0, 0, new Class[]{rre.class}, new String[]{"imageView"}, (Drawable[]) null, (cwe) null, ave.p6));
        arrayList.add(new dwe(this.Y, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i));
        arrayList.add(new dwe(this.b0, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i));
        arrayList.add(new dwe(this.a0, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i));
        rre rreVar = this.Z;
        if (rreVar != null) {
            arrayList.add(new dwe(rreVar, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i));
        }
        arrayList.add(new dwe(this.c0, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i));
        arrayList.add(new dwe(this.d0, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i));
        arrayList.add(new dwe(this.M, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i));
        arrayList.add(new dwe(this.S, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i));
        arrayList.add(new dwe(this.L, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i));
        arrayList.add(new dwe(this.w, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.e6));
        arrayList.add(new dwe(this.w, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.f6));
        LinearLayout linearLayout = this.H;
        int i2 = ave.X5;
        arrayList.add(new dwe(linearLayout, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i2));
        arrayList.add(new dwe(this.J, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i2));
        arrayList.add(new dwe(this.h0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i2));
        arrayList.add(new dwe((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i2));
        arrayList.add(new dwe(this.W, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i2));
        arrayList.add(new dwe(this.i0, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i));
        arrayList.add(new dwe(this.i0, 4, new Class[]{pte.class}, new String[]{"textView"}, (Drawable[]) null, (cwe) null, ave.j7));
        arrayList.add(new dwe((View) null, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i));
        arrayList.add(new dwe(this.T, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i));
        rre rreVar2 = this.P;
        if (rreVar2 != null) {
            arrayList.add(new dwe(rreVar2, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i));
        }
        rre rreVar3 = this.f0;
        if (rreVar3 != null) {
            arrayList.add(new dwe(rreVar3, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i));
        }
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final boolean j0(boolean z) {
        jw3 jw3Var;
        EditTextBoldCursor editTextBoldCursor;
        String str;
        EditTextBoldCursor editTextBoldCursor2;
        String str2;
        String str3 = "";
        if (this.G0 != 0) {
            t8d t8dVar = this.I0;
            if (t8dVar != null && (str2 = t8dVar.about) != null) {
                str3 = str2;
            }
            jw3 jw3Var2 = this.w;
            if ((jw3Var2 != null && !this.H0.first_name.equals(jw3Var2.getText().toString())) || ((editTextBoldCursor2 = this.I) != null && !str3.equals(editTextBoldCursor2.getText().toString()))) {
                if (z) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = rf6.M0(2131743139, null);
                    bf bfVar = alertDialog$Builder.a;
                    bfVar.V = M0;
                    bfVar.X = rf6.M0(2131752926, null);
                    alertDialog$Builder.j(rf6.M0(2131754169, null), new m92(this, (byte) 0));
                    alertDialog$Builder.g(rf6.M0(2131747112, null), new m92(this, (byte) 1));
                    showDialog(bfVar);
                    return false;
                }
                return false;
            }
            return true;
        }
        lqb lqbVar = this.C0;
        if (lqbVar != null && (str = lqbVar.about) != null) {
            str3 = str;
        }
        if ((lqbVar != null && gd2.T(this.B0) && this.C0.hidden_prehistory != this.O0) || (((jw3Var = this.w) != null && !this.B0.title.equals(jw3Var.getText().toString())) || (((editTextBoldCursor = this.I) != null && !str3.equals(editTextBoldCursor.getText().toString())) || this.J0 != this.B0.forum))) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                String M02 = rf6.M0(2131743139, "UserRestrictionsApplyChanges");
                bf bfVar2 = alertDialog$Builder2.a;
                bfVar2.V = M02;
                if (this.N0) {
                    bfVar2.X = rf6.M0(2131752230, "ChannelSettingsChangedAlert");
                } else {
                    bfVar2.X = rf6.M0(2131749043, "GroupSettingsChangedAlert");
                }
                alertDialog$Builder2.j(rf6.M0(2131754169, "ApplyTheme"), new m92(this, (byte) 2));
                alertDialog$Builder2.g(rf6.M0(2131747112, "PassportDiscard"), new m92(this, (byte) 3));
                showDialog(bfVar2);
            }
            return false;
        }
        return true;
    }

    public final void k0() {
        String str;
        if (this.j0 == null) {
            return;
        }
        ArrayList arrayList = (ArrayList) getMessagesController().M2.f(-this.A0);
        if (arrayList != null && !arrayList.isEmpty()) {
            z77 z77Var = (z77) c50.g(1, arrayList);
            if (!TextUtils.isEmpty(z77Var.z)) {
                str = z77Var.z.toString();
            } else if (!TextUtils.isEmpty(z77Var.v)) {
                str = z77Var.v.toString();
            } else {
                str = "";
            }
        } else {
            str = null;
        }
        lqb lqbVar = this.C0;
        if (lqbVar != null && !lqbVar.has_welcome_messages && str == null) {
            str = rf6.M0(2131742201, null);
        }
        this.j0.u(rf6.M0(2131742207, null), str, false, 2131231939, true);
    }

    public final void m0() {
        ti1 ti1Var = new ti1(-this.B0.id);
        ti1Var.p0 = this;
        presentFragment(ti1Var);
        gg7.w1(this.currentAccount).d4.edit().putInt("boostingappearance", gg7.w1(this.currentAccount).d4.getInt("boostingappearance", 0) + 1).apply();
    }

    public final void n0(bf bfVar, osd osdVar, long j, vh1 vh1Var) {
        bfVar.dismiss();
        if (getParentActivity() == null) {
            return;
        }
        z76 z76Var = new z76(35, this.currentAccount, getResourceProvider(), getParentActivity(), this);
        z76Var.n1(vh1Var);
        z76Var.m1(osdVar, true);
        z76Var.o1(j);
        iqb O0 = getMessagesController().O0(Long.valueOf(-j));
        if (O0 != null) {
            z76Var.K2 = new ay1(this, O0, (byte) 25);
        }
        showDialog(z76Var);
    }

    public final void o0(FrameLayout frameLayout, View view) {
        SpannableStringBuilder X2;
        if (!this.K0) {
            lqb lqbVar = this.C0;
            if (lqbVar != null && lqbVar.linked_chat_id != 0) {
                X2 = pm.X2(rf6.M0(2131752205, "ChannelTopicsDiscussionForbidden"));
            } else {
                X2 = pm.X2(rf6.G(getMessagesController().r4.G1.f(), "ChannelTopicsForbidden", new Object[0]));
            }
            j41.b0(this).Q(2131624307, 36, X2).j();
            try {
                frameLayout.performHapticFeedback(3);
                return;
            } catch (Exception unused) {
                return;
            }
        }
        ?? eVar = new e(null);
        eVar.a = -this.A0;
        eVar.setResourceProvider(this.resourceProvider);
        boolean z = this.J0;
        boolean z2 = this.L0;
        boolean z3 = this.M0;
        eq0 eq0Var = new eq0(this, view, (byte) 1);
        eVar.c = z;
        eVar.d = z2;
        eVar.e = z3;
        eVar.h = eq0Var;
        presentFragment((e) eVar);
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        this.s.h(i, i2, intent);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        jw3 jw3Var = this.w;
        if (jw3Var != null && jw3Var.e) {
            if (z) {
                jw3Var.m(true);
                return false;
            }
            return false;
        }
        return j0(z);
    }

    @Override
    public final void onBecomeFullyHidden() {
        UndoView undoView = this.c;
        if (undoView != null) {
            undoView.d(true, 0);
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u92.onFragmentCreate():boolean");
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        hr5 hr5Var = this.s;
        if (hr5Var != null) {
            hr5Var.c();
        }
        if (this.B0 != null) {
            getNotificationCenter().n(this, ws7.V);
            getNotificationCenter().n(this, ws7.A5);
            getNotificationCenter().n(this, ws7.g5);
            getNotificationCenter().n(this, ws7.S3);
        } else {
            getNotificationCenter().n(this, ws7.G0);
            if (this.H0.bot) {
                getNotificationCenter().n(this, ws7.I3);
            }
        }
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, ws7.A1);
        getNotificationCenter().n(this, ws7.d1);
        jw3 jw3Var = this.w;
        if (jw3Var != null) {
            jw3Var.q();
        }
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        UndoView undoView = this.c;
        if (undoView != null) {
            undoView.setTranslationY(-i4);
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        ArrayList arrayList = this.U0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((en) obj).n(null);
        }
        jw3 jw3Var = this.w;
        if (jw3Var != null) {
            jw3Var.u();
        }
        UndoView undoView = this.c;
        if (undoView != null) {
            undoView.d(true, 0);
        }
        this.s.i();
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        this.s.j(i, strArr, iArr);
    }

    @Override
    public final void onResume() {
        super.onResume();
        jw3 jw3Var = this.w;
        if (jw3Var != null) {
            jw3Var.v();
            this.w.getEditText().requestFocus();
        }
        A0();
        pm.a3(getParentActivity(), this.classGuid);
        B0(true, true);
        this.s.k();
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            EditTextBoldCursor editTextBoldCursor = this.I;
            if (editTextBoldCursor != null) {
                bwe.l(editTextBoldCursor, 30, ave.A6, null);
            }
            jd0 jd0Var = this.e;
            if (jd0Var != null) {
                jd0Var.invalidate();
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public final void p0() {
        int i = this.currentAccount;
        bnb bnbVar = this.I0.bot_info.verifier_settings;
        e T = LaunchActivity.T();
        if (T == null) {
            return;
        }
        Bundle l = of4.l(16, "onlySelect", "dialogsType", true);
        l.putBoolean("resetDelegate", false);
        jl3 jl3Var = new jl3(l);
        jl3Var.setCurrentAccount(i);
        jl3Var.H2 = new zg(jl3Var, i, this.G0, bnbVar);
        T.presentFragment(jl3Var);
    }

    public final void q0(long j, long j2) {
        gg7.w1(this.currentAccount).b3(j, j2, true, false, new z82(this, (byte) 1));
    }

    public final void r0() {
        this.T0 = true;
        ws7 f = ws7.f(this.currentAccount);
        int i = gg7.A5;
        f.k(2, 2);
    }

    @Override
    public final void restoreSelfArgs(Bundle bundle) {
        hr5 hr5Var = this.s;
        if (hr5Var != null) {
            hr5Var.f = bundle.getString("path");
        }
    }

    public final void s0() {
        this.z0 = null;
        long j = this.G0;
        if (j == 0) {
            gg7.w1(this.currentAccount).z(this.A0, null, null, null, null, 0.0d, null, null, null, null);
        } else {
            ?? tLMethod = new TLMethod();
            tLMethod.bot = getMessagesController().s1(j);
            tLMethod.id = new x4c((byte) 1);
            getConnectionsManager().sendRequest(tLMethod, new l92(this, (byte) 2));
        }
        z0(false, true);
        jd0 jd0Var = this.e;
        Object obj = this.H0;
        if (obj == null) {
            obj = this.B0;
        }
        jd0Var.n(null, null, this.r, obj);
        this.W0.I(0);
        this.g0.e.d();
    }

    @Override
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        hr5 hr5Var = this.s;
        if (hr5Var != null && (str = hr5Var.f) != null) {
            bundle.putString("path", str);
        }
        jw3 jw3Var = this.w;
        if (jw3Var != null) {
            String obj = jw3Var.getText().toString();
            if (obj.length() != 0) {
                bundle.putString("nameTextView", obj);
            }
        }
    }

    public final void t0() {
        ?? tLMethod = new TLMethod();
        tLMethod.peer = getMessagesController().n1(-this.A0);
        tLMethod.admin_id = getMessagesController().u1(getUserConfig().f());
        tLMethod.limit = 0;
        getConnectionsManager().sendRequest(tLMethod, new l92(this, (byte) 0));
    }

    public final void u0() {
        boolean z;
        if (this.z0 != null) {
            z = true;
        } else {
            z = false;
        }
        this.s.n(z, new n92(this, (byte) 0), new n1(this, (byte) 18), 0);
        this.W0.I(0);
        this.W0.L(43);
        this.g0.e.d();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0() {
        jw3 jw3Var;
        boolean z;
        boolean z2;
        String str;
        String str2;
        if (!this.S0 && (jw3Var = this.w) != null) {
            if (jw3Var.a.length() == 0) {
                Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
                if (vibrator != null) {
                    vibrator.vibrate(200L);
                }
                pm.E3(this.w);
                return;
            }
            boolean z3 = true;
            this.S0 = true;
            String str3 = "";
            if (this.H0 != null) {
                ?? tLMethod = new TLMethod();
                tLMethod.bot = getMessagesController().u1(this.H0);
                tLMethod.lang_code = "";
                if (!this.H0.first_name.equals(this.w.getText().toString())) {
                    tLMethod.name = this.w.getText().toString();
                }
                t8d t8dVar = this.I0;
                if (t8dVar != null && (str2 = t8dVar.about) != null) {
                    str3 = str2;
                }
                EditTextBoldCursor editTextBoldCursor = this.I;
                if (editTextBoldCursor != null && !str3.equals(editTextBoldCursor.getText().toString())) {
                    tLMethod.about = this.I.getText().toString();
                }
                this.b = new bf(3, null, getParentActivity());
                this.b.setOnCancelListener(new mu0(this, getConnectionsManager().sendRequest(tLMethod, new ym(this, tLMethod, (byte) 20)), (byte) 4));
                this.b.show();
            } else if (!gd2.T(this.B0) && (!this.O0 || this.J0)) {
                getMessagesController().R(getParentActivity(), this.A0, this, new m92(this, (byte) 6), null);
            } else {
                if (this.C0 != null && gd2.T(this.B0)) {
                    lqb lqbVar = this.C0;
                    boolean z4 = lqbVar.hidden_prehistory;
                    boolean z5 = this.O0;
                    if (z4 != z5) {
                        lqbVar.hidden_prehistory = z5;
                        getMessagesController().u5(this.A0, this.O0);
                    }
                }
                if (this.s.g()) {
                    this.R0 = true;
                    bf bfVar = new bf(3, null, getParentActivity());
                    this.b = bfVar;
                    bfVar.setOnCancelListener(new kt0(this, (byte) 6));
                    this.b.show();
                    return;
                }
                if (!this.B0.title.equals(this.w.getText().toString())) {
                    getMessagesController().A(this.A0, this.w.getText().toString(), null);
                }
                lqb lqbVar2 = this.C0;
                if (lqbVar2 != null && (str = lqbVar2.about) != null) {
                    str3 = str;
                }
                EditTextBoldCursor editTextBoldCursor2 = this.I;
                if (editTextBoldCursor2 != null && !str3.equals(editTextBoldCursor2.getText().toString())) {
                    gg7 messagesController = getMessagesController();
                    long j = this.A0;
                    String obj = this.I.getText().toString();
                    lqb lqbVar3 = this.C0;
                    messagesController.getClass();
                    ?? tLMethod2 = new TLMethod();
                    tLMethod2.peer = messagesController.n1(-j);
                    tLMethod2.about = obj;
                    messagesController.getConnectionsManager().sendRequest(tLMethod2, new ub5(messagesController, lqbVar3, obj, (byte) 23), 64);
                }
                boolean z6 = this.J0;
                iqb iqbVar = this.B0;
                boolean z7 = iqbVar.forum;
                if (z6 != z7 || this.L0 != iqbVar.forum_tabs || this.M0 != iqbVar.forum_sidebar) {
                    if (this.L0 != iqbVar.forum_tabs) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (this.M0 != iqbVar.forum_sidebar) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z6 == z7) {
                        z3 = false;
                    }
                    getMessagesController().t5(this.A0, this.J0, this.L0, this.M0);
                    if (this.J0 && !this.L0 && (z3 || z)) {
                        List fragmentStack = getParentLayout().getFragmentStack();
                        for (int i = 0; i < fragmentStack.size(); i++) {
                            if ((fragmentStack.get(i) instanceof wu1) && ((wu1) fragmentStack.get(i)).getArguments().getLong("chat_id") == this.A0) {
                                ((ActionBarLayout) getParentLayout()).a0(i);
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", this.A0);
                                fo5 parentLayout = getParentLayout();
                                HashSet hashSet = l6f.v1;
                                ((ActionBarLayout) parentLayout).b(i, l6f.N0(getMessagesController(), getMessagesStorage(), bundle));
                            }
                        }
                    }
                    if (z || z2) {
                        C0(z);
                    }
                }
                finishFragment();
            }
        }
    }

    public final void w0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u92.w0():void");
    }

    public final void x0(lqb lqbVar) {
        boolean z;
        en enVar;
        this.C0 = lqbVar;
        if (lqbVar != null) {
            iqb iqbVar = this.B0;
            if (iqbVar == null) {
                iqbVar = getMessagesController().O0(Long.valueOf(this.A0));
                this.B0 = iqbVar;
            }
            if (gd2.T(iqbVar) && !this.C0.hidden_prehistory) {
                z = false;
            } else {
                z = true;
            }
            this.O0 = z;
            this.P0 = this.C0.available_reactions;
            this.U0.clear();
            ArrayList arrayList = this.U0;
            iqb iqbVar2 = this.B0;
            lqb lqbVar2 = this.C0;
            ArrayList arrayList2 = new ArrayList();
            if (lqbVar2 != null && gd2.V(iqbVar2)) {
                zsb zsbVar = lqbVar2.available_reactions;
                if (zsbVar instanceof ctb) {
                    ArrayList<qqc> arrayList3 = ((ctb) zsbVar).reactions;
                    int size = arrayList3.size();
                    int i = 0;
                    while (i < size) {
                        qqc qqcVar = arrayList3.get(i);
                        i++;
                        qqc qqcVar2 = qqcVar;
                        if (qqcVar2 instanceof vqc) {
                            blb blbVar = (blb) cw6.e0(zhf.w0).r.get(((vqc) qqcVar2).emoticon);
                            if (blbVar != null) {
                                enVar = en.l(zhf.w0, en.f(), blbVar.activate_animation);
                            }
                        } else if (qqcVar2 instanceof uqc) {
                            enVar = en.m(zhf.w0, ((uqc) qqcVar2).document_id, null, en.f());
                        } else {
                            enVar = null;
                        }
                        if (enVar != null) {
                            arrayList2.add(enVar);
                            enVar.a(null);
                        }
                    }
                } else if (zsbVar instanceof atb) {
                    ArrayList arrayList4 = cw6.e0(zhf.w0).n;
                    int size2 = arrayList4.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj = arrayList4.get(i2);
                        i2++;
                        blb blbVar2 = (blb) obj;
                        if (blbVar2 != null) {
                            en l = en.l(zhf.w0, en.f(), blbVar2.activate_animation);
                            arrayList2.add(l);
                            l.a(null);
                        }
                    }
                }
            }
            arrayList.addAll(arrayList2);
            if (this.e0 != null && getMessagesController().r4.U2.f && gd2.V(this.B0)) {
                this.e0.setVisibility(0);
            }
        }
        k0();
    }

    public final void y0(t8d t8dVar) {
        qlb qlbVar;
        int i;
        qlb qlbVar2;
        boolean z;
        wxc wxcVar;
        String format;
        s8d b2;
        this.I0 = t8dVar;
        if (t8dVar != null) {
            if (this.H0 == null) {
                long j = this.G0;
                if (j == 0) {
                    b2 = null;
                } else {
                    b2 = getMessagesController().b2(Long.valueOf(j));
                }
                this.H0 = b2;
            }
            rre rreVar = this.s0;
            int i2 = 0;
            if (rreVar != null) {
                if (this.I0 == null) {
                    z = true;
                } else {
                    z = false;
                }
                rreVar.h(45, z, true);
                t8d t8dVar2 = this.I0;
                if (t8dVar2 != null) {
                    rre rreVar2 = this.s0;
                    if (t8dVar2.starref_program == null) {
                        format = rf6.M0(2131754330, null);
                    } else {
                        format = String.format(Locale.US, "%.1f%%", Float.valueOf(wxcVar.commission_permille / 10.0f));
                    }
                    rreVar2.w(format, false);
                }
            }
            rre rreVar3 = this.y0;
            if (rreVar3 != null) {
                t8d t8dVar3 = this.I0;
                if (t8dVar3 != null && (qlbVar2 = t8dVar3.bot_info) != null && qlbVar2.verifier_settings != null) {
                    i = 0;
                } else {
                    i = 8;
                }
                rreVar3.setVisibility(i);
            }
            hse hseVar = this.x0;
            if (hseVar != null) {
                t8d t8dVar4 = this.I0;
                if (t8dVar4 == null || (qlbVar = t8dVar4.bot_info) == null || qlbVar.verifier_settings == null) {
                    i2 = 8;
                }
                hseVar.setVisibility(i2);
            }
        }
    }

    public final void z0(boolean z, boolean z2) {
        if (this.n == null) {
            return;
        }
        AnimatorSet animatorSet = this.h;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.h = null;
        }
        if (z2) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.h = animatorSet2;
            RadialProgressView radialProgressView = this.n;
            if (z) {
                radialProgressView.setVisibility(0);
                this.f.setVisibility(0);
                AnimatorSet animatorSet3 = this.h;
                RadialProgressView radialProgressView2 = this.n;
                Property property = View.ALPHA;
                animatorSet3.playTogether(ObjectAnimator.ofFloat(radialProgressView2, property, 1.0f), ObjectAnimator.ofFloat(this.f, property, 1.0f));
            } else {
                Property property2 = View.ALPHA;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(radialProgressView, property2, 0.0f), ObjectAnimator.ofFloat(this.f, property2, 0.0f));
            }
            this.h.setDuration(180L);
            this.h.addListener(new a8(this, z, (byte) 15));
            this.h.start();
            return;
        }
        RadialProgressView radialProgressView3 = this.n;
        if (z) {
            radialProgressView3.setAlpha(1.0f);
            this.n.setVisibility(0);
            this.f.setAlpha(1.0f);
            this.f.setVisibility(0);
            return;
        }
        radialProgressView3.setAlpha(0.0f);
        this.n.setVisibility(4);
        this.f.setAlpha(0.0f);
        this.f.setVisibility(4);
    }

    @Override
    public final void b0() {
    }
}
