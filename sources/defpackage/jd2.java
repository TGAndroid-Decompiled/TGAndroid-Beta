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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_bots_setBotInfo;
import org.telegram.tlgen.TLMethod_messages_editChatAbout;
import org.telegram.tlgen.TLMethod_messages_getExportedChatInvites;
import org.telegram.tlgen.TLMethod_photos_updateProfilePhoto;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
public class jd2 extends e implements l06, f38 {
    public long A0;
    public TLRPC.Chat B0;
    public TLRPC.ChatFull C0;
    public TLRPC.TL_chatAdminRights D0;
    public TLRPC.TL_chatBannedRights E0;
    public TLRPC.TL_chatBannedRights F0;
    public final long G0;
    public LinearLayout H;
    public TLRPC.User H0;
    public EditTextBoldCursor I;
    public TLRPC.UserFull I0;
    public LinearLayout J;
    public boolean J0;
    public qva K;
    public boolean K0;
    public c5c L;
    public boolean L0;
    public c5c M;
    public boolean M0;
    public c5c N;
    public boolean N0;
    public c5c O;
    public boolean O0;
    public c5c P;
    public TLRPC.ChatReactions P0;
    public hk8 Q;
    public TL_stories.TL_premium_boostsStatus Q0;
    public c5c R;
    public boolean R0;
    public c5c S;
    public boolean S0;
    public c5c T;
    public boolean T0;
    public s5c U;
    public final ArrayList U0;
    public c5c V;
    public final fd2 V0;
    public LinearLayout W;
    public vj9 W0;
    public LinearLayout X;
    public ValueAnimator X0;
    public c5c Y;
    public c5c Z;
    public y4b a;
    public c5c a0;
    public ef b;
    public c5c b0;
    public UndoView c;
    public c5c c0;
    public LinearLayout d;
    public c5c d0;
    public ge0 e;
    public c5c e0;
    public eb1 f;
    public c5c f0;
    public gd2 g0;
    public AnimatorSet h;
    public FrameLayout h0;
    public b7c i0;
    public c5c j0;
    public c5c k0;
    public ss2 l0;
    public s5c m0;
    public RadialProgressView n;
    public c5c n0;
    public s5c o0;
    public c5c p0;
    public c5c q0;
    public final le0 r;
    public c5c r0;
    public final m06 s;
    public c5c s0;
    public c5c t0;
    public c5c u0;
    public c5c v0;
    public g14 w;
    public s5c w0;
    public t1 x;
    public s5c x0;
    public sga y;
    public c5c y0;
    public TLRPC.FileLocation z0;

