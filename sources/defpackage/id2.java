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
public class id2 extends e implements h06, r28 {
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
    public qua K;
    public boolean K0;
    public w3c L;
    public boolean L0;
    public w3c M;
    public boolean M0;
    public w3c N;
    public boolean N0;
    public w3c O;
    public boolean O0;
    public w3c P;
    public TLRPC.ChatReactions P0;
    public fj8 Q;
    public TL_stories.TL_premium_boostsStatus Q0;
    public w3c R;
    public boolean R0;
    public w3c S;
    public boolean S0;
    public w3c T;
    public boolean T0;
    public m4c U;
    public final ArrayList U0;
    public w3c V;
    public final ed2 V0;
    public LinearLayout W;
    public vi9 W0;
    public LinearLayout X;
    public ValueAnimator X0;
    public w3c Y;
    public w3c Z;
    public y3b a;
    public w3c a0;
    public ef b;
    public w3c b0;
    public UndoView c;
    public w3c c0;
    public LinearLayout d;
    public w3c d0;
    public ge0 e;
    public w3c e0;
    public cb1 f;
    public w3c f0;
    public fd2 g0;
    public AnimatorSet h;
    public FrameLayout h0;
    public u5c i0;
    public w3c j0;
    public w3c k0;
    public qs2 l0;
    public m4c m0;
    public RadialProgressView n;
    public w3c n0;
    public m4c o0;
    public w3c p0;
    public w3c q0;
    public final le0 r;
    public w3c r0;
    public final i06 s;
    public w3c s0;
    public w3c t0;
    public w3c u0;
    public w3c v0;
    public e14 w;
    public m4c w0;
    public t1 x;
    public m4c x0;
    public tfa y;
    public w3c y0;
    public TLRPC.FileLocation z0;

