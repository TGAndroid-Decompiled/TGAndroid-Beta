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
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
public class cd2 extends e implements d06, a38 {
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
    public iva K;
    public boolean K0;
    public hod L;
    public boolean L0;
    public hod M;
    public boolean M0;
    public hod N;
    public boolean N0;
    public hod O;
    public boolean O0;
    public hod P;
    public e2c P0;
    public ck8 Q;
    public opc Q0;
    public hod R;
    public boolean R0;
    public hod S;
    public boolean S0;
    public hod T;
    public boolean T0;
    public xod U;
    public final ArrayList U0;
    public hod V;
    public final yc2 V0;
    public LinearLayout W;
    public qj9 W0;
    public LinearLayout X;
    public ValueAnimator X0;
    public hod Y;
    public hod Z;
    public q4b a;
    public hod a0;
    public df b;
    public hod b0;
    public UndoView c;
    public hod c0;
    public LinearLayout d;
    public hod d0;
    public ee0 e;
    public hod e0;
    public ya1 f;
    public hod f0;
    public zc2 g0;
    public AnimatorSet h;
    public FrameLayout h0;
    public fqd i0;
    public hod j0;
    public hod k0;
    public ks2 l0;
    public xod m0;
    public RadialProgressView n;
    public hod n0;
    public xod o0;
    public hod p0;
    public hod q0;
    public final je0 r;
    public hod r0;
    public final e06 s;
    public hod s0;
    public hod t0;
    public hod u0;
    public hod v0;
    public b14 w;
    public xod w0;
    public t1 x;
    public xod x0;
    public lga y;
    public hod y0;
    public TLRPC.FileLocation z0;

