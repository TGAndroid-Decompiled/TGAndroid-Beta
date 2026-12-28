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
public class ab2 extends e implements nu5, uv7 {
    public long A0;
    public tub B0;
    public vub C0;
    public TLRPC.TL_chatAdminRights D0;
    public TLRPC.TL_chatBannedRights E0;
    public TLRPC.TL_chatBannedRights F0;
    public final long G0;
    public LinearLayout H;
    public qzc H0;
    public EditTextBoldCursor I;
    public rzc I0;
    public LinearLayout J;
    public boolean J0;
    public yka K;
    public boolean K0;
    public tfe L;
    public boolean L0;
    public tfe M;
    public boolean M0;
    public tfe N;
    public boolean N0;
    public tfe O;
    public boolean O0;
    public tfe P;
    public qwb P0;
    public wb8 Q;
    public ahd Q0;
    public tfe R;
    public boolean R0;
    public tfe S;
    public boolean S0;
    public tfe T;
    public boolean T0;
    public jge U;
    public final ArrayList U0;
    public tfe V;
    public final wa2 V0;
    public LinearLayout W;
    public pa9 W0;
    public LinearLayout X;
    public ValueAnimator X0;
    public tfe Y;
    public tfe Z;
    public pta a;
    public tfe a0;
    public ze b;
    public tfe b0;
    public UndoView c;
    public tfe c0;
    public LinearLayout d;
    public tfe d0;
    public od0 e;
    public tfe e0;
    public t91 f;
    public tfe f0;
    public xa2 g0;
    public AnimatorSet h;
    public FrameLayout h0;
    public rhe i0;
    public tfe j0;
    public tfe k0;
    public vp2 l0;
    public jge m0;
    public RadialProgressView n;
    public tfe n0;
    public jge o0;
    public tfe p0;
    public tfe q0;
    public final sd0 r;
    public tfe r0;
    public final ou5 s;
    public tfe s0;
    public tfe t0;
    public tfe u0;
    public tfe v0;
    public zx3 w;
    public jge w0;
    public t1 x;
    public jge x0;
    public q6a y;
    public tfe y0;
    public TLRPC.FileLocation z0;

    public ab2(Bundle bundle) {
        super(bundle);
        int i;
        this.U0 = new ArrayList();
        this.V0 = new wa2(this);
        this.r = new sd0((wie) null);
        this.A0 = bundle.getLong("chat_id", 0L);
        this.G0 = bundle.getLong("user_id", 0L);
        if (this.A0 != 0) {
            tub O0 = getMessagesController().O0(Long.valueOf(this.A0));
            if (O0 != null && pe2.V(O0)) {
                i = 1;
            } else {
                i = 2;
            }
            this.s = new ou5(i, true, true);
            return;
        }
        this.s = new ou5(0, false, false);
    }

    public static mta h0(ab2 ab2Var) {
        return ab2Var.simpleActionBar;
    }

    public static mta i0(ab2 ab2Var) {
        return ab2Var.simpleActionBar;
    }

