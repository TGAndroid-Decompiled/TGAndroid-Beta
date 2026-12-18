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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
public class ic2 extends e implements ez5, r18 {
    public TLRPC.Chat A0;
    public TLRPC.ChatFull B0;
    public TLRPC.TL_chatAdminRights C0;
    public TLRPC.TL_chatBannedRights D0;
    public TLRPC.TL_chatBannedRights E0;
    public final long F0;
    public TLRPC.User G0;
    public LinearLayout H;
    public TLRPC.UserFull H0;
    public EditTextBoldCursor I;
    public boolean I0;
    public LinearLayout J;
    public boolean J0;
    public aua K;
    public boolean K0;
    public b3c L;
    public boolean L0;
    public b3c M;
    public boolean M0;
    public b3c N;
    public boolean N0;
    public b3c O;
    public TLRPC.ChatReactions O0;
    public ui8 P;
    public TL_stories.TL_premium_boostsStatus P0;
    public b3c Q;
    public boolean Q0;
    public b3c R;
    public boolean R0;
    public b3c S;
    public boolean S0;
    public r3c T;
    public final ArrayList T0;
    public b3c U;
    public final ec2 U0;
    public LinearLayout V;
    public bi9 V0;
    public LinearLayout W;
    public ValueAnimator W0;
    public b3c X;
    public b3c Y;
    public b3c Z;
    public c3b a;
    public b3c a0;
    public ee b;
    public b3c b0;
    public UndoView c;
    public b3c c0;
    public LinearLayout d;
    public b3c d0;
    public gd0 e;
    public b3c e0;
    public ea1 f;
    public fc2 f0;
    public FrameLayout g0;
    public AnimatorSet h;
    public z4c h0;
    public b3c i0;
    public b3c j0;
    public pr2 k0;
    public r3c l0;
    public b3c m0;
    public RadialProgressView n;
    public r3c n0;
    public b3c o0;
    public b3c p0;
    public b3c q0;
    public final ld0 r;
    public b3c r0;
    public final fz5 s;
    public b3c s0;
    public b3c t0;
    public b3c u0;
    public r3c v0;
    public yz3 w;
    public r3c w0;
    public t1 x;
    public b3c x0;
    public cfa y;
    public TLRPC.FileLocation y0;
    public long z0;

