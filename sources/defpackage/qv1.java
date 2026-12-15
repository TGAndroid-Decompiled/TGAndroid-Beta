package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.InputFilter;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.text.style.URLSpan;
import android.util.SparseArray;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.Objects;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONObject;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
public final class qv1 implements sd2 {
    public final gw1 a;

    public qv1(gw1 gw1Var) {
        this.a = gw1Var;
    }

    @Override
    public final boolean A1(xa7 xa7Var) {
        pu1 pu1Var;
        gw1 gw1Var = this.a;
        if (gw1Var.Ib == 0 || xa7Var.f1() != gw1Var.Ib || xa7.B0(xa7Var.k) != gw1Var.l6 || gw1Var.g4 != 0) {
            if ((xa7.B0(xa7Var.k) == 1271266957 || ((pu1Var = gw1Var.D0) != null && pu1Var.O)) && gw1Var.g4 != 7) {
                return true;
            }
            return false;
        }
        return true;
    }

    @Override
    public final void B(yd2 yd2Var, float f, float f2) {
        gw1 gw1Var = this.a;
        gw1Var.X5(yd2Var, false, false, f, f2, true, false, false);
        gw1Var.A0.getClass();
        gw1Var.Ec(RecyclerView.T(yd2Var));
    }

    @Override
    public final boolean B1(yd2 yd2Var, int i) {
        gw1 gw1Var = this.a;
        if (gw1Var.xc != 0 && yd2Var.getMessageObject() != null && gw1Var.xc == yd2Var.getMessageObject().f1() && gw1Var.yc == i) {
            return true;
        }
        return false;
    }

    @Override
    public final zvb B2() {
        return this.a.w9;
    }

    @Override
    public final void C0(defpackage.yd2 r25, float r26, float r27, boolean r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qv1.C0(yd2, float, float, boolean):void");
    }

    @Override
    public final void D(yd2 yd2Var, TLRPC.User user, TLRPC.Document document, String str) {
        int i;
        int i2;
        xi7 xi7Var;
        Integer num;
        qt5 b;
        String str2;
        int themedColor;
        boolean isEmpty = TextUtils.isEmpty(str);
        gw1 gw1Var = this.a;
        if (isEmpty) {
            i = ((e) gw1Var).currentAccount;
            bu8 bu8Var = new bu8(gw1Var, i, user, null, null, gw1Var.Ga);
            yd2Var.getLocationOnScreen(new int[2]);
            bu8Var.m2 = yd2Var.getNameStatusX();
            bu8Var.n2 = yd2Var.getNameStatusY();
            bu8Var.q2 = yd2Var.getScaleX();
            bu8Var.o2 = yd2Var.getLeft();
            bu8Var.p2 = yd2Var.getTop();
            bu8Var.r2 = yd2Var;
            int f = klc.f(user);
            if (f >= 7) {
                i2 = ((e) gw1Var).currentAccount;
                yi7 yi7Var = ij7.s1(i2).H3;
                if (yi7Var != null) {
                    xi7Var = yi7Var.d(f);
                } else {
                    xi7Var = null;
                }
                if (xi7Var != null) {
                    num = Integer.valueOf(xi7Var.f());
                } else {
                    num = null;
                }
                bu8Var.l2 = num;
            } else {
                bu8Var.l2 = Integer.valueOf(gw1Var.getThemedColor(vxb.l8[f]));
            }
            om omVar = yd2Var.Ia;
            if (omVar != null && (omVar.f[0] instanceof qm)) {
                bu8Var.q2 *= 0.95f;
                if (document != null) {
                    mf0 mf0Var = new mf0(gw1Var.getParentActivity());
                    aqb d = is3.d(document.thumbs, vxb.g6, 0.2f, false);
                    TLRPC.PhotoSize x = uf4.x(document.thumbs, 90, false, null, false);
                    if ("video/webm".equals(document.mime_type)) {
                        b = qt5.b(document);
                        if (d != null) {
                            d.e = 512;
                            d.f = 512;
                        }
                        str2 = "160_160_g";
                    } else {
                        if (d != null && xa7.M2(document, false)) {
                            d.e = 512;
                            d.f = 512;
                        }
                        b = qt5.b(document);
                        str2 = "160_160";
                    }
                    qt5 qt5Var = b;
                    String str3 = str2;
                    mf0Var.setLayerNum(7);
                    mf0Var.setRoundRadius(bm.M(4.0f));
                    mf0Var.k(qt5Var, str3, qt5.c(x, document), "140_140", d, document);
                    if (xa7.D4(document)) {
                        Integer num2 = bu8Var.l2;
                        if (num2 != null) {
                            themedColor = num2.intValue();
                        } else {
                            themedColor = gw1Var.getThemedColor(vxb.p6);
                        }
                        mf0Var.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
                        bu8Var.t2 = xa7.j1(document);
                    } else {
                        bu8Var.t2 = xa7.j1(document);
                    }
                    bu8Var.s2 = mf0Var;
                    bu8Var.v2 = true;
                }
            }
            gw1Var.showDialog(bu8Var);
            return;
        }
        v11.u(gw1Var.getParentActivity(), "https://" + gw1Var.getMessagesController().P2 + "/nft/" + str);
    }