    public cd2(Bundle bundle) {
        super(bundle);
        int i;
        this.U0 = new ArrayList();
        this.V0 = new yc2(this);
        this.r = new je0((krd) null);
        this.A0 = bundle.getLong("chat_id", 0L);
        this.G0 = bundle.getLong("user_id", 0L);
        if (this.A0 != 0) {
            TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(this.A0));
            if (O0 != null && yg2.V(O0)) {
                i = 1;
            } else {
                i = 2;
            }
            this.s = new e06(i, true, true);
            return;
        }
        this.s = new e06(0, false, false);
    }

    public static n4b h0(cd2 cd2Var) {
        return cd2Var.simpleActionBar;
    }

    public static n4b i0(cd2 cd2Var) {
        return cd2Var.simpleActionBar;
    }

    public static SpannableStringBuilder j0(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.append((CharSequence) "  d");
        xn4 xn4Var = new xn4(10);
        xn4Var.a.setTypeface(an.r1("fonts/num.otf"));
        xn4Var.f = ord.v0(null, ord.uk, false);
        xn4Var.n = false;
        spannableStringBuilder.setSpan(xn4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        return spannableStringBuilder;
    }

    public static String m0(TLRPC.User user) {
        String str = user.username;
        if (str != null) {
            return str;
        }
        ArrayList<cgc> arrayList = user.usernames;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            cgc cgcVar = arrayList.get(i);
            i++;
            cgc cgcVar2 = cgcVar;
            if (cgcVar2.active) {
                return cgcVar2.username;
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
        hod hodVar;
        hod hodVar2;
        boolean z;
        sk8 sk8Var;
        int u0;
        boolean o;
        int i;
        ArrayList<Integer> arrayList;
        int i2;
        int i3;
        ck8 ck8Var = this.Q;
        if (ck8Var != null) {
            TLRPC.Chat chat = this.B0;
            hod hodVar3 = this.S;
            if ((hodVar3 != null && hodVar3.getVisibility() == 0) || (((hodVar = this.V) != null && hodVar.getVisibility() == 0) || ((yg2.n0(this.B0) && yg2.N(this.B0)) || ((hodVar2 = this.R) != null && hodVar2.getVisibility() == 0)))) {
                z = true;
            } else {
                z = false;
            }
            Paint paint = ck8Var.n;
            int i4 = ck8Var.a;
            krd krdVar = ck8Var.d;
            if (chat != null) {
                ck8Var.w = z;
                aq7 aq7Var = null;
                ck8Var.r = new eod(p24.m(chat.title, ord.i2.getFontMetricsInt(), false, null, 0), 13.0f, an.o());
                sk8 sk8Var2 = ck8Var.x;
                if (sk8Var2 != null) {
                    sk8Var2.e(null);
                }
                TLRPC.EmojiStatus emojiStatus = chat.emoji_status;
                if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
                    int i5 = sk8.j;
                    int i6 = tL_emojiStatusCollectible.center_color | (-16777216);
                    sk8Var = new sk8(i6, i6, i6, tL_emojiStatusCollectible.document_id);
                    ck8Var.x = sk8Var;
                } else {
                    if (yg2.I(chat) >= 0) {
                        sk8 c = sk8.c(i4, yg2.I(chat));
                        c.a = an.M(11.0f);
                        c.d();
                        sk8Var = c;
                    } else {
                        sk8Var = null;
                    }
                    ck8Var.x = sk8Var;
                }
                if (sk8Var != null) {
                    sk8Var.e(ck8Var);
                }
                TLRPC.PeerColor peerColor = chat.color;
                if (peerColor instanceof TLRPC.TL_peerColorCollectible) {
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible = (TLRPC.TL_peerColorCollectible) peerColor;
                    if (krdVar != null) {
                        o = krdVar.a();
                    } else {
                        o = ord.I.o();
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
                    ck8Var.r.m(i);
                    paint.setColor(ord.q1(0.1f, i));
                    sk8 sk8Var3 = new sk8(intValue, i2, i3, tL_peerColorCollectible.gift_emoji_id);
                    sk8Var3.a = an.M(11.0f);
                    sk8Var3.d();
                    ck8Var.y = sk8Var3;
                    sk8Var3.e(ck8Var);
                    return;
                }
                int F = yg2.F(chat);
                if (F < 7) {
                    int i7 = ord.l8[F];
                    ck8Var.s = i7;
                    u0 = ord.u0(i7, krdVar);
                } else {
                    bq7 bq7Var = kq7.w1(mfe.w0).K3;
                    if (bq7Var != null) {
                        aq7Var = bq7Var.d(F);
                    }
                    if (aq7Var != null) {
                        ck8Var.s = -1;
                        u0 = aq7Var.f();
                    } else {
                        int i8 = ord.l8[0];
                        ck8Var.s = i8;
                        u0 = ord.u0(i8, krdVar);
                    }
                }
                ck8Var.r.m(u0);
                paint.setColor(ord.q1(0.1f, u0));
                sk8 a = sk8.a(i4, F);
                a.a = an.M(11.0f);
                a.d();
                ck8Var.y = a;
                a.e(ck8Var);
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
        hod hodVar;
        TLRPC.ChatFull chatFull;
        String str2;
        int i10;
        String M0;
        hod hodVar2;
        hod hodVar3;
        boolean z13;
        hod hodVar4;
        hod hodVar5;
        boolean z14;
        String str3;
        int i11;
        String format;
        hod hodVar6;
        hod hodVar7;
        boolean z15;
        boolean z16;
        boolean z17;
        int i12;
        int i13;
        hod hodVar8;
        hod hodVar9;
        hod hodVar10;
        TLRPC.Chat O0;
        if (z && (O0 = getMessagesController().O0(Long.valueOf(this.A0))) != null) {
            this.B0 = O0;
        }
        boolean t0 = yg2.t0(this.B0);
        xod xodVar = this.U;
        if (xodVar != null) {
            if (this.M == null && this.N == null && (((hodVar8 = this.O) == null || hodVar8.getVisibility() != 0) && (((hodVar9 = this.S) == null || hodVar9.getVisibility() != 0) && ((hodVar10 = this.L) == null || hodVar10.getVisibility() != 0)))) {
                i13 = 8;
            } else {
                i13 = 0;
            }
            xodVar.setVisibility(i13);
        }
        hod hodVar11 = this.d0;
        if (hodVar11 != null) {
            if (yg2.T(this.B0)) {
                i12 = 0;
            } else {
                i12 = 8;
            }
            hodVar11.setVisibility(i12);
        }
        hod hodVar12 = this.O;
        if (hodVar12 != null) {
            TLRPC.ChatFull chatFull2 = this.C0;
            if (chatFull2 != null && (this.N0 || chatFull2.linked_chat_id != 0)) {
                hodVar12.setVisibility(0);
                if (this.C0.linked_chat_id == 0) {
                    this.O.u(qo6.M0(2131751312, "Discussion"), qo6.M0(2131751304, "DiscussionInfoShort"), false, 2131232127, true);
                } else {
                    TLRPC.Chat O02 = getMessagesController().O0(Long.valueOf(this.C0.linked_chat_id));
                    if (O02 == null) {
                        this.O.setVisibility(8);
                    } else if (this.N0) {
                        String K = yg2.K(O02, false);
                        boolean isEmpty = TextUtils.isEmpty(K);
                        hod hodVar13 = this.O;
                        if (isEmpty) {
                            hodVar13.u(qo6.M0(2131751312, "Discussion"), O02.title, false, 2131232127, true);
                        } else {
                            hodVar13.u(qo6.M0(2131751312, "Discussion"), w50.i("@", K), false, 2131232127, true);
                        }
                    } else {
                        String K2 = yg2.K(O02, false);
                        boolean isEmpty2 = TextUtils.isEmpty(K2);
                        hod hodVar14 = this.O;
                        if (isEmpty2) {
                            String M02 = qo6.M0(2131748522, "LinkedChannel");
                            String str4 = O02.title;
                            hod hodVar15 = this.V;
                            if (hodVar15 != null && hodVar15.getVisibility() == 0) {
                                z17 = true;
                            } else {
                                z17 = false;
                            }
                            hodVar14.u(M02, str4, false, 2131232103, z17);
                        } else {
                            String M03 = qo6.M0(2131748522, "LinkedChannel");
                            String i14 = w50.i("@", K2);
                            hod hodVar16 = this.V;
                            if (hodVar16 != null && hodVar16.getVisibility() == 0) {
                                z16 = true;
                            } else {
                                z16 = false;
                            }
                            hodVar14.u(M03, i14, false, 2131232103, z16);
                        }
                    }
                }
            } else {
                hodVar12.setVisibility(8);
            }
        }
        hod hodVar17 = this.L;
        if (hodVar17 != null) {
            TLRPC.ChatFull chatFull3 = this.C0;
            if (chatFull3 != null && chatFull3.can_set_location) {
                hodVar17.setVisibility(0);
                a2c a2cVar = this.C0.location;
                boolean z18 = a2cVar instanceof b2c;
                hod hodVar18 = this.L;
                if (z18) {
                    hodVar18.q(qo6.M0(2131753914, "AttachLocation"), ((b2c) a2cVar).address, z2, true);
                } else {
                    hodVar18.q(qo6.M0(2131753914, "AttachLocation"), "Unknown address", z2, true);
                }
            } else {
                hodVar17.setVisibility(8);
            }
        }
        if (this.M != null) {
            TLRPC.ChatFull chatFull4 = this.C0;
            if (chatFull4 != null && (chatFull4.location instanceof b2c)) {
                if (!t0) {
                    format = qo6.M0(2131743378, "TypeLocationGroupEdit");
                } else {
                    format = String.format(w50.k(new StringBuilder("https://"), getMessagesController().S2, "/%s"), yg2.K(this.B0, false));
                }
                String str5 = format;
                hod hodVar19 = this.M;
                String M04 = qo6.M0(2131743379, "TypeLocationGroup");
                hod hodVar20 = this.S;
                if ((hodVar20 != null && hodVar20.getVisibility() == 0) || (((hodVar6 = this.O) != null && hodVar6.getVisibility() == 0) || ((hodVar7 = this.V) != null && hodVar7.getVisibility() == 0))) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                hodVar19.u(M04, str5, false, 2131232103, z15);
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
                    M0 = qo6.M0(i11, str3);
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
                    M0 = qo6.M0(i10, str2);
                }
                String str6 = M0;
                boolean z20 = this.N0;
                hod hodVar21 = this.M;
                if (z20) {
                    String M05 = qo6.M0(2131752201, "ChannelType");
                    hod hodVar22 = this.S;
                    if ((hodVar22 != null && hodVar22.getVisibility() == 0) || (((hodVar4 = this.O) != null && hodVar4.getVisibility() == 0) || ((hodVar5 = this.V) != null && hodVar5.getVisibility() == 0))) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    hodVar21.u(M05, str6, false, 2131232103, z14);
                } else {
                    String M06 = qo6.M0(2131749034, "GroupType");
                    hod hodVar23 = this.S;
                    if ((hodVar23 != null && hodVar23.getVisibility() == 0) || (((hodVar2 = this.O) != null && hodVar2.getVisibility() == 0) || ((hodVar3 = this.V) != null && hodVar3.getVisibility() == 0))) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    hodVar21.u(M06, str6, false, 2131232190, z13);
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
            String M07 = qo6.M0(i8, str);
            hod hodVar24 = this.S;
            String M08 = qo6.M0(2131752153, "ChatHistoryShort");
            if (this.V != null) {
                z11 = true;
            } else {
                z11 = false;
            }
            hodVar24.u(M08, M07, z2, 2131232127, z11);
            this.S.setEnabled(!this.J0);
            if (!this.J0 && !t0 && ((chatFull = this.C0) == null || (chatFull.linked_chat_id == 0 && !(chatFull.location instanceof b2c)))) {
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
                        this.S.setTranslationY((-hodVar.getHeight()) / 2.0f);
                    }
                    this.S.setVisibility(0);
                    for (int i17 = 0; i17 < arrayList.size(); i17++) {
                        ((View) arrayList.get(i17)).setTranslationY((1.0f - this.S.getAlpha()) * (-this.S.getHeight()));
                    }
                    hod hodVar25 = this.S;
                    if (z2) {
                        float alpha = hodVar25.getAlpha();
                        if (z12) {
                            f3 = 1.0f;
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(alpha, f3);
                        this.X0 = ofFloat;
                        ofFloat.addUpdateListener(new em(this, arrayList, (byte) 9));
                        this.X0.addListener(new oy(this, z12, arrayList, (byte) 2));
                        this.X0.setDuration(320L);
                        this.X0.setInterpolator(d93.h);
                        this.X0.start();
                    } else {
                        if (z12) {
                            f = 1.0f;
                        } else {
                            f = 0.0f;
                        }
                        hodVar25.setAlpha(f);
                        hod hodVar26 = this.S;
                        float f5 = (-hodVar26.getHeight()) / 2.0f;
                        if (z12) {
                            f2 = 0.0f;
                        } else {
                            f2 = 1.0f;
                        }
                        hodVar26.setTranslationY(f5 * f2);
                        hod hodVar27 = this.S;
                        if (!z12) {
                            f4 = 0.0f;
                        }
                        hodVar27.setScaleY((f4 * 0.8f) + 0.2f);
                        hod hodVar28 = this.S;
                        if (z12) {
                            i9 = 0;
                        } else {
                            i9 = 8;
                        }
                        hodVar28.setVisibility(i9);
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
                hod hodVar29 = this.Z;
                if (hodVar29 != null) {
                    if (hodVar29.getParent() == null) {
                        i = 0;
                        this.W.addView(this.Z, this.W.indexOfChild(this.Y) + 1, tzg.o(-1, -2));
                    } else {
                        i = 0;
                    }
                    hod hodVar30 = this.Z;
                    if (this.C0.requests_pending > 0) {
                        i7 = i;
                    } else {
                        i7 = 8;
                    }
                    hodVar30.setVisibility(i7);
                } else {
                    i = 0;
                }
                if (this.N0 && !yg2.Y(this.B0)) {
                    hod hodVar31 = this.Y;
                    String M09 = qo6.M0(2131752214, "ChannelSubscribers");
                    Object[] objArr = new Object[1];
                    objArr[i] = Integer.valueOf(this.C0.participants_count);
                    hodVar31.u(M09, String.format("%d", objArr), false, 2131232190, true);
                    hod hodVar32 = this.c0;
                    CharSequence M010 = qo6.M0(2131752389, null);
                    TLRPC.ChatFull chatFull5 = this.C0;
                    Object[] objArr2 = new Object[1];
                    objArr2[i] = Integer.valueOf(Math.max(chatFull5.banned_count, chatFull5.kicked_count));
                    CharSequence format2 = String.format("%d", objArr2);
                    hod hodVar33 = this.d0;
                    if (hodVar33 != null && hodVar33.getVisibility() == 0) {
                        z10 = 1;
                    } else {
                        z10 = i;
                    }
                    hodVar32.u(M010, format2, false, 2131232430, z10);
                    z3 = z2;
                } else {
                    boolean T = yg2.T(this.B0);
                    hod hodVar34 = this.Y;
                    if (T) {
                        CharSequence M011 = qo6.M0(2131752308, "ChannelMembers");
                        Object[] objArr3 = new Object[1];
                        objArr3[i] = Integer.valueOf(this.C0.participants_count);
                        hodVar34.u(M011, String.format("%d", objArr3), false, 2131232190, true);
                    } else {
                        CharSequence M012 = qo6.M0(2131752308, "ChannelMembers");
                        Object[] objArr4 = new Object[1];
                        objArr4[i] = Integer.valueOf(this.C0.participants.participants.size());
                        CharSequence format3 = String.format("%d", objArr4);
                        if (this.Z.getVisibility() == 0) {
                            z7 = 1;
                        } else {
                            z7 = i;
                        }
                        hodVar34.u(M012, format3, false, 2131232190, z7);
                    }
                    TLRPC.Chat chat = this.B0;
                    if (chat.gigagroup && !yg2.Y(chat)) {
                        hod hodVar35 = this.c0;
                        CharSequence M013 = qo6.M0(2131752389, null);
                        TLRPC.ChatFull chatFull6 = this.C0;
                        Object[] objArr5 = new Object[1];
                        objArr5[i] = Integer.valueOf(Math.max(chatFull6.banned_count, chatFull6.kicked_count));
                        CharSequence format4 = String.format("%d", objArr5);
                        hod hodVar36 = this.d0;
                        if (hodVar36 != null && hodVar36.getVisibility() == 0) {
                            z9 = 1;
                        } else {
                            z9 = i;
                        }
                        hodVar35.u(M013, format4, false, 2131232430, z9);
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
                            i4 = hk2.w0(tL_chatBannedRights) + i19;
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
                        hod hodVar37 = this.c0;
                        String M014 = qo6.M0(2131752262, null);
                        Integer valueOf = Integer.valueOf(i4);
                        Integer valueOf2 = Integer.valueOf(i5);
                        Object[] objArr6 = new Object[2];
                        objArr6[i] = valueOf;
                        objArr6[1] = valueOf2;
                        hodVar37.u(M014, String.format("%d/%d", objArr6), z2, 2131232291, true);
                        z3 = z2;
                    }
                    hod hodVar38 = this.Z;
                    if (hodVar38 != null) {
                        CharSequence M015 = qo6.M0(2131748274, "MemberRequests");
                        Object[] objArr7 = new Object[1];
                        objArr7[i] = Integer.valueOf(this.C0.requests_pending);
                        CharSequence format5 = String.format("%d", objArr7);
                        hod hodVar39 = this.d0;
                        if (hodVar39 != null && hodVar39.getVisibility() == 0) {
                            z8 = 1;
                        } else {
                            z8 = i;
                        }
                        hodVar38.u(M015, format5, false, 2131232355, z8);
                    }
                }
                hod hodVar40 = this.b0;
                String M016 = qo6.M0(2131752454, "ChannelAdministrators");
                boolean T2 = yg2.T(this.B0);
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
                hodVar40.u(M016, String.format("%d", objArr8), false, 2131232064, true);
            } else {
                z3 = z2;
                i = 0;
                if (this.N0 && !yg2.Y(this.B0)) {
                    this.Y.o(2131232190, qo6.M0(2131752214, "ChannelSubscribers"), true);
                    hod hodVar41 = this.c0;
                    String M017 = qo6.M0(2131752389, null);
                    hod hodVar42 = this.d0;
                    if (hodVar42 != null && hodVar42.getVisibility() == 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    hodVar41.o(2131232105, M017, z6);
                } else {
                    hod hodVar43 = this.Y;
                    String M018 = qo6.M0(2131752308, "ChannelMembers");
                    hod hodVar44 = this.d0;
                    if (hodVar44 != null && hodVar44.getVisibility() == 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    hodVar43.o(2131232190, M018, z4);
                    boolean z23 = this.B0.gigagroup;
                    hod hodVar45 = this.c0;
                    if (z23) {
                        String M019 = qo6.M0(2131752389, null);
                        hod hodVar46 = this.d0;
                        if (hodVar46 != null && hodVar46.getVisibility() == 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        hodVar45.o(2131232105, M019, z5);
                    } else {
                        hodVar45.o(2131232291, qo6.M0(2131752262, null), true);
                    }
                }
                this.b0.o(2131232064, qo6.M0(2131752454, "ChannelAdministrators"), true);
            }
            hod hodVar47 = this.T;
            if (yg2.w(1, this.B0)) {
                i2 = i;
            } else {
                i2 = 8;
            }
            hodVar47.setVisibility(i2);
            F0(z3);
            if (this.C0 != null && yg2.y(3, this.B0) && (!t0 || !this.B0.creator)) {
                int i22 = this.C0.invitesCount;
                hod hodVar48 = this.a0;
                if (i22 > 0) {
                    hodVar48.u(qo6.M0(2131748782, "InviteLinks"), Integer.toString(this.C0.invitesCount), false, 2131232219, true);
                } else {
                    hodVar48.u(qo6.M0(2131748782, "InviteLinks"), "1", false, 2131232219, true);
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
        zp3 zp3Var;
        ro3 ro3Var;
        if (getParentLayout() != null) {
            List fragmentStack = getParentLayout().getFragmentStack();
            int i = 0;
            while (i < fragmentStack.size()) {
                if (fragmentStack.get(i) instanceof rx1) {
                    rx1 rx1Var = (rx1) fragmentStack.get(i);
                    if (rx1Var.getArguments().getLong("chat_id") == this.A0) {
                        ((ActionBarLayout) getParentLayout()).c0(rx1Var, false);
                        rx1Var.clearViews();
                        if (((ActionBarLayout) getParentLayout()).b(i, rx1Var)) {
                            e38.e().j(rx1Var.pa);
                        }
                        if (z && !this.L0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", this.A0);
                            ((ActionBarLayout) getParentLayout()).b(i, new u3e(bundle));
                            i++;
                        }
                    }
                } else if (z && this.L0 && (fragmentStack.get(i) instanceof u3e)) {
                    u3e u3eVar = (u3e) fragmentStack.get(i);
                    if (u3eVar.e() != null && u3eVar.e().id == this.A0) {
                        ((ActionBarLayout) getParentLayout()).c0(u3eVar, false);
                        i--;
                    }
                } else if (z && this.L0 && (fragmentStack.get(i) instanceof zp3) && (zp3Var = (zp3) fragmentStack.get(i)) != null && (ro3Var = zp3Var.K3) != null && ro3Var.c()) {
                    zp3Var.K3.a();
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
            ArrayList<cgc> arrayList = this.H0.usernames;
            int size = arrayList.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                cgc cgcVar = arrayList.get(i2);
                i2++;
                if (cgcVar.active) {
                    i++;
                }
            }
            this.p0.u(qo6.M0(2131752947, null), qo6.a0(null, null, 2131752946, Integer.valueOf(i), Integer.valueOf(this.H0.usernames.size())), false, 2131232219, true);
            return;
        }
        this.p0.u(qo6.M0(2131752948, null), "t.me/" + this.H0.username, false, 2131232219, true);
    }

    public final void F0(boolean z) {
        String str;
        String str2;
        TLRPC.ChatFull P0 = getMessagesController().P0(this.A0);
        boolean V = yg2.V(this.B0);
        e2c e2cVar = this.P0;
        if (e2cVar != null && !(e2cVar instanceof g2c)) {
            if (e2cVar instanceof h2c) {
                h2c h2cVar = (h2c) e2cVar;
                int i = 0;
                for (int i2 = 0; i2 < h2cVar.reactions.size(); i2++) {
                    TLRPC.Reaction reaction = h2cVar.reactions.get(i2);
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
                        str2 = qo6.M0(2131745943, null);
                    } else {
                        str2 = String.valueOf(i);
                    }
                } else {
                    int min = Math.min(getMediaDataController().n.size(), i);
                    if (min == 0) {
                        str2 = qo6.M0(2131745943, null);
                    } else {
                        str2 = qo6.a0(null, null, 2131745948, Integer.valueOf(min), Integer.valueOf(getMediaDataController().n.size()));
                    }
                }
            } else {
                str2 = qo6.M0(2131745950, null);
            }
        } else {
            String M0 = qo6.M0(2131745943, null);
            if (P0 != null && P0.paid_reactions_available) {
                str2 = "1";
            } else {
                str = M0;
                this.T.u(qo6.M0(2131745951, null), str, z, 2131232339, true);
            }
        }
        str = str2;
        this.T.u(qo6.M0(2131745951, null), str, z, 2131232339, true);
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
                this.P.u(qo6.M0(2131746660, null), wib.j1(false, qo6.a0(null, null, 2131746634, Long.valueOf(j)), 0.66f, null), false, 2131232231, true);
                return;
            }
            this.P.u(qo6.M0(2131746660, null), qo6.M0(2131746650, null), false, 2131232231, true);
        }
    }

    @Override
    public final void L(float f) {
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
        hashSet.add(Integer.valueOf(ord.g6));
        hashSet.add(Integer.valueOf(ord.qj));
        hashSet.add(Integer.valueOf(ord.pj));
        hashSet.add(Integer.valueOf(ord.oj));
        hashSet.add(Integer.valueOf(ord.O7));
        hashSet.add(Integer.valueOf(ord.N7));
        hashSet.add(Integer.valueOf(ord.M7));
        hashSet.add(Integer.valueOf(ord.L7));
        hashSet.add(Integer.valueOf(ord.K7));
        hashSet.add(Integer.valueOf(ord.J7));
        hashSet.add(Integer.valueOf(ord.I7));
        hashSet.add(Integer.valueOf(ord.D7));
        hashSet.add(Integer.valueOf(ord.v6));
        hashSet.add(Integer.valueOf(ord.V6));
        hashSet.add(Integer.valueOf(ord.t6));
        hashSet.add(Integer.valueOf(ord.n8));
        hashSet.add(Integer.valueOf(ord.u8));
        hashSet.add(Integer.valueOf(ord.p8));
    }

    @Override
    public final void b0(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        an.h3(new al1(this, photoSize2, inputFile, inputFile2, videoSize, photoSize, d, str));
    }

    @Override
    public final android.view.View createView(android.content.Context r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cd2.createView(android.content.Context):android.view.View");
    }

    @Override
    public final void didReceivedNotification(int r13, int r14, java.lang.Object... r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cd2.didReceivedNotification(int, int, java.lang.Object[]):void");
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
    public final boolean g() {
        return true;
    }

    @Override
    public final zt8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return this.w.getText().toString();
    }

    @Override
    public final lga getScrollViewForSimpleGlass() {
        return this.y;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        zc2 zc2Var = this.g0;
        int i = ord.c6;
        arrayList.add(new ssd(zc2Var, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i));
        arrayList.add(new ssd(this.g0, 4, new Class[]{hod.class}, new String[]{"textView"}, (Drawable[]) null, (rsd) null, ord.o6));
        arrayList.add(new ssd(this.g0, 0, new Class[]{hod.class}, new String[]{"imageView"}, (Drawable[]) null, (rsd) null, ord.p6));
        arrayList.add(new ssd(this.Y, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i));
        arrayList.add(new ssd(this.b0, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i));
        arrayList.add(new ssd(this.a0, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i));
        hod hodVar = this.Z;
        if (hodVar != null) {
            arrayList.add(new ssd(hodVar, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i));
        }
        arrayList.add(new ssd(this.c0, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i));
        arrayList.add(new ssd(this.d0, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i));
        arrayList.add(new ssd(this.M, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i));
        arrayList.add(new ssd(this.S, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i));
        arrayList.add(new ssd(this.L, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i));
        arrayList.add(new ssd(this.w, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.e6));
        arrayList.add(new ssd(this.w, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.f6));
        LinearLayout linearLayout = this.H;
        int i2 = ord.X5;
        arrayList.add(new ssd(linearLayout, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i2));
        arrayList.add(new ssd(this.J, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i2));
        arrayList.add(new ssd(this.h0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i2));
        arrayList.add(new ssd((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i2));
        arrayList.add(new ssd(this.W, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i2));
        arrayList.add(new ssd(this.i0, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i));
        arrayList.add(new ssd(this.i0, 4, new Class[]{fqd.class}, new String[]{"textView"}, (Drawable[]) null, (rsd) null, ord.j7));
        arrayList.add(new ssd((View) null, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i));
        arrayList.add(new ssd(this.T, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i));
        hod hodVar2 = this.P;
        if (hodVar2 != null) {
            arrayList.add(new ssd(hodVar2, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i));
        }
        hod hodVar3 = this.f0;
        if (hodVar3 != null) {
            arrayList.add(new ssd(hodVar3, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i));
        }
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final boolean k0(boolean z) {
        b14 b14Var;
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
            b14 b14Var2 = this.w;
            if ((b14Var2 != null && !this.H0.first_name.equals(b14Var2.getText().toString())) || ((editTextBoldCursor2 = this.I) != null && !str3.equals(editTextBoldCursor2.getText().toString()))) {
                if (z) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = qo6.M0(2131743175, null);
                    df dfVar = alertDialog$Builder.a;
                    dfVar.V = M0;
                    dfVar.X = qo6.M0(2131752926, null);
                    alertDialog$Builder.j(qo6.M0(2131754169, null), new uc2(this, (byte) 0));
                    alertDialog$Builder.g(qo6.M0(2131747145, null), new uc2(this, (byte) 1));
                    showDialog(dfVar);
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
        if ((chatFull != null && yg2.T(this.B0) && this.C0.hidden_prehistory != this.O0) || (((b14Var = this.w) != null && !this.B0.title.equals(b14Var.getText().toString())) || (((editTextBoldCursor = this.I) != null && !str3.equals(editTextBoldCursor.getText().toString())) || this.J0 != this.B0.forum))) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                String M02 = qo6.M0(2131743175, "UserRestrictionsApplyChanges");
                df dfVar2 = alertDialog$Builder2.a;
                dfVar2.V = M02;
                if (this.N0) {
                    dfVar2.X = qo6.M0(2131752230, "ChannelSettingsChangedAlert");
                } else {
                    dfVar2.X = qo6.M0(2131749043, "GroupSettingsChangedAlert");
                }
                alertDialog$Builder2.j(qo6.M0(2131754169, "ApplyTheme"), new uc2(this, (byte) 2));
                alertDialog$Builder2.g(qo6.M0(2131747145, "PassportDiscard"), new uc2(this, (byte) 3));
                showDialog(dfVar2);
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
            vh7 vh7Var = (vh7) w50.g(1, arrayList);
            if (!TextUtils.isEmpty(vh7Var.z)) {
                str = vh7Var.z.toString();
            } else if (!TextUtils.isEmpty(vh7Var.v)) {
                str = vh7Var.v.toString();
            } else {
                str = "";
            }
        } else {
            str = null;
        }
        TLRPC.ChatFull chatFull = this.C0;
        if (chatFull != null && !chatFull.has_welcome_messages && str == null) {
            str = qo6.M0(2131742238, null);
        }
        this.j0.u(qo6.M0(2131742244, null), str, false, 2131231939, true);
    }

    public final void n0() {
        uk1 uk1Var = new uk1(-this.B0.id);
        uk1Var.p0 = this;
        presentFragment(uk1Var);
        kq7.w1(this.currentAccount).d4.edit().putInt("boostingappearance", kq7.w1(this.currentAccount).d4.getInt("boostingappearance", 0) + 1).apply();
    }

    public final void o0(df dfVar, opc opcVar, long j, uj1 uj1Var) {
        dfVar.dismiss();
        if (getParentActivity() == null) {
            return;
        }
        kh6 kh6Var = new kh6(35, this.currentAccount, getResourceProvider(), getParentActivity(), this);
        kh6Var.n1(uj1Var);
        kh6Var.m1(opcVar, true);
        kh6Var.o1(j);
        TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(-j));
        if (O0 != null) {
            kh6Var.K2 = new v02(this, O0, (byte) 25);
        }
        showDialog(kh6Var);
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        this.s.h(i, i2, intent);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        b14 b14Var = this.w;
        if (b14Var != null && b14Var.e) {
            if (z) {
                b14Var.m(true);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cd2.onFragmentCreate():boolean");
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        e06 e06Var = this.s;
        if (e06Var != null) {
            e06Var.c();
        }
        if (this.B0 != null) {
            getNotificationCenter().n(this, e38.V);
            getNotificationCenter().n(this, e38.A5);
            getNotificationCenter().n(this, e38.g5);
            getNotificationCenter().n(this, e38.S3);
        } else {
            getNotificationCenter().n(this, e38.G0);
            if (this.H0.bot) {
                getNotificationCenter().n(this, e38.I3);
            }
        }
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, e38.A1);
        getNotificationCenter().n(this, e38.d1);
        b14 b14Var = this.w;
        if (b14Var != null) {
            b14Var.q();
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
            ((pn) obj).n(null);
        }
        b14 b14Var = this.w;
        if (b14Var != null) {
            b14Var.u();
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
        b14 b14Var = this.w;
        if (b14Var != null) {
            b14Var.v();
            this.w.getEditText().requestFocus();
        }
        B0();
        an.a3(getParentActivity(), this.classGuid);
        C0(true, true);
        this.s.k();
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            EditTextBoldCursor editTextBoldCursor = this.I;
            if (editTextBoldCursor != null) {
                qsd.l(editTextBoldCursor, 30, ord.A6, null);
            }
            ee0 ee0Var = this.e;
            if (ee0Var != null) {
                ee0Var.invalidate();
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    public final void p0(FrameLayout frameLayout, View view) {
        SpannableStringBuilder X2;
        if (!this.K0) {
            TLRPC.ChatFull chatFull = this.C0;
            if (chatFull != null && chatFull.linked_chat_id != 0) {
                X2 = an.X2(qo6.M0(2131752205, "ChannelTopicsDiscussionForbidden"));
            } else {
                X2 = an.X2(qo6.G(getMessagesController().r4.F1.f(), "ChannelTopicsForbidden", new Object[0]));
            }
            x51.b0(this).Q(2131624307, 36, X2).j();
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
        kr0 kr0Var = new kr0(this, view, (byte) 1);
        eVar.c = z;
        eVar.d = z2;
        eVar.e = z3;
        eVar.h = kr0Var;
        presentFragment((e) eVar);
    }

    public final void q0() {
        int i = this.currentAccount;
        TL_bots.BotVerifierSettings botVerifierSettings = this.I0.bot_info.verifier_settings;
        e T = LaunchActivity.T();
        if (T == null) {
            return;
        }
        Bundle k = kl4.k(16, "onlySelect", "dialogsType", true);
        k.putBoolean("resetDelegate", false);
        zp3 zp3Var = new zp3(k);
        zp3Var.setCurrentAccount(i);
        zp3Var.H2 = new ah(zp3Var, i, this.G0, botVerifierSettings);
        T.presentFragment(zp3Var);
    }

    public final void r0(long j, long j2) {
        kq7.w1(this.currentAccount).d3(j, j2, true, false, new hc2(this, (byte) 1));
    }

    @Override
    public final void restoreSelfArgs(Bundle bundle) {
        e06 e06Var = this.s;
        if (e06Var != null) {
            e06Var.f = bundle.getString("path");
        }
    }

    public final void s0() {
        this.T0 = true;
        e38 f = e38.f(this.currentAccount);
        int i = kq7.A5;
        f.k(2, 2);
    }

    @Override
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        e06 e06Var = this.s;
        if (e06Var != null && (str = e06Var.f) != null) {
            bundle.putString("path", str);
        }
        b14 b14Var = this.w;
        if (b14Var != null) {
            String obj = b14Var.getText().toString();
            if (obj.length() != 0) {
                bundle.putString("nameTextView", obj);
            }
        }
    }

    public final void t0() {
        this.z0 = null;
        long j = this.G0;
        if (j == 0) {
            kq7.w1(this.currentAccount).z(this.A0, null, null, null, null, 0.0d, null, null, null, null);
        } else {
            ?? tLMethod = new TLMethod();
            tLMethod.bot = getMessagesController().s1(j);
            tLMethod.id = new TLRPC.TL_inputPhotoEmpty();
            getConnectionsManager().sendRequest(tLMethod, new tc2(this, (byte) 2));
        }
        A0(false, true);
        ee0 ee0Var = this.e;
        Object obj = this.H0;
        if (obj == null) {
            obj = this.B0;
        }
        ee0Var.m(null, null, this.r, obj);
        this.W0.I(0);
        this.g0.e.d();
    }

    public final void u0() {
        ?? tLMethod = new TLMethod();
        tLMethod.peer = getMessagesController().n1(-this.A0);
        tLMethod.admin_id = getMessagesController().u1(getUserConfig().f());
        tLMethod.limit = 0;
        getConnectionsManager().sendRequest(tLMethod, new tc2(this, (byte) 0));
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
        this.s.n(z, new vc2(this, (byte) 0), new n1(this, (byte) 18), 0);
        this.W0.I(0);
        this.W0.L(43);
        this.g0.e.d();
    }

    public final void w0() {
        b14 b14Var;
        boolean z;
        boolean z2;
        String str;
        String str2;
        if (!this.S0 && (b14Var = this.w) != null) {
            if (b14Var.a.length() == 0) {
                Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
                if (vibrator != null) {
                    vibrator.vibrate(200L);
                }
                an.E3(this.w);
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
                TLRPC.UserFull userFull = this.I0;
                if (userFull != null && (str2 = userFull.about) != null) {
                    str3 = str2;
                }
                EditTextBoldCursor editTextBoldCursor = this.I;
                if (editTextBoldCursor != null && !str3.equals(editTextBoldCursor.getText().toString())) {
                    tLMethod.about = this.I.getText().toString();
                }
                this.b = new df(3, null, getParentActivity());
                this.b.setOnCancelListener(new xv0(this, getConnectionsManager().sendRequest(tLMethod, new jn(this, tLMethod, (byte) 20)), (byte) 4));
                this.b.show();
            } else if (!yg2.T(this.B0) && (!this.O0 || this.J0)) {
                getMessagesController().R(getParentActivity(), this.A0, this, new uc2(this, (byte) 6), null);
            } else {
                if (this.C0 != null && yg2.T(this.B0)) {
                    TLRPC.ChatFull chatFull = this.C0;
                    boolean z4 = chatFull.hidden_prehistory;
                    boolean z5 = this.O0;
                    if (z4 != z5) {
                        chatFull.hidden_prehistory = z5;
                        getMessagesController().w5(this.A0, this.O0);
                    }
                }
                if (this.s.g()) {
                    this.R0 = true;
                    df dfVar = new df(3, null, getParentActivity());
                    this.b = dfVar;
                    dfVar.setOnCancelListener(new tu0(this, (byte) 6));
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
                    kq7 messagesController = getMessagesController();
                    long j = this.A0;
                    String obj = this.I.getText().toString();
                    TLRPC.ChatFull chatFull3 = this.C0;
                    messagesController.getClass();
                    ?? tLMethod2 = new TLMethod();
                    tLMethod2.peer = messagesController.n1(-j);
                    tLMethod2.about = obj;
                    messagesController.getConnectionsManager().sendRequest(tLMethod2, new qi5(messagesController, chatFull3, obj, (byte) 23), 64);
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
                    getMessagesController().v5(this.A0, this.J0, this.L0, this.M0);
                    if (this.J0 && !this.L0 && (z3 || z)) {
                        List fragmentStack = getParentLayout().getFragmentStack();
                        for (int i = 0; i < fragmentStack.size(); i++) {
                            if ((fragmentStack.get(i) instanceof rx1) && ((rx1) fragmentStack.get(i)).getArguments().getLong("chat_id") == this.A0) {
                                ((ActionBarLayout) getParentLayout()).a0(i);
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", this.A0);
                                yw5 parentLayout = getParentLayout();
                                HashSet hashSet = u3e.v1;
                                ((ActionBarLayout) parentLayout).b(i, u3e.N0(getMessagesController(), getMessagesStorage(), bundle));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cd2.x0():void");
    }

    public final void y0(TLRPC.ChatFull chatFull) {
        boolean z;
        pn pnVar;
        this.C0 = chatFull;
        if (chatFull != null) {
            TLRPC.Chat chat = this.B0;
            if (chat == null) {
                chat = getMessagesController().O0(Long.valueOf(this.A0));
                this.B0 = chat;
            }
            if (yg2.T(chat) && !this.C0.hidden_prehistory) {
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
            if (chatFull2 != null && yg2.V(chat2)) {
                e2c e2cVar = chatFull2.available_reactions;
                if (e2cVar instanceof h2c) {
                    ArrayList<TLRPC.Reaction> arrayList3 = ((h2c) e2cVar).reactions;
                    int size = arrayList3.size();
                    int i = 0;
                    while (i < size) {
                        TLRPC.Reaction reaction = arrayList3.get(i);
                        i++;
                        TLRPC.Reaction reaction2 = reaction;
                        if (reaction2 instanceof TLRPC.TL_reactionEmoji) {
                            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) q57.e0(mfe.w0).r.get(((TLRPC.TL_reactionEmoji) reaction2).emoticon);
                            if (tL_availableReaction != null) {
                                pnVar = pn.l(mfe.w0, pn.f(), tL_availableReaction.activate_animation);
                            }
                        } else if (reaction2 instanceof TLRPC.TL_reactionCustomEmoji) {
                            pnVar = pn.m(mfe.w0, ((TLRPC.TL_reactionCustomEmoji) reaction2).document_id, null, pn.f());
                        } else {
                            pnVar = null;
                        }
                        if (pnVar != null) {
                            arrayList2.add(pnVar);
                            pnVar.a(null);
                        }
                    }
                } else if (e2cVar instanceof f2c) {
                    ArrayList arrayList4 = q57.e0(mfe.w0).n;
                    int size2 = arrayList4.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj = arrayList4.get(i2);
                        i2++;
                        TLRPC.TL_availableReaction tL_availableReaction2 = (TLRPC.TL_availableReaction) obj;
                        if (tL_availableReaction2 != null) {
                            pn l = pn.l(mfe.w0, pn.f(), tL_availableReaction2.activate_animation);
                            arrayList2.add(l);
                            l.a(null);
                        }
                    }
                }
            }
            arrayList.addAll(arrayList2);
            if (this.e0 != null && getMessagesController().r4.T2.f && yg2.V(this.B0)) {
                this.e0.setVisibility(0);
            }
        }
        l0();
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
            hod hodVar = this.s0;
            int i2 = 0;
            if (hodVar != null) {
                if (this.I0 == null) {
                    z = true;
                } else {
                    z = false;
                }
                hodVar.h(45, z, true);
                TLRPC.UserFull userFull2 = this.I0;
                if (userFull2 != null) {
                    hod hodVar2 = this.s0;
                    if (userFull2.starref_program == null) {
                        format = qo6.M0(2131754330, null);
                    } else {
                        format = String.format(Locale.US, "%.1f%%", Float.valueOf(starrefprogram.commission_permille / 10.0f));
                    }
                    hodVar2.w(format, false);
                }
            }
            hod hodVar3 = this.y0;
            if (hodVar3 != null) {
                TLRPC.UserFull userFull3 = this.I0;
                if (userFull3 != null && (botInfo2 = userFull3.bot_info) != null && botInfo2.verifier_settings != null) {
                    i = 0;
                } else {
                    i = 8;
                }
                hodVar3.setVisibility(i);
            }
            xod xodVar = this.x0;
            if (xodVar != null) {
                TLRPC.UserFull userFull4 = this.I0;
                if (userFull4 == null || (botInfo = userFull4.bot_info) == null || botInfo.verifier_settings == null) {
                    i2 = 8;
                }
                xodVar.setVisibility(i2);
            }
        }
    }

    @Override
    public final void a0() {
    }
}