    public ic2(Bundle bundle) {
        super(bundle);
        int i;
        this.T0 = new ArrayList();
        this.U0 = new ec2(this);
        this.r = new ld0((f6c) null);
        this.z0 = bundle.getLong("chat_id", 0L);
        this.F0 = bundle.getLong("user_id", 0L);
        if (this.z0 != 0) {
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.z0));
            if (M0 != null && dg2.V(M0)) {
                i = 1;
            } else {
                i = 2;
            }
            this.s = new fz5(i, true, true);
            return;
        }
        this.s = new fz5(0, false, false);
    }

    public static z2b g0(ic2 ic2Var) {
        return ic2Var.simpleActionBar;
    }

    public static z2b h0(ic2 ic2Var) {
        return ic2Var.simpleActionBar;
    }

    public static SpannableStringBuilder i0(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.append((CharSequence) "  d");
        zm4 zm4Var = new zm4(10);
        zm4Var.a.setTypeface(cm.q1("fonts/num.otf"));
        zm4Var.f = j6c.v0(null, j6c.uk, false);
        zm4Var.n = false;
        spannableStringBuilder.setSpan(zm4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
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

    @Override
    public final boolean A() {
        return false;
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
        b3c b3cVar;
        b3c b3cVar2;
        boolean z;
        kj8 kj8Var;
        int u0;
        boolean o;
        int i;
        ArrayList<Integer> arrayList;
        int i2;
        int i3;
        ui8 ui8Var = this.P;
        if (ui8Var != null) {
            TLRPC.Chat chat = this.A0;
            b3c b3cVar3 = this.R;
            if ((b3cVar3 != null && b3cVar3.getVisibility() == 0) || (((b3cVar = this.U) != null && b3cVar.getVisibility() == 0) || ((dg2.n0(this.A0) && dg2.N(this.A0)) || ((b3cVar2 = this.Q) != null && b3cVar2.getVisibility() == 0)))) {
                z = true;
            } else {
                z = false;
            }
            Paint paint = ui8Var.n;
            int i4 = ui8Var.a;
            f6c f6cVar = ui8Var.d;
            if (chat != null) {
                ui8Var.w = z;
                uo7 uo7Var = null;
                ui8Var.r = new y2c(m14.m(chat.title, j6c.i2.getFontMetricsInt(), false, null, 0), 13.0f, cm.o());
                kj8 kj8Var2 = ui8Var.x;
                if (kj8Var2 != null) {
                    kj8Var2.e(null);
                }
                TLRPC.EmojiStatus emojiStatus = chat.emoji_status;
                if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
                    int i5 = kj8.j;
                    int i6 = tL_emojiStatusCollectible.center_color | (-16777216);
                    kj8Var = new kj8(i6, i6, i6, tL_emojiStatusCollectible.document_id);
                    ui8Var.x = kj8Var;
                } else {
                    if (dg2.I(chat) >= 0) {
                        kj8 c = kj8.c(i4, dg2.I(chat));
                        c.a = cm.M(11.0f);
                        c.d();
                        kj8Var = c;
                    } else {
                        kj8Var = null;
                    }
                    ui8Var.x = kj8Var;
                }
                if (kj8Var != null) {
                    kj8Var.e(ui8Var);
                }
                TLRPC.PeerColor peerColor = chat.color;
                if (peerColor instanceof TLRPC.TL_peerColorCollectible) {
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible = (TLRPC.TL_peerColorCollectible) peerColor;
                    if (f6cVar != null) {
                        o = f6cVar.a();
                    } else {
                        o = j6c.I.o();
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
                    ui8Var.r.m(i);
                    paint.setColor(j6c.p1(0.1f, i));
                    kj8 kj8Var3 = new kj8(intValue, i2, i3, tL_peerColorCollectible.gift_emoji_id);
                    kj8Var3.a = cm.M(11.0f);
                    kj8Var3.d();
                    ui8Var.y = kj8Var3;
                    kj8Var3.e(ui8Var);
                    return;
                }
                int F = dg2.F(chat);
                if (F < 7) {
                    int i7 = j6c.l8[F];
                    ui8Var.s = i7;
                    u0 = j6c.u0(i7, f6cVar);
                } else {
                    vo7 vo7Var = ep7.s1(ztc.w0).K3;
                    if (vo7Var != null) {
                        uo7Var = vo7Var.d(F);
                    }
                    if (uo7Var != null) {
                        ui8Var.s = -1;
                        u0 = uo7Var.f();
                    } else {
                        int i8 = j6c.l8[0];
                        ui8Var.s = i8;
                        u0 = j6c.u0(i8, f6cVar);
                    }
                }
                ui8Var.r.m(u0);
                paint.setColor(j6c.p1(0.1f, u0));
                kj8 a = kj8.a(i4, F);
                a.a = cm.M(11.0f);
                a.d();
                ui8Var.y = a;
                a.e(ui8Var);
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
        b3c b3cVar;
        TLRPC.ChatFull chatFull;
        String str2;
        int i10;
        String M0;
        b3c b3cVar2;
        b3c b3cVar3;
        boolean z13;
        b3c b3cVar4;
        b3c b3cVar5;
        boolean z14;
        String str3;
        int i11;
        String format;
        b3c b3cVar6;
        b3c b3cVar7;
        boolean z15;
        boolean z16;
        boolean z17;
        int i12;
        int i13;
        b3c b3cVar8;
        b3c b3cVar9;
        b3c b3cVar10;
        TLRPC.Chat M02;
        if (z && (M02 = getMessagesController().M0(Long.valueOf(this.z0))) != null) {
            this.A0 = M02;
        }
        boolean t0 = dg2.t0(this.A0);
        r3c r3cVar = this.T;
        if (r3cVar != null) {
            if (this.M == null && (((b3cVar8 = this.N) == null || b3cVar8.getVisibility() != 0) && (((b3cVar9 = this.R) == null || b3cVar9.getVisibility() != 0) && ((b3cVar10 = this.L) == null || b3cVar10.getVisibility() != 0)))) {
                i13 = 8;
            } else {
                i13 = 0;
            }
            r3cVar.setVisibility(i13);
        }
        b3c b3cVar11 = this.c0;
        if (b3cVar11 != null) {
            if (dg2.T(this.A0)) {
                i12 = 0;
            } else {
                i12 = 8;
            }
            b3cVar11.setVisibility(i12);
        }
        b3c b3cVar12 = this.N;
        if (b3cVar12 != null) {
            TLRPC.ChatFull chatFull2 = this.B0;
            if (chatFull2 != null && (this.M0 || chatFull2.linked_chat_id != 0)) {
                b3cVar12.setVisibility(0);
                if (this.B0.linked_chat_id == 0) {
                    this.N.u(on6.M0(2131751348, "Discussion"), on6.M0(2131751340, "DiscussionInfoShort"), false, 2131232126, true);
                } else {
                    TLRPC.Chat M03 = getMessagesController().M0(Long.valueOf(this.B0.linked_chat_id));
                    if (M03 == null) {
                        this.N.setVisibility(8);
                    } else if (this.M0) {
                        String K = dg2.K(M03, false);
                        boolean isEmpty = TextUtils.isEmpty(K);
                        b3c b3cVar13 = this.N;
                        if (isEmpty) {
                            b3cVar13.u(on6.M0(2131751348, "Discussion"), M03.title, false, 2131232126, true);
                        } else {
                            b3cVar13.u(on6.M0(2131751348, "Discussion"), y40.i("@", K), false, 2131232126, true);
                        }
                    } else {
                        String K2 = dg2.K(M03, false);
                        boolean isEmpty2 = TextUtils.isEmpty(K2);
                        b3c b3cVar14 = this.N;
                        if (isEmpty2) {
                            String M04 = on6.M0(2131748565, "LinkedChannel");
                            String str4 = M03.title;
                            b3c b3cVar15 = this.U;
                            if (b3cVar15 != null && b3cVar15.getVisibility() == 0) {
                                z17 = true;
                            } else {
                                z17 = false;
                            }
                            b3cVar14.u(M04, str4, false, 2131232102, z17);
                        } else {
                            String M05 = on6.M0(2131748565, "LinkedChannel");
                            String i14 = y40.i("@", K2);
                            b3c b3cVar16 = this.U;
                            if (b3cVar16 != null && b3cVar16.getVisibility() == 0) {
                                z16 = true;
                            } else {
                                z16 = false;
                            }
                            b3cVar14.u(M05, i14, false, 2131232102, z16);
                        }
                    }
                }
            } else {
                b3cVar12.setVisibility(8);
            }
        }
        b3c b3cVar17 = this.L;
        if (b3cVar17 != null) {
            TLRPC.ChatFull chatFull3 = this.B0;
            if (chatFull3 != null && chatFull3.can_set_location) {
                b3cVar17.setVisibility(0);
                TLRPC.ChannelLocation channelLocation = this.B0.location;
                boolean z18 = channelLocation instanceof TLRPC.TL_channelLocation;
                b3c b3cVar18 = this.L;
                if (z18) {
                    b3cVar18.q(on6.M0(2131753946, "AttachLocation"), ((TLRPC.TL_channelLocation) channelLocation).address, z2, true);
                } else {
                    b3cVar18.q(on6.M0(2131753946, "AttachLocation"), "Unknown address", z2, true);
                }
            } else {
                b3cVar17.setVisibility(8);
            }
        }
        if (this.M != null) {
            TLRPC.ChatFull chatFull4 = this.B0;
            if (chatFull4 != null && (chatFull4.location instanceof TLRPC.TL_channelLocation)) {
                if (!t0) {
                    format = on6.M0(2131743451, "TypeLocationGroupEdit");
                } else {
                    format = String.format(y40.k(new StringBuilder("https://"), getMessagesController().S2, "/%s"), dg2.K(this.A0, false));
                }
                String str5 = format;
                b3c b3cVar19 = this.M;
                String M06 = on6.M0(2131743452, "TypeLocationGroup");
                b3c b3cVar20 = this.R;
                if ((b3cVar20 != null && b3cVar20.getVisibility() == 0) || (((b3cVar6 = this.N) != null && b3cVar6.getVisibility() == 0) || ((b3cVar7 = this.U) != null && b3cVar7.getVisibility() == 0))) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                b3cVar19.u(M06, str5, false, 2131232102, z15);
            } else {
                boolean z19 = this.A0.noforwards;
                if (this.M0) {
                    if (!t0) {
                        if (z19) {
                            str3 = "TypePrivateRestrictedForwards";
                            i11 = 2131743443;
                        } else {
                            str3 = "TypePrivate";
                            i11 = 2131743446;
                        }
                    } else {
                        str3 = "TypePublic";
                        i11 = 2131743442;
                    }
                    M0 = on6.M0(i11, str3);
                } else {
                    if (!t0) {
                        if (z19) {
                            str2 = "TypePrivateGroupRestrictedForwards";
                            i10 = 2131743444;
                        } else {
                            str2 = "TypePrivateGroup";
                            i10 = 2131743445;
                        }
                    } else {
                        str2 = "TypePublicGroup";
                        i10 = 2131743441;
                    }
                    M0 = on6.M0(i10, str2);
                }
                String str6 = M0;
                boolean z20 = this.M0;
                b3c b3cVar21 = this.M;
                if (z20) {
                    String M07 = on6.M0(2131752236, "ChannelType");
                    b3c b3cVar22 = this.R;
                    if ((b3cVar22 != null && b3cVar22.getVisibility() == 0) || (((b3cVar4 = this.N) != null && b3cVar4.getVisibility() == 0) || ((b3cVar5 = this.U) != null && b3cVar5.getVisibility() == 0))) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    b3cVar21.u(M07, str6, false, 2131232102, z14);
                } else {
                    String M08 = on6.M0(2131749077, "GroupType");
                    b3c b3cVar23 = this.R;
                    if ((b3cVar23 != null && b3cVar23.getVisibility() == 0) || (((b3cVar2 = this.N) != null && b3cVar2.getVisibility() == 0) || ((b3cVar3 = this.U) != null && b3cVar3.getVisibility() == 0))) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    b3cVar21.u(M08, str6, false, 2131232189, z13);
                }
            }
        }
        if (this.R != null) {
            if (this.N0 && !this.I0) {
                str = "ChatHistoryHidden";
                i8 = 2131752191;
            } else {
                str = "ChatHistoryVisible";
                i8 = 2131752187;
            }
            String M09 = on6.M0(i8, str);
            b3c b3cVar24 = this.R;
            String M010 = on6.M0(2131752188, "ChatHistoryShort");
            if (this.U != null) {
                z11 = true;
            } else {
                z11 = false;
            }
            b3cVar24.u(M010, M09, z2, 2131232126, z11);
            this.R.setEnabled(!this.I0);
            if (!this.I0 && !t0 && ((chatFull = this.B0) == null || (chatFull.linked_chat_id == 0 && !(chatFull.location instanceof TLRPC.TL_channelLocation)))) {
                z12 = true;
            } else {
                z12 = false;
            }
            ValueAnimator valueAnimator = this.W0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            float f3 = 0.0f;
            if (this.R.getAlpha() <= 0.0f && !z12) {
                this.R.setVisibility(8);
                B0();
            } else {
                float f4 = 1.0f;
                if (this.R.getVisibility() != 0 || this.R.getAlpha() < 1.0f || !z12) {
                    ArrayList arrayList = new ArrayList();
                    int i15 = 0;
                    boolean z21 = false;
                    while (i15 < this.J.getChildCount()) {
                        LinearLayout linearLayout = this.J;
                        if (!z21) {
                            if (linearLayout.getChildAt(i15) == this.R) {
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
                    if (this.R.getVisibility() != 0) {
                        this.R.setAlpha(0.0f);
                        this.R.setTranslationY((-b3cVar.getHeight()) / 2.0f);
                    }
                    this.R.setVisibility(0);
                    for (int i17 = 0; i17 < arrayList.size(); i17++) {
                        ((View) arrayList.get(i17)).setTranslationY((1.0f - this.R.getAlpha()) * (-this.R.getHeight()));
                    }
                    b3c b3cVar25 = this.R;
                    if (z2) {
                        float alpha = b3cVar25.getAlpha();
                        if (z12) {
                            f3 = 1.0f;
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(alpha, f3);
                        this.W0 = ofFloat;
                        ofFloat.addUpdateListener(new gl(this, arrayList, (byte) 9));
                        this.W0.addListener(new px(this, z12, arrayList, (byte) 2));
                        this.W0.setDuration(320L);
                        this.W0.setInterpolator(i83.h);
                        this.W0.start();
                    } else {
                        if (z12) {
                            f = 1.0f;
                        } else {
                            f = 0.0f;
                        }
                        b3cVar25.setAlpha(f);
                        b3c b3cVar26 = this.R;
                        float f5 = (-b3cVar26.getHeight()) / 2.0f;
                        if (z12) {
                            f2 = 0.0f;
                        } else {
                            f2 = 1.0f;
                        }
                        b3cVar26.setTranslationY(f5 * f2);
                        b3c b3cVar27 = this.R;
                        if (!z12) {
                            f4 = 0.0f;
                        }
                        b3cVar27.setScaleY((f4 * 0.8f) + 0.2f);
                        b3c b3cVar28 = this.R;
                        if (z12) {
                            i9 = 0;
                        } else {
                            i9 = 8;
                        }
                        b3cVar28.setVisibility(i9);
                        for (int i18 = 0; i18 < arrayList.size(); i18++) {
                            ((View) arrayList.get(i18)).setTranslationY(0.0f);
                        }
                        this.W0 = null;
                    }
                }
            }
        }
        if (this.X != null) {
            if (this.B0 != null) {
                b3c b3cVar29 = this.Y;
                if (b3cVar29 != null) {
                    if (b3cVar29.getParent() == null) {
                        i = 0;
                        this.V.addView(this.Y, this.V.indexOfChild(this.X) + 1, zdf.o(-1, -2));
                    } else {
                        i = 0;
                    }
                    b3c b3cVar30 = this.Y;
                    if (this.B0.requests_pending > 0) {
                        i7 = i;
                    } else {
                        i7 = 8;
                    }
                    b3cVar30.setVisibility(i7);
                } else {
                    i = 0;
                }
                if (this.M0 && !dg2.Y(this.A0)) {
                    b3c b3cVar31 = this.X;
                    String M011 = on6.M0(2131752249, "ChannelSubscribers");
                    Object[] objArr = new Object[1];
                    objArr[i] = Integer.valueOf(this.B0.participants_count);
                    b3cVar31.u(M011, String.format("%d", objArr), false, 2131232189, true);
                    b3c b3cVar32 = this.b0;
                    CharSequence M012 = on6.M0(2131752421, null);
                    TLRPC.ChatFull chatFull5 = this.B0;
                    Object[] objArr2 = new Object[1];
                    objArr2[i] = Integer.valueOf(Math.max(chatFull5.banned_count, chatFull5.kicked_count));
                    CharSequence format2 = String.format("%d", objArr2);
                    b3c b3cVar33 = this.c0;
                    if (b3cVar33 != null && b3cVar33.getVisibility() == 0) {
                        z10 = 1;
                    } else {
                        z10 = i;
                    }
                    b3cVar32.u(M012, format2, false, 2131232429, z10);
                    z3 = z2;
                } else {
                    boolean T = dg2.T(this.A0);
                    b3c b3cVar34 = this.X;
                    if (T) {
                        CharSequence M013 = on6.M0(2131752343, "ChannelMembers");
                        Object[] objArr3 = new Object[1];
                        objArr3[i] = Integer.valueOf(this.B0.participants_count);
                        b3cVar34.u(M013, String.format("%d", objArr3), false, 2131232189, true);
                    } else {
                        CharSequence M014 = on6.M0(2131752343, "ChannelMembers");
                        Object[] objArr4 = new Object[1];
                        objArr4[i] = Integer.valueOf(this.B0.participants.participants.size());
                        CharSequence format3 = String.format("%d", objArr4);
                        if (this.Y.getVisibility() == 0) {
                            z7 = 1;
                        } else {
                            z7 = i;
                        }
                        b3cVar34.u(M014, format3, false, 2131232189, z7);
                    }
                    TLRPC.Chat chat = this.A0;
                    if (chat.gigagroup && !dg2.Y(chat)) {
                        b3c b3cVar35 = this.b0;
                        CharSequence M015 = on6.M0(2131752421, null);
                        TLRPC.ChatFull chatFull6 = this.B0;
                        Object[] objArr5 = new Object[1];
                        objArr5[i] = Integer.valueOf(Math.max(chatFull6.banned_count, chatFull6.kicked_count));
                        CharSequence format4 = String.format("%d", objArr5);
                        b3c b3cVar36 = this.c0;
                        if (b3cVar36 != null && b3cVar36.getVisibility() == 0) {
                            z9 = 1;
                        } else {
                            z9 = i;
                        }
                        b3cVar35.u(M015, format4, false, 2131232429, z9);
                        z3 = z2;
                    } else {
                        if (this.I0) {
                            i3 = 16;
                        } else {
                            i3 = 15;
                        }
                        TLRPC.TL_chatBannedRights tL_chatBannedRights = this.A0.default_banned_rights;
                        if (tL_chatBannedRights != null) {
                            int i19 = !tL_chatBannedRights.send_plain ? 1 : 0;
                            if (!tL_chatBannedRights.edit_rank) {
                                i19++;
                            }
                            i4 = mj2.v0(tL_chatBannedRights) + i19;
                            TLRPC.TL_chatBannedRights tL_chatBannedRights2 = this.A0.default_banned_rights;
                            if (!tL_chatBannedRights2.pin_messages) {
                                i4++;
                            }
                            if (!tL_chatBannedRights2.invite_users) {
                                i4++;
                            }
                            if (this.I0 && !tL_chatBannedRights2.manage_topics) {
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
                        b3c b3cVar37 = this.b0;
                        String M016 = on6.M0(2131752297, null);
                        Integer valueOf = Integer.valueOf(i4);
                        Integer valueOf2 = Integer.valueOf(i5);
                        Object[] objArr6 = new Object[2];
                        objArr6[i] = valueOf;
                        objArr6[1] = valueOf2;
                        b3cVar37.u(M016, String.format("%d/%d", objArr6), z2, 2131232290, true);
                        z3 = z2;
                    }
                    b3c b3cVar38 = this.Y;
                    if (b3cVar38 != null) {
                        CharSequence M017 = on6.M0(2131748317, "MemberRequests");
                        Object[] objArr7 = new Object[1];
                        objArr7[i] = Integer.valueOf(this.B0.requests_pending);
                        CharSequence format5 = String.format("%d", objArr7);
                        b3c b3cVar39 = this.c0;
                        if (b3cVar39 != null && b3cVar39.getVisibility() == 0) {
                            z8 = 1;
                        } else {
                            z8 = i;
                        }
                        b3cVar38.u(M017, format5, false, 2131232354, z8);
                    }
                }
                b3c b3cVar40 = this.a0;
                String M018 = on6.M0(2131752486, "ChannelAdministrators");
                boolean T2 = dg2.T(this.A0);
                TLRPC.ChatFull chatFull7 = this.B0;
                if (T2) {
                    i6 = chatFull7.admins_count;
                } else if (chatFull7 == null) {
                    i6 = 1;
                } else {
                    int size = chatFull7.participants.participants.size();
                    int i20 = i;
                    int i21 = i20;
                    while (i20 < size) {
                        TLRPC.ChatParticipant chatParticipant = this.B0.participants.participants.get(i20);
                        if ((chatParticipant instanceof TLRPC.TL_chatParticipantAdmin) || (chatParticipant instanceof TLRPC.TL_chatParticipantCreator)) {
                            i21++;
                        }
                        i20++;
                    }
                    i6 = i21;
                }
                Object[] objArr8 = new Object[1];
                objArr8[i] = Integer.valueOf(i6);
                b3cVar40.u(M018, String.format("%d", objArr8), false, 2131232063, true);
            } else {
                z3 = z2;
                i = 0;
                if (this.M0 && !dg2.Y(this.A0)) {
                    this.X.o(2131232189, on6.M0(2131752249, "ChannelSubscribers"), true);
                    b3c b3cVar41 = this.b0;
                    String M019 = on6.M0(2131752421, null);
                    b3c b3cVar42 = this.c0;
                    if (b3cVar42 != null && b3cVar42.getVisibility() == 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    b3cVar41.o(2131232104, M019, z6);
                } else {
                    b3c b3cVar43 = this.X;
                    String M020 = on6.M0(2131752343, "ChannelMembers");
                    b3c b3cVar44 = this.c0;
                    if (b3cVar44 != null && b3cVar44.getVisibility() == 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    b3cVar43.o(2131232189, M020, z4);
                    boolean z23 = this.A0.gigagroup;
                    b3c b3cVar45 = this.b0;
                    if (z23) {
                        String M021 = on6.M0(2131752421, null);
                        b3c b3cVar46 = this.c0;
                        if (b3cVar46 != null && b3cVar46.getVisibility() == 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        b3cVar45.o(2131232104, M021, z5);
                    } else {
                        b3cVar45.o(2131232290, on6.M0(2131752297, null), true);
                    }
                }
                this.a0.o(2131232063, on6.M0(2131752486, "ChannelAdministrators"), true);
            }
            b3c b3cVar47 = this.S;
            if (dg2.w(1, this.A0)) {
                i2 = i;
            } else {
                i2 = 8;
            }
            b3cVar47.setVisibility(i2);
            F0(z3);
            if (this.B0 != null && dg2.y(3, this.A0) && (!t0 || !this.A0.creator)) {
                int i22 = this.B0.invitesCount;
                b3c b3cVar48 = this.Z;
                if (i22 > 0) {
                    b3cVar48.u(on6.M0(2131748825, "InviteLinks"), Integer.toString(this.B0.invitesCount), false, 2131232218, true);
                } else {
                    b3cVar48.u(on6.M0(2131748825, "InviteLinks"), "1", false, 2131232218, true);
                }
            } else {
                this.Z.setVisibility(8);
            }
        }
        if (this.O != null) {
            G0(null);
        }
    }

    public final void D0(boolean z) {
        bp3 bp3Var;
        tn3 tn3Var;
        if (getParentLayout() != null) {
            List fragmentStack = getParentLayout().getFragmentStack();
            int i = 0;
            while (i < fragmentStack.size()) {
                if (fragmentStack.get(i) instanceof zw1) {
                    zw1 zw1Var = (zw1) fragmentStack.get(i);
                    if (zw1Var.getArguments().getLong("chat_id") == this.z0) {
                        ((ActionBarLayout) getParentLayout()).b0(zw1Var, false);
                        zw1Var.clearViews();
                        if (((ActionBarLayout) getParentLayout()).b(i, zw1Var)) {
                            v18.e().j(zw1Var.ma);
                        }
                        if (z && !this.K0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", this.z0);
                            ((ActionBarLayout) getParentLayout()).b(i, new lic(bundle));
                            i++;
                        }
                    }
                } else if (z && this.K0 && (fragmentStack.get(i) instanceof lic)) {
                    lic licVar = (lic) fragmentStack.get(i);
                    if (licVar.e() != null && licVar.e().id == this.z0) {
                        ((ActionBarLayout) getParentLayout()).b0(licVar, false);
                        i--;
                    }
                } else if (z && this.K0 && (fragmentStack.get(i) instanceof bp3) && (bp3Var = (bp3) fragmentStack.get(i)) != null && (tn3Var = bp3Var.K3) != null && tn3Var.c()) {
                    bp3Var.K3.a();
                }
                i++;
            }
        }
    }

    public final void E0() {
        if (this.o0 == null) {
            return;
        }
        if (this.G0.usernames.size() > 1) {
            ArrayList<TLRPC.TL_username> arrayList = this.G0.usernames;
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
            this.o0.u(on6.M0(2131752979, null), on6.a0(null, null, 2131752978, Integer.valueOf(i), Integer.valueOf(this.G0.usernames.size())), false, 2131232218, true);
            return;
        }
        this.o0.u(on6.M0(2131752980, null), "t.me/" + this.G0.username, false, 2131232218, true);
    }

    public final void F0(boolean z) {
        String str;
        String str2;
        TLRPC.ChatFull N0 = getMessagesController().N0(this.z0);
        boolean V = dg2.V(this.A0);
        TLRPC.ChatReactions chatReactions = this.O0;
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
                    if (N0 != null && N0.paid_reactions_available) {
                        i++;
                    }
                    if (i == 0) {
                        str2 = on6.M0(2131745985, null);
                    } else {
                        str2 = String.valueOf(i);
                    }
                } else {
                    int min = Math.min(getMediaDataController().n.size(), i);
                    if (min == 0) {
                        str2 = on6.M0(2131745985, null);
                    } else {
                        str2 = on6.a0(null, null, 2131745990, Integer.valueOf(min), Integer.valueOf(getMediaDataController().n.size()));
                    }
                }
            } else {
                str2 = on6.M0(2131745992, null);
            }
        } else {
            String M0 = on6.M0(2131745985, null);
            if (N0 != null && N0.paid_reactions_available) {
                str2 = "1";
            } else {
                str = M0;
                this.S.u(on6.M0(2131745993, null), str, z, 2131232338, true);
            }
        }
        str = str2;
        this.S.u(on6.M0(2131745993, null), str, z, 2131232338, true);
    }

    public final void G0(Long l) {
        boolean z;
        TLRPC.Chat chat = this.A0;
        if (chat != null && this.O != null) {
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
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.A0.linked_monoforum_id));
                if (l != null) {
                    j = l.longValue();
                } else if (M0 != null) {
                    j = M0.send_paid_messages_stars;
                }
                this.O.u(on6.M0(2131746702, null), fhb.j1(false, on6.a0(null, null, 2131746676, Long.valueOf(j)), 0.66f, null), false, 2131232230, true);
                return;
            }
            this.O.u(on6.M0(2131746702, null), on6.M0(2131746692, null), false, 2131232230, true);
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
        hashSet.add(Integer.valueOf(j6c.g6));
        hashSet.add(Integer.valueOf(j6c.qj));
        hashSet.add(Integer.valueOf(j6c.pj));
        hashSet.add(Integer.valueOf(j6c.oj));
        hashSet.add(Integer.valueOf(j6c.O7));
        hashSet.add(Integer.valueOf(j6c.N7));
        hashSet.add(Integer.valueOf(j6c.M7));
        hashSet.add(Integer.valueOf(j6c.L7));
        hashSet.add(Integer.valueOf(j6c.K7));
        hashSet.add(Integer.valueOf(j6c.J7));
        hashSet.add(Integer.valueOf(j6c.I7));
        hashSet.add(Integer.valueOf(j6c.D7));
        hashSet.add(Integer.valueOf(j6c.v6));
        hashSet.add(Integer.valueOf(j6c.V6));
        hashSet.add(Integer.valueOf(j6c.t6));
        hashSet.add(Integer.valueOf(j6c.n8));
        hashSet.add(Integer.valueOf(j6c.u8));
        hashSet.add(Integer.valueOf(j6c.p8));
    }

    @Override
    public final void b0(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        cm.f3(new hk1(this, photoSize2, inputFile, inputFile2, videoSize, photoSize, d, str));
    }

    @Override
    public final android.view.View createView(android.content.Context r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ic2.createView(android.content.Context):android.view.View");
    }

    @Override
    public final void didReceivedNotification(int r13, int r14, java.lang.Object... r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ic2.didReceivedNotification(int, int, java.lang.Object[]):void");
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
    public final qs8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return this.w.getText().toString();
    }

    @Override
    public final cfa getScrollViewForSimpleGlass() {
        return this.y;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        fc2 fc2Var = this.f0;
        int i = j6c.c6;
        arrayList.add(new o7c(fc2Var, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i));
        arrayList.add(new o7c(this.f0, 4, new Class[]{b3c.class}, new String[]{"textView"}, (Drawable[]) null, (n7c) null, j6c.o6));
        arrayList.add(new o7c(this.f0, 0, new Class[]{b3c.class}, new String[]{"imageView"}, (Drawable[]) null, (n7c) null, j6c.p6));
        arrayList.add(new o7c(this.X, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i));
        arrayList.add(new o7c(this.a0, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i));
        arrayList.add(new o7c(this.Z, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i));
        b3c b3cVar = this.Y;
        if (b3cVar != null) {
            arrayList.add(new o7c(b3cVar, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i));
        }
        arrayList.add(new o7c(this.b0, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i));
        arrayList.add(new o7c(this.c0, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i));
        arrayList.add(new o7c(this.M, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i));
        arrayList.add(new o7c(this.R, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i));
        arrayList.add(new o7c(this.L, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i));
        arrayList.add(new o7c(this.w, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.e6));
        arrayList.add(new o7c(this.w, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.f6));
        LinearLayout linearLayout = this.H;
        int i2 = j6c.X5;
        arrayList.add(new o7c(linearLayout, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i2));
        arrayList.add(new o7c(this.J, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i2));
        arrayList.add(new o7c(this.g0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i2));
        arrayList.add(new o7c((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i2));
        arrayList.add(new o7c(this.V, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i2));
        arrayList.add(new o7c(this.h0, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i));
        arrayList.add(new o7c(this.h0, 4, new Class[]{z4c.class}, new String[]{"textView"}, (Drawable[]) null, (n7c) null, j6c.j7));
        arrayList.add(new o7c((View) null, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i));
        arrayList.add(new o7c(this.S, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i));
        b3c b3cVar2 = this.O;
        if (b3cVar2 != null) {
            arrayList.add(new o7c(b3cVar2, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i));
        }
        b3c b3cVar3 = this.e0;
        if (b3cVar3 != null) {
            arrayList.add(new o7c(b3cVar3, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i));
        }
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final boolean j0(boolean z) {
        yz3 yz3Var;
        EditTextBoldCursor editTextBoldCursor;
        String str;
        EditTextBoldCursor editTextBoldCursor2;
        String str2;
        String str3 = "";
        if (this.F0 != 0) {
            TLRPC.UserFull userFull = this.H0;
            if (userFull != null && (str2 = userFull.about) != null) {
                str3 = str2;
            }
            yz3 yz3Var2 = this.w;
            if ((yz3Var2 != null && !this.G0.first_name.equals(yz3Var2.getText().toString())) || ((editTextBoldCursor2 = this.I) != null && !str3.equals(editTextBoldCursor2.getText().toString()))) {
                if (z) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = on6.M0(2131743248, null);
                    ee eeVar = alertDialog$Builder.a;
                    eeVar.V = M0;
                    eeVar.X = on6.M0(2131752958, null);
                    alertDialog$Builder.j(on6.M0(2131754201, null), new bc2(this, (byte) 0));
                    alertDialog$Builder.g(on6.M0(2131747186, null), new bc2(this, (byte) 1));
                    showDialog(eeVar);
                    return false;
                }
                return false;
            }
            return true;
        }
        TLRPC.ChatFull chatFull = this.B0;
        if (chatFull != null && (str = chatFull.about) != null) {
            str3 = str;
        }
        if ((chatFull != null && dg2.T(this.A0) && this.B0.hidden_prehistory != this.N0) || (((yz3Var = this.w) != null && !this.A0.title.equals(yz3Var.getText().toString())) || (((editTextBoldCursor = this.I) != null && !str3.equals(editTextBoldCursor.getText().toString())) || this.I0 != this.A0.forum))) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                String M02 = on6.M0(2131743248, "UserRestrictionsApplyChanges");
                ee eeVar2 = alertDialog$Builder2.a;
                eeVar2.V = M02;
                if (this.M0) {
                    eeVar2.X = on6.M0(2131752265, "ChannelSettingsChangedAlert");
                } else {
                    eeVar2.X = on6.M0(2131749086, "GroupSettingsChangedAlert");
                }
                alertDialog$Builder2.j(on6.M0(2131754201, "ApplyTheme"), new bc2(this, (byte) 2));
                alertDialog$Builder2.g(on6.M0(2131747186, "PassportDiscard"), new bc2(this, (byte) 3));
                showDialog(eeVar2);
            }
            return false;
        }
        return true;
    }

    public final void k0() {
        String str;
        if (this.i0 == null) {
            return;
        }
        ArrayList arrayList = (ArrayList) getMessagesController().M2.f(-this.z0);
        if (arrayList != null && !arrayList.isEmpty()) {
            ug7 ug7Var = (ug7) y40.g(1, arrayList);
            if (!TextUtils.isEmpty(ug7Var.z)) {
                str = ug7Var.z.toString();
            } else if (!TextUtils.isEmpty(ug7Var.v)) {
                str = ug7Var.v.toString();
            } else {
                str = "";
            }
        } else {
            str = null;
        }
        TLRPC.ChatFull chatFull = this.B0;
        if (chatFull != null && !chatFull.has_welcome_messages && str == null) {
            str = on6.M0(2131742311, null);
        }
        this.i0.u(on6.M0(2131742317, null), str, false, 2131231938, true);
    }

    public final void m0() {
        ck1 ck1Var = new ck1(-this.A0.id);
        ck1Var.p0 = this;
        presentFragment(ck1Var);
        ep7.s1(this.currentAccount).d4.edit().putInt("boostingappearance", ep7.s1(this.currentAccount).d4.getInt("boostingappearance", 0) + 1).apply();
    }

    public final void n0(ee eeVar, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, long j, cj1 cj1Var) {
        eeVar.dismiss();
        if (getParentActivity() == null) {
            return;
        }
        ig6 ig6Var = new ig6(35, this.currentAccount, getResourceProvider(), getParentActivity(), this);
        ig6Var.m1(cj1Var);
        ig6Var.l1(tL_premium_boostsStatus, true);
        ig6Var.n1(j);
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j));
        if (M0 != null) {
            ig6Var.K2 = new e02(this, M0, (byte) 24);
        }
        showDialog(ig6Var);
    }

    public final void o0(FrameLayout frameLayout, View view) {
        SpannableStringBuilder V2;
        if (!this.J0) {
            TLRPC.ChatFull chatFull = this.B0;
            if (chatFull != null && chatFull.linked_chat_id != 0) {
                V2 = cm.V2(on6.M0(2131752240, "ChannelTopicsDiscussionForbidden"));
            } else {
                V2 = cm.V2(on6.G(getMessagesController().q4.y1.f(), "ChannelTopicsForbidden", new Object[0]));
            }
            d51.b0(this).Q(2131624306, 36, V2).j();
            try {
                frameLayout.performHapticFeedback(3);
                return;
            } catch (Exception unused) {
                return;
            }
        }
        ?? eVar = new e(null);
        eVar.a = -this.z0;
        eVar.setResourceProvider(this.resourceProvider);
        boolean z = this.I0;
        boolean z2 = this.K0;
        boolean z3 = this.L0;
        pq0 pq0Var = new pq0(this, view, (byte) 1);
        eVar.c = z;
        eVar.d = z2;
        eVar.e = z3;
        eVar.h = pq0Var;
        presentFragment((e) eVar);
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        this.s.h(i, i2, intent);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        yz3 yz3Var = this.w;
        if (yz3Var != null && yz3Var.e) {
            if (z) {
                yz3Var.m(true);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ic2.onFragmentCreate():boolean");
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        fz5 fz5Var = this.s;
        if (fz5Var != null) {
            fz5Var.c();
        }
        if (this.A0 != null) {
            getNotificationCenter().n(this, v18.V);
            getNotificationCenter().n(this, v18.w5);
            getNotificationCenter().n(this, v18.c5);
            getNotificationCenter().n(this, v18.P3);
        } else {
            getNotificationCenter().n(this, v18.G0);
            if (this.G0.bot) {
                getNotificationCenter().n(this, v18.F3);
            }
        }
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, v18.A1);
        getNotificationCenter().n(this, v18.d1);
        yz3 yz3Var = this.w;
        if (yz3Var != null) {
            yz3Var.q();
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
        ArrayList arrayList = this.T0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((rm) obj).n(null);
        }
        yz3 yz3Var = this.w;
        if (yz3Var != null) {
            yz3Var.u();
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
        yz3 yz3Var = this.w;
        if (yz3Var != null) {
            yz3Var.v();
            this.w.getEditText().requestFocus();
        }
        B0();
        cm.Y2(getParentActivity(), this.classGuid);
        C0(true, true);
        this.s.k();
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            EditTextBoldCursor editTextBoldCursor = this.I;
            if (editTextBoldCursor != null) {
                m7c.l(editTextBoldCursor, 30, j6c.A6, null);
            }
            gd0 gd0Var = this.e;
            if (gd0Var != null) {
                gd0Var.invalidate();
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public final void p0() {
        int i = this.currentAccount;
        TL_bots.BotVerifierSettings botVerifierSettings = this.H0.bot_info.verifier_settings;
        e S = LaunchActivity.S();
        if (S == null) {
            return;
        }
        Bundle k = nk4.k(16, "onlySelect", "dialogsType", true);
        k.putBoolean("resetDelegate", false);
        bp3 bp3Var = new bp3(k);
        bp3Var.setCurrentAccount(i);
        bp3Var.H2 = new bg(bp3Var, i, this.F0, botVerifierSettings);
        S.presentFragment(bp3Var);
    }

    public final void q0(long j, long j2) {
        ep7.s1(this.currentAccount).Z2(j, j2, true, false, new ob2(this, (byte) 1));
    }

    public final void r0() {
        this.S0 = true;
        v18 f = v18.f(this.currentAccount);
        int i = ep7.z5;
        f.k(2, 2);
    }

    @Override
    public final void restoreSelfArgs(Bundle bundle) {
        fz5 fz5Var = this.s;
        if (fz5Var != null) {
            fz5Var.f = bundle.getString("path");
        }
    }

    public final void s0() {
        this.y0 = null;
        long j = this.F0;
        if (j == 0) {
            ep7.s1(this.currentAccount).z(this.z0, null, null, null, null, 0.0d, null, null, null, null);
        } else {
            TLRPC.TL_photos_updateProfilePhoto tL_photos_updateProfilePhoto = new TLRPC.TL_photos_updateProfilePhoto();
            tL_photos_updateProfilePhoto.bot = getMessagesController().o1(j);
            tL_photos_updateProfilePhoto.flags |= 2;
            tL_photos_updateProfilePhoto.id = new TLRPC.TL_inputPhotoEmpty();
            getConnectionsManager().sendRequest(tL_photos_updateProfilePhoto, new ac2(this, (byte) 2));
        }
        A0(false, true);
        gd0 gd0Var = this.e;
        Object obj = this.G0;
        if (obj == null) {
            obj = this.A0;
        }
        gd0Var.m(null, null, this.r, obj);
        this.V0.I(0);
        this.f0.e.d();
    }

    @Override
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        fz5 fz5Var = this.s;
        if (fz5Var != null && (str = fz5Var.f) != null) {
            bundle.putString("path", str);
        }
        yz3 yz3Var = this.w;
        if (yz3Var != null) {
            String obj = yz3Var.getText().toString();
            if (obj.length() != 0) {
                bundle.putString("nameTextView", obj);
            }
        }
    }

    public final void t0() {
        TLRPC.TL_messages_getExportedChatInvites tL_messages_getExportedChatInvites = new TLRPC.TL_messages_getExportedChatInvites();
        tL_messages_getExportedChatInvites.peer = getMessagesController().j1(-this.z0);
        tL_messages_getExportedChatInvites.admin_id = getMessagesController().q1(getUserConfig().f());
        tL_messages_getExportedChatInvites.limit = 0;
        getConnectionsManager().sendRequest(tL_messages_getExportedChatInvites, new ac2(this, (byte) 0));
    }

    public final void u0() {
        boolean z;
        if (this.y0 != null) {
            z = true;
        } else {
            z = false;
        }
        this.s.n(z, new cc2(this, (byte) 0), new n1(this, (byte) 18), 0);
        this.V0.I(0);
        this.V0.L(43);
        this.f0.e.d();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0() {
        yz3 yz3Var;
        boolean z;
        boolean z2;
        String str;
        String str2;
        if (!this.R0 && (yz3Var = this.w) != null) {
            if (yz3Var.a.length() == 0) {
                Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
                if (vibrator != null) {
                    vibrator.vibrate(200L);
                }
                cm.C3(this.w);
                return;
            }
            boolean z3 = true;
            this.R0 = true;
            String str3 = "";
            if (this.G0 != null) {
                TL_bots.setBotInfo setbotinfo = new TL_bots.setBotInfo();
                setbotinfo.bot = getMessagesController().q1(this.G0);
                setbotinfo.flags |= 4;
                setbotinfo.lang_code = "";
                if (!this.G0.first_name.equals(this.w.getText().toString())) {
                    setbotinfo.name = this.w.getText().toString();
                    setbotinfo.flags |= 8;
                }
                TLRPC.UserFull userFull = this.H0;
                if (userFull != null && (str2 = userFull.about) != null) {
                    str3 = str2;
                }
                EditTextBoldCursor editTextBoldCursor = this.I;
                if (editTextBoldCursor != null && !str3.equals(editTextBoldCursor.getText().toString())) {
                    setbotinfo.about = this.I.getText().toString();
                    setbotinfo.flags |= 1;
                }
                this.b = new ee(3, null, getParentActivity());
                this.b.setOnCancelListener(new dv0(this, getConnectionsManager().sendRequest(setbotinfo, new lm(this, setbotinfo, (byte) 20)), (byte) 4));
                this.b.show();
            } else if (!dg2.T(this.A0) && (!this.N0 || this.I0)) {
                getMessagesController().R(getParentActivity(), this.z0, this, new bc2(this, (byte) 5), null);
            } else {
                if (this.B0 != null && dg2.T(this.A0)) {
                    TLRPC.ChatFull chatFull = this.B0;
                    boolean z4 = chatFull.hidden_prehistory;
                    boolean z5 = this.N0;
                    if (z4 != z5) {
                        chatFull.hidden_prehistory = z5;
                        getMessagesController().q5(this.z0, this.N0);
                    }
                }
                if (this.s.g()) {
                    this.Q0 = true;
                    ee eeVar = new ee(3, null, getParentActivity());
                    this.b = eeVar;
                    eeVar.setOnCancelListener(new zt0(this, (byte) 6));
                    this.b.show();
                    return;
                }
                if (!this.A0.title.equals(this.w.getText().toString())) {
                    getMessagesController().A(this.z0, this.w.getText().toString(), null);
                }
                TLRPC.ChatFull chatFull2 = this.B0;
                if (chatFull2 != null && (str = chatFull2.about) != null) {
                    str3 = str;
                }
                EditTextBoldCursor editTextBoldCursor2 = this.I;
                if (editTextBoldCursor2 != null && !str3.equals(editTextBoldCursor2.getText().toString())) {
                    ep7 messagesController = getMessagesController();
                    long j = this.z0;
                    String obj = this.I.getText().toString();
                    TLRPC.ChatFull chatFull3 = this.B0;
                    messagesController.getClass();
                    TLRPC.TL_messages_editChatAbout tL_messages_editChatAbout = new TLRPC.TL_messages_editChatAbout();
                    tL_messages_editChatAbout.peer = messagesController.j1(-j);
                    tL_messages_editChatAbout.about = obj;
                    messagesController.getConnectionsManager().sendRequest(tL_messages_editChatAbout, new sh5(messagesController, chatFull3, obj, (byte) 23), 64);
                }
                boolean z6 = this.I0;
                TLRPC.Chat chat = this.A0;
                boolean z7 = chat.forum;
                if (z6 != z7 || this.K0 != chat.forum_tabs || this.L0 != chat.forum_sidebar) {
                    if (this.K0 != chat.forum_tabs) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (this.L0 != chat.forum_sidebar) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z6 == z7) {
                        z3 = false;
                    }
                    getMessagesController().p5(this.z0, this.I0, this.K0, this.L0);
                    if (this.I0 && !this.K0 && (z3 || z)) {
                        List fragmentStack = getParentLayout().getFragmentStack();
                        for (int i = 0; i < fragmentStack.size(); i++) {
                            if ((fragmentStack.get(i) instanceof zw1) && ((zw1) fragmentStack.get(i)).getArguments().getLong("chat_id") == this.z0) {
                                ((ActionBarLayout) getParentLayout()).Z(i);
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", this.z0);
                                aw5 parentLayout = getParentLayout();
                                HashSet hashSet = lic.v1;
                                ((ActionBarLayout) parentLayout).b(i, lic.N0(getMessagesController(), getMessagesStorage(), bundle));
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

    public final void w0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ic2.w0():void");
    }

    public final void x0(TLRPC.ChatFull chatFull) {
        boolean z;
        rm rmVar;
        this.B0 = chatFull;
        if (chatFull != null) {
            TLRPC.Chat chat = this.A0;
            if (chat == null) {
                chat = getMessagesController().M0(Long.valueOf(this.z0));
                this.A0 = chat;
            }
            if (dg2.T(chat) && !this.B0.hidden_prehistory) {
                z = false;
            } else {
                z = true;
            }
            this.N0 = z;
            this.O0 = this.B0.available_reactions;
            this.T0.clear();
            ArrayList arrayList = this.T0;
            TLRPC.Chat chat2 = this.A0;
            TLRPC.ChatFull chatFull2 = this.B0;
            ArrayList arrayList2 = new ArrayList();
            if (chatFull2 != null && dg2.V(chat2)) {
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
                            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) l47.d0(ztc.w0).r.get(((TLRPC.TL_reactionEmoji) reaction2).emoticon);
                            if (tL_availableReaction != null) {
                                rmVar = rm.l(ztc.w0, rm.f(), tL_availableReaction.activate_animation);
                            }
                        } else if (reaction2 instanceof TLRPC.TL_reactionCustomEmoji) {
                            rmVar = rm.m(ztc.w0, ((TLRPC.TL_reactionCustomEmoji) reaction2).document_id, null, rm.f());
                        } else {
                            rmVar = null;
                        }
                        if (rmVar != null) {
                            arrayList2.add(rmVar);
                            rmVar.a(null);
                        }
                    }
                } else if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                    ArrayList arrayList4 = l47.d0(ztc.w0).n;
                    int size2 = arrayList4.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj = arrayList4.get(i2);
                        i2++;
                        TLRPC.TL_availableReaction tL_availableReaction2 = (TLRPC.TL_availableReaction) obj;
                        if (tL_availableReaction2 != null) {
                            rm l = rm.l(ztc.w0, rm.f(), tL_availableReaction2.activate_animation);
                            arrayList2.add(l);
                            l.a(null);
                        }
                    }
                }
            }
            arrayList.addAll(arrayList2);
            if (this.d0 != null && getMessagesController().q4.M2.f && dg2.V(this.A0)) {
                this.d0.setVisibility(0);
            }
        }
        k0();
    }

    public final void y0(TLRPC.UserFull userFull) {
        TL_bots.BotInfo botInfo;
        int i;
        TL_bots.BotInfo botInfo2;
        boolean z;
        TL_payments.starRefProgram starrefprogram;
        String format;
        TLRPC.User X1;
        this.H0 = userFull;
        if (userFull != null) {
            if (this.G0 == null) {
                long j = this.F0;
                if (j == 0) {
                    X1 = null;
                } else {
                    X1 = getMessagesController().X1(Long.valueOf(j));
                }
                this.G0 = X1;
            }
            b3c b3cVar = this.r0;
            int i2 = 0;
            if (b3cVar != null) {
                if (this.H0 == null) {
                    z = true;
                } else {
                    z = false;
                }
                b3cVar.h(45, z, true);
                TLRPC.UserFull userFull2 = this.H0;
                if (userFull2 != null) {
                    b3c b3cVar2 = this.r0;
                    if (userFull2.starref_program == null) {
                        format = on6.M0(2131754330, null);
                    } else {
                        format = String.format(Locale.US, "%.1f%%", Float.valueOf(starrefprogram.commission_permille / 10.0f));
                    }
                    b3cVar2.w(format, false);
                }
            }
            b3c b3cVar3 = this.x0;
            if (b3cVar3 != null) {
                TLRPC.UserFull userFull3 = this.H0;
                if (userFull3 != null && (botInfo2 = userFull3.bot_info) != null && botInfo2.verifier_settings != null) {
                    i = 0;
                } else {
                    i = 8;
                }
                b3cVar3.setVisibility(i);
            }
            r3c r3cVar = this.w0;
            if (r3cVar != null) {
                TLRPC.UserFull userFull4 = this.H0;
                if (userFull4 == null || (botInfo = userFull4.bot_info) == null || botInfo.verifier_settings == null) {
                    i2 = 8;
                }
                r3cVar.setVisibility(i2);
            }
        }
    }

    @Override
    public final void a0() {
    }
}