    public jd2(Bundle bundle) {
        super(bundle);
        int i;
        this.U0 = new ArrayList();
        this.V0 = new fd2(this);
        this.r = new le0((h8c) null);
        this.A0 = bundle.getLong("chat_id", 0L);
        this.G0 = bundle.getLong("user_id", 0L);
        if (this.A0 != 0) {
            TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(this.A0));
            if (N0 != null && hh2.V(N0)) {
                i = 1;
            } else {
                i = 2;
            }
            this.s = new m06(i, true, true);
            return;
        }
        this.s = new m06(0, false, false);
    }

    public static v4b g0(jd2 jd2Var) {
        return jd2Var.simpleActionBar;
    }

    public static v4b h0(jd2 jd2Var) {
        return jd2Var.simpleActionBar;
    }

    public static SpannableStringBuilder i0(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.append((CharSequence) "  d");
        eo4 eo4Var = new eo4(10);
        eo4Var.a.setTypeface(cn.r1("fonts/num.otf"));
        eo4Var.f = l8c.v0(null, l8c.uk, false);
        eo4Var.n = false;
        spannableStringBuilder.setSpan(eo4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        return spannableStringBuilder;
    }

    public static String l0(TLRPC.User user) {
        String str = user.username;
        if (str != null) {
            return str;
        }
        ArrayList<TLRPC.TL_username> arrayList = user.usernames;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            TLRPC.TL_username tL_username = arrayList.get(i);
            i++;
            TLRPC.TL_username tL_username2 = tL_username;
            if (tL_username2.active) {
                return tL_username2.username;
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
            this.h.addListener(new a8((byte) 15, this, z));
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

    public final void B0() {
        c5c c5cVar;
        c5c c5cVar2;
        boolean z;
        xk8 xk8Var;
        int u0;
        boolean o;
        int i;
        ArrayList<Integer> arrayList;
        int i2;
        int i3;
        hk8 hk8Var = this.Q;
        if (hk8Var != null) {
            TLRPC.Chat chat = this.B0;
            c5c c5cVar3 = this.S;
            if ((c5cVar3 != null && c5cVar3.getVisibility() == 0) || (((c5cVar = this.V) != null && c5cVar.getVisibility() == 0) || ((hh2.n0(this.B0) && hh2.N(this.B0)) || ((c5cVar2 = this.R) != null && c5cVar2.getVisibility() == 0)))) {
                z = true;
            } else {
                z = false;
            }
            Paint paint = hk8Var.n;
            int i4 = hk8Var.a;
            h8c h8cVar = hk8Var.d;
            if (chat != null) {
                hk8Var.w = z;
                fq7 fq7Var = null;
                hk8Var.r = new z4c(u24.m(chat.title, l8c.i2.getFontMetricsInt(), false, null, 0), 13.0f, cn.o());
                xk8 xk8Var2 = hk8Var.x;
                if (xk8Var2 != null) {
                    xk8Var2.e(null);
                }
                TLRPC.EmojiStatus emojiStatus = chat.emoji_status;
                if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
                    int i5 = xk8.j;
                    int i6 = tL_emojiStatusCollectible.center_color | (-16777216);
                    xk8Var = new xk8(i6, i6, i6, tL_emojiStatusCollectible.document_id);
                    hk8Var.x = xk8Var;
                } else {
                    if (hh2.I(chat) >= 0) {
                        xk8 c = xk8.c(i4, hh2.I(chat));
                        c.a = cn.M(11.0f);
                        c.d();
                        xk8Var = c;
                    } else {
                        xk8Var = null;
                    }
                    hk8Var.x = xk8Var;
                }
                if (xk8Var != null) {
                    xk8Var.e(hk8Var);
                }
                TLRPC.PeerColor peerColor = chat.color;
                if (peerColor instanceof TLRPC.TL_peerColorCollectible) {
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible = (TLRPC.TL_peerColorCollectible) peerColor;
                    if (h8cVar != null) {
                        o = h8cVar.a();
                    } else {
                        o = l8c.I.o();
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
                    hk8Var.r.m(i);
                    paint.setColor(l8c.q1(0.1f, i));
                    xk8 xk8Var3 = new xk8(intValue, i2, i3, tL_peerColorCollectible.gift_emoji_id);
                    xk8Var3.a = cn.M(11.0f);
                    xk8Var3.d();
                    hk8Var.y = xk8Var3;
                    xk8Var3.e(hk8Var);
                    return;
                }
                int F = hh2.F(chat);
                if (F < 7) {
                    int i7 = l8c.l8[F];
                    hk8Var.s = i7;
                    u0 = l8c.u0(i7, h8cVar);
                } else {
                    gq7 gq7Var = pq7.v1(hwc.w0).K3;
                    if (gq7Var != null) {
                        fq7Var = gq7Var.d(F);
                    }
                    if (fq7Var != null) {
                        hk8Var.s = -1;
                        u0 = fq7Var.f();
                    } else {
                        int i8 = l8c.l8[0];
                        hk8Var.s = i8;
                        u0 = l8c.u0(i8, h8cVar);
                    }
                }
                hk8Var.r.m(u0);
                paint.setColor(l8c.q1(0.1f, u0));
                xk8 a = xk8.a(i4, F);
                a.a = cn.M(11.0f);
                a.d();
                hk8Var.y = a;
                a.e(hk8Var);
            }
        }
    }

    @Override
    public final boolean C() {
        return false;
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
        c5c c5cVar;
        TLRPC.ChatFull chatFull;
        String str2;
        int i10;
        String M0;
        c5c c5cVar2;
        c5c c5cVar3;
        boolean z13;
        c5c c5cVar4;
        c5c c5cVar5;
        boolean z14;
        String str3;
        int i11;
        String format;
        c5c c5cVar6;
        c5c c5cVar7;
        boolean z15;
        boolean z16;
        boolean z17;
        int i12;
        int i13;
        c5c c5cVar8;
        c5c c5cVar9;
        c5c c5cVar10;
        TLRPC.Chat N0;
        if (z && (N0 = getMessagesController().N0(Long.valueOf(this.A0))) != null) {
            this.B0 = N0;
        }
        boolean t0 = hh2.t0(this.B0);
        s5c s5cVar = this.U;
        if (s5cVar != null) {
            if (this.M == null && this.N == null && (((c5cVar8 = this.O) == null || c5cVar8.getVisibility() != 0) && (((c5cVar9 = this.S) == null || c5cVar9.getVisibility() != 0) && ((c5cVar10 = this.L) == null || c5cVar10.getVisibility() != 0)))) {
                i13 = 8;
            } else {
                i13 = 0;
            }
            s5cVar.setVisibility(i13);
        }
        c5c c5cVar11 = this.d0;
        if (c5cVar11 != null) {
            if (hh2.T(this.B0)) {
                i12 = 0;
            } else {
                i12 = 8;
            }
            c5cVar11.setVisibility(i12);
        }
        c5c c5cVar12 = this.O;
        if (c5cVar12 != null) {
            TLRPC.ChatFull chatFull2 = this.C0;
            if (chatFull2 != null && (this.N0 || chatFull2.linked_chat_id != 0)) {
                c5cVar12.setVisibility(0);
                if (this.C0.linked_chat_id == 0) {
                    this.O.u(xo6.M0(2131751312, "Discussion"), xo6.M0(2131751304, "DiscussionInfoShort"), false, 2131232127, true);
                } else {
                    TLRPC.Chat N02 = getMessagesController().N0(Long.valueOf(this.C0.linked_chat_id));
                    if (N02 == null) {
                        this.O.setVisibility(8);
                    } else if (this.N0) {
                        String K = hh2.K(N02, false);
                        boolean isEmpty = TextUtils.isEmpty(K);
                        c5c c5cVar13 = this.O;
                        if (isEmpty) {
                            c5cVar13.u(xo6.M0(2131751312, "Discussion"), N02.title, false, 2131232127, true);
                        } else {
                            c5cVar13.u(xo6.M0(2131751312, "Discussion"), y50.i("@", K), false, 2131232127, true);
                        }
                    } else {
                        String K2 = hh2.K(N02, false);
                        boolean isEmpty2 = TextUtils.isEmpty(K2);
                        c5c c5cVar14 = this.O;
                        if (isEmpty2) {
                            String M02 = xo6.M0(2131748519, "LinkedChannel");
                            String str4 = N02.title;
                            c5c c5cVar15 = this.V;
                            if (c5cVar15 != null && c5cVar15.getVisibility() == 0) {
                                z17 = true;
                            } else {
                                z17 = false;
                            }
                            c5cVar14.u(M02, str4, false, 2131232103, z17);
                        } else {
                            String M03 = xo6.M0(2131748519, "LinkedChannel");
                            String i14 = y50.i("@", K2);
                            c5c c5cVar16 = this.V;
                            if (c5cVar16 != null && c5cVar16.getVisibility() == 0) {
                                z16 = true;
                            } else {
                                z16 = false;
                            }
                            c5cVar14.u(M03, i14, false, 2131232103, z16);
                        }
                    }
                }
            } else {
                c5cVar12.setVisibility(8);
            }
        }
        c5c c5cVar17 = this.L;
        if (c5cVar17 != null) {
            TLRPC.ChatFull chatFull3 = this.C0;
            if (chatFull3 != null && chatFull3.can_set_location) {
                c5cVar17.setVisibility(0);
                TLRPC.ChannelLocation channelLocation = this.C0.location;
                boolean z18 = channelLocation instanceof TLRPC.TL_channelLocation;
                c5c c5cVar18 = this.L;
                if (z18) {
                    c5cVar18.q(xo6.M0(2131753914, "AttachLocation"), ((TLRPC.TL_channelLocation) channelLocation).address, z2, true);
                } else {
                    c5cVar18.q(xo6.M0(2131753914, "AttachLocation"), "Unknown address", z2, true);
                }
            } else {
                c5cVar17.setVisibility(8);
            }
        }
        if (this.M != null) {
            TLRPC.ChatFull chatFull4 = this.C0;
            if (chatFull4 != null && (chatFull4.location instanceof TLRPC.TL_channelLocation)) {
                if (!t0) {
                    format = xo6.M0(2131743375, "TypeLocationGroupEdit");
                } else {
                    format = String.format(y50.k(new StringBuilder("https://"), getMessagesController().S2, "/%s"), hh2.K(this.B0, false));
                }
                String str5 = format;
                c5c c5cVar19 = this.M;
                String M04 = xo6.M0(2131743376, "TypeLocationGroup");
                c5c c5cVar20 = this.S;
                if ((c5cVar20 != null && c5cVar20.getVisibility() == 0) || (((c5cVar6 = this.O) != null && c5cVar6.getVisibility() == 0) || ((c5cVar7 = this.V) != null && c5cVar7.getVisibility() == 0))) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                c5cVar19.u(M04, str5, false, 2131232103, z15);
            } else {
                boolean z19 = this.B0.noforwards;
                if (this.N0) {
                    if (!t0) {
                        if (z19) {
                            str3 = "TypePrivateRestrictedForwards";
                            i11 = 2131743367;
                        } else {
                            str3 = "TypePrivate";
                            i11 = 2131743370;
                        }
                    } else {
                        str3 = "TypePublic";
                        i11 = 2131743366;
                    }
                    M0 = xo6.M0(i11, str3);
                } else {
                    if (!t0) {
                        if (z19) {
                            str2 = "TypePrivateGroupRestrictedForwards";
                            i10 = 2131743368;
                        } else {
                            str2 = "TypePrivateGroup";
                            i10 = 2131743369;
                        }
                    } else {
                        str2 = "TypePublicGroup";
                        i10 = 2131743365;
                    }
                    M0 = xo6.M0(i10, str2);
                }
                String str6 = M0;
                boolean z20 = this.N0;
                c5c c5cVar21 = this.M;
                if (z20) {
                    String M05 = xo6.M0(2131752201, "ChannelType");
                    c5c c5cVar22 = this.S;
                    if ((c5cVar22 != null && c5cVar22.getVisibility() == 0) || (((c5cVar4 = this.O) != null && c5cVar4.getVisibility() == 0) || ((c5cVar5 = this.V) != null && c5cVar5.getVisibility() == 0))) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    c5cVar21.u(M05, str6, false, 2131232103, z14);
                } else {
                    String M06 = xo6.M0(2131749031, "GroupType");
                    c5c c5cVar23 = this.S;
                    if ((c5cVar23 != null && c5cVar23.getVisibility() == 0) || (((c5cVar2 = this.O) != null && c5cVar2.getVisibility() == 0) || ((c5cVar3 = this.V) != null && c5cVar3.getVisibility() == 0))) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    c5cVar21.u(M06, str6, false, 2131232190, z13);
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
            String M07 = xo6.M0(i8, str);
            c5c c5cVar24 = this.S;
            String M08 = xo6.M0(2131752153, "ChatHistoryShort");
            if (this.V != null) {
                z11 = true;
            } else {
                z11 = false;
            }
            c5cVar24.u(M08, M07, z2, 2131232127, z11);
            this.S.setEnabled(!this.J0);
            if (!this.J0 && !t0 && ((chatFull = this.C0) == null || (chatFull.linked_chat_id == 0 && !(chatFull.location instanceof TLRPC.TL_channelLocation)))) {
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
                        this.S.setTranslationY((-c5cVar.getHeight()) / 2.0f);
                    }
                    this.S.setVisibility(0);
                    for (int i17 = 0; i17 < arrayList.size(); i17++) {
                        ((View) arrayList.get(i17)).setTranslationY((1.0f - this.S.getAlpha()) * (-this.S.getHeight()));
                    }
                    c5c c5cVar25 = this.S;
                    if (z2) {
                        float alpha = c5cVar25.getAlpha();
                        if (z12) {
                            f3 = 1.0f;
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(alpha, f3);
                        this.X0 = ofFloat;
                        ofFloat.addUpdateListener(new gm(this, arrayList, (byte) 9));
                        this.X0.addListener(new qy(this, z12, arrayList, (byte) 2));
                        this.X0.setDuration(320L);
                        this.X0.setInterpolator(m93.h);
                        this.X0.start();
                    } else {
                        if (z12) {
                            f = 1.0f;
                        } else {
                            f = 0.0f;
                        }
                        c5cVar25.setAlpha(f);
                        c5c c5cVar26 = this.S;
                        float f5 = (-c5cVar26.getHeight()) / 2.0f;
                        if (z12) {
                            f2 = 0.0f;
                        } else {
                            f2 = 1.0f;
                        }
                        c5cVar26.setTranslationY(f5 * f2);
                        c5c c5cVar27 = this.S;
                        if (!z12) {
                            f4 = 0.0f;
                        }
                        c5cVar27.setScaleY((f4 * 0.8f) + 0.2f);
                        c5c c5cVar28 = this.S;
                        if (z12) {
                            i9 = 0;
                        } else {
                            i9 = 8;
                        }
                        c5cVar28.setVisibility(i9);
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
                c5c c5cVar29 = this.Z;
                if (c5cVar29 != null) {
                    if (c5cVar29.getParent() == null) {
                        i = 0;
                        this.W.addView(this.Z, this.W.indexOfChild(this.Y) + 1, mgf.o(-1, -2));
                    } else {
                        i = 0;
                    }
                    c5c c5cVar30 = this.Z;
                    if (this.C0.requests_pending > 0) {
                        i7 = i;
                    } else {
                        i7 = 8;
                    }
                    c5cVar30.setVisibility(i7);
                } else {
                    i = 0;
                }
                if (this.N0 && !hh2.Y(this.B0)) {
                    c5c c5cVar31 = this.Y;
                    String M09 = xo6.M0(2131752214, "ChannelSubscribers");
                    Object[] objArr = new Object[1];
                    objArr[i] = Integer.valueOf(this.C0.participants_count);
                    c5cVar31.u(M09, String.format("%d", objArr), false, 2131232190, true);
                    c5c c5cVar32 = this.c0;
                    CharSequence M010 = xo6.M0(2131752389, null);
                    TLRPC.ChatFull chatFull5 = this.C0;
                    Object[] objArr2 = new Object[1];
                    objArr2[i] = Integer.valueOf(Math.max(chatFull5.banned_count, chatFull5.kicked_count));
                    CharSequence format2 = String.format("%d", objArr2);
                    c5c c5cVar33 = this.d0;
                    if (c5cVar33 != null && c5cVar33.getVisibility() == 0) {
                        z10 = 1;
                    } else {
                        z10 = i;
                    }
                    c5cVar32.u(M010, format2, false, 2131232430, z10);
                    z3 = z2;
                } else {
                    boolean T = hh2.T(this.B0);
                    c5c c5cVar34 = this.Y;
                    if (T) {
                        CharSequence M011 = xo6.M0(2131752308, "ChannelMembers");
                        Object[] objArr3 = new Object[1];
                        objArr3[i] = Integer.valueOf(this.C0.participants_count);
                        c5cVar34.u(M011, String.format("%d", objArr3), false, 2131232190, true);
                    } else {
                        CharSequence M012 = xo6.M0(2131752308, "ChannelMembers");
                        Object[] objArr4 = new Object[1];
                        objArr4[i] = Integer.valueOf(this.C0.participants.participants.size());
                        CharSequence format3 = String.format("%d", objArr4);
                        if (this.Z.getVisibility() == 0) {
                            z7 = 1;
                        } else {
                            z7 = i;
                        }
                        c5cVar34.u(M012, format3, false, 2131232190, z7);
                    }
                    TLRPC.Chat chat = this.B0;
                    if (chat.gigagroup && !hh2.Y(chat)) {
                        c5c c5cVar35 = this.c0;
                        CharSequence M013 = xo6.M0(2131752389, null);
                        TLRPC.ChatFull chatFull6 = this.C0;
                        Object[] objArr5 = new Object[1];
                        objArr5[i] = Integer.valueOf(Math.max(chatFull6.banned_count, chatFull6.kicked_count));
                        CharSequence format4 = String.format("%d", objArr5);
                        c5c c5cVar36 = this.d0;
                        if (c5cVar36 != null && c5cVar36.getVisibility() == 0) {
                            z9 = 1;
                        } else {
                            z9 = i;
                        }
                        c5cVar35.u(M013, format4, false, 2131232430, z9);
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
                            i4 = qk2.w0(tL_chatBannedRights) + i19;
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
                        c5c c5cVar37 = this.c0;
                        String M014 = xo6.M0(2131752262, null);
                        Integer valueOf = Integer.valueOf(i4);
                        Integer valueOf2 = Integer.valueOf(i5);
                        Object[] objArr6 = new Object[2];
                        objArr6[i] = valueOf;
                        objArr6[1] = valueOf2;
                        c5cVar37.u(M014, String.format("%d/%d", objArr6), z2, 2131232291, true);
                        z3 = z2;
                    }
                    c5c c5cVar38 = this.Z;
                    if (c5cVar38 != null) {
                        CharSequence M015 = xo6.M0(2131748271, "MemberRequests");
                        Object[] objArr7 = new Object[1];
                        objArr7[i] = Integer.valueOf(this.C0.requests_pending);
                        CharSequence format5 = String.format("%d", objArr7);
                        c5c c5cVar39 = this.d0;
                        if (c5cVar39 != null && c5cVar39.getVisibility() == 0) {
                            z8 = 1;
                        } else {
                            z8 = i;
                        }
                        c5cVar38.u(M015, format5, false, 2131232355, z8);
                    }
                }
                c5c c5cVar40 = this.b0;
                String M016 = xo6.M0(2131752454, "ChannelAdministrators");
                boolean T2 = hh2.T(this.B0);
                TLRPC.ChatFull chatFull7 = this.C0;
                if (T2) {
                    i6 = chatFull7.admins_count;
                } else if (chatFull7 == null) {
                    i6 = 1;
                } else {
                    int size = chatFull7.participants.participants.size();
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
                c5cVar40.u(M016, String.format("%d", objArr8), false, 2131232064, true);
            } else {
                z3 = z2;
                i = 0;
                if (this.N0 && !hh2.Y(this.B0)) {
                    this.Y.o(2131232190, xo6.M0(2131752214, "ChannelSubscribers"), true);
                    c5c c5cVar41 = this.c0;
                    String M017 = xo6.M0(2131752389, null);
                    c5c c5cVar42 = this.d0;
                    if (c5cVar42 != null && c5cVar42.getVisibility() == 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    c5cVar41.o(2131232105, M017, z6);
                } else {
                    c5c c5cVar43 = this.Y;
                    String M018 = xo6.M0(2131752308, "ChannelMembers");
                    c5c c5cVar44 = this.d0;
                    if (c5cVar44 != null && c5cVar44.getVisibility() == 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    c5cVar43.o(2131232190, M018, z4);
                    boolean z23 = this.B0.gigagroup;
                    c5c c5cVar45 = this.c0;
                    if (z23) {
                        String M019 = xo6.M0(2131752389, null);
                        c5c c5cVar46 = this.d0;
                        if (c5cVar46 != null && c5cVar46.getVisibility() == 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        c5cVar45.o(2131232105, M019, z5);
                    } else {
                        c5cVar45.o(2131232291, xo6.M0(2131752262, null), true);
                    }
                }
                this.b0.o(2131232064, xo6.M0(2131752454, "ChannelAdministrators"), true);
            }
            c5c c5cVar47 = this.T;
            if (hh2.w(1, this.B0)) {
                i2 = i;
            } else {
                i2 = 8;
            }
            c5cVar47.setVisibility(i2);
            F0(z3);
            if (this.C0 != null && hh2.y(3, this.B0) && (!t0 || !this.B0.creator)) {
                int i22 = this.C0.invitesCount;
                c5c c5cVar48 = this.a0;
                if (i22 > 0) {
                    c5cVar48.u(xo6.M0(2131748779, "InviteLinks"), Integer.toString(this.C0.invitesCount), false, 2131232219, true);
                } else {
                    c5cVar48.u(xo6.M0(2131748779, "InviteLinks"), "1", false, 2131232219, true);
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
        gq3 gq3Var;
        yo3 yo3Var;
        if (getParentLayout() != null) {
            List fragmentStack = getParentLayout().getFragmentStack();
            int i = 0;
            while (i < fragmentStack.size()) {
                if (fragmentStack.get(i) instanceof yx1) {
                    yx1 yx1Var = (yx1) fragmentStack.get(i);
                    if (yx1Var.getArguments().getLong("chat_id") == this.A0) {
                        ((ActionBarLayout) getParentLayout()).c0(yx1Var, false);
                        yx1Var.clearViews();
                        if (((ActionBarLayout) getParentLayout()).b(i, yx1Var)) {
                            j38.e().j(yx1Var.oa);
                        }
                        if (z && !this.L0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", this.A0);
                            ((ActionBarLayout) getParentLayout()).b(i, new qkc(bundle));
                            i++;
                        }
                    }
                } else if (z && this.L0 && (fragmentStack.get(i) instanceof qkc)) {
                    qkc qkcVar = (qkc) fragmentStack.get(i);
                    if (qkcVar.e() != null && qkcVar.e().id == this.A0) {
                        ((ActionBarLayout) getParentLayout()).c0(qkcVar, false);
                        i--;
                    }
                } else if (z && this.L0 && (fragmentStack.get(i) instanceof gq3) && (gq3Var = (gq3) fragmentStack.get(i)) != null && (yo3Var = gq3Var.K3) != null && yo3Var.c()) {
                    gq3Var.K3.a();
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
            ArrayList<TLRPC.TL_username> arrayList = this.H0.usernames;
            int size = arrayList.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                TLRPC.TL_username tL_username = arrayList.get(i2);
                i2++;
                if (tL_username.active) {
                    i++;
                }
            }
            this.p0.u(xo6.M0(2131752947, null), xo6.a0(null, null, 2131752946, Integer.valueOf(i), Integer.valueOf(this.H0.usernames.size())), false, 2131232219, true);
            return;
        }
        this.p0.u(xo6.M0(2131752948, null), "t.me/" + this.H0.username, false, 2131232219, true);
    }

    public final void F0(boolean z) {
        String str;
        String str2;
        TLRPC.ChatFull O0 = getMessagesController().O0(this.A0);
        boolean V = hh2.V(this.B0);
        TLRPC.ChatReactions chatReactions = this.P0;
        if (chatReactions != null && !(chatReactions instanceof TLRPC.TL_chatReactionsNone)) {
            if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                int i = 0;
                for (int i2 = 0; i2 < tL_chatReactionsSome.reactions.size(); i2++) {
                    TLRPC.Reaction reaction = tL_chatReactionsSome.reactions.get(i2);
                    if (reaction instanceof TLRPC.TL_reactionEmoji) {
                        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) getMediaDataController().r.get(((TLRPC.TL_reactionEmoji) reaction).emoticon);
                        if (tL_availableReaction != null) {
                            if (tL_availableReaction.inactive) {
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
                    if (O0 != null && O0.paid_reactions_available) {
                        i++;
                    }
                    if (i == 0) {
                        str2 = xo6.M0(2131745940, null);
                    } else {
                        str2 = String.valueOf(i);
                    }
                } else {
                    int min = Math.min(getMediaDataController().n.size(), i);
                    if (min == 0) {
                        str2 = xo6.M0(2131745940, null);
                    } else {
                        str2 = xo6.a0(null, null, 2131745945, Integer.valueOf(min), Integer.valueOf(getMediaDataController().n.size()));
                    }
                }
            } else {
                str2 = xo6.M0(2131745947, null);
            }
        } else {
            String M0 = xo6.M0(2131745940, null);
            if (O0 != null && O0.paid_reactions_available) {
                str2 = "1";
            } else {
                str = M0;
                this.T.u(xo6.M0(2131745948, null), str, z, 2131232339, true);
            }
        }
        str = str2;
        this.T.u(xo6.M0(2131745948, null), str, z, 2131232339, true);
    }

    public final void G0(Long l) {
        boolean z;
        TLRPC.Chat chat = this.B0;
        if (chat != null && this.P != null) {
            long j = 0;
            if (l != null) {
                if (l.longValue() >= 0) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = chat.broadcast_messages_allowed;
            }
            if (z) {
                TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(this.B0.linked_monoforum_id));
                if (l != null) {
                    j = l.longValue();
                } else if (N0 != null) {
                    j = N0.send_paid_messages_stars;
                }
                this.P.u(xo6.M0(2131746657, null), djb.j1(false, xo6.a0(null, null, 2131746631, Long.valueOf(j)), 0.66f, null), false, 2131232231, true);
                return;
            }
            this.P.u(xo6.M0(2131746657, null), xo6.M0(2131746647, null), false, 2131232231, true);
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
    public final void U(boolean z, boolean z2) {
        RadialProgressView radialProgressView = this.n;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(0.0f);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(l8c.g6));
        hashSet.add(Integer.valueOf(l8c.qj));
        hashSet.add(Integer.valueOf(l8c.pj));
        hashSet.add(Integer.valueOf(l8c.oj));
        hashSet.add(Integer.valueOf(l8c.O7));
        hashSet.add(Integer.valueOf(l8c.N7));
        hashSet.add(Integer.valueOf(l8c.M7));
        hashSet.add(Integer.valueOf(l8c.L7));
        hashSet.add(Integer.valueOf(l8c.K7));
        hashSet.add(Integer.valueOf(l8c.J7));
        hashSet.add(Integer.valueOf(l8c.I7));
        hashSet.add(Integer.valueOf(l8c.D7));
        hashSet.add(Integer.valueOf(l8c.v6));
        hashSet.add(Integer.valueOf(l8c.V6));
        hashSet.add(Integer.valueOf(l8c.t6));
        hashSet.add(Integer.valueOf(l8c.n8));
        hashSet.add(Integer.valueOf(l8c.u8));
        hashSet.add(Integer.valueOf(l8c.p8));
    }

    @Override
    public final void b0(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        cn.g3(new gl1(this, photoSize2, inputFile, inputFile2, videoSize, photoSize, d, str));
    }

    @Override
    public final android.view.View createView(android.content.Context r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jd2.createView(android.content.Context):android.view.View");
    }

    @Override
    public final void didReceivedNotification(int r13, int r14, java.lang.Object... r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jd2.didReceivedNotification(int, int, java.lang.Object[]):void");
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
    public final boolean f() {
        return true;
    }

    @Override
    public final du8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return this.w.getText().toString();
    }

    @Override
    public final sga getScrollViewForSimpleGlass() {
        return this.y;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        gd2 gd2Var = this.g0;
        int i = l8c.c6;
        arrayList.add(new p9c(gd2Var, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i));
        arrayList.add(new p9c(this.g0, 4, new Class[]{c5c.class}, new String[]{"textView"}, (Drawable[]) null, (o9c) null, l8c.o6));
        arrayList.add(new p9c(this.g0, 0, new Class[]{c5c.class}, new String[]{"imageView"}, (Drawable[]) null, (o9c) null, l8c.p6));
        arrayList.add(new p9c(this.Y, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i));
        arrayList.add(new p9c(this.b0, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i));
        arrayList.add(new p9c(this.a0, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i));
        c5c c5cVar = this.Z;
        if (c5cVar != null) {
            arrayList.add(new p9c(c5cVar, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i));
        }
        arrayList.add(new p9c(this.c0, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i));
        arrayList.add(new p9c(this.d0, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i));
        arrayList.add(new p9c(this.M, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i));
        arrayList.add(new p9c(this.S, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i));
        arrayList.add(new p9c(this.L, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i));
        arrayList.add(new p9c(this.w, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.e6));
        arrayList.add(new p9c(this.w, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.f6));
        LinearLayout linearLayout = this.H;
        int i2 = l8c.X5;
        arrayList.add(new p9c(linearLayout, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i2));
        arrayList.add(new p9c(this.J, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i2));
        arrayList.add(new p9c(this.h0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i2));
        arrayList.add(new p9c((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i2));
        arrayList.add(new p9c(this.W, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i2));
        arrayList.add(new p9c(this.i0, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i));
        arrayList.add(new p9c(this.i0, 4, new Class[]{b7c.class}, new String[]{"textView"}, (Drawable[]) null, (o9c) null, l8c.j7));
        arrayList.add(new p9c((View) null, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i));
        arrayList.add(new p9c(this.T, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i));
        c5c c5cVar2 = this.P;
        if (c5cVar2 != null) {
            arrayList.add(new p9c(c5cVar2, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i));
        }
        c5c c5cVar3 = this.f0;
        if (c5cVar3 != null) {
            arrayList.add(new p9c(c5cVar3, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i));
        }
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final boolean j0(boolean z) {
        g14 g14Var;
        EditTextBoldCursor editTextBoldCursor;
        String str;
        EditTextBoldCursor editTextBoldCursor2;
        String str2;
        String str3 = "";
        if (this.G0 != 0) {
            TLRPC.UserFull userFull = this.I0;
            if (userFull != null && (str2 = userFull.about) != null) {
                str3 = str2;
            }
            g14 g14Var2 = this.w;
            if ((g14Var2 != null && !this.H0.first_name.equals(g14Var2.getText().toString())) || ((editTextBoldCursor2 = this.I) != null && !str3.equals(editTextBoldCursor2.getText().toString()))) {
                if (z) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = xo6.M0(2131743172, null);
                    ef efVar = alertDialog$Builder.a;
                    efVar.V = M0;
                    efVar.X = xo6.M0(2131752926, null);
                    alertDialog$Builder.j(xo6.M0(2131754169, null), new cd2(this, (byte) 0));
                    alertDialog$Builder.g(xo6.M0(2131747142, null), new cd2(this, (byte) 1));
                    showDialog(efVar);
                    return false;
                }
                return false;
            }
            return true;
        }
        TLRPC.ChatFull chatFull = this.C0;
        if (chatFull != null && (str = chatFull.about) != null) {
            str3 = str;
        }
        if ((chatFull != null && hh2.T(this.B0) && this.C0.hidden_prehistory != this.O0) || (((g14Var = this.w) != null && !this.B0.title.equals(g14Var.getText().toString())) || (((editTextBoldCursor = this.I) != null && !str3.equals(editTextBoldCursor.getText().toString())) || this.J0 != this.B0.forum))) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                String M02 = xo6.M0(2131743172, "UserRestrictionsApplyChanges");
                ef efVar2 = alertDialog$Builder2.a;
                efVar2.V = M02;
                if (this.N0) {
                    efVar2.X = xo6.M0(2131752230, "ChannelSettingsChangedAlert");
                } else {
                    efVar2.X = xo6.M0(2131749040, "GroupSettingsChangedAlert");
                }
                alertDialog$Builder2.j(xo6.M0(2131754169, "ApplyTheme"), new cd2(this, (byte) 2));
                alertDialog$Builder2.g(xo6.M0(2131747142, "PassportDiscard"), new cd2(this, (byte) 3));
                showDialog(efVar2);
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
            fi7 fi7Var = (fi7) y50.g(1, arrayList);
            if (!TextUtils.isEmpty(fi7Var.z)) {
                str = fi7Var.z.toString();
            } else if (!TextUtils.isEmpty(fi7Var.v)) {
                str = fi7Var.v.toString();
            } else {
                str = "";
            }
        } else {
            str = null;
        }
        TLRPC.ChatFull chatFull = this.C0;
        if (chatFull != null && !chatFull.has_welcome_messages && str == null) {
            str = xo6.M0(2131742235, null);
        }
        this.j0.u(xo6.M0(2131742241, null), str, false, 2131231939, true);
    }

    public final void m0() {
        al1 al1Var = new al1(-this.B0.id);
        al1Var.p0 = this;
        presentFragment(al1Var);
        pq7.v1(this.currentAccount).d4.edit().putInt("boostingappearance", pq7.v1(this.currentAccount).d4.getInt("boostingappearance", 0) + 1).apply();
    }

    public final void n0(ef efVar, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, long j, ak1 ak1Var) {
        efVar.dismiss();
        if (getParentActivity() == null) {
            return;
        }
        rh6 rh6Var = new rh6(35, this.currentAccount, getResourceProvider(), getParentActivity(), this);
        rh6Var.n1(ak1Var);
        rh6Var.m1(tL_premium_boostsStatus, true);
        rh6Var.o1(j);
        TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(-j));
        if (N0 != null) {
            rh6Var.K2 = new c12(this, N0, (byte) 25);
        }
        showDialog(rh6Var);
    }

    public final void o0(FrameLayout frameLayout, View view) {
        SpannableStringBuilder W2;
        if (!this.K0) {
            TLRPC.ChatFull chatFull = this.C0;
            if (chatFull != null && chatFull.linked_chat_id != 0) {
                W2 = cn.W2(xo6.M0(2131752205, "ChannelTopicsDiscussionForbidden"));
            } else {
                W2 = cn.W2(xo6.G(getMessagesController().r4.D1.f(), "ChannelTopicsForbidden", new Object[0]));
            }
            d61.b0(this).Q(2131624307, 36, W2).j();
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
        pr0 pr0Var = new pr0(this, view, (byte) 1);
        eVar.c = z;
        eVar.d = z2;
        eVar.e = z3;
        eVar.h = pr0Var;
        presentFragment((e) eVar);
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        this.s.h(i, i2, intent);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        g14 g14Var = this.w;
        if (g14Var != null && g14Var.e) {
            if (z) {
                g14Var.m(true);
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
            undoView.d(0, true);
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jd2.onFragmentCreate():boolean");
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        m06 m06Var = this.s;
        if (m06Var != null) {
            m06Var.c();
        }
        if (this.B0 != null) {
            getNotificationCenter().n(this, j38.V);
            getNotificationCenter().n(this, j38.A5);
            getNotificationCenter().n(this, j38.g5);
            getNotificationCenter().n(this, j38.S3);
        } else {
            getNotificationCenter().n(this, j38.G0);
            if (this.H0.bot) {
                getNotificationCenter().n(this, j38.I3);
            }
        }
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, j38.A1);
        getNotificationCenter().n(this, j38.d1);
        g14 g14Var = this.w;
        if (g14Var != null) {
            g14Var.q();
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
            ((rn) obj).n(null);
        }
        g14 g14Var = this.w;
        if (g14Var != null) {
            g14Var.u();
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
        g14 g14Var = this.w;
        if (g14Var != null) {
            g14Var.v();
            this.w.getEditText().requestFocus();
        }
        B0();
        cn.Z2(getParentActivity(), this.classGuid);
        C0(true, true);
        this.s.k();
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            EditTextBoldCursor editTextBoldCursor = this.I;
            if (editTextBoldCursor != null) {
                n9c.l(editTextBoldCursor, 30, l8c.A6, null);
            }
            ge0 ge0Var = this.e;
            if (ge0Var != null) {
                ge0Var.invalidate();
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    public final void p0() {
        int i = this.currentAccount;
        TL_bots.BotVerifierSettings botVerifierSettings = this.I0.bot_info.verifier_settings;
        e T = LaunchActivity.T();
        if (T == null) {
            return;
        }
        Bundle k = rl4.k(16, "onlySelect", "dialogsType", true);
        k.putBoolean("resetDelegate", false);
        gq3 gq3Var = new gq3(k);
        gq3Var.setCurrentAccount(i);
        gq3Var.H2 = new bh(gq3Var, i, this.G0, botVerifierSettings);
        T.presentFragment(gq3Var);
    }

    public final void q0(long j, long j2) {
        pq7.v1(this.currentAccount).c3(j, j2, true, false, new pc2(this, (byte) 1));
    }

    public final void r0() {
        this.T0 = true;
        j38 f = j38.f(this.currentAccount);
        int i = pq7.A5;
        f.k(2, 2);
    }

    @Override
    public final void restoreSelfArgs(Bundle bundle) {
        m06 m06Var = this.s;
        if (m06Var != null) {
            m06Var.f = bundle.getString("path");
        }
    }

    public final void s0() {
        this.z0 = null;
        long j = this.G0;
        if (j == 0) {
            pq7.v1(this.currentAccount).z(this.A0, null, null, null, null, 0.0d, null, null, null, null);
        } else {
            TLMethod_photos_updateProfilePhoto tLMethod_photos_updateProfilePhoto = new TLMethod_photos_updateProfilePhoto();
            tLMethod_photos_updateProfilePhoto.bot = getMessagesController().r1(j);
            tLMethod_photos_updateProfilePhoto.id = new TLRPC.TL_inputPhotoEmpty();
            getConnectionsManager().sendRequest(tLMethod_photos_updateProfilePhoto, new bd2(this, (byte) 2));
        }
        A0(false, true);
        ge0 ge0Var = this.e;
        Object obj = this.H0;
        if (obj == null) {
            obj = this.B0;
        }
        ge0Var.m(null, null, this.r, obj);
        this.W0.I(0);
        this.g0.e.d();
    }

    @Override
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        m06 m06Var = this.s;
        if (m06Var != null && (str = m06Var.f) != null) {
            bundle.putString("path", str);
        }
        g14 g14Var = this.w;
        if (g14Var != null) {
            String obj = g14Var.getText().toString();
            if (obj.length() != 0) {
                bundle.putString("nameTextView", obj);
            }
        }
    }

    public final void t0() {
        TLMethod_messages_getExportedChatInvites tLMethod_messages_getExportedChatInvites = new TLMethod_messages_getExportedChatInvites();
        tLMethod_messages_getExportedChatInvites.peer = getMessagesController().m1(-this.A0);
        tLMethod_messages_getExportedChatInvites.admin_id = getMessagesController().t1(getUserConfig().f());
        tLMethod_messages_getExportedChatInvites.limit = 0;
        getConnectionsManager().sendRequest(tLMethod_messages_getExportedChatInvites, new bd2(this, (byte) 0));
    }

    public final void u0() {
        boolean z;
        if (this.z0 != null) {
            z = true;
        } else {
            z = false;
        }
        this.s.n(z, new dd2(this, (byte) 0), new n1(this, (byte) 18), 0);
        this.W0.I(0);
        this.W0.L(43);
        this.g0.e.d();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void w0() {
        g14 g14Var;
        boolean z;
        boolean z2;
        String str;
        String str2;
        if (!this.S0 && (g14Var = this.w) != null) {
            if (g14Var.a.length() == 0) {
                Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
                if (vibrator != null) {
                    vibrator.vibrate(200L);
                }
                cn.D3(this.w);
                return;
            }
            boolean z3 = true;
            this.S0 = true;
            String str3 = "";
            if (this.H0 != null) {
                TLMethod_bots_setBotInfo tLMethod_bots_setBotInfo = new TLMethod_bots_setBotInfo();
                tLMethod_bots_setBotInfo.bot = getMessagesController().t1(this.H0);
                tLMethod_bots_setBotInfo.lang_code = "";
                if (!this.H0.first_name.equals(this.w.getText().toString())) {
                    tLMethod_bots_setBotInfo.name = this.w.getText().toString();
                }
                TLRPC.UserFull userFull = this.I0;
                if (userFull != null && (str2 = userFull.about) != null) {
                    str3 = str2;
                }
                EditTextBoldCursor editTextBoldCursor = this.I;
                if (editTextBoldCursor != null && !str3.equals(editTextBoldCursor.getText().toString())) {
                    tLMethod_bots_setBotInfo.about = this.I.getText().toString();
                }
                this.b = new ef(3, null, getParentActivity());
                this.b.setOnCancelListener(new cw0(this, getConnectionsManager().sendRequest(tLMethod_bots_setBotInfo, new ln(this, tLMethod_bots_setBotInfo, (byte) 20)), (byte) 4));
                this.b.show();
            } else if (!hh2.T(this.B0) && (!this.O0 || this.J0)) {
                getMessagesController().R(getParentActivity(), this.A0, this, new cd2(this, (byte) 6), null);
            } else {
                if (this.C0 != null && hh2.T(this.B0)) {
                    TLRPC.ChatFull chatFull = this.C0;
                    boolean z4 = chatFull.hidden_prehistory;
                    boolean z5 = this.O0;
                    if (z4 != z5) {
                        chatFull.hidden_prehistory = z5;
                        getMessagesController().u5(this.A0, this.O0);
                    }
                }
                if (this.s.g()) {
                    this.R0 = true;
                    ef efVar = new ef(3, null, getParentActivity());
                    this.b = efVar;
                    efVar.setOnCancelListener(new zu0(this, (byte) 6));
                    this.b.show();
                    return;
                }
                if (!this.B0.title.equals(this.w.getText().toString())) {
                    getMessagesController().A(this.A0, this.w.getText().toString(), null);
                }
                TLRPC.ChatFull chatFull2 = this.C0;
                if (chatFull2 != null && (str = chatFull2.about) != null) {
                    str3 = str;
                }
                EditTextBoldCursor editTextBoldCursor2 = this.I;
                if (editTextBoldCursor2 != null && !str3.equals(editTextBoldCursor2.getText().toString())) {
                    pq7 messagesController = getMessagesController();
                    long j = this.A0;
                    String obj = this.I.getText().toString();
                    TLRPC.ChatFull chatFull3 = this.C0;
                    messagesController.getClass();
                    TLMethod_messages_editChatAbout tLMethod_messages_editChatAbout = new TLMethod_messages_editChatAbout();
                    tLMethod_messages_editChatAbout.peer = messagesController.m1(-j);
                    tLMethod_messages_editChatAbout.about = obj;
                    messagesController.getConnectionsManager().sendRequest(tLMethod_messages_editChatAbout, new zi5(messagesController, chatFull3, obj, (byte) 23), 64);
                }
                boolean z6 = this.J0;
                TLRPC.Chat chat = this.B0;
                boolean z7 = chat.forum;
                if (z6 != z7 || this.L0 != chat.forum_tabs || this.M0 != chat.forum_sidebar) {
                    if (this.L0 != chat.forum_tabs) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (this.M0 != chat.forum_sidebar) {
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
                            if ((fragmentStack.get(i) instanceof yx1) && ((yx1) fragmentStack.get(i)).getArguments().getLong("chat_id") == this.A0) {
                                ((ActionBarLayout) getParentLayout()).a0(i);
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", this.A0);
                                hx5 parentLayout = getParentLayout();
                                HashSet hashSet = qkc.v1;
                                ((ActionBarLayout) parentLayout).b(i, qkc.N0(getMessagesController(), getMessagesStorage(), bundle));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jd2.x0():void");
    }

    public final void y0(TLRPC.ChatFull chatFull) {
        boolean z;
        rn rnVar;
        this.C0 = chatFull;
        if (chatFull != null) {
            TLRPC.Chat chat = this.B0;
            if (chat == null) {
                chat = getMessagesController().N0(Long.valueOf(this.A0));
                this.B0 = chat;
            }
            if (hh2.T(chat) && !this.C0.hidden_prehistory) {
                z = false;
            } else {
                z = true;
            }
            this.O0 = z;
            this.P0 = this.C0.available_reactions;
            this.U0.clear();
            ArrayList arrayList = this.U0;
            TLRPC.Chat chat2 = this.B0;
            TLRPC.ChatFull chatFull2 = this.C0;
            ArrayList arrayList2 = new ArrayList();
            if (chatFull2 != null && hh2.V(chat2)) {
                TLRPC.ChatReactions chatReactions = chatFull2.available_reactions;
                if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                    ArrayList<TLRPC.Reaction> arrayList3 = ((TLRPC.TL_chatReactionsSome) chatReactions).reactions;
                    int size = arrayList3.size();
                    int i = 0;
                    while (i < size) {
                        TLRPC.Reaction reaction = arrayList3.get(i);
                        i++;
                        TLRPC.Reaction reaction2 = reaction;
                        if (reaction2 instanceof TLRPC.TL_reactionEmoji) {
                            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) x57.e0(hwc.w0).r.get(((TLRPC.TL_reactionEmoji) reaction2).emoticon);
                            if (tL_availableReaction != null) {
                                rnVar = rn.l(hwc.w0, rn.f(), tL_availableReaction.activate_animation);
                            }
                        } else if (reaction2 instanceof TLRPC.TL_reactionCustomEmoji) {
                            rnVar = rn.m(hwc.w0, ((TLRPC.TL_reactionCustomEmoji) reaction2).document_id, null, rn.f());
                        } else {
                            rnVar = null;
                        }
                        if (rnVar != null) {
                            arrayList2.add(rnVar);
                            rnVar.a(null);
                        }
                    }
                } else if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                    ArrayList arrayList4 = x57.e0(hwc.w0).n;
                    int size2 = arrayList4.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj = arrayList4.get(i2);
                        i2++;
                        TLRPC.TL_availableReaction tL_availableReaction2 = (TLRPC.TL_availableReaction) obj;
                        if (tL_availableReaction2 != null) {
                            rn l = rn.l(hwc.w0, rn.f(), tL_availableReaction2.activate_animation);
                            arrayList2.add(l);
                            l.a(null);
                        }
                    }
                }
            }
            arrayList.addAll(arrayList2);
            if (this.e0 != null && getMessagesController().r4.R2.f && hh2.V(this.B0)) {
                this.e0.setVisibility(0);
            }
        }
        k0();
    }

    public final void z0(TLRPC.UserFull userFull) {
        TL_bots.BotInfo botInfo;
        int i;
        TL_bots.BotInfo botInfo2;
        boolean z;
        TL_payments.starRefProgram starrefprogram;
        String format;
        TLRPC.User a2;
        this.I0 = userFull;
        if (userFull != null) {
            if (this.H0 == null) {
                long j = this.G0;
                if (j == 0) {
                    a2 = null;
                } else {
                    a2 = getMessagesController().a2(Long.valueOf(j));
                }
                this.H0 = a2;
            }
            c5c c5cVar = this.s0;
            int i2 = 0;
            if (c5cVar != null) {
                if (this.I0 == null) {
                    z = true;
                } else {
                    z = false;
                }
                c5cVar.h(45, z, true);
                TLRPC.UserFull userFull2 = this.I0;
                if (userFull2 != null) {
                    c5c c5cVar2 = this.s0;
                    if (userFull2.starref_program == null) {
                        format = xo6.M0(2131754330, null);
                    } else {
                        format = String.format(Locale.US, "%.1f%%", Float.valueOf(starrefprogram.commission_permille / 10.0f));
                    }
                    c5cVar2.w(format, false);
                }
            }
            c5c c5cVar3 = this.y0;
            if (c5cVar3 != null) {
                TLRPC.UserFull userFull3 = this.I0;
                if (userFull3 != null && (botInfo2 = userFull3.bot_info) != null && botInfo2.verifier_settings != null) {
                    i = 0;
                } else {
                    i = 8;
                }
                c5cVar3.setVisibility(i);
            }
            s5c s5cVar = this.x0;
            if (s5cVar != null) {
                TLRPC.UserFull userFull4 = this.I0;
                if (userFull4 == null || (botInfo = userFull4.bot_info) == null || botInfo.verifier_settings == null) {
                    i2 = 8;
                }
                s5cVar.setVisibility(i2);
            }
        }
    }

    @Override
    public final void a0() {
    }
}