    public id2(Bundle bundle) {
        super(bundle);
        int i;
        this.U0 = new ArrayList();
        this.V0 = new ed2(this);
        this.r = new le0((z6c) null);
        this.A0 = bundle.getLong("chat_id", 0L);
        this.G0 = bundle.getLong("user_id", 0L);
        if (this.A0 != 0) {
            TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(this.A0));
            if (O0 != null && fh2.V(O0)) {
                i = 1;
            } else {
                i = 2;
            }
            this.s = new i06(i, true, true);
            return;
        }
        this.s = new i06(0, false, false);
    }

    public static v3b g0(id2 id2Var) {
        return id2Var.simpleActionBar;
    }

    public static v3b h0(id2 id2Var) {
        return id2Var.simpleActionBar;
    }

    public static SpannableStringBuilder i0(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.append((CharSequence) "  d");
        co4 co4Var = new co4(10);
        co4Var.a.setTypeface(cn.r1("fonts/num.otf"));
        co4Var.f = d7c.v0(null, d7c.uk, false);
        co4Var.n = false;
        spannableStringBuilder.setSpan(co4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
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
        w3c w3cVar;
        w3c w3cVar2;
        boolean z;
        wj8 wj8Var;
        int u0;
        boolean o;
        int i;
        ArrayList<Integer> arrayList;
        int i2;
        int i3;
        fj8 fj8Var = this.Q;
        if (fj8Var != null) {
            TLRPC.Chat chat = this.B0;
            w3c w3cVar3 = this.S;
            if ((w3cVar3 != null && w3cVar3.getVisibility() == 0) || (((w3cVar = this.V) != null && w3cVar.getVisibility() == 0) || ((fh2.n0(this.B0) && fh2.N(this.B0)) || ((w3cVar2 = this.R) != null && w3cVar2.getVisibility() == 0)))) {
                z = true;
            } else {
                z = false;
            }
            Paint paint = fj8Var.n;
            int i4 = fj8Var.a;
            z6c z6cVar = fj8Var.d;
            if (chat != null) {
                fj8Var.w = z;
                sp7 sp7Var = null;
                fj8Var.r = new t3c(s24.m(chat.title, d7c.i2.getFontMetricsInt(), false, null, 0), 13.0f, cn.o());
                wj8 wj8Var2 = fj8Var.x;
                if (wj8Var2 != null) {
                    wj8Var2.e(null);
                }
                TLRPC.EmojiStatus emojiStatus = chat.emoji_status;
                if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
                    int i5 = wj8.j;
                    int i6 = tL_emojiStatusCollectible.center_color | (-16777216);
                    wj8Var = new wj8(i6, i6, i6, tL_emojiStatusCollectible.document_id);
                    fj8Var.x = wj8Var;
                } else {
                    if (fh2.I(chat) >= 0) {
                        wj8 c = wj8.c(i4, fh2.I(chat));
                        c.a = cn.M(11.0f);
                        c.d();
                        wj8Var = c;
                    } else {
                        wj8Var = null;
                    }
                    fj8Var.x = wj8Var;
                }
                if (wj8Var != null) {
                    wj8Var.e(fj8Var);
                }
                TLRPC.PeerColor peerColor = chat.color;
                if (peerColor instanceof TLRPC.TL_peerColorCollectible) {
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible = (TLRPC.TL_peerColorCollectible) peerColor;
                    if (z6cVar != null) {
                        o = z6cVar.a();
                    } else {
                        o = d7c.I.o();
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
                    fj8Var.r.m(i);
                    paint.setColor(d7c.q1(0.1f, i));
                    wj8 wj8Var3 = new wj8(intValue, i2, i3, tL_peerColorCollectible.gift_emoji_id);
                    wj8Var3.a = cn.M(11.0f);
                    wj8Var3.d();
                    fj8Var.y = wj8Var3;
                    wj8Var3.e(fj8Var);
                    return;
                }
                int F = fh2.F(chat);
                if (F < 7) {
                    int i7 = d7c.l8[F];
                    fj8Var.s = i7;
                    u0 = d7c.u0(i7, z6cVar);
                } else {
                    tp7 tp7Var = cq7.w1(yuc.w0).K3;
                    if (tp7Var != null) {
                        sp7Var = tp7Var.d(F);
                    }
                    if (sp7Var != null) {
                        fj8Var.s = -1;
                        u0 = sp7Var.f();
                    } else {
                        int i8 = d7c.l8[0];
                        fj8Var.s = i8;
                        u0 = d7c.u0(i8, z6cVar);
                    }
                }
                fj8Var.r.m(u0);
                paint.setColor(d7c.q1(0.1f, u0));
                wj8 a = wj8.a(i4, F);
                a.a = cn.M(11.0f);
                a.d();
                fj8Var.y = a;
                a.e(fj8Var);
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
        w3c w3cVar;
        TLRPC.ChatFull chatFull;
        String str2;
        int i10;
        String M0;
        w3c w3cVar2;
        w3c w3cVar3;
        boolean z13;
        w3c w3cVar4;
        w3c w3cVar5;
        boolean z14;
        String str3;
        int i11;
        String format;
        w3c w3cVar6;
        w3c w3cVar7;
        boolean z15;
        boolean z16;
        boolean z17;
        int i12;
        int i13;
        w3c w3cVar8;
        w3c w3cVar9;
        w3c w3cVar10;
        TLRPC.Chat O0;
        if (z && (O0 = getMessagesController().O0(Long.valueOf(this.A0))) != null) {
            this.B0 = O0;
        }
        boolean t0 = fh2.t0(this.B0);
        m4c m4cVar = this.U;
        if (m4cVar != null) {
            if (this.M == null && this.N == null && (((w3cVar8 = this.O) == null || w3cVar8.getVisibility() != 0) && (((w3cVar9 = this.S) == null || w3cVar9.getVisibility() != 0) && ((w3cVar10 = this.L) == null || w3cVar10.getVisibility() != 0)))) {
                i13 = 8;
            } else {
                i13 = 0;
            }
            m4cVar.setVisibility(i13);
        }
        w3c w3cVar11 = this.d0;
        if (w3cVar11 != null) {
            if (fh2.T(this.B0)) {
                i12 = 0;
            } else {
                i12 = 8;
            }
            w3cVar11.setVisibility(i12);
        }
        w3c w3cVar12 = this.O;
        if (w3cVar12 != null) {
            TLRPC.ChatFull chatFull2 = this.C0;
            if (chatFull2 != null && (this.N0 || chatFull2.linked_chat_id != 0)) {
                w3cVar12.setVisibility(0);
                if (this.C0.linked_chat_id == 0) {
                    this.O.u(uo6.M0(2131751312, "Discussion"), uo6.M0(2131751304, "DiscussionInfoShort"), false, 2131232127, true);
                } else {
                    TLRPC.Chat O02 = getMessagesController().O0(Long.valueOf(this.C0.linked_chat_id));
                    if (O02 == null) {
                        this.O.setVisibility(8);
                    } else if (this.N0) {
                        String K = fh2.K(O02, false);
                        boolean isEmpty = TextUtils.isEmpty(K);
                        w3c w3cVar13 = this.O;
                        if (isEmpty) {
                            w3cVar13.u(uo6.M0(2131751312, "Discussion"), O02.title, false, 2131232127, true);
                        } else {
                            w3cVar13.u(uo6.M0(2131751312, "Discussion"), y50.i("@", K), false, 2131232127, true);
                        }
                    } else {
                        String K2 = fh2.K(O02, false);
                        boolean isEmpty2 = TextUtils.isEmpty(K2);
                        w3c w3cVar14 = this.O;
                        if (isEmpty2) {
                            String M02 = uo6.M0(2131748522, "LinkedChannel");
                            String str4 = O02.title;
                            w3c w3cVar15 = this.V;
                            if (w3cVar15 != null && w3cVar15.getVisibility() == 0) {
                                z17 = true;
                            } else {
                                z17 = false;
                            }
                            w3cVar14.u(M02, str4, false, 2131232103, z17);
                        } else {
                            String M03 = uo6.M0(2131748522, "LinkedChannel");
                            String i14 = y50.i("@", K2);
                            w3c w3cVar16 = this.V;
                            if (w3cVar16 != null && w3cVar16.getVisibility() == 0) {
                                z16 = true;
                            } else {
                                z16 = false;
                            }
                            w3cVar14.u(M03, i14, false, 2131232103, z16);
                        }
                    }
                }
            } else {
                w3cVar12.setVisibility(8);
            }
        }
        w3c w3cVar17 = this.L;
        if (w3cVar17 != null) {
            TLRPC.ChatFull chatFull3 = this.C0;
            if (chatFull3 != null && chatFull3.can_set_location) {
                w3cVar17.setVisibility(0);
                TLRPC.ChannelLocation channelLocation = this.C0.location;
                boolean z18 = channelLocation instanceof TLRPC.TL_channelLocation;
                w3c w3cVar18 = this.L;
                if (z18) {
                    w3cVar18.q(uo6.M0(2131753914, "AttachLocation"), ((TLRPC.TL_channelLocation) channelLocation).address, z2, true);
                } else {
                    w3cVar18.q(uo6.M0(2131753914, "AttachLocation"), "Unknown address", z2, true);
                }
            } else {
                w3cVar17.setVisibility(8);
            }
        }
        if (this.M != null) {
            TLRPC.ChatFull chatFull4 = this.C0;
            if (chatFull4 != null && (chatFull4.location instanceof TLRPC.TL_channelLocation)) {
                if (!t0) {
                    format = uo6.M0(2131743378, "TypeLocationGroupEdit");
                } else {
                    format = String.format(y50.k(new StringBuilder("https://"), getMessagesController().S2, "/%s"), fh2.K(this.B0, false));
                }
                String str5 = format;
                w3c w3cVar19 = this.M;
                String M04 = uo6.M0(2131743379, "TypeLocationGroup");
                w3c w3cVar20 = this.S;
                if ((w3cVar20 != null && w3cVar20.getVisibility() == 0) || (((w3cVar6 = this.O) != null && w3cVar6.getVisibility() == 0) || ((w3cVar7 = this.V) != null && w3cVar7.getVisibility() == 0))) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                w3cVar19.u(M04, str5, false, 2131232103, z15);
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
                    M0 = uo6.M0(i11, str3);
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
                    M0 = uo6.M0(i10, str2);
                }
                String str6 = M0;
                boolean z20 = this.N0;
                w3c w3cVar21 = this.M;
                if (z20) {
                    String M05 = uo6.M0(2131752201, "ChannelType");
                    w3c w3cVar22 = this.S;
                    if ((w3cVar22 != null && w3cVar22.getVisibility() == 0) || (((w3cVar4 = this.O) != null && w3cVar4.getVisibility() == 0) || ((w3cVar5 = this.V) != null && w3cVar5.getVisibility() == 0))) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    w3cVar21.u(M05, str6, false, 2131232103, z14);
                } else {
                    String M06 = uo6.M0(2131749034, "GroupType");
                    w3c w3cVar23 = this.S;
                    if ((w3cVar23 != null && w3cVar23.getVisibility() == 0) || (((w3cVar2 = this.O) != null && w3cVar2.getVisibility() == 0) || ((w3cVar3 = this.V) != null && w3cVar3.getVisibility() == 0))) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    w3cVar21.u(M06, str6, false, 2131232190, z13);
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
            String M07 = uo6.M0(i8, str);
            w3c w3cVar24 = this.S;
            String M08 = uo6.M0(2131752153, "ChatHistoryShort");
            if (this.V != null) {
                z11 = true;
            } else {
                z11 = false;
            }
            w3cVar24.u(M08, M07, z2, 2131232127, z11);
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
                        this.S.setTranslationY((-w3cVar.getHeight()) / 2.0f);
                    }
                    this.S.setVisibility(0);
                    for (int i17 = 0; i17 < arrayList.size(); i17++) {
                        ((View) arrayList.get(i17)).setTranslationY((1.0f - this.S.getAlpha()) * (-this.S.getHeight()));
                    }
                    w3c w3cVar25 = this.S;
                    if (z2) {
                        float alpha = w3cVar25.getAlpha();
                        if (z12) {
                            f3 = 1.0f;
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(alpha, f3);
                        this.X0 = ofFloat;
                        ofFloat.addUpdateListener(new gm(this, arrayList, (byte) 9));
                        this.X0.addListener(new qy(this, z12, arrayList, (byte) 2));
                        this.X0.setDuration(320L);
                        this.X0.setInterpolator(k93.h);
                        this.X0.start();
                    } else {
                        if (z12) {
                            f = 1.0f;
                        } else {
                            f = 0.0f;
                        }
                        w3cVar25.setAlpha(f);
                        w3c w3cVar26 = this.S;
                        float f5 = (-w3cVar26.getHeight()) / 2.0f;
                        if (z12) {
                            f2 = 0.0f;
                        } else {
                            f2 = 1.0f;
                        }
                        w3cVar26.setTranslationY(f5 * f2);
                        w3c w3cVar27 = this.S;
                        if (!z12) {
                            f4 = 0.0f;
                        }
                        w3cVar27.setScaleY((f4 * 0.8f) + 0.2f);
                        w3c w3cVar28 = this.S;
                        if (z12) {
                            i9 = 0;
                        } else {
                            i9 = 8;
                        }
                        w3cVar28.setVisibility(i9);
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
                w3c w3cVar29 = this.Z;
                if (w3cVar29 != null) {
                    if (w3cVar29.getParent() == null) {
                        i = 0;
                        this.W.addView(this.Z, this.W.indexOfChild(this.Y) + 1, eff.o(-1, -2));
                    } else {
                        i = 0;
                    }
                    w3c w3cVar30 = this.Z;
                    if (this.C0.requests_pending > 0) {
                        i7 = i;
                    } else {
                        i7 = 8;
                    }
                    w3cVar30.setVisibility(i7);
                } else {
                    i = 0;
                }
                if (this.N0 && !fh2.Y(this.B0)) {
                    w3c w3cVar31 = this.Y;
                    String M09 = uo6.M0(2131752214, "ChannelSubscribers");
                    Object[] objArr = new Object[1];
                    objArr[i] = Integer.valueOf(this.C0.participants_count);
                    w3cVar31.u(M09, String.format("%d", objArr), false, 2131232190, true);
                    w3c w3cVar32 = this.c0;
                    CharSequence M010 = uo6.M0(2131752389, null);
                    TLRPC.ChatFull chatFull5 = this.C0;
                    Object[] objArr2 = new Object[1];
                    objArr2[i] = Integer.valueOf(Math.max(chatFull5.banned_count, chatFull5.kicked_count));
                    CharSequence format2 = String.format("%d", objArr2);
                    w3c w3cVar33 = this.d0;
                    if (w3cVar33 != null && w3cVar33.getVisibility() == 0) {
                        z10 = 1;
                    } else {
                        z10 = i;
                    }
                    w3cVar32.u(M010, format2, false, 2131232430, z10);
                    z3 = z2;
                } else {
                    boolean T = fh2.T(this.B0);
                    w3c w3cVar34 = this.Y;
                    if (T) {
                        CharSequence M011 = uo6.M0(2131752308, "ChannelMembers");
                        Object[] objArr3 = new Object[1];
                        objArr3[i] = Integer.valueOf(this.C0.participants_count);
                        w3cVar34.u(M011, String.format("%d", objArr3), false, 2131232190, true);
                    } else {
                        CharSequence M012 = uo6.M0(2131752308, "ChannelMembers");
                        Object[] objArr4 = new Object[1];
                        objArr4[i] = Integer.valueOf(this.C0.participants.participants.size());
                        CharSequence format3 = String.format("%d", objArr4);
                        if (this.Z.getVisibility() == 0) {
                            z7 = 1;
                        } else {
                            z7 = i;
                        }
                        w3cVar34.u(M012, format3, false, 2131232190, z7);
                    }
                    TLRPC.Chat chat = this.B0;
                    if (chat.gigagroup && !fh2.Y(chat)) {
                        w3c w3cVar35 = this.c0;
                        CharSequence M013 = uo6.M0(2131752389, null);
                        TLRPC.ChatFull chatFull6 = this.C0;
                        Object[] objArr5 = new Object[1];
                        objArr5[i] = Integer.valueOf(Math.max(chatFull6.banned_count, chatFull6.kicked_count));
                        CharSequence format4 = String.format("%d", objArr5);
                        w3c w3cVar36 = this.d0;
                        if (w3cVar36 != null && w3cVar36.getVisibility() == 0) {
                            z9 = 1;
                        } else {
                            z9 = i;
                        }
                        w3cVar35.u(M013, format4, false, 2131232430, z9);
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
                            i4 = ok2.w0(tL_chatBannedRights) + i19;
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
                        w3c w3cVar37 = this.c0;
                        String M014 = uo6.M0(2131752262, null);
                        Integer valueOf = Integer.valueOf(i4);
                        Integer valueOf2 = Integer.valueOf(i5);
                        Object[] objArr6 = new Object[2];
                        objArr6[i] = valueOf;
                        objArr6[1] = valueOf2;
                        w3cVar37.u(M014, String.format("%d/%d", objArr6), z2, 2131232291, true);
                        z3 = z2;
                    }
                    w3c w3cVar38 = this.Z;
                    if (w3cVar38 != null) {
                        CharSequence M015 = uo6.M0(2131748274, "MemberRequests");
                        Object[] objArr7 = new Object[1];
                        objArr7[i] = Integer.valueOf(this.C0.requests_pending);
                        CharSequence format5 = String.format("%d", objArr7);
                        w3c w3cVar39 = this.d0;
                        if (w3cVar39 != null && w3cVar39.getVisibility() == 0) {
                            z8 = 1;
                        } else {
                            z8 = i;
                        }
                        w3cVar38.u(M015, format5, false, 2131232355, z8);
                    }
                }
                w3c w3cVar40 = this.b0;
                String M016 = uo6.M0(2131752454, "ChannelAdministrators");
                boolean T2 = fh2.T(this.B0);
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
                w3cVar40.u(M016, String.format("%d", objArr8), false, 2131232064, true);
            } else {
                z3 = z2;
                i = 0;
                if (this.N0 && !fh2.Y(this.B0)) {
                    this.Y.o(2131232190, uo6.M0(2131752214, "ChannelSubscribers"), true);
                    w3c w3cVar41 = this.c0;
                    String M017 = uo6.M0(2131752389, null);
                    w3c w3cVar42 = this.d0;
                    if (w3cVar42 != null && w3cVar42.getVisibility() == 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    w3cVar41.o(2131232105, M017, z6);
                } else {
                    w3c w3cVar43 = this.Y;
                    String M018 = uo6.M0(2131752308, "ChannelMembers");
                    w3c w3cVar44 = this.d0;
                    if (w3cVar44 != null && w3cVar44.getVisibility() == 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    w3cVar43.o(2131232190, M018, z4);
                    boolean z23 = this.B0.gigagroup;
                    w3c w3cVar45 = this.c0;
                    if (z23) {
                        String M019 = uo6.M0(2131752389, null);
                        w3c w3cVar46 = this.d0;
                        if (w3cVar46 != null && w3cVar46.getVisibility() == 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        w3cVar45.o(2131232105, M019, z5);
                    } else {
                        w3cVar45.o(2131232291, uo6.M0(2131752262, null), true);
                    }
                }
                this.b0.o(2131232064, uo6.M0(2131752454, "ChannelAdministrators"), true);
            }
            w3c w3cVar47 = this.T;
            if (fh2.w(1, this.B0)) {
                i2 = i;
            } else {
                i2 = 8;
            }
            w3cVar47.setVisibility(i2);
            F0(z3);
            if (this.C0 != null && fh2.y(3, this.B0) && (!t0 || !this.B0.creator)) {
                int i22 = this.C0.invitesCount;
                w3c w3cVar48 = this.a0;
                if (i22 > 0) {
                    w3cVar48.u(uo6.M0(2131748782, "InviteLinks"), Integer.toString(this.C0.invitesCount), false, 2131232219, true);
                } else {
                    w3cVar48.u(uo6.M0(2131748782, "InviteLinks"), "1", false, 2131232219, true);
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
        eq3 eq3Var;
        wo3 wo3Var;
        if (getParentLayout() != null) {
            List fragmentStack = getParentLayout().getFragmentStack();
            int i = 0;
            while (i < fragmentStack.size()) {
                if (fragmentStack.get(i) instanceof wx1) {
                    wx1 wx1Var = (wx1) fragmentStack.get(i);
                    if (wx1Var.getArguments().getLong("chat_id") == this.A0) {
                        ((ActionBarLayout) getParentLayout()).c0(wx1Var, false);
                        wx1Var.clearViews();
                        if (((ActionBarLayout) getParentLayout()).b(i, wx1Var)) {
                            v28.e().j(wx1Var.oa);
                        }
                        if (z && !this.L0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", this.A0);
                            ((ActionBarLayout) getParentLayout()).b(i, new gjc(bundle));
                            i++;
                        }
                    }
                } else if (z && this.L0 && (fragmentStack.get(i) instanceof gjc)) {
                    gjc gjcVar = (gjc) fragmentStack.get(i);
                    if (gjcVar.e() != null && gjcVar.e().id == this.A0) {
                        ((ActionBarLayout) getParentLayout()).c0(gjcVar, false);
                        i--;
                    }
                } else if (z && this.L0 && (fragmentStack.get(i) instanceof eq3) && (eq3Var = (eq3) fragmentStack.get(i)) != null && (wo3Var = eq3Var.K3) != null && wo3Var.c()) {
                    eq3Var.K3.a();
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
            this.p0.u(uo6.M0(2131752947, null), uo6.a0(null, null, 2131752946, Integer.valueOf(i), Integer.valueOf(this.H0.usernames.size())), false, 2131232219, true);
            return;
        }
        this.p0.u(uo6.M0(2131752948, null), "t.me/" + this.H0.username, false, 2131232219, true);
    }

    public final void F0(boolean z) {
        String str;
        String str2;
        TLRPC.ChatFull P0 = getMessagesController().P0(this.A0);
        boolean V = fh2.V(this.B0);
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
                    if (P0 != null && P0.paid_reactions_available) {
                        i++;
                    }
                    if (i == 0) {
                        str2 = uo6.M0(2131745943, null);
                    } else {
                        str2 = String.valueOf(i);
                    }
                } else {
                    int min = Math.min(getMediaDataController().n.size(), i);
                    if (min == 0) {
                        str2 = uo6.M0(2131745943, null);
                    } else {
                        str2 = uo6.a0(null, null, 2131745948, Integer.valueOf(min), Integer.valueOf(getMediaDataController().n.size()));
                    }
                }
            } else {
                str2 = uo6.M0(2131745950, null);
            }
        } else {
            String M0 = uo6.M0(2131745943, null);
            if (P0 != null && P0.paid_reactions_available) {
                str2 = "1";
            } else {
                str = M0;
                this.T.u(uo6.M0(2131745951, null), str, z, 2131232339, true);
            }
        }
        str = str2;
        this.T.u(uo6.M0(2131745951, null), str, z, 2131232339, true);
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
                TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(this.B0.linked_monoforum_id));
                if (l != null) {
                    j = l.longValue();
                } else if (O0 != null) {
                    j = O0.send_paid_messages_stars;
                }
                this.P.u(uo6.M0(2131746660, null), eib.j1(false, uo6.a0(null, null, 2131746634, Long.valueOf(j)), 0.66f, null), false, 2131232231, true);
                return;
            }
            this.P.u(uo6.M0(2131746660, null), uo6.M0(2131746650, null), false, 2131232231, true);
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
        hashSet.add(Integer.valueOf(d7c.g6));
        hashSet.add(Integer.valueOf(d7c.qj));
        hashSet.add(Integer.valueOf(d7c.pj));
        hashSet.add(Integer.valueOf(d7c.oj));
        hashSet.add(Integer.valueOf(d7c.O7));
        hashSet.add(Integer.valueOf(d7c.N7));
        hashSet.add(Integer.valueOf(d7c.M7));
        hashSet.add(Integer.valueOf(d7c.L7));
        hashSet.add(Integer.valueOf(d7c.K7));
        hashSet.add(Integer.valueOf(d7c.J7));
        hashSet.add(Integer.valueOf(d7c.I7));
        hashSet.add(Integer.valueOf(d7c.D7));
        hashSet.add(Integer.valueOf(d7c.v6));
        hashSet.add(Integer.valueOf(d7c.V6));
        hashSet.add(Integer.valueOf(d7c.t6));
        hashSet.add(Integer.valueOf(d7c.n8));
        hashSet.add(Integer.valueOf(d7c.u8));
        hashSet.add(Integer.valueOf(d7c.p8));
    }

    @Override
    public final void b0(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        cn.g3(new el1(this, photoSize2, inputFile, inputFile2, videoSize, photoSize, d, str));
    }

    @Override
    public final android.view.View createView(android.content.Context r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.id2.createView(android.content.Context):android.view.View");
    }

    @Override
    public final void didReceivedNotification(int r13, int r14, java.lang.Object... r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.id2.didReceivedNotification(int, int, java.lang.Object[]):void");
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
    public final dt8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return this.w.getText().toString();
    }

    @Override
    public final tfa getScrollViewForSimpleGlass() {
        return this.y;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        fd2 fd2Var = this.g0;
        int i = d7c.c6;
        arrayList.add(new h8c(fd2Var, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i));
        arrayList.add(new h8c(this.g0, 4, new Class[]{w3c.class}, new String[]{"textView"}, (Drawable[]) null, (g8c) null, d7c.o6));
        arrayList.add(new h8c(this.g0, 0, new Class[]{w3c.class}, new String[]{"imageView"}, (Drawable[]) null, (g8c) null, d7c.p6));
        arrayList.add(new h8c(this.Y, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i));
        arrayList.add(new h8c(this.b0, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i));
        arrayList.add(new h8c(this.a0, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i));
        w3c w3cVar = this.Z;
        if (w3cVar != null) {
            arrayList.add(new h8c(w3cVar, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i));
        }
        arrayList.add(new h8c(this.c0, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i));
        arrayList.add(new h8c(this.d0, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i));
        arrayList.add(new h8c(this.M, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i));
        arrayList.add(new h8c(this.S, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i));
        arrayList.add(new h8c(this.L, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i));
        arrayList.add(new h8c(this.w, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.e6));
        arrayList.add(new h8c(this.w, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.f6));
        LinearLayout linearLayout = this.H;
        int i2 = d7c.X5;
        arrayList.add(new h8c(linearLayout, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i2));
        arrayList.add(new h8c(this.J, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i2));
        arrayList.add(new h8c(this.h0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i2));
        arrayList.add(new h8c((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i2));
        arrayList.add(new h8c(this.W, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i2));
        arrayList.add(new h8c(this.i0, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i));
        arrayList.add(new h8c(this.i0, 4, new Class[]{u5c.class}, new String[]{"textView"}, (Drawable[]) null, (g8c) null, d7c.j7));
        arrayList.add(new h8c((View) null, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i));
        arrayList.add(new h8c(this.T, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i));
        w3c w3cVar2 = this.P;
        if (w3cVar2 != null) {
            arrayList.add(new h8c(w3cVar2, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i));
        }
        w3c w3cVar3 = this.f0;
        if (w3cVar3 != null) {
            arrayList.add(new h8c(w3cVar3, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i));
        }
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final boolean j0(boolean z) {
        e14 e14Var;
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
            e14 e14Var2 = this.w;
            if ((e14Var2 != null && !this.H0.first_name.equals(e14Var2.getText().toString())) || ((editTextBoldCursor2 = this.I) != null && !str3.equals(editTextBoldCursor2.getText().toString()))) {
                if (z) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = uo6.M0(2131743175, null);
                    ef efVar = alertDialog$Builder.a;
                    efVar.V = M0;
                    efVar.X = uo6.M0(2131752926, null);
                    alertDialog$Builder.j(uo6.M0(2131754169, null), new ad2(this, (byte) 0));
                    alertDialog$Builder.g(uo6.M0(2131747145, null), new ad2(this, (byte) 1));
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
        if ((chatFull != null && fh2.T(this.B0) && this.C0.hidden_prehistory != this.O0) || (((e14Var = this.w) != null && !this.B0.title.equals(e14Var.getText().toString())) || (((editTextBoldCursor = this.I) != null && !str3.equals(editTextBoldCursor.getText().toString())) || this.J0 != this.B0.forum))) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                String M02 = uo6.M0(2131743175, "UserRestrictionsApplyChanges");
                ef efVar2 = alertDialog$Builder2.a;
                efVar2.V = M02;
                if (this.N0) {
                    efVar2.X = uo6.M0(2131752230, "ChannelSettingsChangedAlert");
                } else {
                    efVar2.X = uo6.M0(2131749043, "GroupSettingsChangedAlert");
                }
                alertDialog$Builder2.j(uo6.M0(2131754169, "ApplyTheme"), new ad2(this, (byte) 2));
                alertDialog$Builder2.g(uo6.M0(2131747145, "PassportDiscard"), new ad2(this, (byte) 3));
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
            qh7 qh7Var = (qh7) y50.g(1, arrayList);
            if (!TextUtils.isEmpty(qh7Var.z)) {
                str = qh7Var.z.toString();
            } else if (!TextUtils.isEmpty(qh7Var.v)) {
                str = qh7Var.v.toString();
            } else {
                str = "";
            }
        } else {
            str = null;
        }
        TLRPC.ChatFull chatFull = this.C0;
        if (chatFull != null && !chatFull.has_welcome_messages && str == null) {
            str = uo6.M0(2131742238, null);
        }
        this.j0.u(uo6.M0(2131742244, null), str, false, 2131231939, true);
    }

    public final void m0() {
        yk1 yk1Var = new yk1(-this.B0.id);
        yk1Var.p0 = this;
        presentFragment(yk1Var);
        cq7.w1(this.currentAccount).d4.edit().putInt("boostingappearance", cq7.w1(this.currentAccount).d4.getInt("boostingappearance", 0) + 1).apply();
    }

    public final void n0(ef efVar, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, long j, yj1 yj1Var) {
        efVar.dismiss();
        if (getParentActivity() == null) {
            return;
        }
        ph6 ph6Var = new ph6(35, this.currentAccount, getResourceProvider(), getParentActivity(), this);
        ph6Var.n1(yj1Var);
        ph6Var.m1(tL_premium_boostsStatus, true);
        ph6Var.o1(j);
        TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(-j));
        if (O0 != null) {
            ph6Var.K2 = new a12(this, O0, (byte) 25);
        }
        showDialog(ph6Var);
    }

    public final void o0(FrameLayout frameLayout, View view) {
        SpannableStringBuilder W2;
        if (!this.K0) {
            TLRPC.ChatFull chatFull = this.C0;
            if (chatFull != null && chatFull.linked_chat_id != 0) {
                W2 = cn.W2(uo6.M0(2131752205, "ChannelTopicsDiscussionForbidden"));
            } else {
                W2 = cn.W2(uo6.G(getMessagesController().r4.D1.f(), "ChannelTopicsForbidden", new Object[0]));
            }
            b61.b0(this).Q(2131624307, 36, W2).j();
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
        or0 or0Var = new or0(this, view, (byte) 1);
        eVar.c = z;
        eVar.d = z2;
        eVar.e = z3;
        eVar.h = or0Var;
        presentFragment((e) eVar);
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        this.s.h(i, i2, intent);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        e14 e14Var = this.w;
        if (e14Var != null && e14Var.e) {
            if (z) {
                e14Var.m(true);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.id2.onFragmentCreate():boolean");
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        i06 i06Var = this.s;
        if (i06Var != null) {
            i06Var.c();
        }
        if (this.B0 != null) {
            getNotificationCenter().n(this, v28.V);
            getNotificationCenter().n(this, v28.A5);
            getNotificationCenter().n(this, v28.g5);
            getNotificationCenter().n(this, v28.S3);
        } else {
            getNotificationCenter().n(this, v28.G0);
            if (this.H0.bot) {
                getNotificationCenter().n(this, v28.I3);
            }
        }
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, v28.A1);
        getNotificationCenter().n(this, v28.d1);
        e14 e14Var = this.w;
        if (e14Var != null) {
            e14Var.q();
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
        e14 e14Var = this.w;
        if (e14Var != null) {
            e14Var.u();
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
        e14 e14Var = this.w;
        if (e14Var != null) {
            e14Var.v();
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
                f8c.l(editTextBoldCursor, 30, d7c.A6, null);
            }
            ge0 ge0Var = this.e;
            if (ge0Var != null) {
                ge0Var.invalidate();
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    public final void p0() {
        int i = this.currentAccount;
        TL_bots.BotVerifierSettings botVerifierSettings = this.I0.bot_info.verifier_settings;
        e T = LaunchActivity.T();
        if (T == null) {
            return;
        }
        Bundle k = pl4.k(16, "onlySelect", "dialogsType", true);
        k.putBoolean("resetDelegate", false);
        eq3 eq3Var = new eq3(k);
        eq3Var.setCurrentAccount(i);
        eq3Var.H2 = new bh(eq3Var, i, this.G0, botVerifierSettings);
        T.presentFragment(eq3Var);
    }

    public final void q0(long j, long j2) {
        cq7.w1(this.currentAccount).d3(j, j2, true, false, new nc2(this, (byte) 1));
    }

    public final void r0() {
        this.T0 = true;
        v28 f = v28.f(this.currentAccount);
        int i = cq7.A5;
        f.k(2, 2);
    }

    @Override
    public final void restoreSelfArgs(Bundle bundle) {
        i06 i06Var = this.s;
        if (i06Var != null) {
            i06Var.f = bundle.getString("path");
        }
    }

    public final void s0() {
        this.z0 = null;
        long j = this.G0;
        if (j == 0) {
            cq7.w1(this.currentAccount).z(this.A0, null, null, null, null, 0.0d, null, null, null, null);
        } else {
            TLMethod_photos_updateProfilePhoto tLMethod_photos_updateProfilePhoto = new TLMethod_photos_updateProfilePhoto();
            tLMethod_photos_updateProfilePhoto.bot = getMessagesController().s1(j);
            tLMethod_photos_updateProfilePhoto.id = new TLRPC.TL_inputPhotoEmpty();
            getConnectionsManager().sendRequest(tLMethod_photos_updateProfilePhoto, new zc2(this, (byte) 2));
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
        i06 i06Var = this.s;
        if (i06Var != null && (str = i06Var.f) != null) {
            bundle.putString("path", str);
        }
        e14 e14Var = this.w;
        if (e14Var != null) {
            String obj = e14Var.getText().toString();
            if (obj.length() != 0) {
                bundle.putString("nameTextView", obj);
            }
        }
    }

    public final void t0() {
        TLMethod_messages_getExportedChatInvites tLMethod_messages_getExportedChatInvites = new TLMethod_messages_getExportedChatInvites();
        tLMethod_messages_getExportedChatInvites.peer = getMessagesController().n1(-this.A0);
        tLMethod_messages_getExportedChatInvites.admin_id = getMessagesController().u1(getUserConfig().f());
        tLMethod_messages_getExportedChatInvites.limit = 0;
        getConnectionsManager().sendRequest(tLMethod_messages_getExportedChatInvites, new zc2(this, (byte) 0));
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
        this.s.n(z, new bd2(this, (byte) 0), new n1(this, (byte) 18), 0);
        this.W0.I(0);
        this.W0.L(43);
        this.g0.e.d();
    }

    public final void w0() {
        e14 e14Var;
        boolean z;
        boolean z2;
        String str;
        String str2;
        if (!this.S0 && (e14Var = this.w) != null) {
            if (e14Var.a.length() == 0) {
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
                tLMethod_bots_setBotInfo.bot = getMessagesController().u1(this.H0);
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
                this.b.setOnCancelListener(new bw0(this, getConnectionsManager().sendRequest(tLMethod_bots_setBotInfo, new ln(this, tLMethod_bots_setBotInfo, (byte) 20)), (byte) 4));
                this.b.show();
            } else if (!fh2.T(this.B0) && (!this.O0 || this.J0)) {
                getMessagesController().R(getParentActivity(), this.A0, this, new ad2(this, (byte) 6), null);
            } else {
                if (this.C0 != null && fh2.T(this.B0)) {
                    TLRPC.ChatFull chatFull = this.C0;
                    boolean z4 = chatFull.hidden_prehistory;
                    boolean z5 = this.O0;
                    if (z4 != z5) {
                        chatFull.hidden_prehistory = z5;
                        getMessagesController().v5(this.A0, this.O0);
                    }
                }
                if (this.s.g()) {
                    this.R0 = true;
                    ef efVar = new ef(3, null, getParentActivity());
                    this.b = efVar;
                    efVar.setOnCancelListener(new yu0(this, (byte) 6));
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
                    cq7 messagesController = getMessagesController();
                    long j = this.A0;
                    String obj = this.I.getText().toString();
                    TLRPC.ChatFull chatFull3 = this.C0;
                    messagesController.getClass();
                    TLMethod_messages_editChatAbout tLMethod_messages_editChatAbout = new TLMethod_messages_editChatAbout();
                    tLMethod_messages_editChatAbout.peer = messagesController.n1(-j);
                    tLMethod_messages_editChatAbout.about = obj;
                    messagesController.getConnectionsManager().sendRequest(tLMethod_messages_editChatAbout, new vi5(messagesController, chatFull3, obj, (byte) 20), 64);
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
                    getMessagesController().u5(this.A0, this.J0, this.L0, this.M0);
                    if (this.J0 && !this.L0 && (z3 || z)) {
                        List fragmentStack = getParentLayout().getFragmentStack();
                        for (int i = 0; i < fragmentStack.size(); i++) {
                            if ((fragmentStack.get(i) instanceof wx1) && ((wx1) fragmentStack.get(i)).getArguments().getLong("chat_id") == this.A0) {
                                ((ActionBarLayout) getParentLayout()).a0(i);
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", this.A0);
                                dx5 parentLayout = getParentLayout();
                                HashSet hashSet = gjc.v1;
                                ((ActionBarLayout) parentLayout).b(i, gjc.N0(getMessagesController(), getMessagesStorage(), bundle));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.id2.x0():void");
    }

    public final void y0(TLRPC.ChatFull chatFull) {
        boolean z;
        rn rnVar;
        this.C0 = chatFull;
        if (chatFull != null) {
            TLRPC.Chat chat = this.B0;
            if (chat == null) {
                chat = getMessagesController().O0(Long.valueOf(this.A0));
                this.B0 = chat;
            }
            if (fh2.T(chat) && !this.C0.hidden_prehistory) {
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
            if (chatFull2 != null && fh2.V(chat2)) {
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
                            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) i57.e0(yuc.w0).r.get(((TLRPC.TL_reactionEmoji) reaction2).emoticon);
                            if (tL_availableReaction != null) {
                                rnVar = rn.l(yuc.w0, rn.f(), tL_availableReaction.activate_animation);
                            }
                        } else if (reaction2 instanceof TLRPC.TL_reactionCustomEmoji) {
                            rnVar = rn.m(yuc.w0, ((TLRPC.TL_reactionCustomEmoji) reaction2).document_id, null, rn.f());
                        } else {
                            rnVar = null;
                        }
                        if (rnVar != null) {
                            arrayList2.add(rnVar);
                            rnVar.a(null);
                        }
                    }
                } else if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                    ArrayList arrayList4 = i57.e0(yuc.w0).n;
                    int size2 = arrayList4.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj = arrayList4.get(i2);
                        i2++;
                        TLRPC.TL_availableReaction tL_availableReaction2 = (TLRPC.TL_availableReaction) obj;
                        if (tL_availableReaction2 != null) {
                            rn l = rn.l(yuc.w0, rn.f(), tL_availableReaction2.activate_animation);
                            arrayList2.add(l);
                            l.a(null);
                        }
                    }
                }
            }
            arrayList.addAll(arrayList2);
            if (this.e0 != null && getMessagesController().r4.R2.f && fh2.V(this.B0)) {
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
        TLRPC.User b2;
        this.I0 = userFull;
        if (userFull != null) {
            if (this.H0 == null) {
                long j = this.G0;
                if (j == 0) {
                    b2 = null;
                } else {
                    b2 = getMessagesController().b2(Long.valueOf(j));
                }
                this.H0 = b2;
            }
            w3c w3cVar = this.s0;
            int i2 = 0;
            if (w3cVar != null) {
                if (this.I0 == null) {
                    z = true;
                } else {
                    z = false;
                }
                w3cVar.h(45, z, true);
                TLRPC.UserFull userFull2 = this.I0;
                if (userFull2 != null) {
                    w3c w3cVar2 = this.s0;
                    if (userFull2.starref_program == null) {
                        format = uo6.M0(2131754330, null);
                    } else {
                        format = String.format(Locale.US, "%.1f%%", Float.valueOf(starrefprogram.commission_permille / 10.0f));
                    }
                    w3cVar2.w(format, false);
                }
            }
            w3c w3cVar3 = this.y0;
            if (w3cVar3 != null) {
                TLRPC.UserFull userFull3 = this.I0;
                if (userFull3 != null && (botInfo2 = userFull3.bot_info) != null && botInfo2.verifier_settings != null) {
                    i = 0;
                } else {
                    i = 8;
                }
                w3cVar3.setVisibility(i);
            }
            m4c m4cVar = this.x0;
            if (m4cVar != null) {
                TLRPC.UserFull userFull4 = this.I0;
                if (userFull4 == null || (botInfo = userFull4.bot_info) == null || botInfo.verifier_settings == null) {
                    i2 = 8;
                }
                m4cVar.setVisibility(i2);
            }
        }
    }

    @Override
    public final void a0() {
    }
}