    @Override
    public final void D0() {
        yd2 yd2Var;
        xa7 messageObject;
        fn m;
        gw1 gw1Var = this.a;
        if (!gw1Var.A3 && !doa.v0 && gw1Var.A0 != null && gw1Var.getParentActivity() != null && gw1Var.fragmentView != null) {
            sm5 sm5Var = gw1Var.I2;
            if (sm5Var != null) {
                if (sm5Var.W) {
                    return;
                }
            } else {
                int indexOfChild = gw1Var.m1.indexOfChild(gw1Var.U);
                if (indexOfChild != -1) {
                    sm5 w4 = gw1Var.w4(250.0f, 3, indexOfChild + 1, false);
                    gw1Var.I2 = w4;
                    w4.d = 10000L;
                    w4.m(gw1Var.getParentActivity().getResources().getDrawable(2131232822).mutate());
                    gw1Var.I2.u(fi6.M0(2131753748, null));
                } else {
                    return;
                }
            }
            int childCount = gw1Var.A0.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = gw1Var.A0.getChildAt(i);
                if ((childAt instanceof yd2) && (messageObject = (yd2Var = (yd2) childAt).getMessageObject()) != null && xa7.N4(messageObject.k) && (m = yd2Var.getPhotoImage().m()) != null && m.o() >= 3000 && !gw1Var.I2.W) {
                    ImageReceiver photoImage = yd2Var.getPhotoImage();
                    float t7 = gw1Var.t7(yd2Var, photoImage.M0);
                    float f = photoImage.O0;
                    View view = (View) yd2Var.getParent();
                    float t72 = gw1Var.t7(yd2Var, -yd2Var.getTop());
                    if (t7 <= bm.M(80.0f)) {
                        continue;
                    } else if ((t7 + f) - t72 <= (f / 4.0f) + view.getMeasuredHeight()) {
                        gw1Var.ic = yd2Var;
                        sm5 sm5Var2 = gw1Var.I2;
                        sm5Var2.r0 = new oo1(gw1Var, (byte) 10);
                        sm5Var2.x(gw1Var.s7(yd2Var, yd2Var.getNoSoundIconCenterX()), t7, true);
                        doa.C(true);
                        return;
                    }
                }
            }
        }
    }

    @Override
    public final void D1(yd2 yd2Var, boolean z) {
        e(yd2Var, z, false, false);
    }

    @Override
    public final void E(yd2 yd2Var) {
        xa7 messageObject;
        if (yd2Var != null && (messageObject = yd2Var.getMessageObject()) != null && messageObject.k != null) {
            int f1 = messageObject.f1();
            gw1 gw1Var = this.a;
            if (gw1Var.xc != f1 || gw1Var.yc != 7) {
                TLRPC.InputPeer j1 = gw1Var.getMessagesController().j1(xa7.B0(messageObject.k));
                TL_iv.getRichMessage getrichmessage = new TL_iv.getRichMessage();
                getrichmessage.peer = j1;
                getrichmessage.id = f1;
                u11 u11Var = gw1Var.Bc;
                if (u11Var != null) {
                    u11Var.a(true);
                    gw1Var.Bc = null;
                }
                lr1 lr1Var = new lr1(gw1Var, f1, yd2Var, (byte) 2);
                lr1Var.b = new hk1(gw1Var, r3, (byte) 13);
                gw1Var.Bc = lr1Var;
                lr1Var.d();
                int[] iArr = {gw1Var.getConnectionsManager().sendRequestTyped(getrichmessage, new tc((byte) 0), new xn1(gw1Var, lr1Var, iArr, yd2Var, messageObject, (byte) 2))};
            }
        }
    }

    @Override
    public final void E1(ua7 ua7Var) {
        StaticLayout staticLayout = ua7Var.e;
        if (staticLayout != null && staticLayout.getText() != null) {
            String charSequence = ua7Var.e.getText().toString();
            SpannableString spannableString = new SpannableString(charSequence);
            spannableString.setSpan(new um2(ua7Var.L, charSequence, false), 0, spannableString.length(), 33);
            bm.g(spannableString);
            m41.b0(this.a).i(fi6.M0(2131751981, null)).j();
        }
    }

    @Override
    public final void E2(yd2 yd2Var) {
        this.a.Ia(yd2Var);
    }

    @Override
    public final boolean F0(defpackage.yd2 r42, org.telegram.tgnet.TLRPC.PollAnswer r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qv1.F0(yd2, org.telegram.tgnet.TLRPC$PollAnswer):boolean");
    }

    @Override
    public final boolean G(defpackage.yd2 r33, org.telegram.tgnet.TLRPC.TodoItem r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qv1.G(yd2, org.telegram.tgnet.TLRPC$TodoItem):boolean");
    }

    @Override
    public final void G0(yd2 yd2Var, long j) {
        Bundle k = a37.k(j, "user_id");
        e eVar = this.a;
        if (eVar.getMessagesController().C(k, eVar, yd2Var.getMessageObject(), null)) {
            eVar.presentFragment(new gw1(k));
        }
    }

    @Override
    public final void G1(yd2 yd2Var, int i) {
        TLRPC.WebPage webPage;
        int i2;
        int i3;
        TLRPC.MessageMedia messageMedia;
        TLRPC.TL_webPageAttributeStory tL_webPageAttributeStory;
        TL_stories.StoryItem storyItem;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia2;
        TLRPC.User user;
        String M0;
        int i4;
        TLRPC.User user2;
        int i5;
        TLRPC.WebPage webPage2;
        TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway;
        final boolean z;
        xa7 messageObject = yd2Var.getMessageObject();
        boolean z2 = false;
        jv1 jv1Var = null;
        jv1 jv1Var2 = null;
        File file = null;
        jv1 jv1Var3 = null;
        jv1 jv1Var4 = null;
        if (i == 19) {
            u11 u11Var = this.a.Bc;
            if (u11Var != null) {
                u11Var.a(true);
            }
            gw1 gw1Var = this.a;
            if (yd2Var.getMessageObject() != null) {
                jv1Var2 = new jv1(this, yd2Var, (byte) 2);
            }
            gw1Var.Bc = jv1Var2;
            gw1 gw1Var2 = this.a;
            final u11 u11Var2 = gw1Var2.Bc;
            final Activity parentActivity = gw1Var2.getParentActivity();
            final rxb resourceProvider = this.a.getResourceProvider();
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            u11Var2.d();
            u11Var2.b = new do0(atomicBoolean, (byte) 0);
            TLRPC.MessageMedia messageMedia3 = messageObject.k.media;
            if (messageMedia3 instanceof TLRPC.TL_messageMediaGiveawayResults) {
                TLRPC.TL_messageMediaGiveawayResults tL_messageMediaGiveawayResults = (TLRPC.TL_messageMediaGiveawayResults) messageMedia3;
                tL_messageMediaGiveaway = new TLRPC.TL_messageMediaGiveaway();
                tL_messageMediaGiveaway.prize_description = tL_messageMediaGiveawayResults.prize_description;
                tL_messageMediaGiveaway.months = tL_messageMediaGiveawayResults.months;
                tL_messageMediaGiveaway.quantity = tL_messageMediaGiveawayResults.winners_count + tL_messageMediaGiveawayResults.unclaimed_count;
                tL_messageMediaGiveaway.only_new_subscribers = tL_messageMediaGiveawayResults.only_new_subscribers;
                tL_messageMediaGiveaway.until_date = tL_messageMediaGiveawayResults.until_date;
                tL_messageMediaGiveaway.stars = tL_messageMediaGiveawayResults.stars;
                tL_messageMediaGiveaway.flags = tL_messageMediaGiveawayResults.flags;
            } else {
                tL_messageMediaGiveaway = (TLRPC.TL_messageMediaGiveaway) messageMedia3;
            }
            final TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway2 = tL_messageMediaGiveaway;
            final String b = ho0.b(messageObject);
            TLRPC.Chat M02 = ij7.s1(wkc.t0).M0(Long.valueOf(-messageObject.a1()));
            if (M02 != null && bf2.V(M02)) {
                z = true;
            } else {
                z = false;
            }
            final long j = messageObject.k.date * 1000;
            xo0.e(messageObject, new qmc(atomicBoolean, u11Var2, z, b, j, tL_messageMediaGiveaway2, parentActivity, resourceProvider) {
                public final AtomicBoolean a;
                public final u11 b;
                public final boolean c;
                public final String d;
                public final TLRPC.TL_messageMediaGiveaway e;
                public final Activity f;
                public final rxb g;

                {
                    this.e = tL_messageMediaGiveaway2;
                    this.f = parentActivity;
                    this.g = resourceProvider;
                }

                @Override
                public final void a(Object obj) {
                    TLRPC.payments_GiveawayInfo payments_giveawayinfo = (TLRPC.payments_GiveawayInfo) obj;
                    if (!this.a.get()) {
                        this.b.b();
                        boolean z3 = payments_giveawayinfo instanceof TLRPC.TL_payments_giveawayInfo;
                        boolean z4 = this.c;
                        String str = this.d;
                        TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway3 = this.e;
                        Activity activity = this.f;
                        rxb rxbVar = this.g;
                        if (z3) {
                            ho0.d(z4, str, (TLRPC.TL_payments_giveawayInfo) payments_giveawayinfo, tL_messageMediaGiveaway3, activity, rxbVar);
                        } else if (payments_giveawayinfo instanceof TLRPC.TL_payments_giveawayInfoResults) {
                            ho0.e(z4, str, (TLRPC.TL_payments_giveawayInfoResults) payments_giveawayinfo, tL_messageMediaGiveaway3, activity, rxbVar);
                        }
                    }
                }
            }, new wn0(atomicBoolean, u11Var2, (byte) 0));
        } else if (i == 21) {
            a.t();
            boolean z3 = o21.a;
            a.q();
            v11.u(this.a.getParentActivity(), o21.g);
        } else if (i == 84) {
            this.a.Ha(yd2Var);
        } else if (i == 80) {
            gw1 gw1Var3 = this.a;
            pn pnVar = mr8.H1;
            if (gw1Var3.getParentActivity() != null) {
                gw1Var3.showDialog(new mr8(gw1Var3.getContext(), gw1Var3.getCurrentAccount(), messageObject, gw1Var3.getResourceProvider()));
            }
        } else if (i == 0) {
            TLRPC.MessageMedia messageMedia4 = messageObject.k.media;
            if (messageMedia4 != null && (webPage2 = messageMedia4.webpage) != null && webPage2.cached_page != null) {
                z02 z02Var = this.a.c4;
                if (z02Var != null) {
                    String str = webPage2.url;
                    je4 je4Var = z02Var.n;
                    long uptimeMillis = SystemClock.uptimeMillis();
                    if (str == null || !str.equals(je4Var.a) || uptimeMillis - je4Var.b >= 1000) {
                        je4Var.a = str;
                        je4Var.b = uptimeMillis;
                        z02Var.a(messageObject, "open_iv", null, null, false);
                    }
                }
                LaunchActivity launchActivity = LaunchActivity.I1;
                if (launchActivity == null || launchActivity.O() == null || LaunchActivity.I1.O().k(messageObject) == null) {
                    this.a.createArticleViewer(false).L(messageObject, null, null, null);
                }
            }
        } else if (i == 5) {
            long j2 = messageObject.k.media.user_id;
            if (j2 != 0) {
                i5 = ((e) this.a).currentAccount;
                user2 = ij7.s1(i5).X1(Long.valueOf(j2));
            } else {
                user2 = null;
            }
            gw1 gw1Var4 = this.a;
            TLRPC.MessageMedia messageMedia5 = messageObject.k.media;
            String str2 = messageMedia5.phone_number;
            String str3 = messageMedia5.vcard;
            String str4 = messageMedia5.first_name;
            String str5 = messageMedia5.last_name;
            if (user2 != null) {
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", user2.id);
                bundle.putBoolean("show_add_to_contacts", true);
                bundle.putString("vcard", str3);
                bundle.putString("vcard_phone", str2);
                bundle.putString("vcard_first_name", str4);
                bundle.putString("vcard_last_name", str5);
                gw1Var4.presentFragment(new ProfileActivity(bundle, null));
                return;
            }
            try {
                if (!TextUtils.isEmpty(str3)) {
                    File i1 = bm.i1();
                    i1.mkdirs();
                    file = new File(i1, "vcard.vcf");
                    BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file));
                    bufferedWriter.write(str3);
                    bufferedWriter.close();
                }
                gw1Var4.showDialog(new eg8(gw1Var4, null, user2, null, file, sf8.i(str2, false), str4, str5, gw1Var4.Ga));
            } catch (Exception e) {
                zf4.g(e, true);
            }
        } else if (i == 30) {
            this.a.presentFragment(new gw1(a37.k(messageObject.k.media.user_id, "user_id")));
        } else if (i == 31) {
            long j3 = messageObject.k.media.user_id;
            if (j3 != 0) {
                i4 = ((e) this.a).currentAccount;
                user = ij7.s1(i4).X1(Long.valueOf(j3));
            } else {
                user = null;
            }
            if (user != null) {
                if (!TextUtils.isEmpty(messageObject.Z1)) {
                    M0 = messageObject.Z1.toString();
                } else if (!TextUtils.isEmpty(user.phone)) {
                    M0 = c4c.k(new StringBuilder("+"), user.phone, sf8.g());
                } else {
                    String str6 = xa7.o1(messageObject.k).phone_number;
                    if (!TextUtils.isEmpty(str6)) {
                        M0 = sf8.g().f(str6);
                    } else {
                        M0 = fi6.M0(2131747474, null);
                    }
                }
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", user.id);
                bundle2.putString("phone", M0);
                bundle2.putBoolean("addContact", true);
                this.a.presentFragment(new tw2(bundle2));
            }
        } else if (i != 23 && i != 24) {
            if (messageObject.s4()) {
                this.a.V9(messageObject, false, false);
                if (messageObject.T0 != null) {
                    u11 u11Var3 = this.a.Bc;
                    if (u11Var3 != null) {
                        u11Var3.a(true);
                    }
                    gw1 gw1Var5 = this.a;
                    if (yd2Var.getMessageObject() != null) {
                        jv1Var3 = new jv1(this, yd2Var, (byte) 4);
                    }
                    gw1Var5.Bc = jv1Var3;
                    Activity parentActivity2 = this.a.getParentActivity();
                    Uri parse = Uri.parse(messageObject.T0);
                    gw1 gw1Var6 = this.a;
                    v11.t(parentActivity2, parse, true, false, false, gw1Var6.Bc, null, false, gw1Var6.getMessagesController().n4.J2.f, false, false);
                    return;
                }
                return;
            }
            TLRPC.WebPage X1 = messageObject.X1();
            if (X1 == null && (message = messageObject.k) != null && (messageMedia2 = message.media) != null) {
                X1 = messageMedia2.webpage;
            }
            TLRPC.WebPage webPage3 = X1;
            if (webPage3 != null) {
                if (webPage3.attributes != null) {
                    for (int i6 = 0; i6 < webPage3.attributes.size(); i6++) {
                        if ((webPage3.attributes.get(i6) instanceof TLRPC.TL_webPageAttributeStory) && (storyItem = (tL_webPageAttributeStory = (TLRPC.TL_webPageAttributeStory) webPage3.attributes.get(i6)).storyItem) != null) {
                            storyItem.dialogId = ri3.n(tL_webPageAttributeStory.peer);
                            tL_webPageAttributeStory.storyItem.messageId = messageObject.f1();
                            tL_webPageAttributeStory.storyItem.messageType = 1;
                            this.a.getOrCreateStoryViewer().J(this.a.getParentActivity(), tL_webPageAttributeStory.storyItem, ggb.a(this.a.A0));
                            return;
                        }
                    }
                }
                if (!this.a.qa(webPage3.url, yd2Var, null, messageObject.f1(), 2)) {
                    u11 u11Var4 = this.a.Bc;
                    if (u11Var4 != null) {
                        u11Var4.a(true);
                    }
                    gw1 gw1Var7 = this.a;
                    if (yd2Var.getMessageObject() != null) {
                        jv1Var4 = new jv1(this, yd2Var, (byte) 5);
                    }
                    gw1Var7.Bc = jv1Var4;
                    v11.t(this.a.getParentActivity(), Uri.parse(webPage3.url), true, true, false, this.a.Bc, null, false, true, false, false);
                }
            }
        } else {
            if (i == 24) {
                z2 = true;
            }
            TLRPC.Message message2 = messageObject.k;
            if (message2 != null && (messageMedia = message2.media) != null) {
                webPage = messageMedia.webpage;
            } else {
                webPage = null;
            }
            if (webPage != null && webPage.url != null) {
                Matcher matcher = Pattern.compile("^https?\\:\\/\\/t\\.me\\/add(?:emoji|stickers)\\/(.+)$").matcher(webPage.url);
                u11 u11Var5 = this.a.Bc;
                if (u11Var5 != null) {
                    u11Var5.a(true);
                }
                gw1 gw1Var8 = this.a;
                if (yd2Var.getMessageObject() != null) {
                    jv1Var = new jv1(this, yd2Var, (byte) 3);
                }
                gw1Var8.Bc = jv1Var;
                if (matcher.matches() && matcher.groupCount() > 1 && matcher.group(1) != null) {
                    String group = matcher.group(1);
                    i2 = ((e) this.a).currentAccount;
                    if (my6.d0(i2).q0(group) == null) {
                        this.a.Bc.d();
                        TLRPC.TL_messages_getStickerSet tL_messages_getStickerSet = new TLRPC.TL_messages_getStickerSet();
                        TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                        tL_inputStickerSetShortName.short_name = group;
                        tL_messages_getStickerSet.stickerset = tL_inputStickerSetShortName;
                        i3 = ((e) this.a).currentAccount;
                        this.a.Bc.b = new be(this, ConnectionsManager.getInstance(i3).sendRequest(tL_messages_getStickerSet, new fa1((byte) 1, this, z2)), (byte) 22);
                        return;
                    }
                }
                v11.t(this.a.getParentActivity(), Uri.parse(webPage.url), true, true, false, this.a.Bc, null, false, true, false, false);
            }
        }
    }

    @Override
    public final boolean H0(yd2 yd2Var) {
        int i;
        xa7 messageObject;
        TLRPC.Message message;
        if (yd2Var != null) {
            gw1 gw1Var = this.a;
            if (gw1Var.getParentActivity() != null) {
                i = ((e) gw1Var).currentAccount;
                if (ij7.s1(i).E4() && (messageObject = yd2Var.getMessageObject()) != null && (message = messageObject.k) != null && message.rich_message != null) {
                    if (!messageObject.L2 || message.translatedRichMessage == null) {
                        return messageObject.u(gw1Var.e);
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void H1(yd2 yd2Var, boolean z, boolean z2) {
        e(yd2Var, z, false, z2);
    }

    @Override
    public final int I0() {
        gw1 gw1Var = this.a;
        es1 es1Var = gw1Var.A0;
        if (es1Var == null) {
            return 0;
        }
        return (es1Var.getMeasuredHeight() - gw1Var.A0.getPaddingBottom()) - ((int) gw1Var.R9);
    }

    @Override
    public final void I1(xa7 xa7Var, String str, String str2, String str3, String str4, int i, int i2) {
        try {
            gw1 gw1Var = this.a;
            hy3.D0(gw1Var, xa7Var, gw1Var.ib, str2, str3, str4, str, i, i2, -1, gw1Var.U7());
        } catch (Throwable th) {
            zf4.g(th, true);
        }
    }

    @Override
    public final void J(yd2 yd2Var, TLRPC.Document document, RectF rectF) {
        int i;
        if (yd2Var != null && document != null) {
            gw1 gw1Var = this.a;
            if (gw1Var.getParentLayout() != null && k2(yd2Var)) {
                boolean L3 = xa7.L3(document);
                yd2Var.setScrimBlockBounds(rectF);
                q06 K = q06.K(gw1Var, yd2Var);
                if (L3) {
                    i = 2131745551;
                } else {
                    i = 2131745571;
                }
                K.b(2131232124, fi6.M0(i, null), new ip1(this, yd2Var, document, (byte) 3), false);
                K.p = new bv1(yd2Var, rectF, (byte) 0);
                K.c0();
            }
        }
    }

    @Override
    public final void J1(yd2 yd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        Uri parse;
        boolean z2;
        mv1 mv1Var;
        if (str == null || (parse = Uri.parse(str)) == null) {
            return;
        }
        if (!z && v11.j(str, false, false)) {
            z2 = true;
        } else {
            z2 = z;
        }
        gw1 gw1Var = this.a;
        z02 z02Var = gw1Var.c4;
        if (z02Var != null) {
            z02Var.b(yd2Var.getMessageObject(), str);
        }
        u11 u11Var = gw1Var.Bc;
        if (u11Var != null) {
            u11Var.a(true);
        }
        if (yd2Var.getMessageObject() == null) {
            mv1Var = null;
        } else {
            mv1Var = new mv1(this, yd2Var);
        }
        gw1Var.Bc = mv1Var;
        if (!z2 && !v11.g(parse, false, null)) {
            dk.o0(gw1Var, str, true, true, true, !z2, gw1Var.Bc, webPage, gw1Var.Ga);
        } else {
            v11.t(gw1Var.getParentActivity(), parse, true, true, false, gw1Var.Bc, null, false, true, false, false);
        }
    }

    @Override
    public final void K(yd2 yd2Var) {
        xa7 messageObject = yd2Var.getMessageObject();
        TLRPC.Message message = messageObject.k;
        message.summarizedOpen = !message.summarizedOpen;
        messageObject.k6(true);
        gw1 gw1Var = this.a;
        gw1Var.getMessagesStorage().b2(xa7.B0(messageObject.k), messageObject.k);
        gw1Var.getMessagesController().l4.h(messageObject, true, false);
        e(yd2Var, true, false, true);
    }

    @Override
    public final void L1(yd2 yd2Var) {
        xa7 messageObject = yd2Var.getMessageObject();
        if (messageObject.k.send_state != 0) {
            this.a.getSendMessagesHelper().f(messageObject);
        }
    }

    @Override
    public final boolean M1() {
        gw1 gw1Var = this.a;
        if (gw1Var.m1.getKeyboardHeight() + gw1Var.Qa >= bm.M(20.0f)) {
            return true;
        }
        return false;
    }

    @Override
    public final void N(defpackage.yd2 r22, int r23, float r24, float r25, boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qv1.N(yd2, int, float, float, boolean):void");
    }

    @Override
    public final boolean N0(long j) {
        TLRPC.ChatFull N0;
        gw1 gw1Var = this.a;
        TLRPC.Chat chat = gw1Var.e;
        if (chat == null || bf2.V(chat)) {
            return false;
        }
        ij7 messagesController = gw1Var.getMessagesController();
        long j2 = gw1Var.e.id;
        if (j2 == j) {
            messagesController.getClass();
            return true;
        }
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j2));
        if (messagesController.getUserConfig().e() == j && M0 != null && M0.creator) {
            return true;
        }
        ro6 ro6Var = (ro6) messagesController.s1.f(j2);
        if (ro6Var == null && (N0 = messagesController.N0(j2)) != null && N0.participants != null) {
            for (int i = 0; i < N0.participants.participants.size(); i++) {
                TLRPC.ChatParticipant chatParticipant = N0.participants.participants.get(i);
                if (chatParticipant.user_id == j) {
                    return chatParticipant instanceof TLRPC.TL_chatParticipantCreator;
                }
            }
        }
        return ((TLRPC.ChannelParticipant) ro6Var.f(j)) instanceof TLRPC.TL_channelParticipantCreator;
    }

    @Override
    public final void N1(yd2 yd2Var, rr0 rr0Var) {
        TLRPC.Message message;
        int i;
        int i2;
        int i3;
        int M;
        xa7 messageObject = yd2Var.getMessageObject();
        if (messageObject != null && (message = messageObject.k) != null) {
            byte b = rr0Var.a;
            TL_stars.StarsAmount starsAmount = null;
            gw1 gw1Var = this.a;
            if (b == 1) {
                long n = ri3.n(message.from_id);
                d8d d8dVar = new d8d(this, message, (byte) 1);
                Pattern pattern = dk.a;
                Activity parentActivity = gw1Var.getParentActivity();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, parentActivity);
                String M0 = fi6.M0(2131743943, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = bm.V2(fi6.a0(null, null, 2131743942, ij7.s1(wkc.t0).A1(n, false)));
                FrameLayout frameLayout = new FrameLayout(parentActivity);
                frameLayout.setClipChildren(false);
                EditText editText = new EditText(parentActivity);
                xyb.X(editText, vxb.A6, null);
                editText.setHint(fi6.M0(2131743941, null));
                xyb.D(editText, vxb.B6, null);
                editText.setTextSize(1, 16.0f);
                editText.setBackground(vxb.Q(parentActivity));
                editText.setMaxLines(4);
                editText.setRawInputType(147457);
                editText.setImeOptions(6);
                editText.setFilters(new InputFilter[]{new uj(parentActivity)});
                if (fi6.a0) {
                    i3 = bm.M(24.0f);
                } else {
                    i3 = 0;
                }
                int M2 = bm.M(8.0f);
                if (fi6.a0) {
                    M = 0;
                } else {
                    M = bm.M(24.0f);
                }
                editText.setPadding(i3, M2, M, bm.M(8.0f));
                editText.setSelection(editText.getText().toString().length());
                alertDialog$Builder.n(frameLayout);
                alertDialog$Builder.j(fi6.M0(2131751563, null), new o(d8dVar, editText, (byte) 4));
                alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                deVar.O = new rf(editText, (byte) 0);
                frameLayout.addView(editText, x2f.d(-1, -2.0f, 0, 23.0f, 0.0f, 23.0f, 21.0f));
                editText.requestFocus();
                bm.g3(new c1(editText, (byte) 13), 100L);
                gw1Var.showDialog(deVar);
                TextView textView = (TextView) deVar.d(-1);
                if (textView != null) {
                    xyb.X(textView, vxb.k7, null);
                }
            } else if (b == 2) {
                if (message.suggested_post != null) {
                    i = ((e) gw1Var).currentAccount;
                    boolean A = bf2.A(i, gw1Var.e, 24);
                    if (A) {
                        i2 = ((e) gw1Var).currentAccount;
                        bf2.A(i2, gw1Var.e, 5);
                    }
                    fh fhVar = new fh(this, message, A, messageObject, (byte) 6);
                    TLRPC.SuggestedPost suggestedPost = message.suggested_post;
                    if (suggestedPost != null) {
                        starsAmount = suggestedPost.price;
                    }
                    gw1Var.r5(fhVar, ik.m(starsAmount), !A);
                }
            } else if (b == 3) {
                gw1Var.X5(yd2Var, true, false, yd2Var.getLastTouchX(), yd2Var.getLastTouchY(), true, false, true);
            } else if (b == 4) {
                gw1Var.g2.k(messageObject.Z1(), true);
            }
        }
    }

    @Override
    public final boolean P() {
        SparseArray[] sparseArrayArr = this.a.o6;
        if (sparseArrayArr[1].size() + sparseArrayArr[0].size() <= 0) {
            return false;
        }
        return true;
    }

    @Override
    public final void Q(yd2 yd2Var, CharacterStyle characterStyle, boolean z) {
        z02 z02Var;
        String str;
        gw1 gw1Var = this.a;
        if (!z && (z02Var = gw1Var.c4) != null) {
            xa7 messageObject = yd2Var.getMessageObject();
            if (characterStyle instanceof gic) {
                str = "@";
            } else if ((characterStyle instanceof URLSpan) && !(characterStyle instanceof is4)) {
                str = ((URLSpan) characterStyle).getURL();
            } else {
                str = null;
            }
            z02Var.b(messageObject, str);
        }
        gw1Var.l6(characterStyle, z, yd2Var.getMessageObject(), yd2Var);
    }

    @Override
    public final void Q0(yd2 yd2Var, boolean z) {
        e(yd2Var, z, true, false);
    }

    @Override
    public final void Q1() {
        rxb rxbVar;
        gw1 gw1Var = this.a;
        if (gw1Var.m1 != null && gw1Var.getParentActivity() != null) {
            Context context = gw1Var.m1.getContext();
            rxbVar = ((e) gw1Var).resourceProvider;
            ek5.U0(context, gw1Var, rxbVar, null);
        }
    }

    @Override
    public final boolean R() {
        gw1 gw1Var = this.a;
        if (!klc.B(gw1Var.f) && !klc.D(gw1Var.f)) {
            return false;
        }
        return true;
    }

    @Override
    public final void R0(defpackage.yd2 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qv1.R0(yd2):void");
    }

    @Override
    public final boolean S1(bn bnVar) {
        TLRPC.InputStickerSet j1;
        int i;
        gw1 gw1Var = this.a;
        if (!gw1Var.getMessagesController().N3() && bnVar != null && !bnVar.standard) {
            long documentId = bnVar.getDocumentId();
            TLRPC.Document document = bnVar.document;
            if (document == null) {
                i = ((e) gw1Var).currentAccount;
                document = qm.e(i, documentId);
            }
            if (document != null && (j1 = xa7.j1(document)) != null) {
                my6.d0(wkc.t0).n0(j1, true);
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(j1);
                j14 j14Var = new j14(gw1Var, gw1Var.getParentActivity(), gw1Var.Ga, arrayList);
                b14 b14Var = j14Var.l1;
                b14Var.getClass();
                ImageReceiver imageReceiver = new ImageReceiver(b14Var);
                b14Var.w = imageReceiver;
                if (b14Var.d) {
                    imageReceiver.I();
                }
                b14Var.x = true;
                b14Var.y.e(true, 1.0f);
                b14Var.w.Z(qt5.b(document), "140_140", qt5.c(uf4.x(document.thumbs, 90, false, null, false), document), "140_140", is3.d(document.thumbs, vxb.g6, 0.2f, true), 0L, null, null, 0);
                b14Var.w.m0(7);
                ImageReceiver imageReceiver2 = b14Var.w;
                imageReceiver2.v0 = true;
                imageReceiver2.u0 = true;
                imageReceiver2.M(1);
                ImageReceiver imageReceiver3 = b14Var.w;
                imageReceiver3.x0 = true;
                imageReceiver3.p0(b14Var);
                boolean U7 = gw1Var.U7();
                j14Var.g0 = U7;
                j14Var.h = U7;
                gw1Var.showDialog(j14Var);
                return true;
            }
        }
        return false;
    }

    @Override
    public final void V1(yd2 yd2Var, TLObject tLObject, boolean z) {
        dr5 dr5Var;
        int i;
        long j;
        int i2;
        dr5 dr5Var2;
        gw1 gw1Var = this.a;
        if (gw1Var.getParentActivity() != null && tLObject != null) {
            dr5Var = ((e) gw1Var).parentLayout;
            if (dr5Var != null) {
                dr5Var2 = ((e) gw1Var).parentLayout;
                if (((ActionBarLayout) dr5Var2).v()) {
                    return;
                }
            }
            Bundle bundle = new Bundle();
            boolean z2 = tLObject instanceof TLRPC.Chat;
            if (z2) {
                bundle.putLong("chat_id", ((TLRPC.Chat) tLObject).id);
            } else if (tLObject instanceof TLRPC.User) {
                bundle.putLong("user_id", ((TLRPC.User) tLObject).id);
            } else {
                return;
            }
            TLRPC.Chat chat = null;
            if (z && z2) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232593, 2, gw1Var.getResourceProvider(), gw1Var.getParentActivity());
                xyb.h(vxb.A8, gw1Var.getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
                c8 c8Var = new c8(gw1Var.getParentActivity(), false, false);
                c8Var.k(fi6.M0(2131747453, null), 2131232098, null);
                c8Var.setMinimumWidth(160);
                c8Var.setOnClickListener(new x81(this, (byte) 10));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                c8 c8Var2 = new c8(gw1Var.getParentActivity(), false, false);
                c8Var2.k(fi6.M0(2131746304, null), 2131232054, null);
                c8Var2.setMinimumWidth(160);
                c8Var2.setOnClickListener(new c0(this, (TLRPC.Chat) tLObject, yd2Var, (byte) 19));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var2);
                gw1 gw1Var2 = new gw1(bundle);
                gw1Var2.la = true;
                gw1Var.presentFragmentAsPreviewWithMenu(gw1Var2, actionBarPopupWindow$ActionBarPopupWindowLayout);
                gw1Var.o5();
                return;
            }
            if (z2) {
                chat = (TLRPC.Chat) tLObject;
            }
            if (bf2.V(chat)) {
                TLRPC.Chat chat2 = (TLRPC.Chat) tLObject;
                i = ((e) gw1Var).currentAccount;
                long j2 = -chat2.id;
                if (chat2.min) {
                    j = 0;
                } else {
                    j = chat2.access_hash;
                }
                i2 = ((e) gw1Var).currentAccount;
                ee4 ee4Var = new ee4(j2, j, 0, "open_channel", null, "channel_rec", null, be4.g(i2), Utilities.b.nextLong());
                String i3 = be4.i(i);
                if (i3 != null) {
                    be4.e.postRunnable(new ud4(i3, ee4Var, (byte) 0));
                }
            }
            gw1Var.presentFragment(new gw1(bundle));
        }
    }

    @Override
    public final int W() {
        return this.a.g4;
    }

    @Override
    public final void W1(yd2 yd2Var) {
        TLRPC.Chat chat;
        TLRPC.ChatParticipant chatParticipant;
        TLRPC.ChatFull N0;
        TLRPC.User currentUser = yd2Var.getCurrentUser();
        gw1 gw1Var = this.a;
        if (bm.F1(gw1Var.getParentActivity()) && (chat = gw1Var.e) != null && currentUser != null && !bf2.V(chat)) {
            ij7 messagesController = gw1Var.getMessagesController();
            long j = gw1Var.e.id;
            long j2 = currentUser.id;
            ro6 ro6Var = (ro6) messagesController.s1.f(j);
            if (ro6Var == null && (N0 = messagesController.N0(j)) != null && N0.participants != null) {
                for (int i = 0; i < N0.participants.participants.size(); i++) {
                    chatParticipant = N0.participants.participants.get(i);
                    if (chatParticipant.user_id == j2) {
                        break;
                    }
                }
            }
            chatParticipant = (TLObject) ro6Var.f(j2);
            d(yd2Var, chatParticipant);
        }
    }

    @Override
    public final void X(yd2 yd2Var) {
        xa7 primaryMessageObject = yd2Var.getPrimaryMessageObject();
        if (primaryMessageObject == null) {
            return;
        }
        this.a.ad(primaryMessageObject, false);
    }

    @Override
    public final boolean X0(yd2 yd2Var, final TLRPC.TodoItem todoItem, final boolean z) {
        TLRPC.Peer peer;
        int i;
        TLRPC.Peer peer2;
        int i2;
        boolean n3 = xa7.n3(yd2Var.getMessageObject().k);
        gw1 gw1Var = this.a;
        if (n3) {
            TLRPC.Message message = yd2Var.getMessageObject().k;
            if (message != null) {
                peer2 = message.from_id;
            } else {
                peer2 = null;
            }
            long n = ri3.n(peer2);
            m41 b0 = m41.b0(gw1Var);
            i2 = ((e) gw1Var).currentAccount;
            b0.Q(2131624116, 36, bm.V2(fi6.a0(null, null, 2131743643, ri3.k(i2, n)))).k(true);
            return false;
        } else if (!yd2Var.getMessageObject().q()) {
            TLRPC.Message message2 = yd2Var.getMessageObject().k;
            if (message2 != null) {
                peer = message2.from_id;
            } else {
                peer = null;
            }
            long n2 = ri3.n(peer);
            m41 b02 = m41.b0(gw1Var);
            i = ((e) gw1Var).currentAccount;
            b02.Q(2131624116, 36, bm.V2(fi6.a0(null, null, 2131743644, ri3.k(i, n2)))).k(true);
            return false;
        } else if (!gw1Var.getUserConfig().p()) {
            m41.b0(gw1Var).Q(2131624214, 36, bm.Q2(fi6.M0(2131743620, null), -1, 2, new zu1(this, (byte) 9), null)).k(true);
            return false;
        } else {
            final long M = bf2.M(gw1Var.e, gw1Var.s8, true);
            final nga sendMessagesHelper = gw1Var.getSendMessagesHelper();
            final xa7 messageObject = yd2Var.getMessageObject();
            sendMessagesHelper.getClass();
            if (messageObject == null) {
                return true;
            }
            final int hash = Objects.hash(Long.valueOf(xa7.B0(messageObject.k)), Integer.valueOf(messageObject.f1()), Integer.valueOf(todoItem.id));
            sendMessagesHelper.I.put(Integer.valueOf(hash), Boolean.valueOf(z));
            TLRPC.TL_messages_toggleTodoCompleted tL_messages_toggleTodoCompleted = new TLRPC.TL_messages_toggleTodoCompleted();
            tL_messages_toggleTodoCompleted.msg_id = messageObject.f1();
            tL_messages_toggleTodoCompleted.peer = sendMessagesHelper.getMessagesController().j1(xa7.B0(messageObject.k));
            if (z) {
                tL_messages_toggleTodoCompleted.completed.add(Integer.valueOf(todoItem.id));
            } else {
                tL_messages_toggleTodoCompleted.incompleted.add(Integer.valueOf(todoItem.id));
            }
            sendMessagesHelper.getConnectionsManager().sendRequest(tL_messages_toggleTodoCompleted, new RequestDelegate() {
                @Override
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    nga ngaVar = nga.this;
                    final boolean z2 = z;
                    if (tL_error == null) {
                        final wl7 messagesStorage = ngaVar.getMessagesStorage();
                        xa7 xa7Var = messageObject;
                        final long B0 = xa7.B0(xa7Var.k);
                        final int f1 = xa7Var.f1();
                        final int i3 = todoItem.id;
                        final long e = messagesStorage.getUserConfig().e();
                        final int currentTime = messagesStorage.getConnectionsManager().getCurrentTime();
                        qr3 qr3Var = messagesStorage.a;
                        final long j = M;
                        qr3Var.b(new Runnable() {
                            @Override
                            public final void run() {
                                throw new UnsupportedOperationException("Method not decompiled: defpackage.bl7.run():void");
                            }
                        });
                        ngaVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    }
                    bm.f3(new p94(ngaVar, hash, z2, (byte) 3));
                }
            });
            return true;
        }
    }

    @Override
    public final void X1(yd2 yd2Var) {
        xa7 messageObject = yd2Var.getMessageObject();
        gw1 gw1Var = this.a;
        gw1Var.v5 = messageObject;
        gw1Var.z7();
    }

    @Override
    public final int Y(yd2 yd2Var) {
        op8 op8Var;
        gw1 gw1Var = this.a;
        if (gw1Var.Ed.f && (op8Var = gw1Var.Nd) != null && op8Var.n == yd2Var && op8Var.a.getWidth() > 0) {
            return gw1Var.Nd.a.getHeight();
        }
        return 0;
    }

    @Override
    public final um8 Y1() {
        return this.a.Ya;
    }

    @Override
    public final void Z(yd2 yd2Var) {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        gw1 gw1Var = this.a;
        if (gw1Var.getParentActivity() != null) {
            if (gw1Var.za == null) {
                ia9 ia9Var = new ia9(gw1Var.getParentActivity());
                gw1Var.za = ia9Var;
                gw1Var.m1.addView(ia9Var, x2f.e(-1, -1, 48));
            }
            ia9 ia9Var2 = gw1Var.za;
            HashMap hashMap = ia9Var2.a;
            ArrayList arrayList = ia9Var2.c;
            arrayList.clear();
            int i = ia9Var2.d;
            wkc h = wkc.h(i);
            long j = h.n;
            arrayList.add(Long.valueOf(j));
            if (h.W) {
                ArrayList arrayList2 = my6.d0(i).j1;
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) obj;
                    long j2 = tL_topPeer.peer.user_id;
                    if (j2 != 0 && ij7.s1(i).X1(Long.valueOf(tL_topPeer.peer.user_id)) != null) {
                        arrayList.add(Long.valueOf(j2));
                    }
                }
            }
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = ij7.s1(i).y;
            for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList4.get(i3);
                if (dialog instanceof TLRPC.TL_dialog) {
                    long j3 = dialog.id;
                    if (j3 != j && !ri3.B(j3)) {
                        if (ri3.D(dialog.id)) {
                            TLRPC.User X1 = ij7.s1(i).X1(Long.valueOf(dialog.id));
                            if (X1 != null && !klc.v(X1) && !klc.z(X1) && !klc.C(X1.id)) {
                                int i4 = dialog.folder_id;
                                long j4 = dialog.id;
                                if (i4 == 1) {
                                    arrayList3.add(Long.valueOf(j4));
                                } else {
                                    arrayList.add(Long.valueOf(j4));
                                }
                            }
                        } else {
                            TLRPC.Chat M0 = ij7.s1(i).M0(Long.valueOf(-dialog.id));
                            if (M0 != null && !M0.forum && !bf2.r0(M0) && ((!M0.gigagroup || bf2.N(M0)) && (!bf2.T(M0) || M0.creator || (((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.post_messages) || M0.megagroup)))) {
                                int i5 = dialog.folder_id;
                                long j5 = dialog.id;
                                if (i5 == 1) {
                                    arrayList3.add(Long.valueOf(j5));
                                } else {
                                    arrayList.add(Long.valueOf(j5));
                                }
                            }
                        }
                    }
                }
            }
            arrayList.addAll(arrayList3);
            String b = ia9.b(yd2Var);
            if (b != null) {
                HashSet hashSet = new HashSet();
                ArrayList arrayList5 = new ArrayList();
                int size2 = arrayList.size();
                int i6 = 0;
                while (i6 < size2) {
                    Object obj2 = arrayList.get(i6);
                    i6++;
                    Long l = (Long) obj2;
                    if (hashSet.add(l) && ri3.D(l.longValue())) {
                        arrayList5.add(l);
                    }
                }
                ha9 ha9Var = new ha9(ia9Var2, yd2Var, arrayList5, new j09(ia9Var2, b, (byte) 23));
                ha9Var.setBounds(0, 0, ia9Var2.getMeasuredWidth(), ia9Var2.getMeasuredHeight());
                ha9Var.setCallback(ia9Var2);
                if (!hashMap.containsKey(b)) {
                    hashMap.put(b, ha9Var);
                }
            }
        }
    }

    @Override
    public final void Z0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        String str;
        gw1 gw1Var = this.a;
        if (!gw1Var.X7()) {
            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) yqb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
            if (gw1Var.getParentActivity() != null) {
                if (gw1Var.d1.getVisibility() != 0 || tL_inlineButtonTypeUrl != null || yqb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || yqb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || yqb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || yqb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || yqb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || yqb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class) || yqb.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPeer.class) || yqb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class)) {
                    ws1 ws1Var = gw1Var.a0;
                    xa7 messageObject = yd2Var.getMessageObject();
                    xa7 messageObject2 = yd2Var.getMessageObject();
                    kr1 kr1Var = null;
                    if (tL_inlineButtonTypeUrl != null) {
                        str = tL_inlineButtonTypeUrl.url;
                    } else {
                        str = null;
                    }
                    u11 u11Var = gw1Var.Bc;
                    if (u11Var != null) {
                        u11Var.a(true);
                        gw1Var.Bc = null;
                    }
                    if (str != null && yd2Var.getMessageObject() != null) {
                        kr1Var = new kr1(gw1Var, yd2Var.getMessageObject().f1(), str, yd2Var, (byte) 1);
                        gw1Var.Bc = kr1Var;
                    } else {
                        gw1Var.Bc = null;
                    }
                    ws1Var.u0(keyboardButtonProto, messageObject, messageObject2, kr1Var);
                }
            }
        }
    }

    public final void a(TLRPC.Chat chat) {
        SpannableStringBuilder spannableStringBuilder;
        gw1 gw1Var = this.a;
        ws1 ws1Var = gw1Var.a0;
        if (ws1Var != null) {
            CharSequence fieldText = ws1Var.getFieldText();
            if (fieldText != null) {
                spannableStringBuilder = new SpannableStringBuilder(fieldText);
                if (fieldText.charAt(fieldText.length() - 1) != ' ') {
                    spannableStringBuilder.append((CharSequence) " ");
                }
            } else {
                spannableStringBuilder = new SpannableStringBuilder();
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != ' ') {
                spannableStringBuilder.append(' ');
            }
            String K = bf2.K(chat, false);
            if (K != null) {
                spannableStringBuilder.append((CharSequence) "@").append((CharSequence) K).append((CharSequence) " ");
                gw1Var.a0.setFieldText(spannableStringBuilder);
                bm.g3(new zu1(this, (byte) 6), 200L);
            }
        }
    }

    @Override
    public final qw1 a0() {
        return this.a.Rc;
    }

    @Override
    public final void a1(yd2 yd2Var) {
        int i;
        int i2;
        hs1 hs1Var;
        xa7 primaryMessageObject = yd2Var.getPrimaryMessageObject();
        if (primaryMessageObject != null) {
            primaryMessageObject.d3 = !primaryMessageObject.d3;
            primaryMessageObject.M1 = true;
            gw1 gw1Var = this.a;
            es1 es1Var = gw1Var.A0;
            if (es1Var != null && (hs1Var = gw1Var.C0) != null && hs1Var.y < 0) {
                for (int childCount = es1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                    View childAt = gw1Var.A0.getChildAt(childCount);
                    gw1Var.A0.getClass();
                    i = RecyclerView.T(childAt);
                    if (i >= 0 && r6e.d(childAt)) {
                        i2 = gw1Var.g7(childAt);
                        break;
                    }
                }
            }
            i = -1;
            i2 = 0;
            gw1Var.ad(primaryMessageObject, false);
            sm5 sm5Var = gw1Var.P1;
            if (sm5Var != null) {
                sm5Var.f(true);
            }
            if (i >= 0 && yd2Var.getCurrentMessagesGroup() == null) {
                gw1Var.C0.g1(i, i2);
            }
        }
    }

    @Override
    public final void a2(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new um2(str2, str, false), 0, spannableString.length(), 33);
        bm.g(spannableString);
        m41.b0(this.a).i(fi6.M0(2131751981, null)).j();
    }

    @Override
    public final boolean b() {
        org.telegram.ui.ActionBar.a aVar;
        org.telegram.ui.ActionBar.a aVar2;
        boolean z;
        gw1 gw1Var = this.a;
        aVar = ((e) gw1Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) gw1Var).actionBar;
            if (!aVar2.C() && !gw1Var.Y7()) {
                z = ((e) gw1Var).inPreviewMode;
                if (!z) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void b0(xa7 xa7Var) {
        this.a.s.put(xa7Var, Boolean.TRUE);
    }

    @Override
    public final void b1(yd2 yd2Var, float f, float f2) {
        this.a.X5(yd2Var, true, false, f, f2, false, false, false);
    }

    @Override
    public final boolean b2(long r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qv1.b2(long):boolean");
    }

    public final void c(TLRPC.User user) {
        SpannableStringBuilder spannableStringBuilder;
        gw1 gw1Var = this.a;
        ws1 ws1Var = gw1Var.a0;
        if (ws1Var != null) {
            CharSequence fieldText = ws1Var.getFieldText();
            if (fieldText != null) {
                spannableStringBuilder = new SpannableStringBuilder(fieldText);
                if (fieldText.charAt(fieldText.length() - 1) != ' ') {
                    spannableStringBuilder.append((CharSequence) " ");
                }
            } else {
                spannableStringBuilder = new SpannableStringBuilder();
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != ' ') {
                spannableStringBuilder.append(' ');
            }
            String p = klc.p(user);
            if (p != null) {
                spannableStringBuilder.append((CharSequence) "@").append((CharSequence) p).append((CharSequence) " ");
            } else {
                SpannableString spannableString = new SpannableString(go4.o(klc.k(user, false), " "));
                spannableString.setSpan(new gic(String.valueOf(user.id), 3, null), 0, spannableString.length(), 33);
                spannableStringBuilder.append((CharSequence) spannableString);
            }
            gw1Var.a0.setFieldText(spannableStringBuilder);
            bm.g3(new zu1(this, (byte) 7), 200L);
        }
    }

    @Override
    public final void c0(yd2 yd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
        lr1 lr1Var;
        int i;
        gi7 gi7Var;
        xa7 messageObject = yd2Var.getMessageObject();
        if (messageExtendedMedia instanceof TLRPC.TL_messageExtendedMediaPreview) {
            gw1 gw1Var = this.a;
            u11 u11Var = gw1Var.Bc;
            if (u11Var != null) {
                u11Var.a(true);
                gw1Var.Bc = null;
            }
            if (yd2Var.getMessageObject() == null) {
                gw1Var.Bc = null;
                lr1Var = null;
            } else {
                lr1Var = new lr1(gw1Var, yd2Var.getMessageObject().f1(), yd2Var, (byte) 1);
                gw1Var.Bc = lr1Var;
            }
            i = ((e) this.a).currentAccount;
            a7b v = a7b.v(i, false);
            Objects.requireNonNull(lr1Var);
            hp1 hp1Var = new hp1(lr1Var, (byte) 10);
            Context context = LaunchActivity.I1;
            if (context == null) {
                context = a.b;
            }
            rxb F = a7b.F();
            if (messageObject != null && context != null) {
                long B0 = xa7.B0(messageObject.k);
                int f1 = messageObject.f1();
                TLRPC.TL_inputInvoiceMessage tL_inputInvoiceMessage = new TLRPC.TL_inputInvoiceMessage();
                tL_inputInvoiceMessage.peer = ij7.s1(v.a).j1(B0);
                tL_inputInvoiceMessage.msg_id = f1;
                TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
                JSONObject u = fy0.u(F, false);
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                    tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                    tL_dataJSON.data = u.toString();
                    tL_payments_getPaymentForm.flags |= 1;
                }
                tL_payments_getPaymentForm.invoice = tL_inputInvoiceMessage;
                gi7Var = new gi7(v, ConnectionsManager.getInstance(v.a).sendRequest(tL_payments_getPaymentForm, new jv0(v, messageObject, tL_inputInvoiceMessage, hp1Var, (byte) 24)), (byte) 24);
            } else {
                gi7Var = null;
            }
            if (gi7Var != null) {
                lr1Var.b = gi7Var;
                lr1Var.d();
                return;
            }
            return;
        }
        TLRPC.Message message = messageObject.k;
        TLRPC.MessageMedia messageMedia = message.media;
        if (messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) {
            TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) messageMedia;
            ArrayList arrayList = new ArrayList();
            int i2 = -1;
            for (int i3 = 0; i3 < tL_messageMediaPaidMedia.extended_media.size(); i3++) {
                TLRPC.MessageExtendedMedia messageExtendedMedia2 = tL_messageMediaPaidMedia.extended_media.get(i3);
                if (messageExtendedMedia2 instanceof TLRPC.TL_messageExtendedMedia) {
                    TLRPC.TL_messageExtendedMedia tL_messageExtendedMedia = (TLRPC.TL_messageExtendedMedia) messageExtendedMedia2;
                    if (tL_messageExtendedMedia == messageExtendedMedia) {
                        i2 = arrayList.size();
                    }
                    TLRPC.TL_message N5 = gw1.N5(message);
                    if (!TextUtils.isEmpty(tL_messageExtendedMedia.attachPath)) {
                        N5.attachPath = tL_messageExtendedMedia.attachPath;
                    } else if (tL_messageMediaPaidMedia.extended_media.size() == 1) {
                        N5.attachPath = message.attachPath;
                    }
                    N5.media = tL_messageExtendedMedia.media;
                    N5.noforwards = true;
                    arrayList.add(new xa7(messageObject.K1, N5, false, true));
                }
            }
            if (i2 > -1 && !arrayList.isEmpty()) {
                PhotoViewer r0 = PhotoViewer.r0();
                gw1 gw1Var2 = this.a;
                r0.T1(null, gw1Var2, gw1Var2.Ga);
                PhotoViewer.r0().n1(arrayList, i2, this.a.a(), 0L, 0L, this.a.jb);
            }
        }
    }

    @Override
    public final void c2(yd2 yd2Var, ec8 ec8Var) {
        TLRPC.Message message;
        if (yd2Var == null) {
            ec8Var.run();
            return;
        }
        xa7 messageObject = yd2Var.getMessageObject();
        if (messageObject != null && ((!messageObject.p4() || messageObject.a3()) && (message = messageObject.k) != null && message.rich_message != null)) {
            e eVar = this.a;
            eVar.getSendMessagesHelper().u(messageObject, messageObject.k.rich_message, null, eVar, true);
            return;
        }
        ec8Var.run();
    }

    public final void d(yd2 yd2Var, TLObject tLObject) {
        TLRPC.Chat chat;
        boolean z;
        String str;
        boolean z2;
        String str2;
        boolean z3;
        int i;
        rxb rxbVar;
        TLRPC.User currentUser = yd2Var.getCurrentUser();
        gw1 gw1Var = this.a;
        gw1Var.getUserConfig().f();
        if (bm.F1(gw1Var.getParentActivity()) && (chat = gw1Var.e) != null && currentUser != null && !bf2.V(chat)) {
            boolean z4 = true;
            boolean z5 = false;
            if (tLObject instanceof TLRPC.ChannelParticipant) {
                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) tLObject;
                if (channelParticipant instanceof TLRPC.TL_channelParticipantCreator) {
                    z = false;
                    z5 = true;
                } else if (channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) {
                    if (channelParticipant.promoted_by == gw1Var.getUserConfig().e()) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                    z4 = false;
                }
                str = channelParticipant.rank;
            } else if (tLObject instanceof TLRPC.TL_chatChannelParticipant) {
                TLRPC.ChannelParticipant channelParticipant2 = ((TLRPC.TL_chatChannelParticipant) tLObject).channelParticipant;
                if (channelParticipant2 instanceof TLRPC.TL_channelParticipantCreator) {
                    z2 = false;
                    z5 = true;
                } else if (channelParticipant2 instanceof TLRPC.TL_channelParticipantAdmin) {
                    if (channelParticipant2.promoted_by == gw1Var.getUserConfig().e()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                } else {
                    z2 = false;
                    z4 = false;
                }
                str2 = channelParticipant2.rank;
                z3 = z2;
                boolean z6 = z4;
                boolean z7 = z5;
                Activity parentActivity = gw1Var.getParentActivity();
                i = ((e) gw1Var).currentAccount;
                rxbVar = ((e) gw1Var).resourceProvider;
                mtb.b(parentActivity, i, -gw1Var.e.id, currentUser, str2, z6, z7, z3, rxbVar);
            } else if (tLObject instanceof TLRPC.ChatParticipant) {
                if (tLObject instanceof TLRPC.TL_chatParticipantCreator) {
                    z = false;
                    z5 = true;
                } else if (tLObject instanceof TLRPC.TL_chatParticipantAdmin) {
                    if (((TLRPC.TL_chatParticipantAdmin) tLObject).inviter_id == gw1Var.getUserConfig().e()) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                    z4 = false;
                }
                str = ((TLRPC.ChatParticipant) tLObject).rank;
            } else if (bf2.T(gw1Var.e)) {
                TLRPC.TL_channels_getParticipant tL_channels_getParticipant = new TLRPC.TL_channels_getParticipant();
                gw1Var.getMessagesController();
                tL_channels_getParticipant.channel = ij7.i1(gw1Var.e);
                tL_channels_getParticipant.participant = gw1Var.getMessagesController().j1(currentUser.id);
                gw1Var.getConnectionsManager().sendRequestTyped(tL_channels_getParticipant, new tc((byte) 0), new xg2(this, yd2Var, (byte) 6));
                return;
            } else {
                return;
            }
            z3 = z;
            str2 = str;
            boolean z62 = z4;
            boolean z72 = z5;
            Activity parentActivity2 = gw1Var.getParentActivity();
            i = ((e) gw1Var).currentAccount;
            rxbVar = ((e) gw1Var).resourceProvider;
            mtb.b(parentActivity2, i, -gw1Var.e.id, currentUser, str2, z62, z72, z3, rxbVar);
        }
    }

    @Override
    public final void d0(yd2 yd2Var, TLRPC.User user, float f, float f2) {
        org.telegram.ui.ActionBar.a aVar;
        gw1 gw1Var = this.a;
        aVar = ((e) gw1Var).actionBar;
        boolean z = true;
        if (!aVar.C() && !gw1Var.Y7()) {
            if (yd2Var != null && yd2Var.getMessageObject() != null && yd2Var.getMessageObject().s4()) {
                G1(yd2Var, 10);
                return;
            }
            if (!bf2.c0(gw1Var.e) && !gw1Var.g8()) {
                z = false;
            }
            j(user, z);
            return;
        }
        gw1Var.Oa(yd2Var, f, f2, true);
    }

    @Override
    public final void d2(yd2 yd2Var) {
        xa7 messageObject = yd2Var.getMessageObject();
        if (messageObject != null && messageObject.D == 27) {
            messageObject.c6();
            messageObject.M1 = true;
            yd2Var.I1();
            yd2Var.requestLayout();
            this.a.D0.M(messageObject, false, false);
        }
    }

    public final void e(yd2 yd2Var, boolean z, boolean z2, boolean z3) {
        xa7 primaryMessageObject;
        int i;
        int i2;
        hs1 hs1Var;
        if (yd2Var == null || (primaryMessageObject = yd2Var.getPrimaryMessageObject()) == null) {
            return;
        }
        primaryMessageObject.M1 = true;
        gw1 gw1Var = this.a;
        es1 es1Var = gw1Var.A0;
        if (es1Var != null && (hs1Var = gw1Var.C0) != null && hs1Var.y < 0) {
            for (int childCount = es1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = gw1Var.A0.getChildAt(childCount);
                gw1Var.A0.getClass();
                i = RecyclerView.T(childAt);
                if (i >= 0 && r6e.d(childAt)) {
                    i2 = gw1Var.g7(childAt);
                    break;
                }
            }
        }
        i = -1;
        i2 = 0;
        if (z && i >= 0 && yd2Var.getCurrentMessagesGroup() == null) {
            hs1 hs1Var2 = gw1Var.C0;
            if (z3) {
                gw1Var.A0.getClass();
                hs1Var2.h1(RecyclerView.T(yd2Var), yd2Var.getTop() - ((int) gw1Var.R9), false);
            } else {
                hs1Var2.g1(i, i2);
            }
        }
        gw1Var.c1 = z2;
        gw1Var.ad(primaryMessageObject, false);
        gw1Var.c1 = false;
    }

    @Override
    public final void e0(int i) {
        CharSequence Q2;
        int i2;
        SpannableStringBuilder V2;
        int i3;
        gw1 gw1Var = this.a;
        try {
            if (i == 0) {
                gw1Var.s5();
                st1 st1Var = gw1Var.O3;
                if (st1Var != null) {
                    st1Var.l(0L, 84, null, new zu1(this, (byte) 1));
                    gw1Var.O3.performHapticFeedback(3, 2);
                }
            } else if (i == 1) {
                String x = fi6.x(gw1Var.getMessagesController().K3, true);
                if (gw1Var.getMessagesController().K3 > 0) {
                    i3 = ((e) gw1Var).currentAccount;
                    V2 = bm.V2(fi6.G(tcc.i(i3), "TranscriptionTrialLeftUntil", x));
                } else {
                    i2 = ((e) gw1Var).currentAccount;
                    V2 = bm.V2(fi6.G(tcc.i(i2), "TranscriptionTrialLeft", new Object[0]));
                }
                m41.b0(gw1Var).G(2131624298, 6, V2).k(true);
                gw1Var.fragmentView.performHapticFeedback(3, 2);
            } else if (i == 2 || i == 3) {
                String x2 = fi6.x(gw1Var.getMessagesController().K3, true);
                m41 b0 = m41.b0(gw1Var);
                SpannableStringBuilder append = new SpannableStringBuilder().append((CharSequence) bm.V2(fi6.G(gw1Var.getMessagesController().J3, "TranscriptionTrialEnd", new Object[0]))).append((CharSequence) " ");
                if (i == 2) {
                    Q2 = bm.Q2(fi6.M0(2131743526, null), -1, 0, new zu1(this, (byte) 2), null);
                } else if (gw1Var.getMessagesController().K3 <= 0) {
                    Q2 = "";
                } else {
                    Q2 = bm.Q2(fi6.a0(null, null, 2131743525, x2), -1, 0, new zu1(this, (byte) 3), null);
                }
                SpannableStringBuilder append2 = append.append(Q2);
                b0.getClass();
                l31 l31Var = new l31(b0.X(), b0.c);
                l31Var.g(2131624298, 36, 36, new String[0]);
                if (append2 != null) {
                    String charSequence = append2.toString();
                    int i4 = 0;
                    for (int indexOf = charSequence.indexOf(10); indexOf >= 0 && indexOf < append2.length(); indexOf = charSequence.indexOf(10, indexOf + 1)) {
                        if (i4 >= 6) {
                            append2.replace(indexOf, indexOf + 1, (CharSequence) " ");
                        }
                        i4++;
                    }
                }
                l31Var.b.setText(append2);
                l31Var.b.setSingleLine(false);
                l31Var.b.setMaxLines(6);
                b0.b(l31Var, 7000).k(true);
                gy0.APP_ERROR.a();
            }
        } catch (Exception unused) {
        }
    }

    @Override
    public final String e1(yd2 yd2Var) {
        gw1 gw1Var;
        int i;
        if (yd2Var.getMessageObject() != null && (i = (gw1Var = this.a).xc) != 0 && i == yd2Var.getMessageObject().f1() && gw1Var.yc == 3) {
            return gw1Var.Ac;
        }
        return null;
    }

    public final boolean f() {
        gw1 gw1Var = this.a;
        if (!klc.D(gw1Var.f)) {
            TLRPC.Chat chat = gw1Var.e;
            if (chat != null) {
                if (bf2.T(chat) && !gw1Var.e.megagroup) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    @Override
    public final boolean f0() {
        if (this.a.g4 == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void f1(yd2 yd2Var) {
        float f;
        if (yd2Var.getMessageObject().A3()) {
            k1();
            return;
        }
        gw1 gw1Var = this.a;
        if (!gw1Var.A3 && gw1Var.A0 != null && gw1Var.getParentActivity() != null && gw1Var.fragmentView != null) {
            if (gw1Var.J2 == null) {
                int indexOfChild = gw1Var.m1.indexOfChild(gw1Var.U);
                if (indexOfChild != -1) {
                    sm5 w4 = gw1Var.w4(250.0f, 3, indexOfChild + 1, false);
                    gw1Var.J2 = w4;
                    w4.u(fi6.M0(2131749050, null));
                } else {
                    return;
                }
            }
            xa7 messageObject = yd2Var.getMessageObject();
            if (messageObject != null) {
                TLRPC.User currentUser = yd2Var.getCurrentUser();
                if (currentUser != null && currentUser.id == 0) {
                    f = (yd2Var.getMeasuredHeight() - Math.max(0, yd2Var.getBottom() - ((View) yd2Var.getParent()).getMeasuredHeight())) - bm.M(50.0f);
                } else {
                    float M = bm.M(22.0f);
                    if (!messageObject.Q3() && yd2Var.B9 && yd2Var.m9 != null) {
                        f = bm.M(20.0f) + M;
                    } else {
                        f = M;
                    }
                }
                if (gw1Var.t7(yd2Var, f) > bm.M(80.0f)) {
                    gw1Var.J2.x(gw1Var.s7(yd2Var, yd2Var.getForwardNameCenterX()), gw1Var.t7(yd2Var, f) - bm.M(4.0f), true);
                }
            }
        }
    }

    @Override
    public final boolean f2(xa7 xa7Var) {
        return !this.a.s.containsKey(xa7Var);
    }

    public final void g(defpackage.yd2 r29, org.telegram.tgnet.TLRPC.Chat r30, int r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qv1.g(yd2, org.telegram.tgnet.TLRPC$Chat, int, boolean):void");
    }

    @Override
    public final CharacterStyle g0(yd2 yd2Var) {
        gw1 gw1Var;
        int i;
        if (yd2Var.getMessageObject() != null && (i = (gw1Var = this.a).xc) != 0 && i == yd2Var.getMessageObject().f1() && gw1Var.yc == 1) {
            return gw1Var.zc;
        }
        return null;
    }

    public final void h(yd2 yd2Var, TLRPC.User user) {
        if (user != null) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", user.id);
            e eVar = this.a;
            if (eVar.getMessagesController().C(bundle, eVar, yd2Var.getMessageObject(), null)) {
                eVar.presentFragment(new gw1(bundle));
            }
        }
    }

    @Override
    public final void h2(yd2 yd2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
        org.telegram.ui.ActionBar.a aVar;
        xa7 messageObject;
        if (chat == null) {
            return;
        }
        gw1 gw1Var = this.a;
        aVar = ((e) gw1Var).actionBar;
        if (!aVar.C() && !gw1Var.Y7()) {
            if (!z && chat.signature_profiles && (messageObject = yd2Var.getMessageObject()) != null && xa7.B0(messageObject.k) != 1271266957) {
                gw1Var.Ba(ri3.n(messageObject.k.from_id));
                return;
            } else {
                g(yd2Var, chat, i, z);
                return;
            }
        }
        gw1Var.Oa(yd2Var, f, f2, true);
    }

    public final void i(TLRPC.Chat chat) {
        if (chat != null) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", chat.id);
            bundle.putBoolean("expandPhoto", false);
            this.a.presentFragment(new ProfileActivity(bundle, null));
        }
    }

    @Override
    public final void i2(yd2 yd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        gw1 gw1Var = this.a;
        gw1Var.getSendMessagesHelper().m0(true, yd2Var.getMessageObject(), keyboardInlineButton, null, null, gw1Var);
    }

    public final void j(TLRPC.User user, boolean z) {
        int i;
        int i2;
        int i3;
        if (user != null) {
            long j = user.id;
            if (j != 489000) {
                TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
                int i4 = 0;
                if (userProfilePhoto == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) {
                    z = false;
                }
                gw1 gw1Var = this.a;
                TLRPC.User user2 = gw1Var.f;
                if (user2 != null && user2.id == j && gw1Var.g4 == 0 && gw1Var.p1 != null) {
                    i3 = ((e) gw1Var).currentAccount;
                    if (zs0.g0(i3, user.id) != null) {
                        gw1Var.p1.e(false, false);
                        return;
                    }
                } else if (user.bot) {
                    i = ((e) gw1Var).currentAccount;
                    zs0 g0 = zs0.g0(i, user.id);
                    if (g0 != null) {
                        gw1Var.presentFragment(g0);
                        return;
                    }
                }
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", user.id);
                bundle.putBoolean("expandPhoto", z);
                ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                TLRPC.User user3 = gw1Var.f;
                if (user3 != null && user3.id == user.id) {
                    i4 = 1;
                }
                profileActivity.J3(i4);
                Activity parentActivity = gw1Var.getParentActivity();
                i2 = ((e) gw1Var).classGuid;
                bm.j3(parentActivity, i2);
                gw1Var.presentFragment(profileActivity);
            }
        }
    }

    @Override
    public final boolean j1(yd2 yd2Var, TL_iv.PageBlock pageBlock) {
        xa7 messageObject;
        TLRPC.Message message;
        TL_iv.RichMessage richMessage;
        if (yd2Var != null && pageBlock != null) {
            gw1 gw1Var = this.a;
            if (gw1Var.getParentActivity() != null && (messageObject = yd2Var.getMessageObject()) != null && (message = messageObject.k) != null && messageObject.y2 != null && (richMessage = message.rich_message) != null) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = messageObject.y2.g;
                for (int i = 0; i < arrayList2.size(); i++) {
                    vs9 vs9Var = (vs9) arrayList2.get(i);
                    if (vs9Var instanceof it9) {
                        arrayList.add(((it9) vs9Var).t0);
                    } else if (vs9Var instanceof ut9) {
                        arrayList.add(((ut9) vs9Var).t0);
                    } else if (vs9Var instanceof at9) {
                        ArrayList arrayList3 = ((at9) vs9Var).a0;
                        int size = arrayList3.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList3.get(i2);
                            i2++;
                            arrayList.add(((ps9) obj).b);
                        }
                    } else if (vs9Var instanceof mt9) {
                        ArrayList arrayList4 = ((mt9) vs9Var).a0;
                        int size2 = arrayList4.size();
                        int i3 = 0;
                        while (i3 < size2) {
                            Object obj2 = arrayList4.get(i3);
                            i3++;
                            arrayList.add(((ps9) obj2).b);
                        }
                    }
                }
                int indexOf = arrayList.indexOf(pageBlock);
                if (indexOf >= 0) {
                    PhotoViewer r0 = PhotoViewer.r0();
                    r0.T1(null, gw1Var, null);
                    return r0.m1(null, null, null, null, null, null, null, indexOf, new xu1(gw1Var, arrayList), null, 0L, 0L, 0L, true, new wu1(richMessage, arrayList, messageObject), null);
                }
            }
        }
        return false;
    }

    @Override
    public final boolean j2(yd2 yd2Var, final TLRPC.User user) {
        ?? r2;
        ?? r4;
        char c;
        int i;
        hd0 b;
        int i2;
        at1 at1Var;
        zs1 zs1Var;
        if (!f()) {
            return false;
        }
        gw1 gw1Var = this.a;
        if (gw1Var.e != null && (((at1Var = gw1Var.d1) == null || at1Var.getVisibility() != 0) && ((zs1Var = gw1Var.T) == null || zs1Var.getVisibility() != 0))) {
            r2 = 1;
        } else {
            r2 = 0;
        }
        TLRPC.Chat chat = gw1Var.e;
        if (chat != null && ((gw1Var.s4 == 0 || gw1Var.x4) && (!bf2.T(chat) || gw1Var.e.megagroup))) {
            r4 = 1;
        } else {
            r4 = 0;
        }
        nd0[] nd0VarArr = new nd0[r2 + 2 + r4];
        nd0VarArr[0] = nd0.d;
        nd0VarArr[1] = nd0.h;
        if (r2 != 0) {
            nd0VarArr[2] = nd0.n;
            c = 3;
        } else {
            c = 2;
        }
        if (r4 != 0) {
            nd0VarArr[c] = nd0.r;
        }
        TLRPC.UserFull Y1 = gw1Var.getMessagesController().Y1(user.id);
        if (Y1 == null) {
            i = ((e) gw1Var).classGuid;
            b = hd0.b(user, i, nd0VarArr);
        } else {
            b = hd0.c(user, Y1, nd0VarArr);
            if (!tl4.k(b)) {
                i2 = ((e) gw1Var).classGuid;
                b = hd0.b(user, i2, nd0VarArr);
            }
        }
        if (tl4.k(b)) {
            tl4.t().J((ViewGroup) gw1Var.fragmentView, gw1Var.Ga, b, new cf(this, yd2Var, user, (byte) 15));
            return true;
        }
        q06 K = q06.K(gw1Var, yd2Var);
        K.b(2131232276, fi6.M0(2131747428, null), new Runnable(this) {
            public final qv1 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b2 = r3;
                TLRPC.User user2 = user;
                qv1 qv1Var = this.b;
                switch (b2) {
                    case 0:
                        qv1Var.j(user2, false);
                        return;
                    case 1:
                        qv1Var.c(user2);
                        return;
                    default:
                        qv1Var.a.za(user2);
                        return;
                }
            }
        }, false);
        K.b(2131232123, fi6.M0(2131745235, null), new ip1(this, yd2Var, user, (byte) 4), false);
        K.l(2131232232, fi6.M0(2131748327, null), new Runnable(this) {
            public final qv1 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b2 = r3;
                TLRPC.User user2 = user;
                qv1 qv1Var = this.b;
                switch (b2) {
                    case 0:
                        qv1Var.j(user2, false);
                        return;
                    case 1:
                        qv1Var.c(user2);
                        return;
                    default:
                        qv1Var.a.za(user2);
                        return;
                }
            }
        }, r2);
        K.l(2131232364, fi6.M0(2131753744, null), new Runnable(this) {
            public final qv1 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b2 = r3;
                TLRPC.User user2 = user;
                qv1 qv1Var = this.b;
                switch (b2) {
                    case 0:
                        qv1Var.j(user2, false);
                        return;
                    case 1:
                        qv1Var.c(user2);
                        return;
                    default:
                        qv1Var.a.za(user2);
                        return;
                }
            }
        }, r4);
        K.t = false;
        K.i = (byte) 3;
        K.o0 = true;
        K.d0(0.0f, -bm.M(48.0f));
        K.c0();
        return true;
    }

    @Override
    public final boolean k0() {
        boolean z;
        gw1 gw1Var = this.a;
        if (!gw1Var.Y7()) {
            z = ((e) gw1Var).inPreviewMode;
            if (!z) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void k1() {
        gw1 gw1Var = this.a;
        gw1Var.h6();
        UndoView undoView = gw1Var.N3;
        if (undoView == null) {
            return;
        }
        undoView.j(47, gw1Var.l6, null);
    }

    @Override
    public final boolean k2(yd2 yd2Var) {
        xa7 messageObject;
        if (yd2Var == null) {
            messageObject = null;
        } else {
            messageObject = yd2Var.getMessageObject();
        }
        if (messageObject != null && messageObject.k != null) {
            gw1 gw1Var = this.a;
            if (gw1Var.g4 != 1 && !gw1Var.W7() && !messageObject.k.noforwards && messageObject.D != 29) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void l0(xa7 xa7Var) {
        if (xa7.N4(xa7Var.k)) {
            this.a.Bb(xa7Var, true);
        }
    }

    @Override
    public final boolean m() {
        return false;
    }

    @Override
    public final void n0(String str) {
        gw1 gw1Var = this.a;
        at1 at1Var = gw1Var.d1;
        if (at1Var == null || at1Var.getVisibility() != 0) {
            zs1 zs1Var = gw1Var.T;
            if ((zs1Var == null || zs1Var.getVisibility() != 0) && gw1Var.a0 != null && str != null && str.length() > 0) {
                ws1 ws1Var = gw1Var.a0;
                ws1Var.setFieldText("@" + str + " ");
                gw1Var.a0.n1();
            }
        }
    }

    @Override
    public final void n1(yd2 yd2Var) {
        gw1 gw1Var = this.a;
        if (!gw1Var.getMessagesController().h5()) {
            de deVar = new de(3, null, gw1Var.getParentActivity());
            deVar.r(200L);
            gw1Var.getMessagesController().R0(new rd(this, deVar, yd2Var, (byte) 11));
            return;
        }
        if (yd2Var.getMessageObject() != null) {
            yd2Var.getMessageObject().t2 = Boolean.FALSE;
        }
        yd2Var.O3();
    }

    @Override
    public final void o0(yd2 yd2Var, int i) {
        boolean z = yd2Var.getMessageObject().k.media instanceof TLRPC.TL_messageMediaGiveaway;
        gw1 gw1Var = this.a;
        if (z) {
            long j = -((TLRPC.TL_messageMediaGiveaway) yd2Var.getMessageObject().k.media).channels.get(i).longValue();
            if (gw1Var.l6 != j) {
                gw1Var.presentFragment(gw1.da(j));
            } else {
                gw1Var.p1.e(false, false);
            }
        }
        if (yd2Var.getMessageObject().k.media instanceof TLRPC.TL_messageMediaGiveawayResults) {
            gw1Var.presentFragment(ProfileActivity.b3(((TLRPC.TL_messageMediaGiveawayResults) yd2Var.getMessageObject().k.media).winners.get(i).longValue()));
        }
    }

    @Override
    public final void o1(yd2 yd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        this.a.n6(yd2Var, reactionCount, z, f, f2);
    }

    @Override
    public final void p1(yd2 yd2Var) {
        xa7 xa7Var;
        long j;
        int i;
        ArrayList arrayList;
        bh2 bh2Var;
        sa7 sa7Var;
        int i2;
        gw1 gw1Var = this.a;
        ia9 ia9Var = gw1Var.za;
        if (ia9Var != null) {
            HashMap hashMap = ia9Var.a;
            ha9 ha9Var = (ha9) hashMap.get(ia9.b(yd2Var));
            e41 e41Var = null;
            if (ha9Var != null) {
                xa7Var = ha9Var.F;
            } else {
                xa7Var = null;
            }
            ha9 ha9Var2 = (ha9) gw1Var.za.a.get(ia9.b(yd2Var));
            if (ha9Var2 != null && (i2 = ha9Var2.S) != -1) {
                j = ha9Var2.x[i2].d;
            } else {
                j = 0;
            }
            if (xa7Var != null && j != 0) {
                Activity parentActivity = gw1Var.getParentActivity();
                i = ((e) gw1Var).currentAccount;
                boolean z = false;
                if (!dk.h(parentActivity, i, j, false)) {
                    if (xa7Var.d1() != 0 && (sa7Var = (sa7) gw1Var.P6.f(xa7Var.d1())) != null) {
                        arrayList = sa7Var.d;
                    } else {
                        arrayList = null;
                    }
                    if (arrayList == null) {
                        arrayList = go4.t(xa7Var);
                    }
                    if (j == wkc.h(wkc.t0).n) {
                        z = true;
                    }
                    long j2 = j;
                    bh2 bh2Var2 = new bh2(this, arrayList, j2, (byte) 15);
                    if (z) {
                        bh2Var2.run();
                        bh2Var = null;
                    } else {
                        bh2Var = bh2Var2;
                    }
                    e41Var = m41.v(gw1Var.getParentActivity(), gw1Var, null, 1, j2, 1, gw1Var.getThemedColor(vxb.oj), gw1Var.getThemedColor(vxb.qj), 5000, false, bh2Var);
                    e41Var.k = true;
                    e41Var.k(e41Var.e instanceof p31);
                }
            }
            ha9 ha9Var3 = (ha9) hashMap.get(ia9.b(yd2Var));
            if (ha9Var3 != null) {
                if (e41Var == null) {
                    ha9Var3.S = -1;
                    ha9Var3.d();
                    return;
                }
                i31 i31Var = e41Var.e;
                if (!(i31Var instanceof l31)) {
                    ha9Var3.d();
                    return;
                }
                l31 l31Var = (l31) i31Var;
                ha9Var3.X = l31Var;
                l31Var.a.setVisibility(4);
                ViewTreeObserver viewTreeObserver = ha9Var3.X.getViewTreeObserver();
                viewTreeObserver.addOnPreDrawListener(new z(ha9Var3, viewTreeObserver, (byte) 4));
            }
        }
    }

    @Override
    public final void q() {
        a.t();
        boolean z = o21.a;
        a.q();
        v11.u(this.a.getParentActivity(), o21.g);
    }

    @Override
    public final void q2(yd2 yd2Var, float f, float f2) {
        xa7 messageObject = yd2Var.getMessageObject();
        int i = messageObject.D;
        gw1 gw1Var = this.a;
        if (i == 16) {
            TLRPC.MessageAction messageAction = messageObject.k.action;
            int i2 = 0;
            if (messageAction instanceof TLRPC.TL_messageActionConferenceCall) {
                HashSet hashSet = new HashSet();
                hashSet.add(Long.valueOf(gw1Var.a()));
                ArrayList<TLRPC.Peer> arrayList = ((TLRPC.TL_messageActionConferenceCall) messageAction).other_participants;
                int size = arrayList.size();
                while (i2 < size) {
                    TLRPC.Peer peer = arrayList.get(i2);
                    i2++;
                    hashSet.add(Long.valueOf(ri3.n(peer)));
                }
                TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage = new TLRPC.TL_inputGroupCallInviteMessage();
                tL_inputGroupCallInviteMessage.msg_id = messageObject.f1();
                de deVar = new de(3, null, gw1Var.getParentActivity());
                TL_phone.getGroupCall getgroupcall = new TL_phone.getGroupCall();
                getgroupcall.call = tL_inputGroupCallInviteMessage;
                getgroupcall.limit = gw1Var.getMessagesController().n4.F3.f();
                deVar.setOnCancelListener(new pu0(this, gw1Var.getConnectionsManager().sendRequest(getgroupcall, new ro0(this, deVar, hashSet, tL_inputGroupCallInviteMessage, messageObject, (byte) 5)), (byte) 2));
                deVar.r(600L);
                return;
            }
            TLRPC.User user = gw1Var.f;
            if (user != null) {
                boolean L4 = messageObject.L4();
                TLRPC.UserFull userFull = gw1Var.t8;
                if (userFull != null && userFull.video_calls_available) {
                    i2 = 1;
                }
                zuc.m(user, L4, i2, gw1Var.getParentActivity(), gw1Var.getMessagesController().Y1(gw1Var.f.id), gw1Var.getAccountInstance());
                return;
            }
            return;
        }
        gw1Var.X5(yd2Var, true, false, f, f2, messageObject.K3(), false, false);
    }

    @Override
    public final void r(yd2 yd2Var) {
        gw1 gw1Var = this.a;
        gw1Var.getNotificationCenter().k(ov7.q3, Long.valueOf(gw1Var.l6), yd2Var);
    }

    @Override
    public final void s1(defpackage.yd2 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qv1.s1(yd2):void");
    }

    @Override
    public final void s2() {
        this.a.M7();
    }

    @Override
    public final void t(yd2 yd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
        int i2;
        TLRPC.Document document;
        int i3;
        TLRPC.PollResults pollResults;
        TLRPC.MessageMedia messageMedia2;
        TLRPC.Document document2;
        int i4;
        TLRPC.Document document3;
        int i5;
        int i6;
        int i7;
        long j;
        long j2;
        long j3;
        int i8;
        boolean z;
        boolean z2;
        int i9;
        rxb rxbVar;
        rxb rxbVar2;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        xa7 messageObject = yd2Var.getMessageObject();
        TLRPC.MessageMedia n1 = xa7.n1(messageObject);
        if (messageMedia != null && messageObject != null && (n1 instanceof TLRPC.TL_messageMediaPoll)) {
            TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) n1;
            TLRPC.WebPage webPage = messageMedia.webpage;
            if (webPage != null) {
                J1(yd2Var, webPage, webPage.url, messageMedia.safe);
                return;
            }
            TLRPC.GeoPoint geoPoint = messageMedia.geo;
            gw1 gw1Var = this.a;
            if (geoPoint != null) {
                if (bm.K1(gw1Var)) {
                    lj6 lj6Var = new lj6(3);
                    rxbVar2 = ((e) gw1Var).resourceProvider;
                    lj6Var.setResourceProvider(rxbVar2);
                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                    tL_message.local_id = -1;
                    tL_message.peer_id = gw1Var.getMessagesController().y1(gw1Var.a());
                    TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                    tL_messageMediaGeo.geo = messageMedia.geo;
                    String str = messageMedia.address;
                    if (str == null) {
                        if (pollAnswer != null && (tL_textWithEntities = pollAnswer.text) != null) {
                            str = tL_textWithEntities.text;
                        } else {
                            str = "";
                        }
                    }
                    tL_messageMediaGeo.address = str;
                    tL_message.media = tL_messageMediaGeo;
                    lj6Var.V0 = false;
                    lj6Var.H0(new xa7(wkc.t0, tL_message, false, false));
                    gw1Var.presentFragment(lj6Var);
                }
            } else if (xa7.P2(messageMedia.document)) {
                iz2.e().m(gw1Var.getParentActivity());
                iz2.e().l(new ov1(this, tL_messageMediaPoll, pollAnswer, yd2Var));
                iz2 e = iz2.e();
                TLRPC.Document document4 = messageMedia.document;
                if (xa7.J2(document4)) {
                    i9 = 2;
                } else {
                    i9 = 0;
                }
                xa7 messageObject2 = yd2Var.getMessageObject();
                rxbVar = ((e) gw1Var).resourceProvider;
                e.j(document4, null, "", null, null, i9, false, messageObject2, rxbVar, 200);
            } else if (xa7.L3(messageMedia.document)) {
                xa7 xa7Var = MediaController.y().v0;
                if (MediaController.y().H(messageObject) && xa7Var != null) {
                    boolean z3 = xa7Var.m0;
                    if (i == -3) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z3 == z2) {
                        if (MediaController.y().G()) {
                            MediaController.y().Q(xa7Var);
                            return;
                        } else {
                            MediaController.y().P(xa7Var, true);
                            return;
                        }
                    }
                }
                TLRPC.Message message = messageObject.k;
                TLRPC.TL_message N5 = gw1.N5(message);
                N5.media = messageMedia;
                N5.attachPath = zp8.c(i, message);
                ArrayList arrayList = new ArrayList();
                i8 = ((e) gw1Var).currentAccount;
                xa7 xa7Var2 = new xa7(i8, N5, false, true);
                if (i == -3) {
                    z = true;
                } else {
                    z = false;
                }
                xa7Var2.m0 = z;
                arrayList.add(xa7Var2);
                if (MediaController.y().H(messageObject)) {
                    MediaController.y().l(false, true, false, false);
                }
                MediaController.y().m0(arrayList, xa7Var2, 0L, true, null, 0L);
            } else {
                TLRPC.Document document5 = messageMedia.document;
                if (document5 != null && !xa7.M4(document5)) {
                    i6 = ((e) gw1Var).currentAccount;
                    TLRPC.Document document6 = messageMedia.document;
                    wg4 wg4Var = new wg4(i6, messageObject, document6, zp8.c(i, messageObject.k));
                    if (wg4Var.g) {
                        uf4.H(i6).g(document6);
                        wg4Var.a();
                        yd2Var.Y();
                        return;
                    } else if (!wg4Var.f) {
                        uf4.H(i6).Z(document6, messageObject, 2, 0);
                        wg4Var.a();
                        yd2Var.Y();
                        return;
                    } else {
                        TLRPC.Message message2 = messageObject.k;
                        TLRPC.TL_message N52 = gw1.N5(message2);
                        N52.media = messageMedia;
                        N52.attachPath = zp8.c(i, message2);
                        i7 = ((e) gw1Var).currentAccount;
                        xa7 xa7Var3 = new xa7(i7, N52, false, true);
                        if (xa7.y(messageMedia.document)) {
                            PhotoViewer.r0().T1(null, gw1Var, gw1Var.Ga);
                            PhotoViewer r0 = PhotoViewer.r0();
                            if (xa7Var3.D != 0) {
                                j = gw1Var.l6;
                                j2 = gw1Var.d7;
                                j3 = gw1Var.c();
                            } else {
                                j = 0;
                                j2 = 0;
                                j3 = 0;
                            }
                            r0.l1(xa7Var3, gw1Var, j, j2, j3, gw1Var.ib);
                            return;
                        }
                        try {
                            bm.u2(xa7Var3, gw1Var.getParentActivity(), gw1Var.Ga, false);
                            return;
                        } catch (Exception e2) {
                            zf4.g(e2, true);
                            gw1Var.E4(xa7Var3);
                            return;
                        }
                    }
                }
                TLRPC.Message message3 = messageObject.k;
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                TLRPC.MessageMedia messageMedia3 = tL_messageMediaPoll.attached_media;
                if (messageMedia3 != null && messageMedia3.geo == null && ((document3 = messageMedia3.document) == null || xa7.M4(document3))) {
                    if (messageMedia3 == messageMedia) {
                        i2 = arrayList3.size();
                    } else {
                        i2 = -1;
                    }
                    TLRPC.TL_message N53 = gw1.N5(message3);
                    N53.media = messageMedia3;
                    N53.attachPath = zp8.c(-2, message3);
                    i5 = ((e) gw1Var).currentAccount;
                    arrayList3.add(new xa7(i5, N53, false, true));
                    arrayList2.add(-2);
                } else {
                    i2 = -1;
                }
                if (messageObject.L0 && (pollResults = tL_messageMediaPoll.results) != null && (messageMedia2 = pollResults.solution_media) != null && messageMedia2.geo == null && ((document2 = messageMedia2.document) == null || xa7.M4(document2))) {
                    if (messageMedia2 == messageMedia) {
                        i2 = arrayList3.size();
                    }
                    TLRPC.TL_message N54 = gw1.N5(message3);
                    N54.media = messageMedia2;
                    N54.attachPath = zp8.c(-3, message3);
                    TLRPC.PollResults pollResults2 = tL_messageMediaPoll.results;
                    N54.message = pollResults2.solution;
                    N54.entities = pollResults2.solution_entities;
                    i4 = ((e) gw1Var).currentAccount;
                    arrayList3.add(new xa7(i4, N54, false, true));
                    arrayList2.add(-3);
                }
                b3c.b(tL_messageMediaPoll.poll, gw1Var.getUserConfig().e());
                TLRPC.Poll poll = tL_messageMediaPoll.poll;
                ArrayList<TLRPC.PollAnswer> arrayList4 = poll.shuffled_answers;
                if (arrayList4 == null) {
                    arrayList4 = poll.answers;
                }
                int i10 = i2;
                for (int i11 = 0; i11 < arrayList4.size(); i11++) {
                    TLRPC.PollAnswer pollAnswer2 = arrayList4.get(i11);
                    TLRPC.MessageMedia messageMedia4 = pollAnswer2.media;
                    if (messageMedia4 != null && messageMedia4.geo == null && ((document = messageMedia4.document) == null || xa7.M4(document))) {
                        if (pollAnswer2.unshuffled_index == i) {
                            i10 = arrayList3.size();
                        }
                        TLRPC.TL_message N55 = gw1.N5(message3);
                        N55.media = messageMedia4;
                        TLRPC.TL_textWithEntities tL_textWithEntities2 = pollAnswer2.text;
                        N55.message = tL_textWithEntities2.text;
                        N55.entities = tL_textWithEntities2.entities;
                        N55.attachPath = zp8.c(pollAnswer2.unshuffled_index, message3);
                        i3 = ((e) gw1Var).currentAccount;
                        arrayList3.add(new xa7(i3, N55, false, true));
                        arrayList2.add(Integer.valueOf(pollAnswer2.unshuffled_index));
                    }
                }
                if (i10 > -1 && !arrayList3.isEmpty()) {
                    messageObject.s0 = arrayList2;
                    PhotoViewer.r0().T1(null, gw1Var, gw1Var.Ga);
                    PhotoViewer.r0().n1(arrayList3, i10, gw1Var.a(), 0L, 0L, gw1Var.jb);
                }
            }
        }
    }

    @Override
    public final void t0(yd2 yd2Var) {
        xa7 messageObject = yd2Var.getMessageObject();
        TLRPC.MessageFwdHeader messageFwdHeader = messageObject.k.fwd_from;
        if (messageFwdHeader != null && !TextUtils.isEmpty(messageFwdHeader.psa_type)) {
            String N0 = fi6.N0("PsaMessageInfo_" + messageObject.k.fwd_from.psa_type);
            if (TextUtils.isEmpty(N0)) {
                N0 = fi6.M0(2131746236, null);
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(N0);
            xa7.d(spannableStringBuilder, false);
            sa7 currentMessagesGroup = yd2Var.getCurrentMessagesGroup();
            gw1 gw1Var = this.a;
            if (currentMessagesGroup != null) {
                ArrayList arrayList = currentMessagesGroup.e;
                int size = arrayList.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        break;
                    } else if ((((pa7) arrayList.get(i)).l & 1) != 0) {
                        xa7 xa7Var = (xa7) currentMessagesGroup.d.get(i);
                        if (xa7Var != messageObject) {
                            int childCount = gw1Var.A0.getChildCount();
                            for (int i2 = 0; i2 < childCount; i2++) {
                                View childAt = gw1Var.A0.getChildAt(i2);
                                if (childAt instanceof yd2) {
                                    yd2 yd2Var2 = (yd2) childAt;
                                    if (xa7Var.T(yd2Var2.getMessageObject())) {
                                        yd2Var = yd2Var2;
                                    }
                                }
                            }
                            messageObject = xa7Var;
                        }
                    } else {
                        i++;
                    }
                }
            }
            gw1Var.kc(messageObject, spannableStringBuilder, 1);
            yd2Var.N3(1, false, true);
        }
    }

    @Override
    public final void t1(yd2 yd2Var, ArrayList arrayList, int i, int i2, int i3) {
        xa7 messageObject = yd2Var.getMessageObject();
        if (messageObject != null) {
            int a = er8.a(messageObject);
            boolean a2 = z3e.a(a, 7);
            gw1 gw1Var = this.a;
            if (a2) {
                m41.b0(gw1Var).Q(2131624007, 36, er8.b(a, messageObject)).j();
            } else if (i < 0 && !arrayList.isEmpty()) {
                gw1Var.getSendMessagesHelper().v0(messageObject, arrayList, null);
                yd2Var.Z(true);
            } else if (gw1Var.getParentActivity() != null) {
                if (gw1Var.C2 == null) {
                    int indexOfChild = gw1Var.m1.indexOfChild(gw1Var.U);
                    if (indexOfChild == -1) {
                        return;
                    }
                    sm5 w4 = gw1Var.w4(250.0f, 3, indexOfChild + 1, false);
                    gw1Var.C2 = w4;
                    w4.v0 = 0.0f;
                }
                if (arrayList.isEmpty() && i < 0) {
                    ArrayList<xd2> pollButtons = yd2Var.getPollButtons();
                    int size = pollButtons.size();
                    int i4 = 0;
                    float f = 0.0f;
                    while (true) {
                        if (i4 >= size) {
                            break;
                        }
                        xd2 xd2Var = pollButtons.get(i4);
                        float y = ((yd2Var.getY() + xd2Var.b) - bm.M(4.0f)) - gw1Var.R9;
                        gw1Var.F2 = bm.M(13.3f) + xd2Var.a;
                        int k = ds1.k(6.0f, xd2Var.b, i3);
                        gw1Var.G2 = k;
                        if (y > 0.0f) {
                            i2 = gw1Var.F2;
                            i3 = k;
                            f = 0.0f;
                            break;
                        }
                        i4++;
                        f = y;
                    }
                    if (f != 0.0f) {
                        gw1Var.A0.B0(0, (int) f, null);
                        gw1Var.E2 = yd2Var;
                        return;
                    }
                }
                gw1Var.pc(yd2Var, i, i2, i3);
            }
        }
    }

    @Override
    public final void t2(yd2 yd2Var) {
        gw1 gw1Var = this.a;
        gw1Var.Za.k(yd2Var, gw1Var, true);
        gw1Var.A0.O0(false);
    }

    @Override
    public final void u() {
        this.a.Cc();
    }

    @Override
    public final boolean u0(defpackage.yd2 r6, boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qv1.u0(yd2, boolean):boolean");
    }

    @Override
    public final void u2(yd2 yd2Var, boolean z, boolean z2) {
        e(yd2Var, z, true, z2);
    }

    @Override
    public final void w1(yd2 yd2Var, float f, float f2) {
        ha9 ha9Var;
        int i;
        boolean z;
        boolean z2;
        float f3;
        ia9 ia9Var = this.a.za;
        if (ia9Var != null && (ha9Var = (ha9) ia9Var.a.get(ia9.b(yd2Var))) != null) {
            ea9[] ea9VarArr = ha9Var.x;
            RectF rectF = ha9Var.r;
            if (ha9Var.N) {
                float f4 = (f - rectF.left) + ha9Var.V;
                float f5 = (f2 - rectF.top) + ha9Var.W;
                int floor = (int) Math.floor((f4 - (bm.M(9.0f) - (bm.M(11.0f) / 2.0f))) / bm.M(53.0f));
                if ((-bm.M(37.0f)) < f5 && f5 < rectF.height()) {
                    i = c4f.b(floor, 0, ea9VarArr.length - 1);
                } else {
                    i = -1;
                }
                if (ha9Var.S != i) {
                    ha9Var.a.performHapticFeedback(3, 1);
                    ha9Var.S = i;
                    for (int i2 = 0; i2 < ea9VarArr.length; i2++) {
                        ea9 ea9Var = ea9VarArr[i2];
                        if (i == i2) {
                            z = true;
                        } else {
                            z = false;
                        }
                        float f6 = 1.0f;
                        if (ea9Var.p != z) {
                            ValueAnimator valueAnimator = ea9Var.n;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            ea9Var.p = z;
                            float f7 = ea9Var.o;
                            if (z) {
                                f3 = 1.0f;
                            } else {
                                f3 = 0.0f;
                            }
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(f7, f3);
                            ea9Var.n = ofFloat;
                            ofFloat.setDuration(180L);
                            ea9Var.n.addUpdateListener(ea9Var);
                            ea9Var.n.setInterpolator(ga9.a);
                            ea9Var.n.start();
                        }
                        ea9 ea9Var2 = ea9VarArr[i2];
                        if (i != i2 && i != -1) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        if (ea9Var2.m != z2) {
                            ValueAnimator valueAnimator2 = ea9Var2.k;
                            if (valueAnimator2 != null) {
                                valueAnimator2.cancel();
                            }
                            ea9Var2.m = z2;
                            float f8 = ea9Var2.l;
                            if (!z2) {
                                f6 = 0.0f;
                            }
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f8, f6);
                            ea9Var2.k = ofFloat2;
                            ofFloat2.setDuration(180L);
                            ea9Var2.k.addUpdateListener(ea9Var2);
                            ea9Var2.k.setInterpolator(ga9.a);
                            ea9Var2.k.start();
                        }
                    }
                }
            }
        }
    }

    @Override
    public final boolean w2(int i) {
        boolean z;
        dr5 dr5Var;
        dr5 dr5Var2;
        if (i != 16 && i != 2131296267 && i != 2131296264) {
            return false;
        }
        gw1 gw1Var = this.a;
        z = ((e) gw1Var).inPreviewMode;
        if (z && gw1Var.la) {
            dr5Var = ((e) gw1Var).parentLayout;
            if (dr5Var != null) {
                dr5Var2 = ((e) gw1Var).parentLayout;
                ((ActionBarLayout) dr5Var2).o();
            }
            return true;
        }
        return !b();
    }

    @Override
    public final String x(long j) {
        TLRPC.Peer peer;
        String C0;
        gw1 gw1Var = this.a;
        if (!klc.w(gw1Var.f)) {
            TLRPC.Chat chat = gw1Var.e;
            if (chat != null && !bf2.V(chat) && (C0 = gw1Var.getMessagesController().C0(gw1Var.e.id, j)) != null) {
                return C0;
            }
            TLRPC.TL_forumTopic tL_forumTopic = gw1Var.r4;
            if (tL_forumTopic != null && (peer = tL_forumTopic.from_id) != null && (peer.user_id == j || peer.channel_id == j || peer.chat_id == j)) {
                return fi6.M0(2131743580, null);
            }
        }
        return null;
    }

    @Override
    public final void x0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        gw1 gw1Var = this.a;
        if (!gw1Var.X7()) {
            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) yqb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
            TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = (TL_keyboard.TL_inlineButtonTypeCopy) yqb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class);
            if (gw1Var.getParentActivity() != null) {
                if (gw1Var.d1.getVisibility() != 0 || tL_inlineButtonTypeUrl != null || tL_inlineButtonTypeCopy != null || yqb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || yqb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || yqb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || yqb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || yqb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || yqb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class)) {
                    if (tL_inlineButtonTypeCopy != null) {
                        String str = tL_inlineButtonTypeCopy.copy_text;
                        vy0 vy0Var = new vy0(1, (rxb) gw1Var.Ga, (Context) gw1Var.getParentActivity(), false);
                        vy0Var.G();
                        vy0Var.O = str;
                        vy0Var.P = false;
                        vy0Var.Q = true;
                        CharSequence[] charSequenceArr = {fi6.M0(2131751726, null)};
                        ii iiVar = new ii(gw1Var, str, (byte) 3);
                        vy0Var.L = charSequenceArr;
                        vy0Var.K = iiVar;
                        gw1Var.showDialog(vy0Var);
                    } else if (tL_inlineButtonTypeUrl != null) {
                        gw1Var.la(null, tL_inlineButtonTypeUrl.url, true, yd2Var, yd2Var.getMessageObject());
                        try {
                            yd2Var.performHapticFeedback(0, 1);
                        } catch (Exception unused) {
                        }
                    }
                }
            }
        }
    }

    @Override
    public final void y0(yd2 yd2Var, int i, int i2) {
        xa7 messageObject;
        TLRPC.TL_factCheck S0;
        String str;
        gw1 gw1Var = this.a;
        sm5 sm5Var = gw1Var.P1;
        if (sm5Var != null) {
            sm5Var.f(true);
        }
        if (gw1Var.getParentActivity() != null && (messageObject = yd2Var.getMessageObject()) != null && (S0 = messageObject.S0()) != null && S0.country != null) {
            try {
                str = new Locale("", S0.country).getDisplayCountry(fi6.D0().y);
            } catch (Exception e) {
                zf4.g(e, true);
                str = S0.country;
            }
            sm5 sm5Var2 = new sm5(gw1Var.getParentActivity(), 3);
            sm5Var2.q(true);
            sm5Var2.L = Layout.Alignment.ALIGN_NORMAL;
            sm5Var2.d = -1L;
            sm5Var2.U = true;
            sm5Var2.e = true;
            sm5Var2.r(12.0f);
            gw1Var.P1 = sm5Var2;
            sm5Var2.r0 = new hk1(this, sm5Var2, (byte) 21);
            sm5Var2.u(bm.V2(fi6.a0(null, null, 2131750807, str)));
            gw1Var.P1.l(gw1Var.L);
            gw1Var.m1.addView(gw1Var.P1, x2f.d(-1, 520.0f, 55, 16.0f, 0.0f, 16.0f, 0.0f));
            gw1Var.m1.post(new ir1(this, yd2Var, i2, i, (byte) 2));
        }
    }

    @Override
    public final void y1(yd2 yd2Var) {
        op8 op8Var = this.a.Nd;
        if (op8Var != null && op8Var.n == yd2Var) {
            op8Var.x.getClass();
        }
    }

    @Override
    public final boolean y2(yd2 yd2Var, xa7 xa7Var) {
        nn1 nn1Var;
        bh2 bh2Var;
        boolean z;
        rxb rxbVar;
        long j;
        b7a b7aVar;
        int i;
        boolean z2;
        int i2;
        c7a c7aVar;
        int i3;
        float f;
        sm5 sm5Var;
        int i4;
        z02 z02Var;
        boolean z3;
        long j2;
        z02 z02Var2;
        ArrayList arrayList = null;
        if (!xa7Var.U4() && !xa7Var.h4()) {
            if (!xa7.T4(xa7Var.k) && !xa7Var.i4()) {
                if (xa7Var.K3()) {
                    MediaController y = MediaController.y();
                    ArrayList G = this.a.D0.G();
                    gw1 gw1Var = this.a;
                    long j3 = gw1Var.d7;
                    boolean z4 = !gw1Var.D0.O;
                    if (gw1Var.x4) {
                        long c = gw1Var.c();
                        z3 = z4;
                        j2 = c;
                    } else {
                        z3 = z4;
                        j2 = 0;
                    }
                    boolean m0 = y.m0(G, xa7Var, j3, z3, null, j2);
                    if (m0 && (z02Var2 = this.a.c4) != null) {
                        z02Var2.a(xa7Var, "open_media", be4.f(xa7Var), null, true);
                    }
                    return m0;
                }
            } else {
                if (yd2Var.G2()) {
                    float voiceHeaderTop = yd2Var.getVoiceHeaderTop() + yd2Var.getY();
                    gw1 gw1Var2 = this.a;
                    if (voiceHeaderTop >= gw1Var2.R9) {
                        gw1Var2.Z9 = xa7Var.f1();
                        this.a.aa = SystemClock.elapsedRealtime() + 1000;
                    }
                }
                boolean Q = MediaController.y().Q(xa7Var);
                if (!Q) {
                    this.a.Z9 = 0;
                }
                MediaController y2 = MediaController.y();
                if (Q) {
                    arrayList = this.a.i6(xa7Var, false);
                }
                y2.q0(arrayList, false);
                if (Q && (z02Var = this.a.c4) != null) {
                    z02Var.a(xa7Var, "open_media", be4.f(xa7Var), null, true);
                }
                return Q;
            }
        } else {
            d7a d7aVar = this.a.Ba;
            if (d7aVar == null || d7aVar.c0) {
                try {
                    AudioManager audioManager = (AudioManager) a.b.getSystemService("audio");
                    int streamVolume = audioManager.getStreamVolume(3);
                    if (streamVolume == 0) {
                        audioManager.adjustStreamVolume(3, streamVolume, 1);
                        if (!xa7Var.Q3()) {
                            m41.b0(this.a).w(2131232822, fi6.M0(2131743068, null)).k(true);
                            return false;
                        }
                    }
                } catch (Exception unused) {
                }
                this.a.Ba = new d7a(this.a.getParentActivity());
                d7a d7aVar2 = this.a.Ba;
                if (!xa7Var.Q3()) {
                    nn1Var = this.a.Bb(xa7Var, true);
                } else {
                    nn1Var = null;
                }
                if (!xa7Var.Q3()) {
                    bh2Var = this.a.Ab(xa7Var);
                } else {
                    bh2Var = null;
                }
                Activity activity = d7aVar2.a;
                b7a b7aVar2 = d7aVar2.c;
                d7aVar2.Y = nn1Var;
                d7aVar2.Z = bh2Var;
                c7a c7aVar2 = d7aVar2.O;
                if (c7aVar2 != null) {
                    b7aVar2.removeView(c7aVar2);
                    d7aVar2.O = null;
                }
                d7aVar2.P = yd2Var;
                xa7 messageObject = yd2Var.getMessageObject();
                d7aVar2.N = messageObject;
                if (messageObject != null && messageObject.i4()) {
                    z = true;
                } else {
                    z = false;
                }
                d7aVar2.T = z;
                yd2 yd2Var2 = d7aVar2.P;
                if (yd2Var2 != null) {
                    rxbVar = yd2Var2.getResourcesProvider();
                } else {
                    rxbVar = null;
                }
                d7aVar2.M = rxbVar;
                if (d7aVar2.P != null) {
                    d7aVar2.U = 0.0f;
                    d7aVar2.V = yd2Var.h;
                    if (yd2Var.getParent() instanceof View) {
                        View view = (View) yd2Var.getParent();
                        d7aVar2.U = view.getY() + d7aVar2.U;
                        d7aVar2.V = view.getY() + d7aVar2.V;
                    }
                    int width = d7aVar2.P.getWidth();
                    int height = d7aVar2.P.getHeight();
                    if (d7aVar2.T) {
                        height = Math.min(bm.M(360.0f), Math.min(width, bm.q.y));
                    }
                    d7aVar2.L = height - d7aVar2.P.getHeight();
                    int ceil = (int) Math.ceil((Math.min(width, height) * 0.92f) / bm.p);
                    j = 0;
                    int i5 = height;
                    b7aVar = b7aVar2;
                    c7a c7aVar3 = new c7a(d7aVar2, d7aVar2.getContext(), wkc.t0, d7aVar2.P.getResourcesProvider(), width, i5);
                    d7aVar2.O = c7aVar3;
                    d7aVar2.P.t0(c7aVar3);
                    d7aVar2.O.s0(d7aVar2.P);
                    d7aVar2.O.setDelegate(new ktf((byte) 25));
                    c7a c7aVar4 = d7aVar2.O;
                    xa7 xa7Var2 = d7aVar2.N;
                    sa7 currentMessagesGroup = d7aVar2.P.getCurrentMessagesGroup();
                    yd2 yd2Var3 = d7aVar2.P;
                    c7aVar4.A3(xa7Var2, currentMessagesGroup, yd2Var3.F, yd2Var3.E, false, false);
                    if (!d7aVar2.T) {
                        x50 x50Var = new x50();
                        d7aVar2.W = x50Var;
                        c7a c7aVar5 = d7aVar2.O;
                        x50Var.i = c7aVar5;
                        c7aVar5.Qc = x50Var;
                        if (c7aVar5.getSeekBarWaveform() != null) {
                            s7a seekBarWaveform = d7aVar2.O.getSeekBarWaveform();
                            seekBarWaveform.L = d7aVar2.s;
                            yd2 yd2Var4 = seekBarWaveform.n;
                            if (yd2Var4 != null) {
                                yd2Var4.invalidate();
                            }
                        }
                    }
                    d7aVar2.I = false;
                    b7aVar.addView(d7aVar2.O, new FrameLayout.LayoutParams(d7aVar2.P.getWidth(), i5, 17));
                    i = ceil;
                } else {
                    j = 0;
                    b7aVar = b7aVar2;
                    i = 360;
                }
                TextureView textureView = d7aVar2.Q;
                if (textureView != null) {
                    b7aVar.removeView(textureView);
                    d7aVar2.Q = null;
                }
                if (d7aVar2.T) {
                    d7aVar2.R = false;
                    TextureView textureView2 = new TextureView(activity);
                    d7aVar2.Q = textureView2;
                    b7aVar.addView(textureView2, 0, x2f.c(i, i));
                }
                mpc mpcVar = MediaController.y().j0;
                if (mpcVar != null) {
                    mpcVar.f0();
                }
                mpc mpcVar2 = d7aVar2.x;
                if (mpcVar2 != null) {
                    mpcVar2.f0();
                    d7aVar2.x.l0();
                    d7aVar2.x = null;
                }
                yd2 yd2Var5 = d7aVar2.P;
                if (yd2Var5 != null && yd2Var5.getMessageObject() != null) {
                    uf4.H(d7aVar2.P.getMessageObject().K1);
                    File K = uf4.K(d7aVar2.P.getMessageObject().F0());
                    if (K != null && !K.exists()) {
                        K = new File(K.getPath() + ".enc");
                    }
                    if (K == null || !K.exists()) {
                        uf4.H(d7aVar2.P.getMessageObject().K1);
                        K = uf4.O(d7aVar2.P.getMessageObject().k, false, true);
                        if (K != null && !K.exists()) {
                            K = new File(K.getPath() + ".enc");
                        }
                    }
                    if ((K == null || !K.exists()) && d7aVar2.P.getMessageObject().k.attachPath != null) {
                        K = new File(d7aVar2.P.getMessageObject().k.attachPath);
                    }
                    if (K != null && K.exists()) {
                        mpc mpcVar3 = new mpc();
                        d7aVar2.x = mpcVar3;
                        mpcVar3.K = new fv8(d7aVar2, (byte) 12);
                        if (d7aVar2.W != null) {
                            mpcVar3.L = new hx8(d7aVar2, (byte) 14);
                        }
                        if (d7aVar2.T) {
                            mpcVar3.z0(d7aVar2.Q);
                        }
                        d7aVar2.x.i0(Uri.fromFile(K), "other");
                        d7aVar2.x.g0();
                        aw3 aw3Var = d7aVar2.F;
                        if (aw3Var != null) {
                            aw3Var.s = d7aVar2.x;
                            aw3Var.a();
                        }
                    }
                    gw1 gw1Var3 = this.a;
                    gw1Var3.showDialog(gw1Var3.Ba);
                    return false;
                }
                sm5 sm5Var2 = d7aVar2.y;
                if (sm5Var2 != null) {
                    b7aVar.removeView(sm5Var2);
                    d7aVar2.y = null;
                }
                xa7 xa7Var3 = d7aVar2.N;
                if (xa7Var3 != null && xa7Var3.Q3()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                xa7 xa7Var4 = d7aVar2.N;
                if (xa7Var4 != null && xa7.B0(xa7Var4.k) != wkc.h(d7aVar2.N.K1).e()) {
                    sm5 sm5Var3 = new sm5(activity, 3);
                    d7aVar2.y = sm5Var3;
                    sm5Var3.q(true);
                    if (z2) {
                        long B0 = xa7.B0(d7aVar2.N.k);
                        int i6 = (B0 > j ? 1 : (B0 == j ? 0 : -1));
                        xa7 xa7Var5 = d7aVar2.N;
                        String str = "";
                        if (i6 > 0) {
                            TLRPC.User X1 = ij7.s1(xa7Var5.K1).X1(Long.valueOf(B0));
                            if (X1 != null) {
                                str = klc.k(X1, true);
                            }
                        } else {
                            TLRPC.Chat M0 = ij7.s1(xa7Var5.K1).M0(Long.valueOf(-B0));
                            if (M0 != null) {
                                str = M0.title;
                            }
                        }
                        sm5 sm5Var4 = d7aVar2.y;
                        if (d7aVar2.T) {
                            i4 = 2131743148;
                        } else {
                            i4 = 2131743069;
                        }
                        sm5Var4.u(bm.V2(fi6.a0(null, null, i4, str)));
                    } else {
                        sm5 sm5Var5 = d7aVar2.y;
                        if (d7aVar2.T) {
                            i3 = 2131743149;
                        } else {
                            i3 = 2131743070;
                        }
                        sm5Var5.u(bm.V2(fi6.M0(i3, null)));
                    }
                    d7aVar2.y.r(12.0f);
                    sm5 sm5Var6 = d7aVar2.y;
                    if (!z2 && !d7aVar2.P.F) {
                        f = 6.0f;
                    } else {
                        f = 0.0f;
                    }
                    sm5Var6.setPadding(bm.M(f), 0, 0, 0);
                    boolean z5 = d7aVar2.T;
                    sm5 sm5Var7 = d7aVar2.y;
                    if (z5) {
                        sm5Var7.p(0.5f, 0.0f);
                        sm5Var = d7aVar2.y;
                        sm5Var.L = Layout.Alignment.ALIGN_CENTER;
                    } else {
                        sm5Var7.p(0.0f, bm.M(34.0f));
                        sm5Var = d7aVar2.y;
                        sm5Var.L = Layout.Alignment.ALIGN_NORMAL;
                    }
                    sm5Var.v(14.0f);
                    sm5 sm5Var8 = d7aVar2.y;
                    sm5Var8.h = sm5.a(sm5Var8.getText(), d7aVar2.y.getTextPaint());
                    boolean z6 = d7aVar2.T;
                    sm5 sm5Var9 = d7aVar2.y;
                    yd2 yd2Var6 = d7aVar2.P;
                    if (z6) {
                        b7aVar.addView(sm5Var9, x2f.d((int) ((yd2Var6.getWidth() / bm.p) * 0.6f), 150.0f, 17, 0.0f, (-75.0f) - (((d7aVar2.P.getHeight() + d7aVar2.L) / bm.p) / 2.0f), 0.0f, 0.0f));
                    } else {
                        b7aVar.addView(sm5Var9, x2f.d((int) ((yd2Var6.getWidth() / bm.p) * 0.6f), 150.0f, 17, ((((d7aVar2.P.getWidth() * (-0.39999998f)) / 2.0f) + d7aVar2.P.getBoundsLeft()) / bm.p) + 1.0f, ((-75.0f) - ((d7aVar2.P.getHeight() / bm.p) / 2.0f)) - 8.0f, 0.0f, 0.0f));
                    }
                    d7aVar2.y.w();
                }
                TextView textView = d7aVar2.E;
                if (textView != null) {
                    b7aVar.removeView(textView);
                    d7aVar2.E = null;
                }
                TextView textView2 = new TextView(activity);
                d7aVar2.E = textView2;
                textView2.setTextColor(-1);
                d7aVar2.E.setTypeface(bm.o());
                boolean o = vxb.I.o();
                TextView textView3 = d7aVar2.E;
                if (o) {
                    textView3.setBackground(vxb.g0(64, 64, 64, 64, 553648127, 872415231, 872415231));
                } else {
                    textView3.setBackground(vxb.g0(64, 64, 64, 64, 771751936, 1140850688, 1140850688));
                }
                d7aVar2.E.setPadding(bm.M(12.0f), bm.M(6.0f), bm.M(12.0f), bm.M(6.0f));
                h9f.a(d7aVar2.E);
                TextView textView4 = d7aVar2.E;
                if (z2) {
                    i2 = 2131743074;
                } else {
                    i2 = 2131743071;
                }
                textView4.setText(fi6.M0(i2, null));
                d7aVar2.E.setOnClickListener(new z6a(d7aVar2, (byte) 1));
                b7aVar.addView(d7aVar2.E, x2f.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 18.0f));
                if (!z2 && (c7aVar = d7aVar2.O) != null && c7aVar.getMessageObject() != null && d7aVar2.O.getMessageObject().k != null) {
                    d7aVar2.O.getMessageObject().k.media_unread = false;
                    d7aVar2.O.invalidate();
                }
                gw1 gw1Var32 = this.a;
                gw1Var32.showDialog(gw1Var32.Ba);
                return false;
            }
        }
        return false;
    }

    @Override
    public final boolean z0(yd2 yd2Var, TLRPC.Chat chat) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        String str;
        BitmapDrawable bitmapDrawable;
        int i6;
        int i7;
        int i8;
        String str2;
        hd0 hd0Var;
        int i9;
        int i10;
        nd0 nd0Var;
        at1 at1Var;
        zs1 zs1Var;
        if (!f()) {
            return false;
        }
        boolean isEmpty = TextUtils.isEmpty(bf2.K(chat, false));
        gw1 gw1Var = this.a;
        if (!isEmpty && gw1Var.e != null && (((at1Var = gw1Var.d1) == null || at1Var.getVisibility() != 0) && ((zs1Var = gw1Var.T) == null || zs1Var.getVisibility() != 0))) {
            i = 1;
        } else {
            i = 0;
        }
        TLRPC.Chat chat2 = gw1Var.e;
        if (chat2 != null && ((gw1Var.s4 == 0 || gw1Var.x4) && (!bf2.T(chat2) || gw1Var.e.megagroup))) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        TLRPC.Chat chat3 = gw1Var.e;
        if (chat3 != null && chat3.id == chat.id && !gw1Var.g8()) {
            i3 = 0;
        } else {
            i3 = 1;
        }
        nd0[] nd0VarArr = new nd0[i3 + 1 + i + i2];
        nd0VarArr[0] = nd0.d;
        if (i3 != 0) {
            if (chat.broadcast) {
                nd0Var = nd0.e;
            } else {
                nd0Var = nd0.f;
            }
            nd0VarArr[1] = nd0Var;
            i4 = 2;
        } else {
            i4 = 1;
        }
        if (i != 0) {
            nd0VarArr[i4] = nd0.n;
            i4++;
        }
        if (i2 != 0) {
            nd0VarArr[i4] = nd0.r;
        }
        TLRPC.ChatFull N0 = gw1Var.getMessagesController().N0(chat.id);
        if (N0 == null) {
            i5 = ((e) gw1Var).classGuid;
            qt5 m = qt5.m(wkc.t0, 0, chat);
            qt5 m2 = qt5.m(wkc.t0, 1, chat);
            if (m2 != null && (m2.k instanceof TLRPC.TL_photoStrippedSize)) {
                str = "b";
            } else {
                str = null;
            }
            TLRPC.ChatPhoto chatPhoto = chat.photo;
            if (chatPhoto != null) {
                bitmapDrawable = chatPhoto.strippedBitmap;
            } else {
                bitmapDrawable = null;
            }
            i6 = i3;
            i7 = i;
            i8 = i2;
            str2 = null;
            hd0Var = new hd0(m, m2, null, str, null, null, bitmapDrawable, chat, nd0VarArr, new jd0(i5, ov7.V, chat));
        } else {
            hd0Var = hd0.a(chat, N0, nd0VarArr);
            i7 = i;
            i8 = i2;
            i6 = i3;
            str2 = null;
        }
        if (tl4.k(hd0Var)) {
            tl4.t().J((ViewGroup) gw1Var.fragmentView, gw1Var.Ga, hd0Var, new cf(this, chat, yd2Var, (byte) 16));
            return true;
        }
        q06 K = q06.K(gw1Var, yd2Var);
        K.b(2131232276, fi6.M0(2131747428, str2), new cv1(this, chat, (byte) 1), false);
        if (chat.broadcast) {
            i9 = 2131232098;
            i10 = 2131747453;
        } else {
            i9 = 2131232123;
            i10 = 2131747441;
        }
        K.l(i9, fi6.M0(i10, str2), new ip1(this, yd2Var, chat, (byte) 5), i6);
        K.l(2131232232, fi6.M0(2131748327, str2), new cv1(this, chat, (byte) 2), i7);
        K.l(2131232364, fi6.M0(2131753744, str2), new cv1(this, chat, (byte) 3), i8);
        K.t = false;
        K.i = (byte) 3;
        K.o0 = true;
        K.d0(0.0f, -bm.M(48.0f));
        K.c0();
        return true;
    }

    @Override
    public final boolean z1() {
        gw1 gw1Var = this.a;
        if (gw1Var.m1.getMeasuredWidth() > gw1Var.m1.getMeasuredHeight()) {
            return true;
        }
        return false;
    }

    @Override
    public final void z2() {
        gw1 gw1Var = this.a;
        if (gw1Var.getUserConfig().p()) {
            Bundle bundle = new Bundle();
            bundle.putLong("dialog_id", gw1Var.l6);
            bundle.putInt("start_from", 10);
            gw1Var.presentFragment(new us6(bundle, gw1Var.p1.getSharedMediaPreloader()));
            return;
        }
        m41.b0(gw1Var).Q(2131624214, 36, bm.Q2(fi6.H(',', "UnlockSimilarChannelsPremium", gw1Var.getMessagesController().n4.a2.f()), -1, 0, new zu1(this, (byte) 4), null)).j();
    }
}