    public static SpannableStringBuilder j0(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.append((CharSequence) "  d");
        fk4 fk4Var = new fk4(10);
        fk4Var.a.setTypeface(nm.r1("fonts/num.otf"));
        fk4Var.f = aje.v0(null, aje.uk, false);
        fk4Var.n = false;
        spannableStringBuilder.setSpan(fk4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        return spannableStringBuilder;
    }

    public static String m0(qzc qzcVar) {
        String str = qzcVar.username;
        if (str != null) {
            return str;
        }
        ArrayList<g1d> arrayList = qzcVar.usernames;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            g1d g1dVar = arrayList.get(i);
            i++;
            g1d g1dVar2 = g1dVar;
            if (g1dVar2.active) {
                return g1dVar2.username;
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
        tfe tfeVar;
        tfe tfeVar2;
        boolean z;
        nc8 nc8Var;
        int u0;
        boolean o;
        int i;
        ArrayList<Integer> arrayList;
        int i2;
        int i3;
        wb8 wb8Var = this.Q;
        if (wb8Var != null) {
            tub tubVar = this.B0;
            tfe tfeVar3 = this.S;
            if ((tfeVar3 != null && tfeVar3.getVisibility() == 0) || (((tfeVar = this.V) != null && tfeVar.getVisibility() == 0) || ((pe2.n0(this.B0) && pe2.N(this.B0)) || ((tfeVar2 = this.R) != null && tfeVar2.getVisibility() == 0)))) {
                z = true;
            } else {
                z = false;
            }
            Paint paint = wb8Var.n;
            int i4 = wb8Var.a;
            wie wieVar = wb8Var.d;
            if (tubVar != null) {
                wb8Var.w = z;
                xi7 xi7Var = null;
                wb8Var.r = new qfe(nz3.m(tubVar.title, aje.i2.getFontMetricsInt(), false, null, 0), 13.0f, nm.o());
                nc8 nc8Var2 = wb8Var.x;
                if (nc8Var2 != null) {
                    nc8Var2.e(null);
                }
                TLRPC.EmojiStatus emojiStatus = tubVar.emoji_status;
                if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
                    int i5 = nc8.j;
                    int i6 = tL_emojiStatusCollectible.center_color | (-16777216);
                    nc8Var = new nc8(i6, i6, i6, tL_emojiStatusCollectible.document_id);
                    wb8Var.x = nc8Var;
                } else {
                    if (pe2.I(tubVar) >= 0) {
                        nc8 c = nc8.c(i4, pe2.I(tubVar));
                        c.a = nm.M(11.0f);
                        c.d();
                        nc8Var = c;
                    } else {
                        nc8Var = null;
                    }
                    wb8Var.x = nc8Var;
                }
                if (nc8Var != null) {
                    nc8Var.e(wb8Var);
                }
                TLRPC.PeerColor peerColor = tubVar.color;
                if (peerColor instanceof TLRPC.TL_peerColorCollectible) {
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible = (TLRPC.TL_peerColorCollectible) peerColor;
                    if (wieVar != null) {
                        o = wieVar.a();
                    } else {
                        o = aje.I.o();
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
                    wb8Var.r.m(i);
                    paint.setColor(aje.q1(0.1f, i));
                    nc8 nc8Var3 = new nc8(intValue, i2, i3, tL_peerColorCollectible.gift_emoji_id);
                    nc8Var3.a = nm.M(11.0f);
                    nc8Var3.d();
                    wb8Var.y = nc8Var3;
                    nc8Var3.e(wb8Var);
                    return;
                }
                int F = pe2.F(tubVar);
                if (F < 7) {
                    int i7 = aje.l8[F];
                    wb8Var.s = i7;
                    u0 = aje.u0(i7, wieVar);
                } else {
                    l01 l01Var = gj7.w1(b6f.w0).K3;
                    if (l01Var != null) {
                        xi7Var = l01Var.g(F);
                    }
                    if (xi7Var != null) {
                        wb8Var.s = -1;
                        u0 = xi7Var.f();
                    } else {
                        int i8 = aje.l8[0];
                        wb8Var.s = i8;
                        u0 = aje.u0(i8, wieVar);
                    }
                }
                wb8Var.r.m(u0);
                paint.setColor(aje.q1(0.1f, u0));
                nc8 a = nc8.a(i4, F);
                a.a = nm.M(11.0f);
                a.d();
                wb8Var.y = a;
                a.e(wb8Var);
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
        tfe tfeVar;
        vub vubVar;
        String str2;
        int i10;
        String M0;
        tfe tfeVar2;
        tfe tfeVar3;
        boolean z13;
        tfe tfeVar4;
        tfe tfeVar5;
        boolean z14;
        String str3;
        int i11;
        String format;
        tfe tfeVar6;
        tfe tfeVar7;
        boolean z15;
        boolean z16;
        boolean z17;
        int i12;
        int i13;
        tfe tfeVar8;
        tfe tfeVar9;
        tfe tfeVar10;
        tub O0;
        if (z && (O0 = getMessagesController().O0(Long.valueOf(this.A0))) != null) {
            this.B0 = O0;
        }
        boolean t0 = pe2.t0(this.B0);
        jge jgeVar = this.U;
        if (jgeVar != null) {
            if (this.M == null && this.N == null && (((tfeVar8 = this.O) == null || tfeVar8.getVisibility() != 0) && (((tfeVar9 = this.S) == null || tfeVar9.getVisibility() != 0) && ((tfeVar10 = this.L) == null || tfeVar10.getVisibility() != 0)))) {
                i13 = 8;
            } else {
                i13 = 0;
            }
            jgeVar.setVisibility(i13);
        }
        tfe tfeVar11 = this.d0;
        if (tfeVar11 != null) {
            if (pe2.T(this.B0)) {
                i12 = 0;
            } else {
                i12 = 8;
            }
            tfeVar11.setVisibility(i12);
        }
        tfe tfeVar12 = this.O;
        if (tfeVar12 != null) {
            vub vubVar2 = this.C0;
            if (vubVar2 != null && (this.N0 || vubVar2.linked_chat_id != 0)) {
                tfeVar12.setVisibility(0);
                if (this.C0.linked_chat_id == 0) {
                    this.O.u(ki6.M0(2131751312, "Discussion"), ki6.M0(2131751304, "DiscussionInfoShort"), false, 2131232127, true);
                } else {
                    tub O02 = getMessagesController().O0(Long.valueOf(this.C0.linked_chat_id));
                    if (O02 == null) {
                        this.O.setVisibility(8);
                    } else if (this.N0) {
                        String K = pe2.K(O02, false);
                        boolean isEmpty = TextUtils.isEmpty(K);
                        tfe tfeVar13 = this.O;
                        if (isEmpty) {
                            tfeVar13.u(ki6.M0(2131751312, "Discussion"), O02.title, false, 2131232127, true);
                        } else {
                            tfeVar13.u(ki6.M0(2131751312, "Discussion"), h50.i("@", K), false, 2131232127, true);
                        }
                    } else {
                        String K2 = pe2.K(O02, false);
                        boolean isEmpty2 = TextUtils.isEmpty(K2);
                        tfe tfeVar14 = this.O;
                        if (isEmpty2) {
                            String M02 = ki6.M0(2131748522, "LinkedChannel");
                            String str4 = O02.title;
                            tfe tfeVar15 = this.V;
                            if (tfeVar15 != null && tfeVar15.getVisibility() == 0) {
                                z17 = true;
                            } else {
                                z17 = false;
                            }
                            tfeVar14.u(M02, str4, false, 2131232103, z17);
                        } else {
                            String M03 = ki6.M0(2131748522, "LinkedChannel");
                            String i14 = h50.i("@", K2);
                            tfe tfeVar16 = this.V;
                            if (tfeVar16 != null && tfeVar16.getVisibility() == 0) {
                                z16 = true;
                            } else {
                                z16 = false;
                            }
                            tfeVar14.u(M03, i14, false, 2131232103, z16);
                        }
                    }
                }
            } else {
                tfeVar12.setVisibility(8);
            }
        }
        tfe tfeVar17 = this.L;
        if (tfeVar17 != null) {
            vub vubVar3 = this.C0;
            if (vubVar3 != null && vubVar3.can_set_location) {
                tfeVar17.setVisibility(0);
                iub iubVar = this.C0.location;
                boolean z18 = iubVar instanceof jub;
                tfe tfeVar18 = this.L;
                if (z18) {
                    tfeVar18.q(ki6.M0(2131753914, "AttachLocation"), ((jub) iubVar).address, z2, true);
                } else {
                    tfeVar18.q(ki6.M0(2131753914, "AttachLocation"), "Unknown address", z2, true);
                }
            } else {
                tfeVar17.setVisibility(8);
            }
        }
        if (this.M != null) {
            vub vubVar4 = this.C0;
            if (vubVar4 != null && (vubVar4.location instanceof jub)) {
                if (!t0) {
                    format = ki6.M0(2131743378, "TypeLocationGroupEdit");
                } else {
                    format = String.format(h50.k(new StringBuilder("https://"), getMessagesController().S2, "/%s"), pe2.K(this.B0, false));
                }
                String str5 = format;
                tfe tfeVar19 = this.M;
                String M04 = ki6.M0(2131743379, "TypeLocationGroup");
                tfe tfeVar20 = this.S;
                if ((tfeVar20 != null && tfeVar20.getVisibility() == 0) || (((tfeVar6 = this.O) != null && tfeVar6.getVisibility() == 0) || ((tfeVar7 = this.V) != null && tfeVar7.getVisibility() == 0))) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                tfeVar19.u(M04, str5, false, 2131232103, z15);
            } else {
                boolean z19 = this.B0.noforwards;
                if (this.N0) {
                    if (!t0) {
                        if (z19) {
                            str3 = "TypePrivateRestrictedForwards";
                            i11 = 2131743370;
                        } else {
                            str3 = "TypePrivate";
                            i11 = 2131743373;
                        }
                    } else {
                        str3 = "TypePublic";
                        i11 = 2131743369;
                    }
                    M0 = ki6.M0(i11, str3);
                } else {
                    if (!t0) {
                        if (z19) {
                            str2 = "TypePrivateGroupRestrictedForwards";
                            i10 = 2131743371;
                        } else {
                            str2 = "TypePrivateGroup";
                            i10 = 2131743372;
                        }
                    } else {
                        str2 = "TypePublicGroup";
                        i10 = 2131743368;
                    }
                    M0 = ki6.M0(i10, str2);
                }
                String str6 = M0;
                boolean z20 = this.N0;
                tfe tfeVar21 = this.M;
                if (z20) {
                    String M05 = ki6.M0(2131752201, "ChannelType");
                    tfe tfeVar22 = this.S;
                    if ((tfeVar22 != null && tfeVar22.getVisibility() == 0) || (((tfeVar4 = this.O) != null && tfeVar4.getVisibility() == 0) || ((tfeVar5 = this.V) != null && tfeVar5.getVisibility() == 0))) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    tfeVar21.u(M05, str6, false, 2131232103, z14);
                } else {
                    String M06 = ki6.M0(2131749034, "GroupType");
                    tfe tfeVar23 = this.S;
                    if ((tfeVar23 != null && tfeVar23.getVisibility() == 0) || (((tfeVar2 = this.O) != null && tfeVar2.getVisibility() == 0) || ((tfeVar3 = this.V) != null && tfeVar3.getVisibility() == 0))) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    tfeVar21.u(M06, str6, false, 2131232190, z13);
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
            String M07 = ki6.M0(i8, str);
            tfe tfeVar24 = this.S;
            String M08 = ki6.M0(2131752153, "ChatHistoryShort");
            if (this.V != null) {
                z11 = true;
            } else {
                z11 = false;
            }
            tfeVar24.u(M08, M07, z2, 2131232127, z11);
            this.S.setEnabled(!this.J0);
            if (!this.J0 && !t0 && ((vubVar = this.C0) == null || (vubVar.linked_chat_id == 0 && !(vubVar.location instanceof jub)))) {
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
                        this.S.setTranslationY((-tfeVar.getHeight()) / 2.0f);
                    }
                    this.S.setVisibility(0);
                    for (int i17 = 0; i17 < arrayList.size(); i17++) {
                        ((View) arrayList.get(i17)).setTranslationY((1.0f - this.S.getAlpha()) * (-this.S.getHeight()));
                    }
                    tfe tfeVar25 = this.S;
                    if (z2) {
                        float alpha = tfeVar25.getAlpha();
                        if (z12) {
                            f3 = 1.0f;
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(alpha, f3);
                        this.X0 = ofFloat;
                        ofFloat.addUpdateListener(new rl(this, arrayList, (byte) 9));
                        this.X0.addListener(new yx(this, z12, arrayList, (byte) 2));
                        this.X0.setDuration(320L);
                        this.X0.setInterpolator(h63.h);
                        this.X0.start();
                    } else {
                        if (z12) {
                            f = 1.0f;
                        } else {
                            f = 0.0f;
                        }
                        tfeVar25.setAlpha(f);
                        tfe tfeVar26 = this.S;
                        float f5 = (-tfeVar26.getHeight()) / 2.0f;
                        if (z12) {
                            f2 = 0.0f;
                        } else {
                            f2 = 1.0f;
                        }
                        tfeVar26.setTranslationY(f5 * f2);
                        tfe tfeVar27 = this.S;
                        if (!z12) {
                            f4 = 0.0f;
                        }
                        tfeVar27.setScaleY((f4 * 0.8f) + 0.2f);
                        tfe tfeVar28 = this.S;
                        if (z12) {
                            i9 = 0;
                        } else {
                            i9 = 8;
                        }
                        tfeVar28.setVisibility(i9);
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
                tfe tfeVar29 = this.Z;
                if (tfeVar29 != null) {
                    if (tfeVar29.getParent() == null) {
                        i = 0;
                        this.W.addView(this.Z, this.W.indexOfChild(this.Y) + 1, nqh.o(-1, -2));
                    } else {
                        i = 0;
                    }
                    tfe tfeVar30 = this.Z;
                    if (this.C0.requests_pending > 0) {
                        i7 = i;
                    } else {
                        i7 = 8;
                    }
                    tfeVar30.setVisibility(i7);
                } else {
                    i = 0;
                }
                if (this.N0 && !pe2.Y(this.B0)) {
                    tfe tfeVar31 = this.Y;
                    String M09 = ki6.M0(2131752214, "ChannelSubscribers");
                    Object[] objArr = new Object[1];
                    objArr[i] = Integer.valueOf(this.C0.participants_count);
                    tfeVar31.u(M09, String.format("%d", objArr), false, 2131232190, true);
                    tfe tfeVar32 = this.c0;
                    CharSequence M010 = ki6.M0(2131752389, null);
                    vub vubVar5 = this.C0;
                    Object[] objArr2 = new Object[1];
                    objArr2[i] = Integer.valueOf(Math.max(vubVar5.banned_count, vubVar5.kicked_count));
                    CharSequence format2 = String.format("%d", objArr2);
                    tfe tfeVar33 = this.d0;
                    if (tfeVar33 != null && tfeVar33.getVisibility() == 0) {
                        z10 = 1;
                    } else {
                        z10 = i;
                    }
                    tfeVar32.u(M010, format2, false, 2131232430, z10);
                    z3 = z2;
                } else {
                    boolean T = pe2.T(this.B0);
                    tfe tfeVar34 = this.Y;
                    if (T) {
                        CharSequence M011 = ki6.M0(2131752308, "ChannelMembers");
                        Object[] objArr3 = new Object[1];
                        objArr3[i] = Integer.valueOf(this.C0.participants_count);
                        tfeVar34.u(M011, String.format("%d", objArr3), false, 2131232190, true);
                    } else {
                        CharSequence M012 = ki6.M0(2131752308, "ChannelMembers");
                        Object[] objArr4 = new Object[1];
                        objArr4[i] = Integer.valueOf(this.C0.participants.participants.size());
                        CharSequence format3 = String.format("%d", objArr4);
                        if (this.Z.getVisibility() == 0) {
                            z7 = 1;
                        } else {
                            z7 = i;
                        }
                        tfeVar34.u(M012, format3, false, 2131232190, z7);
                    }
                    tub tubVar = this.B0;
                    if (tubVar.gigagroup && !pe2.Y(tubVar)) {
                        tfe tfeVar35 = this.c0;
                        CharSequence M013 = ki6.M0(2131752389, null);
                        vub vubVar6 = this.C0;
                        Object[] objArr5 = new Object[1];
                        objArr5[i] = Integer.valueOf(Math.max(vubVar6.banned_count, vubVar6.kicked_count));
                        CharSequence format4 = String.format("%d", objArr5);
                        tfe tfeVar36 = this.d0;
                        if (tfeVar36 != null && tfeVar36.getVisibility() == 0) {
                            z9 = 1;
                        } else {
                            z9 = i;
                        }
                        tfeVar35.u(M013, format4, false, 2131232430, z9);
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
                            i4 = uh2.w0(tL_chatBannedRights) + i19;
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
                        tfe tfeVar37 = this.c0;
                        String M014 = ki6.M0(2131752262, null);
                        Integer valueOf = Integer.valueOf(i4);
                        Integer valueOf2 = Integer.valueOf(i5);
                        Object[] objArr6 = new Object[2];
                        objArr6[i] = valueOf;
                        objArr6[1] = valueOf2;
                        tfeVar37.u(M014, String.format("%d/%d", objArr6), z2, 2131232291, true);
                        z3 = z2;
                    }
                    tfe tfeVar38 = this.Z;
                    if (tfeVar38 != null) {
                        CharSequence M015 = ki6.M0(2131748274, "MemberRequests");
                        Object[] objArr7 = new Object[1];
                        objArr7[i] = Integer.valueOf(this.C0.requests_pending);
                        CharSequence format5 = String.format("%d", objArr7);
                        tfe tfeVar39 = this.d0;
                        if (tfeVar39 != null && tfeVar39.getVisibility() == 0) {
                            z8 = 1;
                        } else {
                            z8 = i;
                        }
                        tfeVar38.u(M015, format5, false, 2131232355, z8);
                    }
                }
                tfe tfeVar40 = this.b0;
                String M016 = ki6.M0(2131752454, "ChannelAdministrators");
                boolean T2 = pe2.T(this.B0);
                vub vubVar7 = this.C0;
                if (T2) {
                    i6 = vubVar7.admins_count;
                } else if (vubVar7 == null) {
                    i6 = 1;
                } else {
                    int size = vubVar7.participants.participants.size();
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
                tfeVar40.u(M016, String.format("%d", objArr8), false, 2131232064, true);
            } else {
                z3 = z2;
                i = 0;
                if (this.N0 && !pe2.Y(this.B0)) {
                    this.Y.o(2131232190, ki6.M0(2131752214, "ChannelSubscribers"), true);
                    tfe tfeVar41 = this.c0;
                    String M017 = ki6.M0(2131752389, null);
                    tfe tfeVar42 = this.d0;
                    if (tfeVar42 != null && tfeVar42.getVisibility() == 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    tfeVar41.o(2131232105, M017, z6);
                } else {
                    tfe tfeVar43 = this.Y;
                    String M018 = ki6.M0(2131752308, "ChannelMembers");
                    tfe tfeVar44 = this.d0;
                    if (tfeVar44 != null && tfeVar44.getVisibility() == 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    tfeVar43.o(2131232190, M018, z4);
                    boolean z23 = this.B0.gigagroup;
                    tfe tfeVar45 = this.c0;
                    if (z23) {
                        String M019 = ki6.M0(2131752389, null);
                        tfe tfeVar46 = this.d0;
                        if (tfeVar46 != null && tfeVar46.getVisibility() == 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        tfeVar45.o(2131232105, M019, z5);
                    } else {
                        tfeVar45.o(2131232291, ki6.M0(2131752262, null), true);
                    }
                }
                this.b0.o(2131232064, ki6.M0(2131752454, "ChannelAdministrators"), true);
            }
            tfe tfeVar47 = this.T;
            if (pe2.w(1, this.B0)) {
                i2 = i;
            } else {
                i2 = 8;
            }
            tfeVar47.setVisibility(i2);
            F0(z3);
            if (this.C0 != null && pe2.y(3, this.B0) && (!t0 || !this.B0.creator)) {
                int i22 = this.C0.invitesCount;
                tfe tfeVar48 = this.a0;
                if (i22 > 0) {
                    tfeVar48.u(ki6.M0(2131748782, "InviteLinks"), Integer.toString(this.C0.invitesCount), false, 2131232219, true);
                } else {
                    tfeVar48.u(ki6.M0(2131748782, "InviteLinks"), "1", false, 2131232219, true);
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
        zm3 zm3Var;
        tl3 tl3Var;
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
                            yv7.e().j(yv1Var.pa);
                        }
                        if (z && !this.L0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", this.A0);
                            ((ActionBarLayout) getParentLayout()).b(i, new uue(bundle));
                            i++;
                        }
                    }
                } else if (z && this.L0 && (fragmentStack.get(i) instanceof uue)) {
                    uue uueVar = (uue) fragmentStack.get(i);
                    if (uueVar.e() != null && uueVar.e().id == this.A0) {
                        ((ActionBarLayout) getParentLayout()).c0(uueVar, false);
                        i--;
                    }
                } else if (z && this.L0 && (fragmentStack.get(i) instanceof zm3) && (zm3Var = (zm3) fragmentStack.get(i)) != null && (tl3Var = zm3Var.K3) != null && tl3Var.c()) {
                    zm3Var.K3.a();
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
            ArrayList<g1d> arrayList = this.H0.usernames;
            int size = arrayList.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                g1d g1dVar = arrayList.get(i2);
                i2++;
                if (g1dVar.active) {
                    i++;
                }
            }
            this.p0.u(ki6.M0(2131752947, null), ki6.a0(null, null, 2131752946, Integer.valueOf(i), Integer.valueOf(this.H0.usernames.size())), false, 2131232219, true);
            return;
        }
        this.p0.u(ki6.M0(2131752948, null), "t.me/" + this.H0.username, false, 2131232219, true);
    }

    public final void F0(boolean z) {
        String str;
        String str2;
        vub P0 = getMessagesController().P0(this.A0);
        boolean V = pe2.V(this.B0);
        qwb qwbVar = this.P0;
        if (qwbVar != null && !(qwbVar instanceof swb)) {
            if (qwbVar instanceof twb) {
                twb twbVar = (twb) qwbVar;
                int i = 0;
                for (int i2 = 0; i2 < twbVar.reactions.size(); i2++) {
                    TLRPC.Reaction reaction = twbVar.reactions.get(i2);
                    if (reaction instanceof TLRPC.TL_reactionEmoji) {
                        dqb dqbVar = (dqb) getMediaDataController().r.get(((TLRPC.TL_reactionEmoji) reaction).emoticon);
                        if (dqbVar != null) {
                            if (dqbVar.inactive) {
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
                        str2 = ki6.M0(2131745943, null);
                    } else {
                        str2 = String.valueOf(i);
                    }
                } else {
                    int min = Math.min(getMediaDataController().n.size(), i);
                    if (min == 0) {
                        str2 = ki6.M0(2131745943, null);
                    } else {
                        str2 = ki6.a0(null, null, 2131745948, Integer.valueOf(min), Integer.valueOf(getMediaDataController().n.size()));
                    }
                }
            } else {
                str2 = ki6.M0(2131745950, null);
            }
        } else {
            String M0 = ki6.M0(2131745943, null);
            if (P0 != null && P0.paid_reactions_available) {
                str2 = "1";
            } else {
                str = M0;
                this.T.u(ki6.M0(2131745951, null), str, z, 2131232339, true);
            }
        }
        str = str2;
        this.T.u(ki6.M0(2131745951, null), str, z, 2131232339, true);
    }

    public final void G0(Long l) {
        boolean z;
        tub tubVar = this.B0;
        if (tubVar != null && this.P != null) {
            long j = 0;
            if (l != null) {
                if (l.longValue() >= 0) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = tubVar.broadcast_messages_allowed;
            }
            if (z) {
                tub O0 = getMessagesController().O0(Long.valueOf(this.B0.linked_monoforum_id));
                if (l != null) {
                    j = l.longValue();
                } else if (O0 != null) {
                    j = O0.send_paid_messages_stars;
                }
                this.P.u(ki6.M0(2131746660, null), s7b.j1(false, ki6.a0(null, null, 2131746634, Long.valueOf(j)), 0.66f, null), false, 2131232231, true);
                return;
            }
            this.P.u(ki6.M0(2131746660, null), ki6.M0(2131746650, null), false, 2131232231, true);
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
        hashSet.add(Integer.valueOf(aje.g6));
        hashSet.add(Integer.valueOf(aje.qj));
        hashSet.add(Integer.valueOf(aje.pj));
        hashSet.add(Integer.valueOf(aje.oj));
        hashSet.add(Integer.valueOf(aje.O7));
        hashSet.add(Integer.valueOf(aje.N7));
        hashSet.add(Integer.valueOf(aje.M7));
        hashSet.add(Integer.valueOf(aje.L7));
        hashSet.add(Integer.valueOf(aje.K7));
        hashSet.add(Integer.valueOf(aje.J7));
        hashSet.add(Integer.valueOf(aje.I7));
        hashSet.add(Integer.valueOf(aje.D7));
        hashSet.add(Integer.valueOf(aje.v6));
        hashSet.add(Integer.valueOf(aje.V6));
        hashSet.add(Integer.valueOf(aje.t6));
        hashSet.add(Integer.valueOf(aje.n8));
        hashSet.add(Integer.valueOf(aje.u8));
        hashSet.add(Integer.valueOf(aje.p8));
    }

    @Override
    public final android.view.View createView(android.content.Context r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ab2.createView(android.content.Context):android.view.View");
    }

    @Override
    public final boolean d() {
        return true;
    }

    @Override
    public final void didReceivedNotification(int r13, int r14, java.lang.Object... r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ab2.didReceivedNotification(int, int, java.lang.Object[]):void");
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
    public final ol8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return this.w.getText().toString();
    }

    @Override
    public final q6a getScrollViewForSimpleGlass() {
        return this.y;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        xa2 xa2Var = this.g0;
        int i = aje.c6;
        arrayList.add(new eke(xa2Var, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i));
        arrayList.add(new eke(this.g0, 4, new Class[]{tfe.class}, new String[]{"textView"}, (Drawable[]) null, (dke) null, aje.o6));
        arrayList.add(new eke(this.g0, 0, new Class[]{tfe.class}, new String[]{"imageView"}, (Drawable[]) null, (dke) null, aje.p6));
        arrayList.add(new eke(this.Y, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i));
        arrayList.add(new eke(this.b0, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i));
        arrayList.add(new eke(this.a0, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i));
        tfe tfeVar = this.Z;
        if (tfeVar != null) {
            arrayList.add(new eke(tfeVar, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i));
        }
        arrayList.add(new eke(this.c0, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i));
        arrayList.add(new eke(this.d0, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i));
        arrayList.add(new eke(this.M, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i));
        arrayList.add(new eke(this.S, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i));
        arrayList.add(new eke(this.L, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i));
        arrayList.add(new eke(this.w, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.e6));
        arrayList.add(new eke(this.w, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.f6));
        LinearLayout linearLayout = this.H;
        int i2 = aje.X5;
        arrayList.add(new eke(linearLayout, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i2));
        arrayList.add(new eke(this.J, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i2));
        arrayList.add(new eke(this.h0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i2));
        arrayList.add(new eke((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i2));
        arrayList.add(new eke(this.W, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i2));
        arrayList.add(new eke(this.i0, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i));
        arrayList.add(new eke(this.i0, 4, new Class[]{rhe.class}, new String[]{"textView"}, (Drawable[]) null, (dke) null, aje.j7));
        arrayList.add(new eke((View) null, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i));
        arrayList.add(new eke(this.T, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i));
        tfe tfeVar2 = this.P;
        if (tfeVar2 != null) {
            arrayList.add(new eke(tfeVar2, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i));
        }
        tfe tfeVar3 = this.f0;
        if (tfeVar3 != null) {
            arrayList.add(new eke(tfeVar3, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i));
        }
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final boolean k0(boolean z) {
        zx3 zx3Var;
        EditTextBoldCursor editTextBoldCursor;
        String str;
        EditTextBoldCursor editTextBoldCursor2;
        String str2;
        String str3 = "";
        if (this.G0 != 0) {
            rzc rzcVar = this.I0;
            if (rzcVar != null && (str2 = rzcVar.about) != null) {
                str3 = str2;
            }
            zx3 zx3Var2 = this.w;
            if ((zx3Var2 != null && !this.H0.first_name.equals(zx3Var2.getText().toString())) || ((editTextBoldCursor2 = this.I) != null && !str3.equals(editTextBoldCursor2.getText().toString()))) {
                if (z) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = ki6.M0(2131743175, null);
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.V = M0;
                    zeVar.X = ki6.M0(2131752926, null);
                    alertDialog$Builder.j(ki6.M0(2131754169, null), new sa2(this, (byte) 0));
                    alertDialog$Builder.g(ki6.M0(2131747145, null), new sa2(this, (byte) 1));
                    showDialog(zeVar);
                    return false;
                }
                return false;
            }
            return true;
        }
        vub vubVar = this.C0;
        if (vubVar != null && (str = vubVar.about) != null) {
            str3 = str;
        }
        if ((vubVar != null && pe2.T(this.B0) && this.C0.hidden_prehistory != this.O0) || (((zx3Var = this.w) != null && !this.B0.title.equals(zx3Var.getText().toString())) || (((editTextBoldCursor = this.I) != null && !str3.equals(editTextBoldCursor.getText().toString())) || this.J0 != this.B0.forum))) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                String M02 = ki6.M0(2131743175, "UserRestrictionsApplyChanges");
                ze zeVar2 = alertDialog$Builder2.a;
                zeVar2.V = M02;
                if (this.N0) {
                    zeVar2.X = ki6.M0(2131752230, "ChannelSettingsChangedAlert");
                } else {
                    zeVar2.X = ki6.M0(2131749043, "GroupSettingsChangedAlert");
                }
                alertDialog$Builder2.j(ki6.M0(2131754169, "ApplyTheme"), new sa2(this, (byte) 2));
                alertDialog$Builder2.g(ki6.M0(2131747145, "PassportDiscard"), new sa2(this, (byte) 3));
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
            xa7 xa7Var = (xa7) h50.g(1, arrayList);
            if (!TextUtils.isEmpty(xa7Var.z)) {
                str = xa7Var.z.toString();
            } else if (!TextUtils.isEmpty(xa7Var.v)) {
                str = xa7Var.v.toString();
            } else {
                str = "";
            }
        } else {
            str = null;
        }
        vub vubVar = this.C0;
        if (vubVar != null && !vubVar.has_welcome_messages && str == null) {
            str = ki6.M0(2131742238, null);
        }
        this.j0.u(ki6.M0(2131742244, null), str, false, 2131231939, true);
    }

    public final void n0() {
        jj1 jj1Var = new jj1(-this.B0.id);
        jj1Var.p0 = this;
        presentFragment(jj1Var);
        gj7.w1(this.currentAccount).d4.edit().putInt("boostingappearance", gj7.w1(this.currentAccount).d4.getInt("boostingappearance", 0) + 1).apply();
    }

    public final void o0(ze zeVar, ahd ahdVar, long j, ji1 ji1Var) {
        zeVar.dismiss();
        if (getParentActivity() == null) {
            return;
        }
        gb6 gb6Var = new gb6(35, this.currentAccount, getResourceProvider(), getParentActivity(), this);
        gb6Var.n1(ji1Var);
        gb6Var.m1(ahdVar, true);
        gb6Var.o1(j);
        tub O0 = getMessagesController().O0(Long.valueOf(-j));
        if (O0 != null) {
            gb6Var.K2 = new az1(this, O0, (byte) 25);
        }
        showDialog(gb6Var);
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        this.s.h(i, i2, intent);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        zx3 zx3Var = this.w;
        if (zx3Var != null && zx3Var.e) {
            if (z) {
                zx3Var.m(true);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ab2.onFragmentCreate():boolean");
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ou5 ou5Var = this.s;
        if (ou5Var != null) {
            ou5Var.c();
        }
        if (this.B0 != null) {
            getNotificationCenter().n(this, yv7.V);
            getNotificationCenter().n(this, yv7.A5);
            getNotificationCenter().n(this, yv7.g5);
            getNotificationCenter().n(this, yv7.S3);
        } else {
            getNotificationCenter().n(this, yv7.G0);
            if (this.H0.bot) {
                getNotificationCenter().n(this, yv7.I3);
            }
        }
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, yv7.A1);
        getNotificationCenter().n(this, yv7.d1);
        zx3 zx3Var = this.w;
        if (zx3Var != null) {
            zx3Var.q();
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
        zx3 zx3Var = this.w;
        if (zx3Var != null) {
            zx3Var.u();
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
        zx3 zx3Var = this.w;
        if (zx3Var != null) {
            zx3Var.v();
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
                cke.l(editTextBoldCursor, 30, aje.A6, null);
            }
            od0 od0Var = this.e;
            if (od0Var != null) {
                od0Var.invalidate();
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void p(p3c p3cVar, p3c p3cVar2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        nm.h3(new kj1(this, photoSize2, p3cVar, p3cVar2, videoSize, photoSize, d, str));
    }

    public final void p0(FrameLayout frameLayout, View view) {
        SpannableStringBuilder X2;
        if (!this.K0) {
            vub vubVar = this.C0;
            if (vubVar != null && vubVar.linked_chat_id != 0) {
                X2 = nm.X2(ki6.M0(2131752205, "ChannelTopicsDiscussionForbidden"));
            } else {
                X2 = nm.X2(ki6.G(getMessagesController().r4.E1.f(), "ChannelTopicsForbidden", new Object[0]));
            }
            u41.b0(this).Q(2131624307, 36, X2).j();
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
        Bundle k = rh4.k(16, "onlySelect", "dialogsType", true);
        k.putBoolean("resetDelegate", false);
        zm3 zm3Var = new zm3(k);
        zm3Var.setCurrentAccount(i);
        zm3Var.H2 = new xg(zm3Var, i, this.G0, botVerifierSettings);
        T.presentFragment(zm3Var);
    }

    public final void r0(long j, long j2) {
        gj7.w1(this.currentAccount).d3(j, j2, true, false, new fa2(this, (byte) 1));
    }

    @Override
    public final void restoreSelfArgs(Bundle bundle) {
        ou5 ou5Var = this.s;
        if (ou5Var != null) {
            ou5Var.f = bundle.getString("path");
        }
    }

    public final void s0() {
        this.T0 = true;
        yv7 f = yv7.f(this.currentAccount);
        int i = gj7.A5;
        f.k(2, 2);
    }

    @Override
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        ou5 ou5Var = this.s;
        if (ou5Var != null && (str = ou5Var.f) != null) {
            bundle.putString("path", str);
        }
        zx3 zx3Var = this.w;
        if (zx3Var != null) {
            String obj = zx3Var.getText().toString();
            if (obj.length() != 0) {
                bundle.putString("nameTextView", obj);
            }
        }
    }

    public final void t0() {
        this.z0 = null;
        long j = this.G0;
        if (j == 0) {
            gj7.w1(this.currentAccount).z(this.A0, null, null, null, null, 0.0d, null, null, null, null);
        } else {
            ?? tLMethod = new TLMethod();
            tLMethod.bot = getMessagesController().s1(j);
            tLMethod.id = new f6c((byte) 1);
            getConnectionsManager().sendRequest(tLMethod, new ra2(this, (byte) 2));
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
        getConnectionsManager().sendRequest(tLMethod, new ra2(this, (byte) 0));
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
        this.s.n(z, new ta2(this, (byte) 0), new n1(this, (byte) 18), 0);
        this.W0.I(0);
        this.W0.L(43);
        this.g0.e.d();
    }

    public final void w0() {
        zx3 zx3Var;
        boolean z;
        boolean z2;
        String str;
        String str2;
        if (!this.S0 && (zx3Var = this.w) != null) {
            if (zx3Var.a.length() == 0) {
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
                rzc rzcVar = this.I0;
                if (rzcVar != null && (str2 = rzcVar.about) != null) {
                    str3 = str2;
                }
                EditTextBoldCursor editTextBoldCursor = this.I;
                if (editTextBoldCursor != null && !str3.equals(editTextBoldCursor.getText().toString())) {
                    tLMethod.about = this.I.getText().toString();
                }
                this.b = new ze(3, null, getParentActivity());
                this.b.setOnCancelListener(new xu0(this, getConnectionsManager().sendRequest(tLMethod, new wm(this, tLMethod, (byte) 20)), (byte) 4));
                this.b.show();
            } else if (!pe2.T(this.B0) && (!this.O0 || this.J0)) {
                getMessagesController().R(getParentActivity(), this.A0, this, new sa2(this, (byte) 6), null);
            } else {
                if (this.C0 != null && pe2.T(this.B0)) {
                    vub vubVar = this.C0;
                    boolean z4 = vubVar.hidden_prehistory;
                    boolean z5 = this.O0;
                    if (z4 != z5) {
                        vubVar.hidden_prehistory = z5;
                        getMessagesController().w5(this.A0, this.O0);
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
                vub vubVar2 = this.C0;
                if (vubVar2 != null && (str = vubVar2.about) != null) {
                    str3 = str;
                }
                EditTextBoldCursor editTextBoldCursor2 = this.I;
                if (editTextBoldCursor2 != null && !str3.equals(editTextBoldCursor2.getText().toString())) {
                    gj7 messagesController = getMessagesController();
                    long j = this.A0;
                    String obj = this.I.getText().toString();
                    vub vubVar3 = this.C0;
                    messagesController.getClass();
                    ?? tLMethod2 = new TLMethod();
                    tLMethod2.peer = messagesController.n1(-j);
                    tLMethod2.about = obj;
                    messagesController.getConnectionsManager().sendRequest(tLMethod2, new me5(messagesController, vubVar3, obj, (byte) 20), 64);
                }
                boolean z6 = this.J0;
                tub tubVar = this.B0;
                boolean z7 = tubVar.forum;
                if (z6 != z7 || this.L0 != tubVar.forum_tabs || this.M0 != tubVar.forum_sidebar) {
                    if (this.L0 != tubVar.forum_tabs) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (this.M0 != tubVar.forum_sidebar) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z6 == z7) {
                        z3 = false;
                    }
                    getMessagesController().v5(this.A0, this.J0, this.L0, this.M0);
                    if (this.J0 && !this.L0 && (z3 || z)) {
                        List fragmentStack = getParentLayout().getFragmentStack();
                        for (int i = 0; i < fragmentStack.size(); i++) {
                            if ((fragmentStack.get(i) instanceof yv1) && ((yv1) fragmentStack.get(i)).getArguments().getLong("chat_id") == this.A0) {
                                ((ActionBarLayout) getParentLayout()).a0(i);
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", this.A0);
                                jr5 parentLayout = getParentLayout();
                                HashSet hashSet = uue.v1;
                                ((ActionBarLayout) parentLayout).b(i, uue.N0(getMessagesController(), getMessagesStorage(), bundle));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ab2.x0():void");
    }

    public final void y0(vub vubVar) {
        boolean z;
        cn cnVar;
        this.C0 = vubVar;
        if (vubVar != null) {
            tub tubVar = this.B0;
            if (tubVar == null) {
                tubVar = getMessagesController().O0(Long.valueOf(this.A0));
                this.B0 = tubVar;
            }
            if (pe2.T(tubVar) && !this.C0.hidden_prehistory) {
                z = false;
            } else {
                z = true;
            }
            this.O0 = z;
            this.P0 = this.C0.available_reactions;
            this.U0.clear();
            ArrayList arrayList = this.U0;
            tub tubVar2 = this.B0;
            vub vubVar2 = this.C0;
            ArrayList arrayList2 = new ArrayList();
            if (vubVar2 != null && pe2.V(tubVar2)) {
                qwb qwbVar = vubVar2.available_reactions;
                if (qwbVar instanceof twb) {
                    ArrayList<TLRPC.Reaction> arrayList3 = ((twb) qwbVar).reactions;
                    int size = arrayList3.size();
                    int i = 0;
                    while (i < size) {
                        TLRPC.Reaction reaction = arrayList3.get(i);
                        i++;
                        TLRPC.Reaction reaction2 = reaction;
                        if (reaction2 instanceof TLRPC.TL_reactionEmoji) {
                            dqb dqbVar = (dqb) sy6.e0(b6f.w0).r.get(((TLRPC.TL_reactionEmoji) reaction2).emoticon);
                            if (dqbVar != null) {
                                cnVar = cn.l(b6f.w0, cn.f(), dqbVar.activate_animation);
                            }
                        } else if (reaction2 instanceof TLRPC.TL_reactionCustomEmoji) {
                            cnVar = cn.m(b6f.w0, ((TLRPC.TL_reactionCustomEmoji) reaction2).document_id, null, cn.f());
                        } else {
                            cnVar = null;
                        }
                        if (cnVar != null) {
                            arrayList2.add(cnVar);
                            cnVar.a(null);
                        }
                    }
                } else if (qwbVar instanceof rwb) {
                    ArrayList arrayList4 = sy6.e0(b6f.w0).n;
                    int size2 = arrayList4.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj = arrayList4.get(i2);
                        i2++;
                        dqb dqbVar2 = (dqb) obj;
                        if (dqbVar2 != null) {
                            cn l = cn.l(b6f.w0, cn.f(), dqbVar2.activate_animation);
                            arrayList2.add(l);
                            l.a(null);
                        }
                    }
                }
            }
            arrayList.addAll(arrayList2);
            if (this.e0 != null && getMessagesController().r4.S2.f && pe2.V(this.B0)) {
                this.e0.setVisibility(0);
            }
        }
        l0();
    }

    public final void z0(rzc rzcVar) {
        oqb oqbVar;
        int i;
        oqb oqbVar2;
        boolean z;
        kqc kqcVar;
        String format;
        qzc b2;
        this.I0 = rzcVar;
        if (rzcVar != null) {
            if (this.H0 == null) {
                long j = this.G0;
                if (j == 0) {
                    b2 = null;
                } else {
                    b2 = getMessagesController().b2(Long.valueOf(j));
                }
                this.H0 = b2;
            }
            tfe tfeVar = this.s0;
            int i2 = 0;
            if (tfeVar != null) {
                if (this.I0 == null) {
                    z = true;
                } else {
                    z = false;
                }
                tfeVar.h(45, z, true);
                rzc rzcVar2 = this.I0;
                if (rzcVar2 != null) {
                    tfe tfeVar2 = this.s0;
                    if (rzcVar2.starref_program == null) {
                        format = ki6.M0(2131754330, null);
                    } else {
                        format = String.format(Locale.US, "%.1f%%", Float.valueOf(kqcVar.commission_permille / 10.0f));
                    }
                    tfeVar2.w(format, false);
                }
            }
            tfe tfeVar3 = this.y0;
            if (tfeVar3 != null) {
                rzc rzcVar3 = this.I0;
                if (rzcVar3 != null && (oqbVar2 = rzcVar3.bot_info) != null && oqbVar2.verifier_settings != null) {
                    i = 0;
                } else {
                    i = 8;
                }
                tfeVar3.setVisibility(i);
            }
            jge jgeVar = this.x0;
            if (jgeVar != null) {
                rzc rzcVar4 = this.I0;
                if (rzcVar4 == null || (oqbVar = rzcVar4.bot_info) == null || oqbVar.verifier_settings == null) {
                    i2 = 8;
                }
                jgeVar.setVisibility(i2);
            }
        }
    }

    @Override
    public final void c0() {
    }
}
