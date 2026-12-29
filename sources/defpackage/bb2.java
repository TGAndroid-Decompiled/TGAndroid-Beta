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
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
public class bb2 extends e implements pu5, ax7 {
    public long A0;
    public bxb B0;
    public dxb C0;
    public TLRPC.TL_chatAdminRights D0;
    public TLRPC.TL_chatBannedRights E0;
    public TLRPC.TL_chatBannedRights F0;
    public final long G0;
    public LinearLayout H;
    public k2d H0;
    public EditTextBoldCursor I;
    public l2d I0;
    public LinearLayout J;
    public boolean J0;
    public tma K;
    public boolean K0;
    public pie L;
    public boolean L0;
    public pie M;
    public boolean M0;
    public pie N;
    public boolean N0;
    public pie O;
    public boolean O0;
    public pie P;
    public yyb P0;
    public qd8 Q;
    public ujd Q0;
    public pie R;
    public boolean R0;
    public pie S;
    public boolean S0;
    public pie T;
    public boolean T0;
    public fje U;
    public final ArrayList U0;
    public pie V;
    public final xa2 V0;
    public LinearLayout W;
    public ic9 W0;
    public LinearLayout X;
    public ValueAnimator X0;
    public pie Y;
    public pie Z;
    public jva a;
    public pie a0;
    public ze b;
    public pie b0;
    public UndoView c;
    public pie c0;
    public LinearLayout d;
    public pie d0;
    public od0 e;
    public pie e0;
    public u91 f;
    public pie f0;
    public ya2 g0;
    public AnimatorSet h;
    public FrameLayout h0;
    public nke i0;
    public pie j0;
    public pie k0;
    public wp2 l0;
    public fje m0;
    public RadialProgressView n;
    public pie n0;
    public fje o0;
    public pie p0;
    public pie q0;
    public final sd0 r;
    public pie r0;
    public final qu5 s;
    public pie s0;
    public pie t0;
    public pie u0;
    public pie v0;
    public ay3 w;
    public fje w0;
    public t1 x;
    public fje x0;
    public m8a y;
    public pie y0;
    public TLRPC.FileLocation z0;

    public bb2(Bundle bundle) {
        super(bundle);
        int i;
        this.U0 = new ArrayList();
        this.V0 = new xa2(this);
        this.r = new sd0((ule) null);
        this.A0 = bundle.getLong("chat_id", 0L);
        this.G0 = bundle.getLong("user_id", 0L);
        if (this.A0 != 0) {
            bxb O0 = getMessagesController().O0(Long.valueOf(this.A0));
            if (O0 != null && qe2.V(O0)) {
                i = 1;
            } else {
                i = 2;
            }
            this.s = new qu5(i, true, true);
            return;
        }
        this.s = new qu5(0, false, false);
    }

    public static gva h0(bb2 bb2Var) {
        return bb2Var.simpleActionBar;
    }

    public static gva i0(bb2 bb2Var) {
        return bb2Var.simpleActionBar;
    }

    public static SpannableStringBuilder j0(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.append((CharSequence) "  d");
        gk4 gk4Var = new gk4(10);
        gk4Var.a.setTypeface(nm.r1("fonts/num.otf"));
        gk4Var.f = yle.v0(null, yle.uk, false);
        gk4Var.n = false;
        spannableStringBuilder.setSpan(gk4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        return spannableStringBuilder;
    }

    public static String m0(k2d k2dVar) {
        String str = k2dVar.username;
        if (str != null) {
            return str;
        }
        ArrayList<a4d> arrayList = k2dVar.usernames;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            a4d a4dVar = arrayList.get(i);
            i++;
            a4d a4dVar2 = a4dVar;
            if (a4dVar2.active) {
                return a4dVar2.username;
            }
        }
        return null;
    }

    public final void A0(boolean z, boolean z2) {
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
            this.h.addListener(new y7(this, z, (byte) 15));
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
    public final boolean B() {
        return false;
    }

    public final void B0() {
        pie pieVar;
        pie pieVar2;
        boolean z;
        ge8 ge8Var;
        int u0;
        boolean o;
        int i;
        ArrayList<Integer> arrayList;
        int i2;
        int i3;
        qd8 qd8Var = this.Q;
        if (qd8Var != null) {
            bxb bxbVar = this.B0;
            pie pieVar3 = this.S;
            if ((pieVar3 != null && pieVar3.getVisibility() == 0) || (((pieVar = this.V) != null && pieVar.getVisibility() == 0) || ((qe2.n0(this.B0) && qe2.N(this.B0)) || ((pieVar2 = this.R) != null && pieVar2.getVisibility() == 0)))) {
                z = true;
            } else {
                z = false;
            }
            Paint paint = qd8Var.n;
            int i4 = qd8Var.a;
            ule uleVar = qd8Var.d;
            if (bxbVar != null) {
                qd8Var.w = z;
                ck7 ck7Var = null;
                qd8Var.r = new mie(oz3.m(bxbVar.title, yle.i2.getFontMetricsInt(), false, null, 0), 13.0f, nm.o());
                ge8 ge8Var2 = qd8Var.x;
                if (ge8Var2 != null) {
                    ge8Var2.e(null);
                }
                TLRPC.EmojiStatus emojiStatus = bxbVar.emoji_status;
                if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
                    int i5 = ge8.j;
                    int i6 = tL_emojiStatusCollectible.center_color | (-16777216);
                    ge8Var = new ge8(i6, i6, i6, tL_emojiStatusCollectible.document_id);
                    qd8Var.x = ge8Var;
                } else {
                    if (qe2.I(bxbVar) >= 0) {
                        ge8 c = ge8.c(i4, qe2.I(bxbVar));
                        c.a = nm.M(11.0f);
                        c.d();
                        ge8Var = c;
                    } else {
                        ge8Var = null;
                    }
                    qd8Var.x = ge8Var;
                }
                if (ge8Var != null) {
                    ge8Var.e(qd8Var);
                }
                TLRPC.PeerColor peerColor = bxbVar.color;
                if (peerColor instanceof TLRPC.TL_peerColorCollectible) {
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible = (TLRPC.TL_peerColorCollectible) peerColor;
                    if (uleVar != null) {
                        o = uleVar.a();
                    } else {
                        o = yle.I.o();
                    }
                    if (o && (tL_peerColorCollectible.flags & 1) != 0) {
                        i = tL_peerColorCollectible.dark_accent_color;
                    } else {
                        i = tL_peerColorCollectible.accent_color;
                    }
                    if (!o || (arrayList = tL_peerColorCollectible.dark_colors) == null) {
                        arrayList = tL_peerColorCollectible.colors;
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
                    qd8Var.r.m(i);
                    paint.setColor(yle.q1(0.1f, i));
                    ge8 ge8Var3 = new ge8(intValue, i2, i3, tL_peerColorCollectible.gift_emoji_id);
                    ge8Var3.a = nm.M(11.0f);
                    ge8Var3.d();
                    qd8Var.y = ge8Var3;
                    ge8Var3.e(qd8Var);
                    return;
                }
                int F = qe2.F(bxbVar);
                if (F < 7) {
                    int i7 = yle.l8[F];
                    qd8Var.s = i7;
                    u0 = yle.u0(i7, uleVar);
                } else {
                    l01 l01Var = mk7.w1(t9f.w0).K3;
                    if (l01Var != null) {
                        ck7Var = l01Var.g(F);
                    }
                    if (ck7Var != null) {
                        qd8Var.s = -1;
                        u0 = ck7Var.f();
                    } else {
                        int i8 = yle.l8[0];
                        qd8Var.s = i8;
                        u0 = yle.u0(i8, uleVar);
                    }
                }
                qd8Var.r.m(u0);
                paint.setColor(yle.q1(0.1f, u0));
                ge8 a = ge8.a(i4, F);
                a.a = nm.M(11.0f);
                a.d();
                qd8Var.y = a;
                a.e(qd8Var);
            }
        }
    }

    public final void C0(boolean z, boolean z2) {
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
        pie pieVar;
        dxb dxbVar;
        String str2;
        int i10;
        String M0;
        pie pieVar2;
        pie pieVar3;
        boolean z13;
        pie pieVar4;
        pie pieVar5;
        boolean z14;
        String str3;
        int i11;
        String format;
        pie pieVar6;
        pie pieVar7;
        boolean z15;
        boolean z16;
        boolean z17;
        int i12;
        int i13;
        pie pieVar8;
        pie pieVar9;
        pie pieVar10;
        bxb O0;
        if (z && (O0 = getMessagesController().O0(Long.valueOf(this.A0))) != null) {
            this.B0 = O0;
        }
        boolean t0 = qe2.t0(this.B0);
        fje fjeVar = this.U;
        if (fjeVar != null) {
            if (this.M == null && this.N == null && (((pieVar8 = this.O) == null || pieVar8.getVisibility() != 0) && (((pieVar9 = this.S) == null || pieVar9.getVisibility() != 0) && ((pieVar10 = this.L) == null || pieVar10.getVisibility() != 0)))) {
                i13 = 8;
            } else {
                i13 = 0;
            }
            fjeVar.setVisibility(i13);
        }
        pie pieVar11 = this.d0;
        if (pieVar11 != null) {
            if (qe2.T(this.B0)) {
                i12 = 0;
            } else {
                i12 = 8;
            }
            pieVar11.setVisibility(i12);
        }
        pie pieVar12 = this.O;
        if (pieVar12 != null) {
            dxb dxbVar2 = this.C0;
            if (dxbVar2 != null && (this.N0 || dxbVar2.linked_chat_id != 0)) {
                pieVar12.setVisibility(0);
                if (this.C0.linked_chat_id == 0) {
                    this.O.u(fj6.M0(2131751312, "Discussion"), fj6.M0(2131751304, "DiscussionInfoShort"), false, 2131232127, true);
                } else {
                    bxb O02 = getMessagesController().O0(Long.valueOf(this.C0.linked_chat_id));
                    if (O02 == null) {
                        this.O.setVisibility(8);
                    } else if (this.N0) {
                        String K = qe2.K(O02, false);
                        boolean isEmpty = TextUtils.isEmpty(K);
                        pie pieVar13 = this.O;
                        if (isEmpty) {
                            pieVar13.u(fj6.M0(2131751312, "Discussion"), O02.title, false, 2131232127, true);
                        } else {
                            pieVar13.u(fj6.M0(2131751312, "Discussion"), h50.i("@", K), false, 2131232127, true);
                        }
                    } else {
                        String K2 = qe2.K(O02, false);
                        boolean isEmpty2 = TextUtils.isEmpty(K2);
                        pie pieVar14 = this.O;
                        if (isEmpty2) {
                            String M02 = fj6.M0(2131748519, "LinkedChannel");
                            String str4 = O02.title;
                            pie pieVar15 = this.V;
                            if (pieVar15 != null && pieVar15.getVisibility() == 0) {
                                z17 = true;
                            } else {
                                z17 = false;
                            }
                            pieVar14.u(M02, str4, false, 2131232103, z17);
                        } else {
                            String M03 = fj6.M0(2131748519, "LinkedChannel");
                            String i14 = h50.i("@", K2);
                            pie pieVar16 = this.V;
                            if (pieVar16 != null && pieVar16.getVisibility() == 0) {
                                z16 = true;
                            } else {
                                z16 = false;
                            }
                            pieVar14.u(M03, i14, false, 2131232103, z16);
                        }
                    }
                }
            } else {
                pieVar12.setVisibility(8);
            }
        }
        pie pieVar17 = this.L;
        if (pieVar17 != null) {
            dxb dxbVar3 = this.C0;
            if (dxbVar3 != null && dxbVar3.can_set_location) {
                pieVar17.setVisibility(0);
                qwb qwbVar = this.C0.location;
                boolean z18 = qwbVar instanceof rwb;
                pie pieVar18 = this.L;
                if (z18) {
                    pieVar18.q(fj6.M0(2131753914, "AttachLocation"), ((rwb) qwbVar).address, z2, true);
                } else {
                    pieVar18.q(fj6.M0(2131753914, "AttachLocation"), "Unknown address", z2, true);
                }
            } else {
                pieVar17.setVisibility(8);
            }
        }
        if (this.M != null) {
            dxb dxbVar4 = this.C0;
            if (dxbVar4 != null && (dxbVar4.location instanceof rwb)) {
                if (!t0) {
                    format = fj6.M0(2131743344, "TypeLocationGroupEdit");
                } else {
                    format = String.format(h50.k(new StringBuilder("https://"), getMessagesController().S2, "/%s"), qe2.K(this.B0, false));
                }
                String str5 = format;
                pie pieVar19 = this.M;
                String M04 = fj6.M0(2131743345, "TypeLocationGroup");
                pie pieVar20 = this.S;
                if ((pieVar20 != null && pieVar20.getVisibility() == 0) || (((pieVar6 = this.O) != null && pieVar6.getVisibility() == 0) || ((pieVar7 = this.V) != null && pieVar7.getVisibility() == 0))) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                pieVar19.u(M04, str5, false, 2131232103, z15);
            } else {
                boolean z19 = this.B0.noforwards;
                if (this.N0) {
                    if (!t0) {
                        if (z19) {
                            str3 = "TypePrivateRestrictedForwards";
                            i11 = 2131743336;
                        } else {
                            str3 = "TypePrivate";
                            i11 = 2131743339;
                        }
                    } else {
                        str3 = "TypePublic";
                        i11 = 2131743335;
                    }
                    M0 = fj6.M0(i11, str3);
                } else {
                    if (!t0) {
                        if (z19) {
                            str2 = "TypePrivateGroupRestrictedForwards";
                            i10 = 2131743337;
                        } else {
                            str2 = "TypePrivateGroup";
                            i10 = 2131743338;
                        }
                    } else {
                        str2 = "TypePublicGroup";
                        i10 = 2131743334;
                    }
                    M0 = fj6.M0(i10, str2);
                }
                String str6 = M0;
                boolean z20 = this.N0;
                pie pieVar21 = this.M;
                if (z20) {
                    String M05 = fj6.M0(2131752201, "ChannelType");
                    pie pieVar22 = this.S;
                    if ((pieVar22 != null && pieVar22.getVisibility() == 0) || (((pieVar4 = this.O) != null && pieVar4.getVisibility() == 0) || ((pieVar5 = this.V) != null && pieVar5.getVisibility() == 0))) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    pieVar21.u(M05, str6, false, 2131232103, z14);
                } else {
                    String M06 = fj6.M0(2131749034, "GroupType");
                    pie pieVar23 = this.S;
                    if ((pieVar23 != null && pieVar23.getVisibility() == 0) || (((pieVar2 = this.O) != null && pieVar2.getVisibility() == 0) || ((pieVar3 = this.V) != null && pieVar3.getVisibility() == 0))) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    pieVar21.u(M06, str6, false, 2131232190, z13);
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
            String M07 = fj6.M0(i8, str);
            pie pieVar24 = this.S;
            String M08 = fj6.M0(2131752153, "ChatHistoryShort");
            if (this.V != null) {
                z11 = true;
            } else {
                z11 = false;
            }
            pieVar24.u(M08, M07, z2, 2131232127, z11);
            this.S.setEnabled(!this.J0);
            if (!this.J0 && !t0 && ((dxbVar = this.C0) == null || (dxbVar.linked_chat_id == 0 && !(dxbVar.location instanceof rwb)))) {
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
                B0();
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
                        this.S.setTranslationY((-pieVar.getHeight()) / 2.0f);
                    }
                    this.S.setVisibility(0);
                    for (int i17 = 0; i17 < arrayList.size(); i17++) {
                        ((View) arrayList.get(i17)).setTranslationY((1.0f - this.S.getAlpha()) * (-this.S.getHeight()));
                    }
                    pie pieVar25 = this.S;
                    if (z2) {
                        float alpha = pieVar25.getAlpha();
                        if (z12) {
                            f3 = 1.0f;
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(alpha, f3);
                        this.X0 = ofFloat;
                        ofFloat.addUpdateListener(new rl(this, arrayList, (byte) 9));
                        this.X0.addListener(new yx(this, z12, arrayList, (byte) 2));
                        this.X0.setDuration(320L);
                        this.X0.setInterpolator(i63.h);
                        this.X0.start();
                    } else {
                        if (z12) {
                            f = 1.0f;
                        } else {
                            f = 0.0f;
                        }
                        pieVar25.setAlpha(f);
                        pie pieVar26 = this.S;
                        float f5 = (-pieVar26.getHeight()) / 2.0f;
                        if (z12) {
                            f2 = 0.0f;
                        } else {
                            f2 = 1.0f;
                        }
                        pieVar26.setTranslationY(f5 * f2);
                        pie pieVar27 = this.S;
                        if (!z12) {
                            f4 = 0.0f;
                        }
                        pieVar27.setScaleY((f4 * 0.8f) + 0.2f);
                        pie pieVar28 = this.S;
                        if (z12) {
                            i9 = 0;
                        } else {
                            i9 = 8;
                        }
                        pieVar28.setVisibility(i9);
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
                pie pieVar29 = this.Z;
                if (pieVar29 != null) {
                    if (pieVar29.getParent() == null) {
                        i = 0;
                        this.W.addView(this.Z, this.W.indexOfChild(this.Y) + 1, euh.o(-1, -2));
                    } else {
                        i = 0;
                    }
                    pie pieVar30 = this.Z;
                    if (this.C0.requests_pending > 0) {
                        i7 = i;
                    } else {
                        i7 = 8;
                    }
                    pieVar30.setVisibility(i7);
                } else {
                    i = 0;
                }
                if (this.N0 && !qe2.Y(this.B0)) {
                    pie pieVar31 = this.Y;
                    String M09 = fj6.M0(2131752214, "ChannelSubscribers");
                    Object[] objArr = new Object[1];
                    objArr[i] = Integer.valueOf(this.C0.participants_count);
                    pieVar31.u(M09, String.format("%d", objArr), false, 2131232190, true);
                    pie pieVar32 = this.c0;
                    CharSequence M010 = fj6.M0(2131752389, null);
                    dxb dxbVar5 = this.C0;
                    Object[] objArr2 = new Object[1];
                    objArr2[i] = Integer.valueOf(Math.max(dxbVar5.banned_count, dxbVar5.kicked_count));
                    CharSequence format2 = String.format("%d", objArr2);
                    pie pieVar33 = this.d0;
                    if (pieVar33 != null && pieVar33.getVisibility() == 0) {
                        z10 = 1;
                    } else {
                        z10 = i;
                    }
                    pieVar32.u(M010, format2, false, 2131232430, z10);
                    z3 = z2;
                } else {
                    boolean T = qe2.T(this.B0);
                    pie pieVar34 = this.Y;
                    if (T) {
                        CharSequence M011 = fj6.M0(2131752308, "ChannelMembers");
                        Object[] objArr3 = new Object[1];
                        objArr3[i] = Integer.valueOf(this.C0.participants_count);
                        pieVar34.u(M011, String.format("%d", objArr3), false, 2131232190, true);
                    } else {
                        CharSequence M012 = fj6.M0(2131752308, "ChannelMembers");
                        Object[] objArr4 = new Object[1];
                        objArr4[i] = Integer.valueOf(this.C0.participants.participants.size());
                        CharSequence format3 = String.format("%d", objArr4);
                        if (this.Z.getVisibility() == 0) {
                            z7 = 1;
                        } else {
                            z7 = i;
                        }
                        pieVar34.u(M012, format3, false, 2131232190, z7);
                    }
                    bxb bxbVar = this.B0;
                    if (bxbVar.gigagroup && !qe2.Y(bxbVar)) {
                        pie pieVar35 = this.c0;
                        CharSequence M013 = fj6.M0(2131752389, null);
                        dxb dxbVar6 = this.C0;
                        Object[] objArr5 = new Object[1];
                        objArr5[i] = Integer.valueOf(Math.max(dxbVar6.banned_count, dxbVar6.kicked_count));
                        CharSequence format4 = String.format("%d", objArr5);
                        pie pieVar36 = this.d0;
                        if (pieVar36 != null && pieVar36.getVisibility() == 0) {
                            z9 = 1;
                        } else {
                            z9 = i;
                        }
                        pieVar35.u(M013, format4, false, 2131232430, z9);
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
                            i4 = vh2.w0(tL_chatBannedRights) + i19;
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
                        pie pieVar37 = this.c0;
                        String M014 = fj6.M0(2131752262, null);
                        Integer valueOf = Integer.valueOf(i4);
                        Integer valueOf2 = Integer.valueOf(i5);
                        Object[] objArr6 = new Object[2];
                        objArr6[i] = valueOf;
                        objArr6[1] = valueOf2;
                        pieVar37.u(M014, String.format("%d/%d", objArr6), z2, 2131232291, true);
                        z3 = z2;
                    }
                    pie pieVar38 = this.Z;
                    if (pieVar38 != null) {
                        CharSequence M015 = fj6.M0(2131748241, "MemberRequests");
                        Object[] objArr7 = new Object[1];
                        objArr7[i] = Integer.valueOf(this.C0.requests_pending);
                        CharSequence format5 = String.format("%d", objArr7);
                        pie pieVar39 = this.d0;
                        if (pieVar39 != null && pieVar39.getVisibility() == 0) {
                            z8 = 1;
                        } else {
                            z8 = i;
                        }
                        pieVar38.u(M015, format5, false, 2131232355, z8);
                    }
                }
                pie pieVar40 = this.b0;
                String M016 = fj6.M0(2131752454, "ChannelAdministrators");
                boolean T2 = qe2.T(this.B0);
                dxb dxbVar7 = this.C0;
                if (T2) {
                    i6 = dxbVar7.admins_count;
                } else if (dxbVar7 == null) {
                    i6 = 1;
                } else {
                    int size = dxbVar7.participants.participants.size();
                    int i20 = i;
                    int i21 = i20;
                    while (i20 < size) {
                        TLRPC.ChatParticipant chatParticipant = this.C0.participants.participants.get(i20);
                        if ((chatParticipant instanceof TLRPC.TL_chatParticipantAdmin) || (chatParticipant instanceof TLRPC.TL_chatParticipantCreator)) {
                            i21++;
                        }
                        i20++;
                    }
                    i6 = i21;
                }
                Object[] objArr8 = new Object[1];
                objArr8[i] = Integer.valueOf(i6);
                pieVar40.u(M016, String.format("%d", objArr8), false, 2131232064, true);
            } else {
                z3 = z2;
                i = 0;
                if (this.N0 && !qe2.Y(this.B0)) {
                    this.Y.o(2131232190, fj6.M0(2131752214, "ChannelSubscribers"), true);
                    pie pieVar41 = this.c0;
                    String M017 = fj6.M0(2131752389, null);
                    pie pieVar42 = this.d0;
                    if (pieVar42 != null && pieVar42.getVisibility() == 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    pieVar41.o(2131232105, M017, z6);
                } else {
                    pie pieVar43 = this.Y;
                    String M018 = fj6.M0(2131752308, "ChannelMembers");
                    pie pieVar44 = this.d0;
                    if (pieVar44 != null && pieVar44.getVisibility() == 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    pieVar43.o(2131232190, M018, z4);
                    boolean z23 = this.B0.gigagroup;
                    pie pieVar45 = this.c0;
                    if (z23) {
                        String M019 = fj6.M0(2131752389, null);
                        pie pieVar46 = this.d0;
                        if (pieVar46 != null && pieVar46.getVisibility() == 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        pieVar45.o(2131232105, M019, z5);
                    } else {
                        pieVar45.o(2131232291, fj6.M0(2131752262, null), true);
                    }
                }
                this.b0.o(2131232064, fj6.M0(2131752454, "ChannelAdministrators"), true);
            }
            pie pieVar47 = this.T;
            if (qe2.w(1, this.B0)) {
                i2 = i;
            } else {
                i2 = 8;
            }
            pieVar47.setVisibility(i2);
            F0(z3);
            if (this.C0 != null && qe2.y(3, this.B0) && (!t0 || !this.B0.creator)) {
                int i22 = this.C0.invitesCount;
                pie pieVar48 = this.a0;
                if (i22 > 0) {
                    pieVar48.u(fj6.M0(2131748782, "InviteLinks"), Integer.toString(this.C0.invitesCount), false, 2131232219, true);
                } else {
                    pieVar48.u(fj6.M0(2131748782, "InviteLinks"), "1", false, 2131232219, true);
                }
            } else {
                this.a0.setVisibility(8);
            }
        }
        if (this.P != null) {
            G0(null);
        }
    }

    public final void D0(boolean z) {
        an3 an3Var;
        ul3 ul3Var;
        if (getParentLayout() != null) {
            List fragmentStack = getParentLayout().getFragmentStack();
            int i = 0;
            while (i < fragmentStack.size()) {
                if (fragmentStack.get(i) instanceof yv1) {
                    yv1 yv1Var = (yv1) fragmentStack.get(i);
                    if (yv1Var.getArguments().getLong("chat_id") == this.A0) {
                        ((ActionBarLayout) getParentLayout()).c0(yv1Var, false);
                        yv1Var.clearViews();
                        if (((ActionBarLayout) getParentLayout()).b(i, yv1Var)) {
                            ex7.e().j(yv1Var.pa);
                        }
                        if (z && !this.L0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", this.A0);
                            ((ActionBarLayout) getParentLayout()).b(i, new xxe(bundle));
                            i++;
                        }
                    }
                } else if (z && this.L0 && (fragmentStack.get(i) instanceof xxe)) {
                    xxe xxeVar = (xxe) fragmentStack.get(i);
                    if (xxeVar.e() != null && xxeVar.e().id == this.A0) {
                        ((ActionBarLayout) getParentLayout()).c0(xxeVar, false);
                        i--;
                    }
                } else if (z && this.L0 && (fragmentStack.get(i) instanceof an3) && (an3Var = (an3) fragmentStack.get(i)) != null && (ul3Var = an3Var.K3) != null && ul3Var.c()) {
                    an3Var.K3.a();
                }
                i++;
            }
        }
    }

    public final void E0() {
        if (this.p0 == null) {
            return;
        }
        if (this.H0.usernames.size() > 1) {
            ArrayList<a4d> arrayList = this.H0.usernames;
            int size = arrayList.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                a4d a4dVar = arrayList.get(i2);
                i2++;
                if (a4dVar.active) {
                    i++;
                }
            }
            this.p0.u(fj6.M0(2131752947, null), fj6.a0(null, null, 2131752946, Integer.valueOf(i), Integer.valueOf(this.H0.usernames.size())), false, 2131232219, true);
            return;
        }
        this.p0.u(fj6.M0(2131752948, null), "t.me/" + this.H0.username, false, 2131232219, true);
    }

    public final void F0(boolean z) {
        String str;
        String str2;
        dxb P0 = getMessagesController().P0(this.A0);
        boolean V = qe2.V(this.B0);
        yyb yybVar = this.P0;
        if (yybVar != null && !(yybVar instanceof azb)) {
            if (yybVar instanceof bzb) {
                bzb bzbVar = (bzb) yybVar;
                int i = 0;
                for (int i2 = 0; i2 < bzbVar.reactions.size(); i2++) {
                    TLRPC.Reaction reaction = bzbVar.reactions.get(i2);
                    if (reaction instanceof TLRPC.TL_reactionEmoji) {
                        lsb lsbVar = (lsb) getMediaDataController().r.get(((TLRPC.TL_reactionEmoji) reaction).emoticon);
                        if (lsbVar != null) {
                            if (lsbVar.inactive) {
                            }
                            i++;
                        }
                    } else {
                        if (!(reaction instanceof TLRPC.TL_reactionCustomEmoji)) {
                        }
                        i++;
                    }
                }
                if (V) {
                    if (P0 != null && P0.paid_reactions_available) {
                        i++;
                    }
                    if (i == 0) {
                        str2 = fj6.M0(2131745910, null);
                    } else {
                        str2 = String.valueOf(i);
                    }
                } else {
                    int min = Math.min(getMediaDataController().n.size(), i);
                    if (min == 0) {
                        str2 = fj6.M0(2131745910, null);
                    } else {
                        str2 = fj6.a0(null, null, 2131745915, Integer.valueOf(min), Integer.valueOf(getMediaDataController().n.size()));
                    }
                }
            } else {
                str2 = fj6.M0(2131745917, null);
            }
        } else {
            String M0 = fj6.M0(2131745910, null);
            if (P0 != null && P0.paid_reactions_available) {
                str2 = "1";
            } else {
                str = M0;
                this.T.u(fj6.M0(2131745918, null), str, z, 2131232339, true);
            }
        }
        str = str2;
        this.T.u(fj6.M0(2131745918, null), str, z, 2131232339, true);
    }

    public final void G0(Long l) {
        boolean z;
        bxb bxbVar = this.B0;
        if (bxbVar != null && this.P != null) {
            long j = 0;
            if (l != null) {
                if (l.longValue() >= 0) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = bxbVar.broadcast_messages_allowed;
            }
            if (z) {
                bxb O0 = getMessagesController().O0(Long.valueOf(this.B0.linked_monoforum_id));
                if (l != null) {
                    j = l.longValue();
                } else if (O0 != null) {
                    j = O0.send_paid_messages_stars;
                }
                this.P.u(fj6.M0(2131746627, null), l9b.j1(false, fj6.a0(null, null, 2131746601, Long.valueOf(j)), 0.66f, null), false, 2131232231, true);
                return;
            }
            this.P.u(fj6.M0(2131746627, null), fj6.M0(2131746617, null), false, 2131232231, true);
        }
    }

    @Override
    public final void N(float f) {
        RadialProgressView radialProgressView = this.n;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(f);
    }

    @Override
    public final void W(boolean z, boolean z2) {
        RadialProgressView radialProgressView = this.n;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(0.0f);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(yle.g6));
        hashSet.add(Integer.valueOf(yle.qj));
        hashSet.add(Integer.valueOf(yle.pj));
        hashSet.add(Integer.valueOf(yle.oj));
        hashSet.add(Integer.valueOf(yle.O7));
        hashSet.add(Integer.valueOf(yle.N7));
        hashSet.add(Integer.valueOf(yle.M7));
        hashSet.add(Integer.valueOf(yle.L7));
        hashSet.add(Integer.valueOf(yle.K7));
        hashSet.add(Integer.valueOf(yle.J7));
        hashSet.add(Integer.valueOf(yle.I7));
        hashSet.add(Integer.valueOf(yle.D7));
        hashSet.add(Integer.valueOf(yle.v6));
        hashSet.add(Integer.valueOf(yle.V6));
        hashSet.add(Integer.valueOf(yle.t6));
        hashSet.add(Integer.valueOf(yle.n8));
        hashSet.add(Integer.valueOf(yle.u8));
        hashSet.add(Integer.valueOf(yle.p8));
    }

    @Override
    public final android.view.View createView(android.content.Context r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bb2.createView(android.content.Context):android.view.View");
    }

    @Override
    public final boolean d() {
        return true;
    }

    @Override
    public final void didReceivedNotification(int r13, int r14, java.lang.Object... r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bb2.didReceivedNotification(int, int, java.lang.Object[]):void");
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
    public final gn8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return this.w.getText().toString();
    }

    @Override
    public final m8a getScrollViewForSimpleGlass() {
        return this.y;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        ya2 ya2Var = this.g0;
        int i = yle.c6;
        arrayList.add(new cne(ya2Var, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i));
        arrayList.add(new cne(this.g0, 4, new Class[]{pie.class}, new String[]{"textView"}, (Drawable[]) null, (bne) null, yle.o6));
        arrayList.add(new cne(this.g0, 0, new Class[]{pie.class}, new String[]{"imageView"}, (Drawable[]) null, (bne) null, yle.p6));
        arrayList.add(new cne(this.Y, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i));
        arrayList.add(new cne(this.b0, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i));
        arrayList.add(new cne(this.a0, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i));
        pie pieVar = this.Z;
        if (pieVar != null) {
            arrayList.add(new cne(pieVar, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i));
        }
        arrayList.add(new cne(this.c0, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i));
        arrayList.add(new cne(this.d0, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i));
        arrayList.add(new cne(this.M, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i));
        arrayList.add(new cne(this.S, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i));
        arrayList.add(new cne(this.L, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i));
        arrayList.add(new cne(this.w, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.e6));
        arrayList.add(new cne(this.w, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.f6));
        LinearLayout linearLayout = this.H;
        int i2 = yle.X5;
        arrayList.add(new cne(linearLayout, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i2));
        arrayList.add(new cne(this.J, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i2));
        arrayList.add(new cne(this.h0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i2));
        arrayList.add(new cne((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i2));
        arrayList.add(new cne(this.W, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i2));
        arrayList.add(new cne(this.i0, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i));
        arrayList.add(new cne(this.i0, 4, new Class[]{nke.class}, new String[]{"textView"}, (Drawable[]) null, (bne) null, yle.j7));
        arrayList.add(new cne((View) null, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i));
        arrayList.add(new cne(this.T, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i));
        pie pieVar2 = this.P;
        if (pieVar2 != null) {
            arrayList.add(new cne(pieVar2, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i));
        }
        pie pieVar3 = this.f0;
        if (pieVar3 != null) {
            arrayList.add(new cne(pieVar3, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i));
        }
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final boolean k0(boolean z) {
        ay3 ay3Var;
        EditTextBoldCursor editTextBoldCursor;
        String str;
        EditTextBoldCursor editTextBoldCursor2;
        String str2;
        String str3 = "";
        if (this.G0 != 0) {
            l2d l2dVar = this.I0;
            if (l2dVar != null && (str2 = l2dVar.about) != null) {
                str3 = str2;
            }
            ay3 ay3Var2 = this.w;
            if ((ay3Var2 != null && !this.H0.first_name.equals(ay3Var2.getText().toString())) || ((editTextBoldCursor2 = this.I) != null && !str3.equals(editTextBoldCursor2.getText().toString()))) {
                if (z) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = fj6.M0(2131743141, null);
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.V = M0;
                    zeVar.X = fj6.M0(2131752926, null);
                    alertDialog$Builder.j(fj6.M0(2131754169, null), new ta2(this, (byte) 0));
                    alertDialog$Builder.g(fj6.M0(2131747112, null), new ta2(this, (byte) 1));
                    showDialog(zeVar);
                    return false;
                }
                return false;
            }
            return true;
        }
        dxb dxbVar = this.C0;
        if (dxbVar != null && (str = dxbVar.about) != null) {
            str3 = str;
        }
        if ((dxbVar != null && qe2.T(this.B0) && this.C0.hidden_prehistory != this.O0) || (((ay3Var = this.w) != null && !this.B0.title.equals(ay3Var.getText().toString())) || (((editTextBoldCursor = this.I) != null && !str3.equals(editTextBoldCursor.getText().toString())) || this.J0 != this.B0.forum))) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                String M02 = fj6.M0(2131743141, "UserRestrictionsApplyChanges");
                ze zeVar2 = alertDialog$Builder2.a;
                zeVar2.V = M02;
                if (this.N0) {
                    zeVar2.X = fj6.M0(2131752230, "ChannelSettingsChangedAlert");
                } else {
                    zeVar2.X = fj6.M0(2131749043, "GroupSettingsChangedAlert");
                }
                alertDialog$Builder2.j(fj6.M0(2131754169, "ApplyTheme"), new ta2(this, (byte) 2));
                alertDialog$Builder2.g(fj6.M0(2131747112, "PassportDiscard"), new ta2(this, (byte) 3));
                showDialog(zeVar2);
            }
            return false;
        }
        return true;
    }

    public final void l0() {
        String str;
        if (this.j0 == null) {
            return;
        }
        ArrayList arrayList = (ArrayList) getMessagesController().M2.f(-this.A0);
        if (arrayList != null && !arrayList.isEmpty()) {
            dc7 dc7Var = (dc7) h50.g(1, arrayList);
            if (!TextUtils.isEmpty(dc7Var.z)) {
                str = dc7Var.z.toString();
            } else if (!TextUtils.isEmpty(dc7Var.v)) {
                str = dc7Var.v.toString();
            } else {
                str = "";
            }
        } else {
            str = null;
        }
        dxb dxbVar = this.C0;
        if (dxbVar != null && !dxbVar.has_welcome_messages && str == null) {
            str = fj6.M0(2131742203, null);
        }
        this.j0.u(fj6.M0(2131742209, null), str, false, 2131231939, true);
    }

    public final void n0() {
        kj1 kj1Var = new kj1(-this.B0.id);
        kj1Var.p0 = this;
        presentFragment(kj1Var);
        mk7.w1(this.currentAccount).d4.edit().putInt("boostingappearance", mk7.w1(this.currentAccount).d4.getInt("boostingappearance", 0) + 1).apply();
    }

    public final void o0(ze zeVar, ujd ujdVar, long j, ki1 ki1Var) {
        zeVar.dismiss();
        if (getParentActivity() == null) {
            return;
        }
        kb6 kb6Var = new kb6(35, this.currentAccount, getResourceProvider(), getParentActivity(), this);
        kb6Var.n1(ki1Var);
        kb6Var.m1(ujdVar, true);
        kb6Var.o1(j);
        bxb O0 = getMessagesController().O0(Long.valueOf(-j));
        if (O0 != null) {
            kb6Var.K2 = new bz1(this, O0, (byte) 25);
        }
        showDialog(kb6Var);
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        this.s.h(i, i2, intent);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        ay3 ay3Var = this.w;
        if (ay3Var != null && ay3Var.e) {
            if (z) {
                ay3Var.m(true);
                return false;
            }
            return false;
        }
        return k0(z);
    }

    @Override
    public final void onBecomeFullyHidden() {
        UndoView undoView = this.c;
        if (undoView != null) {
            undoView.d(0, true);
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bb2.onFragmentCreate():boolean");
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        qu5 qu5Var = this.s;
        if (qu5Var != null) {
            qu5Var.c();
        }
        if (this.B0 != null) {
            getNotificationCenter().n(this, ex7.V);
            getNotificationCenter().n(this, ex7.A5);
            getNotificationCenter().n(this, ex7.g5);
            getNotificationCenter().n(this, ex7.S3);
        } else {
            getNotificationCenter().n(this, ex7.G0);
            if (this.H0.bot) {
                getNotificationCenter().n(this, ex7.I3);
            }
        }
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, ex7.A1);
        getNotificationCenter().n(this, ex7.d1);
        ay3 ay3Var = this.w;
        if (ay3Var != null) {
            ay3Var.q();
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
            ((cn) obj).n(null);
        }
        ay3 ay3Var = this.w;
        if (ay3Var != null) {
            ay3Var.u();
        }
        UndoView undoView = this.c;
        if (undoView != null) {
            undoView.d(0, true);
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
        ay3 ay3Var = this.w;
        if (ay3Var != null) {
            ay3Var.v();
            this.w.getEditText().requestFocus();
        }
        B0();
        nm.a3(getParentActivity(), this.classGuid);
        C0(true, true);
        this.s.k();
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            EditTextBoldCursor editTextBoldCursor = this.I;
            if (editTextBoldCursor != null) {
                ane.l(editTextBoldCursor, 30, yle.A6, null);
            }
            od0 od0Var = this.e;
            if (od0Var != null) {
                od0Var.invalidate();
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void p(g6c g6cVar, g6c g6cVar2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        nm.h3(new lj1(this, photoSize2, g6cVar, g6cVar2, videoSize, photoSize, d, str));
    }

    public final void p0(FrameLayout frameLayout, View view) {
        SpannableStringBuilder X2;
        if (!this.K0) {
            dxb dxbVar = this.C0;
            if (dxbVar != null && dxbVar.linked_chat_id != 0) {
                X2 = nm.X2(fj6.M0(2131752205, "ChannelTopicsDiscussionForbidden"));
            } else {
                X2 = nm.X2(fj6.G(getMessagesController().r4.G1.f(), "ChannelTopicsForbidden", new Object[0]));
            }
            v41.b0(this).Q(2131624307, 36, X2).j();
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
        mq0 mq0Var = new mq0(this, view, (byte) 1);
        eVar.c = z;
        eVar.d = z2;
        eVar.e = z3;
        eVar.h = mq0Var;
        presentFragment((e) eVar);
    }

    public final void q0() {
        int i = this.currentAccount;
        TL_bots.BotVerifierSettings botVerifierSettings = this.I0.bot_info.verifier_settings;
        e T = LaunchActivity.T();
        if (T == null) {
            return;
        }
        Bundle k = sh4.k(16, "onlySelect", "dialogsType", true);
        k.putBoolean("resetDelegate", false);
        an3 an3Var = new an3(k);
        an3Var.setCurrentAccount(i);
        an3Var.H2 = new xg(an3Var, i, this.G0, botVerifierSettings);
        T.presentFragment(an3Var);
    }

    public final void r0(long j, long j2) {
        mk7.w1(this.currentAccount).b3(j, j2, true, false, new ga2(this, (byte) 1));
    }

    @Override
    public final void restoreSelfArgs(Bundle bundle) {
        qu5 qu5Var = this.s;
        if (qu5Var != null) {
            qu5Var.f = bundle.getString("path");
        }
    }

    public final void s0() {
        this.T0 = true;
        ex7 f = ex7.f(this.currentAccount);
        int i = mk7.A5;
        f.k(2, 2);
    }

    @Override
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        qu5 qu5Var = this.s;
        if (qu5Var != null && (str = qu5Var.f) != null) {
            bundle.putString("path", str);
        }
        ay3 ay3Var = this.w;
        if (ay3Var != null) {
            String obj = ay3Var.getText().toString();
            if (obj.length() != 0) {
                bundle.putString("nameTextView", obj);
            }
        }
    }

    public final void t0() {
        this.z0 = null;
        long j = this.G0;
        if (j == 0) {
            mk7.w1(this.currentAccount).z(this.A0, null, null, null, null, 0.0d, null, null, null, null);
        } else {
            ?? tLMethod = new TLMethod();
            tLMethod.bot = getMessagesController().s1(j);
            tLMethod.id = new w8c((byte) 1);
            getConnectionsManager().sendRequest(tLMethod, new sa2(this, (byte) 2));
        }
        A0(false, true);
        od0 od0Var = this.e;
        Object obj = this.H0;
        if (obj == null) {
            obj = this.B0;
        }
        od0Var.m(null, null, this.r, obj);
        this.W0.I(0);
        this.g0.e.d();
    }

    public final void u0() {
        ?? tLMethod = new TLMethod();
        tLMethod.peer = getMessagesController().n1(-this.A0);
        tLMethod.admin_id = getMessagesController().u1(getUserConfig().f());
        tLMethod.limit = 0;
        getConnectionsManager().sendRequest(tLMethod, new sa2(this, (byte) 0));
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0() {
        boolean z;
        if (this.z0 != null) {
            z = true;
        } else {
            z = false;
        }
        this.s.n(z, new ua2(this, (byte) 0), new n1(this, (byte) 18), 0);
        this.W0.I(0);
        this.W0.L(43);
        this.g0.e.d();
    }

    public final void w0() {
        ay3 ay3Var;
        boolean z;
        boolean z2;
        String str;
        String str2;
        if (!this.S0 && (ay3Var = this.w) != null) {
            if (ay3Var.a.length() == 0) {
                Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
                if (vibrator != null) {
                    vibrator.vibrate(200L);
                }
                nm.E3(this.w);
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
                l2d l2dVar = this.I0;
                if (l2dVar != null && (str2 = l2dVar.about) != null) {
                    str3 = str2;
                }
                EditTextBoldCursor editTextBoldCursor = this.I;
                if (editTextBoldCursor != null && !str3.equals(editTextBoldCursor.getText().toString())) {
                    tLMethod.about = this.I.getText().toString();
                }
                this.b = new ze(3, null, getParentActivity());
                this.b.setOnCancelListener(new xu0(this, getConnectionsManager().sendRequest(tLMethod, new wm(this, tLMethod, (byte) 20)), (byte) 4));
                this.b.show();
            } else if (!qe2.T(this.B0) && (!this.O0 || this.J0)) {
                getMessagesController().R(getParentActivity(), this.A0, this, new ta2(this, (byte) 6), null);
            } else {
                if (this.C0 != null && qe2.T(this.B0)) {
                    dxb dxbVar = this.C0;
                    boolean z4 = dxbVar.hidden_prehistory;
                    boolean z5 = this.O0;
                    if (z4 != z5) {
                        dxbVar.hidden_prehistory = z5;
                        getMessagesController().u5(this.A0, this.O0);
                    }
                }
                if (this.s.g()) {
                    this.R0 = true;
                    ze zeVar = new ze(3, null, getParentActivity());
                    this.b = zeVar;
                    zeVar.setOnCancelListener(new vt0(this, (byte) 6));
                    this.b.show();
                    return;
                }
                if (!this.B0.title.equals(this.w.getText().toString())) {
                    getMessagesController().A(this.A0, this.w.getText().toString(), null);
                }
                dxb dxbVar2 = this.C0;
                if (dxbVar2 != null && (str = dxbVar2.about) != null) {
                    str3 = str;
                }
                EditTextBoldCursor editTextBoldCursor2 = this.I;
                if (editTextBoldCursor2 != null && !str3.equals(editTextBoldCursor2.getText().toString())) {
                    mk7 messagesController = getMessagesController();
                    long j = this.A0;
                    String obj = this.I.getText().toString();
                    dxb dxbVar3 = this.C0;
                    messagesController.getClass();
                    ?? tLMethod2 = new TLMethod();
                    tLMethod2.peer = messagesController.n1(-j);
                    tLMethod2.about = obj;
                    messagesController.getConnectionsManager().sendRequest(tLMethod2, new oe5(messagesController, dxbVar3, obj, (byte) 23), 64);
                }
                boolean z6 = this.J0;
                bxb bxbVar = this.B0;
                boolean z7 = bxbVar.forum;
                if (z6 != z7 || this.L0 != bxbVar.forum_tabs || this.M0 != bxbVar.forum_sidebar) {
                    if (this.L0 != bxbVar.forum_tabs) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (this.M0 != bxbVar.forum_sidebar) {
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
                            if ((fragmentStack.get(i) instanceof yv1) && ((yv1) fragmentStack.get(i)).getArguments().getLong("chat_id") == this.A0) {
                                ((ActionBarLayout) getParentLayout()).a0(i);
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", this.A0);
                                lr5 parentLayout = getParentLayout();
                                HashSet hashSet = xxe.v1;
                                ((ActionBarLayout) parentLayout).b(i, xxe.N0(getMessagesController(), getMessagesStorage(), bundle));
                            }
                        }
                    }
                    if (z || z2) {
                        D0(z);
                    }
                }
                finishFragment();
            }
        }
    }

    public final void x0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bb2.x0():void");
    }

    public final void y0(dxb dxbVar) {
        boolean z;
        cn cnVar;
        this.C0 = dxbVar;
        if (dxbVar != null) {
            bxb bxbVar = this.B0;
            if (bxbVar == null) {
                bxbVar = getMessagesController().O0(Long.valueOf(this.A0));
                this.B0 = bxbVar;
            }
            if (qe2.T(bxbVar) && !this.C0.hidden_prehistory) {
                z = false;
            } else {
                z = true;
            }
            this.O0 = z;
            this.P0 = this.C0.available_reactions;
            this.U0.clear();
            ArrayList arrayList = this.U0;
            bxb bxbVar2 = this.B0;
            dxb dxbVar2 = this.C0;
            ArrayList arrayList2 = new ArrayList();
            if (dxbVar2 != null && qe2.V(bxbVar2)) {
                yyb yybVar = dxbVar2.available_reactions;
                if (yybVar instanceof bzb) {
                    ArrayList<TLRPC.Reaction> arrayList3 = ((bzb) yybVar).reactions;
                    int size = arrayList3.size();
                    int i = 0;
                    while (i < size) {
                        TLRPC.Reaction reaction = arrayList3.get(i);
                        i++;
                        TLRPC.Reaction reaction2 = reaction;
                        if (reaction2 instanceof TLRPC.TL_reactionEmoji) {
                            lsb lsbVar = (lsb) zz6.e0(t9f.w0).r.get(((TLRPC.TL_reactionEmoji) reaction2).emoticon);
                            if (lsbVar != null) {
                                cnVar = cn.l(t9f.w0, cn.f(), lsbVar.activate_animation);
                            }
                        } else if (reaction2 instanceof TLRPC.TL_reactionCustomEmoji) {
                            cnVar = cn.m(t9f.w0, ((TLRPC.TL_reactionCustomEmoji) reaction2).document_id, null, cn.f());
                        } else {
                            cnVar = null;
                        }
                        if (cnVar != null) {
                            arrayList2.add(cnVar);
                            cnVar.a(null);
                        }
                    }
                } else if (yybVar instanceof zyb) {
                    ArrayList arrayList4 = zz6.e0(t9f.w0).n;
                    int size2 = arrayList4.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj = arrayList4.get(i2);
                        i2++;
                        lsb lsbVar2 = (lsb) obj;
                        if (lsbVar2 != null) {
                            cn l = cn.l(t9f.w0, cn.f(), lsbVar2.activate_animation);
                            arrayList2.add(l);
                            l.a(null);
                        }
                    }
                }
            }
            arrayList.addAll(arrayList2);
            if (this.e0 != null && getMessagesController().r4.U2.f && qe2.V(this.B0)) {
                this.e0.setVisibility(0);
            }
        }
        l0();
    }

    public final void z0(l2d l2dVar) {
        wsb wsbVar;
        int i;
        wsb wsbVar2;
        boolean z;
        ctc ctcVar;
        String format;
        k2d b2;
        this.I0 = l2dVar;
        if (l2dVar != null) {
            if (this.H0 == null) {
                long j = this.G0;
                if (j == 0) {
                    b2 = null;
                } else {
                    b2 = getMessagesController().b2(Long.valueOf(j));
                }
                this.H0 = b2;
            }
            pie pieVar = this.s0;
            int i2 = 0;
            if (pieVar != null) {
                if (this.I0 == null) {
                    z = true;
                } else {
                    z = false;
                }
                pieVar.h(45, z, true);
                l2d l2dVar2 = this.I0;
                if (l2dVar2 != null) {
                    pie pieVar2 = this.s0;
                    if (l2dVar2.starref_program == null) {
                        format = fj6.M0(2131754330, null);
                    } else {
                        format = String.format(Locale.US, "%.1f%%", Float.valueOf(ctcVar.commission_permille / 10.0f));
                    }
                    pieVar2.w(format, false);
                }
            }
            pie pieVar3 = this.y0;
            if (pieVar3 != null) {
                l2d l2dVar3 = this.I0;
                if (l2dVar3 != null && (wsbVar2 = l2dVar3.bot_info) != null && wsbVar2.verifier_settings != null) {
                    i = 0;
                } else {
                    i = 8;
                }
                pieVar3.setVisibility(i);
            }
            fje fjeVar = this.x0;
            if (fjeVar != null) {
                l2d l2dVar4 = this.I0;
                if (l2dVar4 == null || (wsbVar = l2dVar4.bot_info) == null || wsbVar.verifier_settings == null) {
                    i2 = 8;
                }
                fjeVar.setVisibility(i2);
            }
        }
    }

    @Override
    public final void c0() {
    }
}
