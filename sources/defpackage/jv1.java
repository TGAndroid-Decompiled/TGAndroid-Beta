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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_channels_getParticipant;
import org.telegram.tlgen.TLMethod_messages_getRichMessage;
import org.telegram.tlgen.TLMethod_messages_getStickerSet;
import org.telegram.tlgen.TLMethod_messages_toggleTodoCompleted;
import org.telegram.tlgen.TLMethod_payments_getPaymentForm;
import org.telegram.tlgen.TLMethod_phone_getGroupCall;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
public final class jv1 implements rd2 {
    public final zv1 a;

    public jv1(zv1 zv1Var) {
        this.a = zv1Var;
    }

    @Override
    public final boolean A0(yd2 yd2Var) {
        int i;
        fc7 messageObject;
        TLRPC.Message message;
        if (yd2Var != null) {
            zv1 zv1Var = this.a;
            if (zv1Var.getParentActivity() != null) {
                i = ((e) zv1Var).currentAccount;
                if (pk7.u1(i).G4() && (messageObject = yd2Var.getMessageObject()) != null && (message = messageObject.k) != null && message.rich_message != null) {
                    if (!messageObject.M2 || message.translatedRichMessage == null) {
                        return messageObject.u(zv1Var.e);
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
    public final void A1(yd2 yd2Var, int i) {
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
        fc7 messageObject = yd2Var.getMessageObject();
        boolean z2 = false;
        cv1 cv1Var = null;
        cv1 cv1Var2 = null;
        File file = null;
        cv1 cv1Var3 = null;
        cv1 cv1Var4 = null;
        if (i == 19) {
            r11 r11Var = this.a.Ec;
            if (r11Var != null) {
                r11Var.a(true);
            }
            zv1 zv1Var = this.a;
            if (yd2Var.getMessageObject() != null) {
                cv1Var2 = new cv1(this, yd2Var, (byte) 2);
            }
            zv1Var.Ec = cv1Var2;
            zv1 zv1Var2 = this.a;
            final r11 r11Var2 = zv1Var2.Ec;
            final Activity parentActivity = zv1Var2.getParentActivity();
            final k0c resourceProvider = this.a.getResourceProvider();
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            r11Var2.d();
            r11Var2.b = new bo0(atomicBoolean, (byte) 0);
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
            final String b = fo0.b(messageObject);
            TLRPC.Chat M02 = pk7.u1(znc.t0).M0(Long.valueOf(-messageObject.d1()));
            if (M02 != null && bf2.V(M02)) {
                z = true;
            } else {
                z = false;
            }
            final long j = messageObject.k.date * 1000;
            vo0.e(messageObject, new cqc(atomicBoolean, r11Var2, z, b, j, tL_messageMediaGiveaway2, parentActivity, resourceProvider) {
                public final AtomicBoolean a;
                public final r11 b;
                public final boolean c;
                public final String d;
                public final TLRPC.TL_messageMediaGiveaway e;
                public final Activity f;
                public final k0c g;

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
                        k0c k0cVar = this.g;
                        if (z3) {
                            fo0.d(z4, str, (TLRPC.TL_payments_giveawayInfo) payments_giveawayinfo, tL_messageMediaGiveaway3, activity, k0cVar);
                        } else if (payments_giveawayinfo instanceof TLRPC.TL_payments_giveawayInfoResults) {
                            fo0.e(z4, str, (TLRPC.TL_payments_giveawayInfoResults) payments_giveawayinfo, tL_messageMediaGiveaway3, activity, k0cVar);
                        }
                    }
                }
            }, new un0(atomicBoolean, r11Var2, (byte) 0));
        } else if (i == 21) {
            a.t();
            boolean z3 = l21.a;
            a.q();
            s11.u(this.a.getParentActivity(), l21.g);
        } else if (i == 84) {
            this.a.Ja(yd2Var);
        } else if (i == 80) {
            zv1 zv1Var3 = this.a;
            pn pnVar = it8.H1;
            if (zv1Var3.getParentActivity() != null) {
                zv1Var3.showDialog(new it8(zv1Var3.getContext(), zv1Var3.getCurrentAccount(), messageObject, zv1Var3.getResourceProvider()));
            }
        } else if (i == 0) {
            TLRPC.MessageMedia messageMedia4 = messageObject.k.media;
            if (messageMedia4 != null && (webPage2 = messageMedia4.webpage) != null && webPage2.cached_page != null) {
                s02 s02Var = this.a.d4;
                if (s02Var != null) {
                    String str = webPage2.url;
                    je4 je4Var = s02Var.n;
                    long uptimeMillis = SystemClock.uptimeMillis();
                    if (str == null || !str.equals(je4Var.a) || uptimeMillis - je4Var.b >= 1000) {
                        je4Var.a = str;
                        je4Var.b = uptimeMillis;
                        s02Var.a(messageObject, "open_iv", null, null, false);
                    }
                }
                LaunchActivity launchActivity = LaunchActivity.L1;
                if (launchActivity == null || launchActivity.P() == null || LaunchActivity.L1.P().k(messageObject) == null) {
                    this.a.createArticleViewer(false).L(messageObject, null, null, null);
                }
            }
        } else if (i == 5) {
            long j2 = messageObject.k.media.user_id;
            if (j2 != 0) {
                i5 = ((e) this.a).currentAccount;
                user2 = pk7.u1(i5).Z1(Long.valueOf(j2));
            } else {
                user2 = null;
            }
            zv1 zv1Var4 = this.a;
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
                zv1Var4.presentFragment(new ProfileActivity(bundle, null));
                return;
            }
            try {
                if (!TextUtils.isEmpty(str3)) {
                    File j1 = bm.j1();
                    j1.mkdirs();
                    file = new File(j1, "vcard.vcf");
                    BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file));
                    bufferedWriter.write(str3);
                    bufferedWriter.close();
                }
                zv1Var4.showDialog(new zh8(zv1Var4, null, user2, null, file, mh8.i(str2, false), str4, str5, zv1Var4.Ia));
            } catch (Exception e) {
                zf4.g(e, true);
            }
        } else if (i == 30) {
            this.a.presentFragment(new zv1(j47.k(messageObject.k.media.user_id, "user_id")));
        } else if (i == 31) {
            long j3 = messageObject.k.media.user_id;
            if (j3 != 0) {
                i4 = ((e) this.a).currentAccount;
                user = pk7.u1(i4).Z1(Long.valueOf(j3));
            } else {
                user = null;
            }
            if (user != null) {
                if (!TextUtils.isEmpty(messageObject.a2)) {
                    M0 = messageObject.a2.toString();
                } else if (!TextUtils.isEmpty(user.phone)) {
                    M0 = m0c.k(new StringBuilder("+"), user.phone, mh8.g());
                } else {
                    String str6 = fc7.r1(messageObject.k).phone_number;
                    if (!TextUtils.isEmpty(str6)) {
                        M0 = mh8.g().f(str6);
                    } else {
                        M0 = wi6.M0(2131747425, null);
                    }
                }
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", user.id);
                bundle2.putString("phone", M0);
                bundle2.putBoolean("addContact", true);
                this.a.presentFragment(new qw2(bundle2));
            }
        } else if (i != 23 && i != 24) {
            if (messageObject.A4()) {
                this.a.X9(messageObject, false, false);
                if (messageObject.T0 != null) {
                    r11 r11Var3 = this.a.Ec;
                    if (r11Var3 != null) {
                        r11Var3.a(true);
                    }
                    zv1 zv1Var5 = this.a;
                    if (yd2Var.getMessageObject() != null) {
                        cv1Var3 = new cv1(this, yd2Var, (byte) 4);
                    }
                    zv1Var5.Ec = cv1Var3;
                    Activity parentActivity2 = this.a.getParentActivity();
                    Uri parse = Uri.parse(messageObject.T0);
                    zv1 zv1Var6 = this.a;
                    s11.t(parentActivity2, parse, true, false, false, zv1Var6.Ec, null, false, zv1Var6.getMessagesController().n4.P2.f, false, false);
                    return;
                }
                return;
            }
            TLRPC.WebPage a2 = messageObject.a2();
            if (a2 == null && (message = messageObject.k) != null && (messageMedia2 = message.media) != null) {
                a2 = messageMedia2.webpage;
            }
            TLRPC.WebPage webPage3 = a2;
            if (webPage3 != null) {
                if (webPage3.attributes != null) {
                    for (int i6 = 0; i6 < webPage3.attributes.size(); i6++) {
                        if ((webPage3.attributes.get(i6) instanceof TLRPC.TL_webPageAttributeStory) && (storyItem = (tL_webPageAttributeStory = (TLRPC.TL_webPageAttributeStory) webPage3.attributes.get(i6)).storyItem) != null) {
                            storyItem.dialogId = qi3.n(tL_webPageAttributeStory.peer);
                            tL_webPageAttributeStory.storyItem.messageId = messageObject.i1();
                            tL_webPageAttributeStory.storyItem.messageType = 1;
                            this.a.getOrCreateStoryViewer().J(this.a.getParentActivity(), tL_webPageAttributeStory.storyItem, gib.a(this.a.B0));
                            return;
                        }
                    }
                }
                if (!this.a.sa(webPage3.url, yd2Var, null, messageObject.i1(), 2)) {
                    r11 r11Var4 = this.a.Ec;
                    if (r11Var4 != null) {
                        r11Var4.a(true);
                    }
                    zv1 zv1Var7 = this.a;
                    if (yd2Var.getMessageObject() != null) {
                        cv1Var4 = new cv1(this, yd2Var, (byte) 5);
                    }
                    zv1Var7.Ec = cv1Var4;
                    s11.t(this.a.getParentActivity(), Uri.parse(webPage3.url), true, true, false, this.a.Ec, null, false, true, false, false);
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
                r11 r11Var5 = this.a.Ec;
                if (r11Var5 != null) {
                    r11Var5.a(true);
                }
                zv1 zv1Var8 = this.a;
                if (yd2Var.getMessageObject() != null) {
                    cv1Var = new cv1(this, yd2Var, (byte) 3);
                }
                zv1Var8.Ec = cv1Var;
                if (matcher.matches() && matcher.groupCount() > 1 && matcher.group(1) != null) {
                    String group = matcher.group(1);
                    i2 = ((e) this.a).currentAccount;
                    if (uz6.e0(i2).r0(group) == null) {
                        this.a.Ec.d();
                        TLMethod_messages_getStickerSet tLMethod_messages_getStickerSet = new TLMethod_messages_getStickerSet();
                        TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                        tL_inputStickerSetShortName.short_name = group;
                        tLMethod_messages_getStickerSet.stickerset = tL_inputStickerSetShortName;
                        i3 = ((e) this.a).currentAccount;
                        this.a.Ec.b = new be(this, ConnectionsManager.getInstance(i3).sendRequest(tLMethod_messages_getStickerSet, new ca1((byte) 1, this, z2)), (byte) 22);
                        return;
                    }
                }
                s11.t(this.a.getParentActivity(), Uri.parse(webPage.url), true, true, false, this.a.Ec, null, false, true, false, false);
            }
        }
    }

    @Override
    public final void B(yd2 yd2Var, TLRPC.User user, TLRPC.Document document, String str) {
        int i;
        int i2;
        fk7 fk7Var;
        Integer num;
        gu5 b;
        String str2;
        int themedColor;
        boolean isEmpty = TextUtils.isEmpty(str);
        zv1 zv1Var = this.a;
        if (isEmpty) {
            i = ((e) zv1Var).currentAccount;
            yv8 yv8Var = new yv8(zv1Var, i, user, null, null, zv1Var.Ia);
            yd2Var.getLocationOnScreen(new int[2]);
            yv8Var.m2 = yd2Var.getNameStatusX();
            yv8Var.n2 = yd2Var.getNameStatusY();
            yv8Var.q2 = yd2Var.getScaleX();
            yv8Var.o2 = yd2Var.getLeft();
            yv8Var.p2 = yd2Var.getTop();
            yv8Var.r2 = yd2Var;
            int f = moc.f(user);
            if (f >= 7) {
                i2 = ((e) zv1Var).currentAccount;
                gk7 gk7Var = pk7.u1(i2).H3;
                if (gk7Var != null) {
                    fk7Var = gk7Var.d(f);
                } else {
                    fk7Var = null;
                }
                if (fk7Var != null) {
                    num = Integer.valueOf(fk7Var.f());
                } else {
                    num = null;
                }
                yv8Var.l2 = num;
            } else {
                yv8Var.l2 = Integer.valueOf(zv1Var.getThemedColor(p0c.l8[f]));
            }
            om omVar = yd2Var.Ia;
            if (omVar != null && (omVar.f[0] instanceof qm)) {
                yv8Var.q2 *= 0.95f;
                if (document != null) {
                    mf0 mf0Var = new mf0(zv1Var.getParentActivity());
                    tsb d = os3.d(document.thumbs, p0c.g6, 0.2f, false);
                    TLRPC.PhotoSize y = uf4.y(document.thumbs, 90, false, null, false);
                    if ("video/webm".equals(document.mime_type)) {
                        b = gu5.b(document);
                        if (d != null) {
                            d.d = 512;
                            d.e = 512;
                        }
                        str2 = "160_160_g";
                    } else {
                        if (d != null && fc7.Q2(document, false)) {
                            d.d = 512;
                            d.e = 512;
                        }
                        b = gu5.b(document);
                        str2 = "160_160";
                    }
                    gu5 gu5Var = b;
                    String str3 = str2;
                    mf0Var.setLayerNum(7);
                    mf0Var.setRoundRadius(bm.M(4.0f));
                    mf0Var.k(gu5Var, str3, gu5.c(y, document), "140_140", d, document);
                    if (fc7.L4(document)) {
                        Integer num2 = yv8Var.l2;
                        if (num2 != null) {
                            themedColor = num2.intValue();
                        } else {
                            themedColor = zv1Var.getThemedColor(p0c.p6);
                        }
                        mf0Var.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
                        yv8Var.t2 = fc7.m1(document);
                    } else {
                        yv8Var.t2 = fc7.m1(document);
                    }
                    yv8Var.s2 = mf0Var;
                    yv8Var.v2 = true;
                }
            }
            zv1Var.showDialog(yv8Var);
            return;
        }
        s11.u(zv1Var.getParentActivity(), "https://" + zv1Var.getMessagesController().P2 + "/nft/" + str);
    }

    @Override
    public final int B0() {
        zv1 zv1Var = this.a;
        yr1 yr1Var = zv1Var.B0;
        if (yr1Var == null) {
            return 0;
        }
        return (yr1Var.getMeasuredHeight() - zv1Var.B0.getPaddingBottom()) - ((int) zv1Var.T9);
    }

    @Override
    public final void B1(yd2 yd2Var, boolean z, boolean z2) {
        e(yd2Var, z, false, z2);
    }

    @Override
    public final void C(yd2 yd2Var) {
        fc7 messageObject;
        if (yd2Var != null && (messageObject = yd2Var.getMessageObject()) != null && messageObject.k != null) {
            int i1 = messageObject.i1();
            zv1 zv1Var = this.a;
            if (zv1Var.Ac != i1 || zv1Var.Bc != 7) {
                TLRPC.InputPeer l1 = zv1Var.getMessagesController().l1(fc7.E0(messageObject.k));
                TLMethod_messages_getRichMessage tLMethod_messages_getRichMessage = new TLMethod_messages_getRichMessage();
                tLMethod_messages_getRichMessage.peer = l1;
                tLMethod_messages_getRichMessage.id = i1;
                r11 r11Var = zv1Var.Ec;
                if (r11Var != null) {
                    r11Var.a(true);
                    zv1Var.Ec = null;
                }
                fr1 fr1Var = new fr1(zv1Var, i1, yd2Var, (byte) 2);
                fr1Var.b = new ek1(zv1Var, r3, (byte) 12);
                zv1Var.Ec = fr1Var;
                fr1Var.d();
                int[] iArr = {zv1Var.getConnectionsManager().sendRequestTyped(tLMethod_messages_getRichMessage, new tc((byte) 0), new tn1(zv1Var, fr1Var, iArr, yd2Var, messageObject, (byte) 2))};
            }
        }
    }

    @Override
    public final void C1(fc7 fc7Var, String str, String str2, String str3, String str4, int i, int i2) {
        try {
            zv1 zv1Var = this.a;
            ly3.E0(zv1Var, fc7Var, zv1Var.kb, str2, str3, str4, str, i, i2, -1, zv1Var.V7());
        } catch (Throwable th) {
            zf4.g(th, true);
        }
    }

    @Override
    public final void D1(yd2 yd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        Uri parse;
        boolean z2;
        fv1 fv1Var;
        if (str == null || (parse = Uri.parse(str)) == null) {
            return;
        }
        if (!z && s11.j(str, false, false)) {
            z2 = true;
        } else {
            z2 = z;
        }
        zv1 zv1Var = this.a;
        s02 s02Var = zv1Var.d4;
        if (s02Var != null) {
            s02Var.b(yd2Var.getMessageObject(), str);
        }
        r11 r11Var = zv1Var.Ec;
        if (r11Var != null) {
            r11Var.a(true);
        }
        if (yd2Var.getMessageObject() == null) {
            fv1Var = null;
        } else {
            fv1Var = new fv1(this, yd2Var);
        }
        zv1Var.Ec = fv1Var;
        if (!z2 && !s11.g(parse, false, null)) {
            dk.o0(zv1Var, str, true, true, true, !z2, zv1Var.Ec, webPage, zv1Var.Ia);
        } else {
            s11.t(zv1Var.getParentActivity(), parse, true, true, false, zv1Var.Ec, null, false, true, false, false);
        }
    }

    @Override
    public final boolean E(defpackage.yd2 r39, org.telegram.tgnet.TLRPC.TodoItem r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jv1.E(yd2, org.telegram.tgnet.TLRPC$TodoItem):boolean");
    }

    @Override
    public final void E1(yd2 yd2Var) {
        fc7 messageObject = yd2Var.getMessageObject();
        if (messageObject.k.send_state != 0) {
            this.a.getSendMessagesHelper().f(messageObject);
        }
    }

    @Override
    public final boolean F1() {
        zv1 zv1Var = this.a;
        if (zv1Var.n1.getKeyboardHeight() + zv1Var.Sa >= bm.M(20.0f)) {
            return true;
        }
        return false;
    }

    @Override
    public final void G(yd2 yd2Var, TLRPC.Document document, RectF rectF) {
        int i;
        if (yd2Var != null && document != null) {
            zv1 zv1Var = this.a;
            if (zv1Var.getParentLayout() != null && j2(yd2Var)) {
                boolean T3 = fc7.T3(document);
                yd2Var.setScrimBlockBounds(rectF);
                g16 K = g16.K(zv1Var, yd2Var);
                if (T3) {
                    i = 2131745501;
                } else {
                    i = 2131745521;
                }
                K.b(2131232128, wi6.M0(i, null), new op1(this, yd2Var, document, (byte) 3), false);
                K.p = new uu1(yd2Var, rectF, (byte) 0);
                K.c0();
            }
        }
    }

    @Override
    public final boolean G0(long j) {
        TLRPC.ChatFull N0;
        zv1 zv1Var = this.a;
        TLRPC.Chat chat = zv1Var.e;
        if (chat == null || bf2.V(chat)) {
            return false;
        }
        pk7 messagesController = zv1Var.getMessagesController();
        long j2 = zv1Var.e.id;
        if (j2 == j) {
            messagesController.getClass();
            return true;
        }
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j2));
        if (messagesController.getUserConfig().e() == j && M0 != null && M0.creator) {
            return true;
        }
        kp6 kp6Var = (kp6) messagesController.s1.f(j2);
        if (kp6Var == null && (N0 = messagesController.N0(j2)) != null && N0.participants != null) {
            for (int i = 0; i < N0.participants.participants.size(); i++) {
                TLRPC.ChatParticipant chatParticipant = N0.participants.participants.get(i);
                if (chatParticipant.user_id == j) {
                    return chatParticipant instanceof TLRPC.TL_chatParticipantCreator;
                }
            }
        }
        return ((TLRPC.ChannelParticipant) kp6Var.f(j)) instanceof TLRPC.TL_channelParticipantCreator;
    }

    @Override
    public final void G1(yd2 yd2Var, pr0 pr0Var) {
        TLRPC.Message message;
        int i;
        int i2;
        int i3;
        int M;
        fc7 messageObject = yd2Var.getMessageObject();
        if (messageObject != null && (message = messageObject.k) != null) {
            byte b = pr0Var.a;
            TL_stars.StarsAmount starsAmount = null;
            zv1 zv1Var = this.a;
            if (b == 1) {
                long n = qi3.n(message.from_id);
                y0 y0Var = new y0(this, message, (byte) 29);
                Pattern pattern = dk.a;
                Activity parentActivity = zv1Var.getParentActivity();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, parentActivity);
                String M0 = wi6.M0(2131743864, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = bm.W2(wi6.a0(null, null, 2131743863, pk7.u1(znc.t0).C1(n, false)));
                FrameLayout frameLayout = new FrameLayout(parentActivity);
                frameLayout.setClipChildren(false);
                EditText editText = new EditText(parentActivity);
                r1c.X(editText, p0c.A6, null);
                editText.setHint(wi6.M0(2131743862, null));
                r1c.D(editText, p0c.B6, null);
                editText.setTextSize(1, 16.0f);
                editText.setBackground(p0c.R(parentActivity));
                editText.setMaxLines(4);
                editText.setRawInputType(147457);
                editText.setImeOptions(6);
                editText.setFilters(new InputFilter[]{new uj(parentActivity)});
                if (wi6.a0) {
                    i3 = bm.M(24.0f);
                } else {
                    i3 = 0;
                }
                int M2 = bm.M(8.0f);
                if (wi6.a0) {
                    M = 0;
                } else {
                    M = bm.M(24.0f);
                }
                editText.setPadding(i3, M2, M, bm.M(8.0f));
                editText.setSelection(editText.getText().toString().length());
                alertDialog$Builder.n(frameLayout);
                alertDialog$Builder.j(wi6.M0(2131751560, null), new o(y0Var, editText, (byte) 4));
                alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                deVar.O = new rf(editText, (byte) 0);
                frameLayout.addView(editText, n6f.d(-1, -2.0f, 0, 23.0f, 0.0f, 23.0f, 21.0f));
                editText.requestFocus();
                bm.h3(new c1(editText, (byte) 13), 100L);
                zv1Var.showDialog(deVar);
                TextView textView = (TextView) deVar.d(-1);
                if (textView != null) {
                    r1c.X(textView, p0c.k7, null);
                }
            } else if (b == 2) {
                if (message.suggested_post != null) {
                    i = ((e) zv1Var).currentAccount;
                    boolean A = bf2.A(i, zv1Var.e, 24);
                    if (A) {
                        i2 = ((e) zv1Var).currentAccount;
                        bf2.A(i2, zv1Var.e, 5);
                    }
                    fh fhVar = new fh(this, message, A, messageObject, (byte) 6);
                    TLRPC.SuggestedPost suggestedPost = message.suggested_post;
                    if (suggestedPost != null) {
                        starsAmount = suggestedPost.price;
                    }
                    zv1Var.r5(fhVar, ik.m(starsAmount), !A);
                }
            } else if (b == 3) {
                zv1Var.X5(yd2Var, true, false, yd2Var.getLastTouchX(), yd2Var.getLastTouchY(), true, false, true);
            } else if (b == 4) {
                zv1Var.h2.k(messageObject.c2(), true);
            }
        }
    }

    @Override
    public final void H(yd2 yd2Var) {
        fc7 messageObject = yd2Var.getMessageObject();
        TLRPC.Message message = messageObject.k;
        message.summarizedOpen = !message.summarizedOpen;
        messageObject.s6(true);
        zv1 zv1Var = this.a;
        zv1Var.getMessagesStorage().c2(fc7.E0(messageObject.k), messageObject.k);
        zv1Var.getMessagesController().l4.h(messageObject, true, false);
        e(yd2Var, true, false, true);
    }

    @Override
    public final void J0(yd2 yd2Var, boolean z) {
        e(yd2Var, z, true, false);
    }

    @Override
    public final void J1() {
        k0c k0cVar;
        zv1 zv1Var = this.a;
        if (zv1Var.n1 != null && zv1Var.getParentActivity() != null) {
            Context context = zv1Var.n1.getContext();
            k0cVar = ((e) zv1Var).resourceProvider;
            uk5.V0(context, zv1Var, k0cVar, null);
        }
    }

    @Override
    public final boolean K1(bn bnVar) {
        TLRPC.InputStickerSet m1;
        int i;
        zv1 zv1Var = this.a;
        if (!zv1Var.getMessagesController().P3() && bnVar != null && !bnVar.standard) {
            long documentId = bnVar.getDocumentId();
            TLRPC.Document document = bnVar.document;
            if (document == null) {
                i = ((e) zv1Var).currentAccount;
                document = qm.e(i, documentId);
            }
            if (document != null && (m1 = fc7.m1(document)) != null) {
                uz6.e0(znc.t0).o0(m1, true);
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(m1);
                l14 l14Var = new l14(zv1Var, zv1Var.getParentActivity(), zv1Var.Ia, arrayList);
                d14 d14Var = l14Var.l1;
                d14Var.getClass();
                ImageReceiver imageReceiver = new ImageReceiver(d14Var);
                d14Var.r = imageReceiver;
                if (d14Var.d) {
                    imageReceiver.H();
                }
                d14Var.s = true;
                d14Var.w.f(true, 1.0f);
                d14Var.r.X(gu5.b(document), "140_140", gu5.c(uf4.y(document.thumbs, 90, false, null, false), document), "140_140", os3.d(document.thumbs, p0c.g6, 0.2f, true), 0L, null, null, 0);
                d14Var.r.k0(7);
                ImageReceiver imageReceiver2 = d14Var.r;
                imageReceiver2.v0 = true;
                imageReceiver2.u0 = true;
                imageReceiver2.L(1);
                ImageReceiver imageReceiver3 = d14Var.r;
                imageReceiver3.x0 = true;
                imageReceiver3.n0(d14Var);
                boolean V7 = zv1Var.V7();
                l14Var.g0 = V7;
                l14Var.h = V7;
                zv1Var.showDialog(l14Var);
                return true;
            }
        }
        return false;
    }

    @Override
    public final void L(defpackage.yd2 r22, int r23, float r24, float r25, boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jv1.L(yd2, int, float, float, boolean):void");
    }

    @Override
    public final void L0(defpackage.yd2 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jv1.L0(yd2):void");
    }

    @Override
    public final boolean N() {
        SparseArray[] sparseArrayArr = this.a.p6;
        if (sparseArrayArr[1].size() + sparseArrayArr[0].size() <= 0) {
            return false;
        }
        return true;
    }

    @Override
    public final void O(yd2 yd2Var, CharacterStyle characterStyle, boolean z) {
        s02 s02Var;
        String str;
        zv1 zv1Var = this.a;
        if (!z && (s02Var = zv1Var.d4) != null) {
            fc7 messageObject = yd2Var.getMessageObject();
            if (characterStyle instanceof flc) {
                str = "@";
            } else if ((characterStyle instanceof URLSpan) && !(characterStyle instanceof ls4)) {
                str = ((URLSpan) characterStyle).getURL();
            } else {
                str = null;
            }
            s02Var.b(messageObject, str);
        }
        zv1Var.l6(characterStyle, z, yd2Var.getMessageObject(), yd2Var);
    }

    @Override
    public final boolean P() {
        zv1 zv1Var = this.a;
        if (!moc.B(zv1Var.f) && !moc.D(zv1Var.f)) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean Q0(yd2 yd2Var, final TLRPC.TodoItem todoItem, final boolean z) {
        TLRPC.Peer peer;
        int i;
        TLRPC.Peer peer2;
        int i2;
        boolean v3 = fc7.v3(yd2Var.getMessageObject().k);
        zv1 zv1Var = this.a;
        if (v3) {
            TLRPC.Message message = yd2Var.getMessageObject().k;
            if (message != null) {
                peer2 = message.from_id;
            } else {
                peer2 = null;
            }
            long n = qi3.n(peer2);
            j41 b0 = j41.b0(zv1Var);
            i2 = ((e) zv1Var).currentAccount;
            b0.Q(2131624117, 36, bm.W2(wi6.a0(null, null, 2131743562, qi3.k(i2, n)))).k(true);
            return false;
        } else if (!yd2Var.getMessageObject().q()) {
            TLRPC.Message message2 = yd2Var.getMessageObject().k;
            if (message2 != null) {
                peer = message2.from_id;
            } else {
                peer = null;
            }
            long n2 = qi3.n(peer);
            j41 b02 = j41.b0(zv1Var);
            i = ((e) zv1Var).currentAccount;
            b02.Q(2131624117, 36, bm.W2(wi6.a0(null, null, 2131743563, qi3.k(i, n2)))).k(true);
            return false;
        } else if (!zv1Var.getUserConfig().p()) {
            j41.b0(zv1Var).Q(2131624215, 36, bm.R2(wi6.M0(2131743539, null), -1, 2, new su1(this, (byte) 9), null)).k(true);
            return false;
        } else {
            final long M = bf2.M(zv1Var.e, zv1Var.u8, true);
            final pia sendMessagesHelper = zv1Var.getSendMessagesHelper();
            final fc7 messageObject = yd2Var.getMessageObject();
            sendMessagesHelper.getClass();
            if (messageObject == null) {
                return true;
            }
            final int hash = Objects.hash(Long.valueOf(fc7.E0(messageObject.k)), Integer.valueOf(messageObject.i1()), Integer.valueOf(todoItem.id));
            sendMessagesHelper.I.put(Integer.valueOf(hash), Boolean.valueOf(z));
            TLMethod_messages_toggleTodoCompleted tLMethod_messages_toggleTodoCompleted = new TLMethod_messages_toggleTodoCompleted();
            tLMethod_messages_toggleTodoCompleted.msg_id = messageObject.i1();
            tLMethod_messages_toggleTodoCompleted.peer = sendMessagesHelper.getMessagesController().l1(fc7.E0(messageObject.k));
            if (z) {
                tLMethod_messages_toggleTodoCompleted.completed.add(Integer.valueOf(todoItem.id));
            } else {
                tLMethod_messages_toggleTodoCompleted.incompleted.add(Integer.valueOf(todoItem.id));
            }
            sendMessagesHelper.getConnectionsManager().sendRequest(tLMethod_messages_toggleTodoCompleted, new RequestDelegate() {
                @Override
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    pia piaVar = pia.this;
                    final boolean z2 = z;
                    if (tL_error == null) {
                        final en7 messagesStorage = piaVar.getMessagesStorage();
                        fc7 fc7Var = messageObject;
                        final long E0 = fc7.E0(fc7Var.k);
                        final int i1 = fc7Var.i1();
                        final int i3 = todoItem.id;
                        final long e = messagesStorage.getUserConfig().e();
                        final int currentTime = messagesStorage.getConnectionsManager().getCurrentTime();
                        wr3 wr3Var = messagesStorage.a;
                        final long j = M;
                        wr3Var.b(new Runnable() {
                            @Override
                            public final void run() {
                                throw new UnsupportedOperationException("Method not decompiled: defpackage.km7.run():void");
                            }
                        });
                        piaVar.getMessagesController().b4((TLRPC.Updates) tLObject, false);
                    }
                    bm.g3(new p94(piaVar, hash, z2, (byte) 3));
                }
            });
            return true;
        }
    }

    @Override
    public final void Q1(yd2 yd2Var, TLObject tLObject, boolean z) {
        tr5 tr5Var;
        int i;
        long j;
        int i2;
        tr5 tr5Var2;
        zv1 zv1Var = this.a;
        if (zv1Var.getParentActivity() != null && tLObject != null) {
            tr5Var = ((e) zv1Var).parentLayout;
            if (tr5Var != null) {
                tr5Var2 = ((e) zv1Var).parentLayout;
                if (((ActionBarLayout) tr5Var2).v()) {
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
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232597, 2, zv1Var.getResourceProvider(), zv1Var.getParentActivity());
                r1c.h(p0c.A8, zv1Var.getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
                c8 c8Var = new c8(zv1Var.getParentActivity(), false, false);
                c8Var.k(wi6.M0(2131747404, null), 2131232102, null);
                c8Var.setMinimumWidth(160);
                c8Var.setOnClickListener(new u81(this, (byte) 10));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                c8 c8Var2 = new c8(zv1Var.getParentActivity(), false, false);
                c8Var2.k(wi6.M0(2131746254, null), 2131232058, null);
                c8Var2.setMinimumWidth(160);
                c8Var2.setOnClickListener(new c0(this, (TLRPC.Chat) tLObject, yd2Var, (byte) 19));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var2);
                zv1 zv1Var2 = new zv1(bundle);
                zv1Var2.na = true;
                zv1Var.presentFragmentAsPreviewWithMenu(zv1Var2, actionBarPopupWindow$ActionBarPopupWindowLayout);
                zv1Var.o5();
                return;
            }
            if (z2) {
                chat = (TLRPC.Chat) tLObject;
            }
            if (bf2.V(chat)) {
                TLRPC.Chat chat2 = (TLRPC.Chat) tLObject;
                i = ((e) zv1Var).currentAccount;
                long j2 = -chat2.id;
                if (chat2.min) {
                    j = 0;
                } else {
                    j = chat2.access_hash;
                }
                i2 = ((e) zv1Var).currentAccount;
                ee4 ee4Var = new ee4(j2, j, 0, "open_channel", null, "channel_rec", null, be4.g(i2), Utilities.b.nextLong());
                String i3 = be4.i(i);
                if (i3 != null) {
                    be4.e.postRunnable(new ud4(i3, ee4Var, (byte) 0));
                }
            }
            zv1Var.presentFragment(new zv1(bundle));
        }
    }

    @Override
    public final void R0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        String str;
        zv1 zv1Var = this.a;
        if (!zv1Var.Z7()) {
            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) rtb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
            if (zv1Var.getParentActivity() != null) {
                if (zv1Var.e1.getVisibility() != 0 || tL_inlineButtonTypeUrl != null || rtb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || rtb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || rtb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || rtb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || rtb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || rtb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class) || rtb.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPeer.class) || rtb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class)) {
                    ps1 ps1Var = zv1Var.b0;
                    fc7 messageObject = yd2Var.getMessageObject();
                    fc7 messageObject2 = yd2Var.getMessageObject();
                    er1 er1Var = null;
                    if (tL_inlineButtonTypeUrl != null) {
                        str = tL_inlineButtonTypeUrl.url;
                    } else {
                        str = null;
                    }
                    r11 r11Var = zv1Var.Ec;
                    if (r11Var != null) {
                        r11Var.a(true);
                        zv1Var.Ec = null;
                    }
                    if (str != null && yd2Var.getMessageObject() != null) {
                        er1Var = new er1(zv1Var, yd2Var.getMessageObject().i1(), str, yd2Var, (byte) 1);
                        zv1Var.Ec = er1Var;
                    } else {
                        zv1Var.Ec = null;
                    }
                    ps1Var.v0(keyboardButtonProto, messageObject, messageObject2, er1Var);
                }
            }
        }
    }

    @Override
    public final void S1(yd2 yd2Var) {
        TLRPC.Chat chat;
        TLRPC.ChatParticipant chatParticipant;
        TLRPC.ChatFull N0;
        TLRPC.User currentUser = yd2Var.getCurrentUser();
        zv1 zv1Var = this.a;
        if (bm.G1(zv1Var.getParentActivity()) && (chat = zv1Var.e) != null && currentUser != null && !bf2.V(chat)) {
            pk7 messagesController = zv1Var.getMessagesController();
            long j = zv1Var.e.id;
            long j2 = currentUser.id;
            kp6 kp6Var = (kp6) messagesController.s1.f(j);
            if (kp6Var == null && (N0 = messagesController.N0(j)) != null && N0.participants != null) {
                for (int i = 0; i < N0.participants.participants.size(); i++) {
                    chatParticipant = N0.participants.participants.get(i);
                    if (chatParticipant.user_id == j2) {
                        break;
                    }
                }
            }
            chatParticipant = (TLObject) kp6Var.f(j2);
            d(yd2Var, chatParticipant);
        }
    }

    @Override
    public final int U() {
        return this.a.h4;
    }

    @Override
    public final void U0(yd2 yd2Var) {
        int i;
        int i2;
        bs1 bs1Var;
        fc7 primaryMessageObject = yd2Var.getPrimaryMessageObject();
        if (primaryMessageObject != null) {
            primaryMessageObject.j3 = !primaryMessageObject.j3;
            primaryMessageObject.M1 = true;
            zv1 zv1Var = this.a;
            yr1 yr1Var = zv1Var.B0;
            if (yr1Var != null && (bs1Var = zv1Var.D0) != null && bs1Var.y < 0) {
                for (int childCount = yr1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                    View childAt = zv1Var.B0.getChildAt(childCount);
                    zv1Var.B0.getClass();
                    i = RecyclerView.U(childAt);
                    if (i >= 0 && hae.d(childAt)) {
                        i2 = zv1Var.g7(childAt);
                        break;
                    }
                }
            }
            i = -1;
            i2 = 0;
            zv1Var.ed(primaryMessageObject, false);
            in5 in5Var = zv1Var.Q1;
            if (in5Var != null) {
                in5Var.f(true);
            }
            if (i >= 0 && yd2Var.getCurrentMessagesGroup() == null) {
                zv1Var.D0.g1(i, i2);
            }
        }
    }

    @Override
    public final void U1(yd2 yd2Var) {
        fc7 messageObject = yd2Var.getMessageObject();
        zv1 zv1Var = this.a;
        zv1Var.w5 = messageObject;
        zv1Var.A7();
    }

    @Override
    public final void V(yd2 yd2Var) {
        fc7 primaryMessageObject = yd2Var.getPrimaryMessageObject();
        if (primaryMessageObject == null) {
            return;
        }
        this.a.ed(primaryMessageObject, false);
    }

    @Override
    public final void V0(yd2 yd2Var, float f, float f2) {
        this.a.X5(yd2Var, true, false, f, f2, false, false, false);
    }

    @Override
    public final qo8 V1() {
        return this.a.ab;
    }

    @Override
    public final int W(yd2 yd2Var) {
        kr8 kr8Var;
        zv1 zv1Var = this.a;
        if (zv1Var.Hd.f && (kr8Var = zv1Var.Qd) != null && kr8Var.n == yd2Var && kr8Var.a.getWidth() > 0) {
            return zv1Var.Qd.a.getHeight();
        }
        return 0;
    }

    @Override
    public final void W1(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new tm2(str2, str, false), 0, spannableString.length(), 33);
        bm.g(spannableString);
        j41.b0(this.a).i(wi6.M0(2131751978, null)).j();
    }

    @Override
    public final void X(yd2 yd2Var) {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        zv1 zv1Var = this.a;
        if (zv1Var.getParentActivity() != null) {
            if (zv1Var.Ba == null) {
                jc9 jc9Var = new jc9(zv1Var.getParentActivity());
                zv1Var.Ba = jc9Var;
                zv1Var.n1.addView(jc9Var, n6f.e(-1, -1, 48));
            }
            jc9 jc9Var2 = zv1Var.Ba;
            HashMap hashMap = jc9Var2.a;
            ArrayList arrayList = jc9Var2.c;
            arrayList.clear();
            int i = jc9Var2.d;
            znc h = znc.h(i);
            long j = h.n;
            arrayList.add(Long.valueOf(j));
            if (h.W) {
                ArrayList arrayList2 = uz6.e0(i).j1;
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) obj;
                    long j2 = tL_topPeer.peer.user_id;
                    if (j2 != 0 && pk7.u1(i).Z1(Long.valueOf(tL_topPeer.peer.user_id)) != null) {
                        arrayList.add(Long.valueOf(j2));
                    }
                }
            }
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = pk7.u1(i).y;
            for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList4.get(i3);
                if (dialog instanceof TLRPC.TL_dialog) {
                    long j3 = dialog.id;
                    if (j3 != j && !qi3.B(j3)) {
                        if (qi3.D(dialog.id)) {
                            TLRPC.User Z1 = pk7.u1(i).Z1(Long.valueOf(dialog.id));
                            if (Z1 != null && !moc.v(Z1) && !moc.z(Z1) && !moc.C(Z1.id)) {
                                int i4 = dialog.folder_id;
                                long j4 = dialog.id;
                                if (i4 == 1) {
                                    arrayList3.add(Long.valueOf(j4));
                                } else {
                                    arrayList.add(Long.valueOf(j4));
                                }
                            }
                        } else {
                            TLRPC.Chat M0 = pk7.u1(i).M0(Long.valueOf(-dialog.id));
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
            String b = jc9.b(yd2Var);
            if (b != null) {
                HashSet hashSet = new HashSet();
                ArrayList arrayList5 = new ArrayList();
                int size2 = arrayList.size();
                int i6 = 0;
                while (i6 < size2) {
                    Object obj2 = arrayList.get(i6);
                    i6++;
                    Long l = (Long) obj2;
                    if (hashSet.add(l) && qi3.D(l.longValue())) {
                        arrayList5.add(l);
                    }
                }
                ic9 ic9Var = new ic9(jc9Var2, yd2Var, arrayList5, new d09(jc9Var2, b, (byte) 29));
                ic9Var.setBounds(0, 0, jc9Var2.getMeasuredWidth(), jc9Var2.getMeasuredHeight());
                ic9Var.setCallback(jc9Var2);
                if (!hashMap.containsKey(b)) {
                    hashMap.put(b, ic9Var);
                }
            }
        }
    }

    @Override
    public final String X0(yd2 yd2Var) {
        zv1 zv1Var;
        int i;
        if (yd2Var.getMessageObject() != null && (i = (zv1Var = this.a).Ac) != 0 && i == yd2Var.getMessageObject().i1() && zv1Var.Bc == 3) {
            return zv1Var.Dc;
        }
        return null;
    }

    @Override
    public final boolean X1(long r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jv1.X1(long):boolean");
    }

    @Override
    public final jw1 Y() {
        return this.a.Uc;
    }

    @Override
    public final void Y0(yd2 yd2Var) {
        float f;
        if (yd2Var.getMessageObject().I3()) {
            a1();
            return;
        }
        zv1 zv1Var = this.a;
        if (!zv1Var.B3 && zv1Var.B0 != null && zv1Var.getParentActivity() != null && zv1Var.fragmentView != null) {
            if (zv1Var.K2 == null) {
                int indexOfChild = zv1Var.n1.indexOfChild(zv1Var.V);
                if (indexOfChild != -1) {
                    in5 w4 = zv1Var.w4(250.0f, 3, indexOfChild + 1, false);
                    zv1Var.K2 = w4;
                    w4.u(wi6.M0(2131749001, null));
                } else {
                    return;
                }
            }
            fc7 messageObject = yd2Var.getMessageObject();
            if (messageObject != null) {
                TLRPC.User currentUser = yd2Var.getCurrentUser();
                if (currentUser != null && currentUser.id == 0) {
                    f = (yd2Var.getMeasuredHeight() - Math.max(0, yd2Var.getBottom() - ((View) yd2Var.getParent()).getMeasuredHeight())) - bm.M(50.0f);
                } else {
                    float M = bm.M(22.0f);
                    if (!messageObject.Y3() && yd2Var.B9 && yd2Var.m9 != null) {
                        f = bm.M(20.0f) + M;
                    } else {
                        f = M;
                    }
                }
                if (zv1Var.u7(yd2Var, f) > bm.M(80.0f)) {
                    zv1Var.K2.y(zv1Var.t7(yd2Var, yd2Var.getForwardNameCenterX()), zv1Var.u7(yd2Var, f) - bm.M(4.0f), true);
                }
            }
        }
    }

    @Override
    public final void Z(fc7 fc7Var) {
        this.a.s.put(fc7Var, Boolean.TRUE);
    }

    @Override
    public final boolean Z0(yd2 yd2Var, TL_iv.PageBlock pageBlock) {
        fc7 messageObject;
        TLRPC.Message message;
        TL_iv.RichMessage richMessage;
        if (yd2Var != null && pageBlock != null) {
            zv1 zv1Var = this.a;
            if (zv1Var.getParentActivity() != null && (messageObject = yd2Var.getMessageObject()) != null && (message = messageObject.k) != null && messageObject.z2 != null && (richMessage = message.rich_message) != null) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = messageObject.z2.g;
                for (int i = 0; i < arrayList2.size(); i++) {
                    wu9 wu9Var = (wu9) arrayList2.get(i);
                    if (wu9Var instanceof jv9) {
                        arrayList.add(((jv9) wu9Var).t0);
                    } else if (wu9Var instanceof vv9) {
                        arrayList.add(((vv9) wu9Var).t0);
                    } else if (wu9Var instanceof bv9) {
                        ArrayList arrayList3 = ((bv9) wu9Var).a0;
                        int size = arrayList3.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList3.get(i2);
                            i2++;
                            arrayList.add(((qu9) obj).b);
                        }
                    } else if (wu9Var instanceof nv9) {
                        ArrayList arrayList4 = ((nv9) wu9Var).a0;
                        int size2 = arrayList4.size();
                        int i3 = 0;
                        while (i3 < size2) {
                            Object obj2 = arrayList4.get(i3);
                            i3++;
                            arrayList.add(((qu9) obj2).b);
                        }
                    }
                }
                int indexOf = arrayList.indexOf(pageBlock);
                if (indexOf >= 0) {
                    PhotoViewer s0 = PhotoViewer.s0();
                    s0.U1(null, zv1Var, null);
                    return s0.n1(null, null, null, null, null, null, null, indexOf, new qu1(zv1Var, arrayList), null, 0L, 0L, 0L, true, new pu1(richMessage, arrayList, messageObject), null);
                }
            }
        }
        return false;
    }

    public final void a(TLRPC.Chat chat) {
        SpannableStringBuilder spannableStringBuilder;
        zv1 zv1Var = this.a;
        ps1 ps1Var = zv1Var.b0;
        if (ps1Var != null) {
            CharSequence fieldText = ps1Var.getFieldText();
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
                zv1Var.b0.setFieldText(spannableStringBuilder);
                bm.h3(new su1(this, (byte) 6), 200L);
            }
        }
    }

    @Override
    public final void a0(yd2 yd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
        fr1 fr1Var;
        int i;
        cm7 cm7Var;
        fc7 messageObject = yd2Var.getMessageObject();
        if (messageExtendedMedia instanceof TLRPC.TL_messageExtendedMediaPreview) {
            zv1 zv1Var = this.a;
            r11 r11Var = zv1Var.Ec;
            if (r11Var != null) {
                r11Var.a(true);
                zv1Var.Ec = null;
            }
            if (yd2Var.getMessageObject() == null) {
                zv1Var.Ec = null;
                fr1Var = null;
            } else {
                fr1Var = new fr1(zv1Var, yd2Var.getMessageObject().i1(), yd2Var, (byte) 1);
                zv1Var.Ec = fr1Var;
            }
            i = ((e) this.a).currentAccount;
            a9b v = a9b.v(i, false);
            Objects.requireNonNull(fr1Var);
            ep1 ep1Var = new ep1(fr1Var, (byte) 10);
            Context context = LaunchActivity.L1;
            if (context == null) {
                context = a.b;
            }
            k0c F = a9b.F();
            if (messageObject != null && context != null) {
                long E0 = fc7.E0(messageObject.k);
                int i1 = messageObject.i1();
                TLRPC.TL_inputInvoiceMessage tL_inputInvoiceMessage = new TLRPC.TL_inputInvoiceMessage();
                tL_inputInvoiceMessage.peer = pk7.u1(v.a).l1(E0);
                tL_inputInvoiceMessage.msg_id = i1;
                TLMethod_payments_getPaymentForm tLMethod_payments_getPaymentForm = new TLMethod_payments_getPaymentForm();
                JSONObject u = by0.u(F, false);
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                    tLMethod_payments_getPaymentForm.theme_params = tL_dataJSON;
                    tL_dataJSON.data = u.toString();
                }
                tLMethod_payments_getPaymentForm.invoice = tL_inputInvoiceMessage;
                cm7Var = new cm7(v, ConnectionsManager.getInstance(v.a).sendRequest(tLMethod_payments_getPaymentForm, new fv0(v, messageObject, tL_inputInvoiceMessage, ep1Var, (byte) 24)), (byte) 24);
            } else {
                cm7Var = null;
            }
            if (cm7Var != null) {
                fr1Var.b = cm7Var;
                fr1Var.d();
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
                    TLRPC.TL_message N5 = zv1.N5(message);
                    if (!TextUtils.isEmpty(tL_messageExtendedMedia.attachPath)) {
                        N5.attachPath = tL_messageExtendedMedia.attachPath;
                    } else if (tL_messageMediaPaidMedia.extended_media.size() == 1) {
                        N5.attachPath = message.attachPath;
                    }
                    N5.media = tL_messageExtendedMedia.media;
                    N5.noforwards = true;
                    arrayList.add(new fc7(messageObject.K1, N5, false, true));
                }
            }
            if (i2 > -1 && !arrayList.isEmpty()) {
                PhotoViewer s0 = PhotoViewer.s0();
                zv1 zv1Var2 = this.a;
                s0.U1(null, zv1Var2, zv1Var2.Ia);
                PhotoViewer.s0().o1(arrayList, i2, this.a.a(), 0L, 0L, this.a.lb);
            }
        }
    }

    @Override
    public final void a1() {
        zv1 zv1Var = this.a;
        zv1Var.h6();
        UndoView undoView = zv1Var.O3;
        if (undoView == null) {
            return;
        }
        undoView.j(47, zv1Var.m6, null);
    }

    @Override
    public final void a2(yd2 yd2Var) {
        fc7 messageObject = yd2Var.getMessageObject();
        if (messageObject != null && messageObject.D == 27) {
            messageObject.k6();
            messageObject.M1 = true;
            yd2Var.K1();
            yd2Var.requestLayout();
            this.a.E0.M(messageObject, false, false);
        }
    }

    @Override
    public final boolean b() {
        org.telegram.ui.ActionBar.a aVar;
        org.telegram.ui.ActionBar.a aVar2;
        boolean z;
        zv1 zv1Var = this.a;
        aVar = ((e) zv1Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) zv1Var).actionBar;
            if (!aVar2.C() && !zv1Var.a8()) {
                z = ((e) zv1Var).inPreviewMode;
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
    public final void b0(yd2 yd2Var, n68 n68Var) {
        TLRPC.Message message;
        if (yd2Var == null) {
            n68Var.run();
            return;
        }
        fc7 messageObject = yd2Var.getMessageObject();
        if (messageObject != null && ((!messageObject.x4() || messageObject.i3()) && (message = messageObject.k) != null && message.rich_message != null)) {
            e eVar = this.a;
            eVar.getSendMessagesHelper().u(messageObject, messageObject.k.rich_message, null, eVar, true);
            return;
        }
        n68Var.run();
    }

    @Override
    public final void b1(yd2 yd2Var) {
        zv1 zv1Var = this.a;
        if (!zv1Var.getMessagesController().j5()) {
            de deVar = new de(3, null, zv1Var.getParentActivity());
            deVar.r(200L);
            zv1Var.getMessagesController().R0(new rd(this, deVar, yd2Var, (byte) 11));
            return;
        }
        if (yd2Var.getMessageObject() != null) {
            yd2Var.getMessageObject().u2 = Boolean.FALSE;
        }
        yd2Var.Z3();
    }

    public final void c(TLRPC.User user) {
        SpannableStringBuilder spannableStringBuilder;
        zv1 zv1Var = this.a;
        ps1 ps1Var = zv1Var.b0;
        if (ps1Var != null) {
            CharSequence fieldText = ps1Var.getFieldText();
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
            String p = moc.p(user);
            if (p != null) {
                spannableStringBuilder.append((CharSequence) "@").append((CharSequence) p).append((CharSequence) " ");
            } else {
                SpannableString spannableString = new SpannableString(ho4.o(moc.k(user, false), " "));
                spannableString.setSpan(new flc(String.valueOf(user.id), 3, null), 0, spannableString.length(), 33);
                spannableStringBuilder.append((CharSequence) spannableString);
            }
            zv1Var.b0.setFieldText(spannableStringBuilder);
            bm.h3(new su1(this, (byte) 7), 200L);
        }
    }

    @Override
    public final void c0(yd2 yd2Var, TLRPC.User user, float f, float f2) {
        org.telegram.ui.ActionBar.a aVar;
        zv1 zv1Var = this.a;
        aVar = ((e) zv1Var).actionBar;
        boolean z = true;
        if (!aVar.C() && !zv1Var.a8()) {
            if (yd2Var != null && yd2Var.getMessageObject() != null && yd2Var.getMessageObject().A4()) {
                A1(yd2Var, 10);
                return;
            }
            if (!bf2.c0(zv1Var.e) && !zv1Var.i8()) {
                z = false;
            }
            l(user, z);
            return;
        }
        zv1Var.Qa(yd2Var, f, f2, true);
    }

    @Override
    public final void c1(yd2 yd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        this.a.n6(yd2Var, reactionCount, z, f, f2);
    }

    public final void d(yd2 yd2Var, TLObject tLObject) {
        TLRPC.Chat chat;
        boolean z;
        String str;
        boolean z2;
        String str2;
        boolean z3;
        int i;
        k0c k0cVar;
        TLRPC.User currentUser = yd2Var.getCurrentUser();
        zv1 zv1Var = this.a;
        zv1Var.getUserConfig().f();
        if (bm.G1(zv1Var.getParentActivity()) && (chat = zv1Var.e) != null && currentUser != null && !bf2.V(chat)) {
            boolean z4 = true;
            boolean z5 = false;
            if (tLObject instanceof TLRPC.ChannelParticipant) {
                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) tLObject;
                if (channelParticipant instanceof TLRPC.TL_channelParticipantCreator) {
                    z = false;
                    z5 = true;
                } else if (channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) {
                    if (channelParticipant.promoted_by == zv1Var.getUserConfig().e()) {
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
                    if (channelParticipant2.promoted_by == zv1Var.getUserConfig().e()) {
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
                Activity parentActivity = zv1Var.getParentActivity();
                i = ((e) zv1Var).currentAccount;
                k0cVar = ((e) zv1Var).resourceProvider;
                gwb.b(parentActivity, i, -zv1Var.e.id, currentUser, str2, z6, z7, z3, k0cVar);
            } else if (tLObject instanceof TLRPC.ChatParticipant) {
                if (tLObject instanceof TLRPC.TL_chatParticipantCreator) {
                    z = false;
                    z5 = true;
                } else if (tLObject instanceof TLRPC.TL_chatParticipantAdmin) {
                    if (((TLRPC.TL_chatParticipantAdmin) tLObject).inviter_id == zv1Var.getUserConfig().e()) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                    z4 = false;
                }
                str = ((TLRPC.ChatParticipant) tLObject).rank;
            } else if (bf2.T(zv1Var.e)) {
                TLMethod_channels_getParticipant tLMethod_channels_getParticipant = new TLMethod_channels_getParticipant();
                zv1Var.getMessagesController();
                tLMethod_channels_getParticipant.channel = pk7.i1(zv1Var.e);
                tLMethod_channels_getParticipant.participant = zv1Var.getMessagesController().l1(currentUser.id);
                zv1Var.getConnectionsManager().sendRequestTyped(tLMethod_channels_getParticipant, new tc((byte) 0), new xg2(this, yd2Var, (byte) 6));
                return;
            } else {
                return;
            }
            z3 = z;
            str2 = str;
            boolean z62 = z4;
            boolean z72 = z5;
            Activity parentActivity2 = zv1Var.getParentActivity();
            i = ((e) zv1Var).currentAccount;
            k0cVar = ((e) zv1Var).resourceProvider;
            gwb.b(parentActivity2, i, -zv1Var.e.id, currentUser, str2, z62, z72, z3, k0cVar);
        }
    }

    @Override
    public final void d0(int i) {
        CharSequence R2;
        int i2;
        SpannableStringBuilder W2;
        int i3;
        zv1 zv1Var = this.a;
        try {
            if (i == 0) {
                zv1Var.s5();
                lt1 lt1Var = zv1Var.P3;
                if (lt1Var != null) {
                    lt1Var.l(0L, 84, null, new su1(this, (byte) 1));
                    zv1Var.P3.performHapticFeedback(3, 2);
                }
            } else if (i == 1) {
                String x = wi6.x(zv1Var.getMessagesController().K3, true);
                if (zv1Var.getMessagesController().K3 > 0) {
                    i3 = ((e) zv1Var).currentAccount;
                    W2 = bm.W2(wi6.G(tfc.i(i3), "TranscriptionTrialLeftUntil", x));
                } else {
                    i2 = ((e) zv1Var).currentAccount;
                    W2 = bm.W2(wi6.G(tfc.i(i2), "TranscriptionTrialLeft", new Object[0]));
                }
                j41.b0(zv1Var).G(2131624299, 6, W2).k(true);
                zv1Var.fragmentView.performHapticFeedback(3, 2);
            } else if (i == 2 || i == 3) {
                String x2 = wi6.x(zv1Var.getMessagesController().K3, true);
                j41 b0 = j41.b0(zv1Var);
                SpannableStringBuilder append = new SpannableStringBuilder().append((CharSequence) bm.W2(wi6.G(zv1Var.getMessagesController().J3, "TranscriptionTrialEnd", new Object[0]))).append((CharSequence) " ");
                if (i == 2) {
                    R2 = bm.R2(wi6.M0(2131743445, null), -1, 0, new su1(this, (byte) 2), null);
                } else if (zv1Var.getMessagesController().K3 <= 0) {
                    R2 = "";
                } else {
                    R2 = bm.R2(wi6.a0(null, null, 2131743444, x2), -1, 0, new su1(this, (byte) 3), null);
                }
                SpannableStringBuilder append2 = append.append(R2);
                b0.getClass();
                i31 i31Var = new i31(b0.X(), b0.c);
                i31Var.g(2131624299, 36, 36, new String[0]);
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
                i31Var.b.setText(append2);
                i31Var.b.setSingleLine(false);
                i31Var.b.setMaxLines(6);
                b0.b(i31Var, 7000).k(true);
                cy0.APP_ERROR.a();
            }
        } catch (Exception unused) {
        }
    }

    public final void e(yd2 yd2Var, boolean z, boolean z2, boolean z3) {
        fc7 primaryMessageObject;
        int i;
        int i2;
        bs1 bs1Var;
        if (yd2Var == null || (primaryMessageObject = yd2Var.getPrimaryMessageObject()) == null) {
            return;
        }
        primaryMessageObject.M1 = true;
        zv1 zv1Var = this.a;
        yr1 yr1Var = zv1Var.B0;
        if (yr1Var != null && (bs1Var = zv1Var.D0) != null && bs1Var.y < 0) {
            for (int childCount = yr1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = zv1Var.B0.getChildAt(childCount);
                zv1Var.B0.getClass();
                i = RecyclerView.U(childAt);
                if (i >= 0 && hae.d(childAt)) {
                    i2 = zv1Var.g7(childAt);
                    break;
                }
            }
        }
        i = -1;
        i2 = 0;
        if (z && i >= 0 && yd2Var.getCurrentMessagesGroup() == null) {
            bs1 bs1Var2 = zv1Var.D0;
            if (z3) {
                zv1Var.B0.getClass();
                bs1Var2.h1(RecyclerView.U(yd2Var), yd2Var.getTop() - ((int) zv1Var.T9), false);
            } else {
                bs1Var2.g1(i, i2);
            }
        }
        zv1Var.d1 = z2;
        zv1Var.ed(primaryMessageObject, false);
        zv1Var.d1 = false;
    }

    @Override
    public final boolean e0() {
        if (this.a.h4 == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void e1(yd2 yd2Var) {
        fc7 fc7Var;
        long j;
        int i;
        ArrayList arrayList;
        bh2 bh2Var;
        ac7 ac7Var;
        int i2;
        zv1 zv1Var = this.a;
        jc9 jc9Var = zv1Var.Ba;
        if (jc9Var != null) {
            HashMap hashMap = jc9Var.a;
            ic9 ic9Var = (ic9) hashMap.get(jc9.b(yd2Var));
            b41 b41Var = null;
            if (ic9Var != null) {
                fc7Var = ic9Var.F;
            } else {
                fc7Var = null;
            }
            ic9 ic9Var2 = (ic9) zv1Var.Ba.a.get(jc9.b(yd2Var));
            if (ic9Var2 != null && (i2 = ic9Var2.S) != -1) {
                j = ic9Var2.x[i2].d;
            } else {
                j = 0;
            }
            if (fc7Var != null && j != 0) {
                Activity parentActivity = zv1Var.getParentActivity();
                i = ((e) zv1Var).currentAccount;
                boolean z = false;
                if (!dk.h(parentActivity, i, j, false)) {
                    if (fc7Var.g1() != 0 && (ac7Var = (ac7) zv1Var.Q6.f(fc7Var.g1())) != null) {
                        arrayList = ac7Var.d;
                    } else {
                        arrayList = null;
                    }
                    if (arrayList == null) {
                        arrayList = ho4.t(fc7Var);
                    }
                    if (j == znc.h(znc.t0).n) {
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
                    b41Var = j41.v(zv1Var.getParentActivity(), zv1Var, null, 1, j2, 1, zv1Var.getThemedColor(p0c.oj), zv1Var.getThemedColor(p0c.qj), 5000, false, bh2Var);
                    b41Var.k = true;
                    b41Var.k(b41Var.e instanceof m31);
                }
            }
            ic9 ic9Var3 = (ic9) hashMap.get(jc9.b(yd2Var));
            if (ic9Var3 != null) {
                if (b41Var == null) {
                    ic9Var3.S = -1;
                    ic9Var3.d();
                    return;
                }
                f31 f31Var = b41Var.e;
                if (!(f31Var instanceof i31)) {
                    ic9Var3.d();
                    return;
                }
                i31 i31Var = (i31) f31Var;
                ic9Var3.X = i31Var;
                i31Var.a.setVisibility(4);
                ViewTreeObserver viewTreeObserver = ic9Var3.X.getViewTreeObserver();
                viewTreeObserver.addOnPreDrawListener(new z(ic9Var3, viewTreeObserver, (byte) 4));
            }
        }
    }

    @Override
    public final boolean e2(fc7 fc7Var) {
        return !this.a.s.containsKey(fc7Var);
    }

    public final boolean f() {
        zv1 zv1Var = this.a;
        if (!moc.D(zv1Var.f)) {
            TLRPC.Chat chat = zv1Var.e;
            if (chat != null) {
                if (bf2.T(chat) && !zv1Var.e.megagroup) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    @Override
    public final CharacterStyle f0(yd2 yd2Var) {
        zv1 zv1Var;
        int i;
        if (yd2Var.getMessageObject() != null && (i = (zv1Var = this.a).Ac) != 0 && i == yd2Var.getMessageObject().i1() && zv1Var.Bc == 1) {
            return zv1Var.Cc;
        }
        return null;
    }

    @Override
    public final void f2(yd2 yd2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
        org.telegram.ui.ActionBar.a aVar;
        fc7 messageObject;
        if (chat == null) {
            return;
        }
        zv1 zv1Var = this.a;
        aVar = ((e) zv1Var).actionBar;
        if (!aVar.C() && !zv1Var.a8()) {
            if (!z && chat.signature_profiles && (messageObject = yd2Var.getMessageObject()) != null && fc7.E0(messageObject.k) != 1271266957) {
                zv1Var.Da(qi3.n(messageObject.k.from_id));
                return;
            } else {
                g(yd2Var, chat, i, z);
                return;
            }
        }
        zv1Var.Qa(yd2Var, f, f2, true);
    }

    public final void g(defpackage.yd2 r29, org.telegram.tgnet.TLRPC.Chat r30, int r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jv1.g(yd2, org.telegram.tgnet.TLRPC$Chat, int, boolean):void");
    }

    @Override
    public final void g1(defpackage.yd2 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jv1.g1(yd2):void");
    }

    @Override
    public final void g2(yd2 yd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        zv1 zv1Var = this.a;
        zv1Var.getSendMessagesHelper().m0(true, yd2Var.getMessageObject(), keyboardInlineButton, null, null, zv1Var);
    }

    public final void h(yd2 yd2Var, TLRPC.User user) {
        if (user != null) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", user.id);
            e eVar = this.a;
            if (eVar.getMessagesController().C(bundle, eVar, yd2Var.getMessageObject(), null)) {
                eVar.presentFragment(new zv1(bundle));
            }
        }
    }

    @Override
    public final boolean h0() {
        boolean z;
        zv1 zv1Var = this.a;
        if (!zv1Var.a8()) {
            z = ((e) zv1Var).inPreviewMode;
            if (!z) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean h2(yd2 yd2Var, final TLRPC.User user) {
        ?? r2;
        ?? r4;
        char c;
        int i;
        hd0 b;
        int i2;
        ts1 ts1Var;
        ss1 ss1Var;
        if (!f()) {
            return false;
        }
        zv1 zv1Var = this.a;
        if (zv1Var.e != null && (((ts1Var = zv1Var.e1) == null || ts1Var.getVisibility() != 0) && ((ss1Var = zv1Var.U) == null || ss1Var.getVisibility() != 0))) {
            r2 = 1;
        } else {
            r2 = 0;
        }
        TLRPC.Chat chat = zv1Var.e;
        if (chat != null && ((zv1Var.t4 == 0 || zv1Var.y4) && (!bf2.T(chat) || zv1Var.e.megagroup))) {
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
        TLRPC.UserFull a2 = zv1Var.getMessagesController().a2(user.id);
        if (a2 == null) {
            i = ((e) zv1Var).classGuid;
            b = hd0.b(user, i, nd0VarArr);
        } else {
            b = hd0.c(user, a2, nd0VarArr);
            if (!sl4.i(b)) {
                i2 = ((e) zv1Var).classGuid;
                b = hd0.b(user, i2, nd0VarArr);
            }
        }
        if (sl4.i(b)) {
            sl4.t().I((ViewGroup) zv1Var.fragmentView, zv1Var.Ia, b, new cf(this, yd2Var, user, (byte) 15));
            return true;
        }
        g16 K = g16.K(zv1Var, yd2Var);
        K.b(2131232280, wi6.M0(2131747379, null), new Runnable(this) {
            public final jv1 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b2 = r3;
                TLRPC.User user2 = user;
                jv1 jv1Var = this.b;
                switch (b2) {
                    case 0:
                        jv1Var.l(user2, false);
                        return;
                    case 1:
                        jv1Var.c(user2);
                        return;
                    default:
                        jv1Var.a.Ba(user2);
                        return;
                }
            }
        }, false);
        K.b(2131232127, wi6.M0(2131745185, null), new op1(this, yd2Var, user, (byte) 4), false);
        K.l(2131232236, wi6.M0(2131748278, null), new Runnable(this) {
            public final jv1 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b2 = r3;
                TLRPC.User user2 = user;
                jv1 jv1Var = this.b;
                switch (b2) {
                    case 0:
                        jv1Var.l(user2, false);
                        return;
                    case 1:
                        jv1Var.c(user2);
                        return;
                    default:
                        jv1Var.a.Ba(user2);
                        return;
                }
            }
        }, r2);
        K.l(2131232368, wi6.M0(2131753744, null), new Runnable(this) {
            public final jv1 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b2 = r3;
                TLRPC.User user2 = user;
                jv1 jv1Var = this.b;
                switch (b2) {
                    case 0:
                        jv1Var.l(user2, false);
                        return;
                    case 1:
                        jv1Var.c(user2);
                        return;
                    default:
                        jv1Var.a.Ba(user2);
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
    public final boolean i() {
        return false;
    }

    @Override
    public final void i0(fc7 fc7Var) {
        if (fc7.V4(fc7Var.k)) {
            this.a.Db(fc7Var, true);
        }
    }

    public final void j(TLRPC.Chat chat) {
        if (chat != null) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", chat.id);
            bundle.putBoolean("expandPhoto", false);
            this.a.presentFragment(new ProfileActivity(bundle, null));
        }
    }

    @Override
    public final void j1(yd2 yd2Var, ArrayList arrayList, int i, int i2, int i3) {
        fc7 messageObject = yd2Var.getMessageObject();
        if (messageObject != null) {
            int a = at8.a(messageObject);
            boolean a2 = q7e.a(a, 7);
            zv1 zv1Var = this.a;
            if (a2) {
                j41.b0(zv1Var).Q(2131624007, 36, at8.b(a, messageObject)).j();
            } else if (i < 0 && !arrayList.isEmpty()) {
                zv1Var.getSendMessagesHelper().v0(messageObject, arrayList, null);
                yd2Var.Z(true);
            } else if (zv1Var.getParentActivity() != null) {
                if (zv1Var.D2 == null) {
                    int indexOfChild = zv1Var.n1.indexOfChild(zv1Var.V);
                    if (indexOfChild == -1) {
                        return;
                    }
                    in5 w4 = zv1Var.w4(250.0f, 3, indexOfChild + 1, false);
                    zv1Var.D2 = w4;
                    w4.v0 = 0.0f;
                }
                if (arrayList.isEmpty() && i < 0) {
                    ArrayList<wd2> pollButtons = yd2Var.getPollButtons();
                    int size = pollButtons.size();
                    int i4 = 0;
                    float f = 0.0f;
                    while (true) {
                        if (i4 >= size) {
                            break;
                        }
                        wd2 wd2Var = pollButtons.get(i4);
                        float y = ((yd2Var.getY() + wd2Var.b) - bm.M(4.0f)) - zv1Var.T9;
                        zv1Var.G2 = bm.M(13.3f) + wd2Var.a;
                        int k = xr1.k(6.0f, wd2Var.b, i3);
                        zv1Var.H2 = k;
                        if (y > 0.0f) {
                            i2 = zv1Var.G2;
                            i3 = k;
                            f = 0.0f;
                            break;
                        }
                        i4++;
                        f = y;
                    }
                    if (f != 0.0f) {
                        zv1Var.B0.C0(0, (int) f, null);
                        zv1Var.F2 = yd2Var;
                        return;
                    }
                }
                zv1Var.sc(yd2Var, i, i2, i3);
            }
        }
    }

    @Override
    public final boolean j2(yd2 yd2Var) {
        fc7 messageObject;
        if (yd2Var == null) {
            messageObject = null;
        } else {
            messageObject = yd2Var.getMessageObject();
        }
        if (messageObject != null && messageObject.k != null) {
            zv1 zv1Var = this.a;
            if (zv1Var.h4 != 1 && !zv1Var.X7() && !messageObject.k.noforwards && messageObject.D != 29) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void k() {
        a.t();
        boolean z = l21.a;
        a.q();
        s11.u(this.a.getParentActivity(), l21.g);
    }

    @Override
    public final void k0(String str) {
        zv1 zv1Var = this.a;
        ts1 ts1Var = zv1Var.e1;
        if (ts1Var == null || ts1Var.getVisibility() != 0) {
            ss1 ss1Var = zv1Var.U;
            if ((ss1Var == null || ss1Var.getVisibility() != 0) && zv1Var.b0 != null && str != null && str.length() > 0) {
                ps1 ps1Var = zv1Var.b0;
                ps1Var.setFieldText("@" + str + " ");
                zv1Var.b0.o1();
            }
        }
    }

    public final void l(TLRPC.User user, boolean z) {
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
                zv1 zv1Var = this.a;
                TLRPC.User user2 = zv1Var.f;
                if (user2 != null && user2.id == j && zv1Var.h4 == 0 && zv1Var.q1 != null) {
                    i3 = ((e) zv1Var).currentAccount;
                    if (vs0.f0(i3, user.id) != null) {
                        zv1Var.q1.e(false, false);
                        return;
                    }
                } else if (user.bot) {
                    i = ((e) zv1Var).currentAccount;
                    vs0 f0 = vs0.f0(i, user.id);
                    if (f0 != null) {
                        zv1Var.presentFragment(f0);
                        return;
                    }
                }
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", user.id);
                bundle.putBoolean("expandPhoto", z);
                ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                TLRPC.User user3 = zv1Var.f;
                if (user3 != null && user3.id == user.id) {
                    i4 = 1;
                }
                profileActivity.L3(i4);
                Activity parentActivity = zv1Var.getParentActivity();
                i2 = ((e) zv1Var).classGuid;
                bm.k3(parentActivity, i2);
                zv1Var.presentFragment(profileActivity);
            }
        }
    }

    @Override
    public final void l0(yd2 yd2Var, int i) {
        boolean z = yd2Var.getMessageObject().k.media instanceof TLRPC.TL_messageMediaGiveaway;
        zv1 zv1Var = this.a;
        if (z) {
            long j = -((TLRPC.TL_messageMediaGiveaway) yd2Var.getMessageObject().k.media).channels.get(i).longValue();
            if (zv1Var.m6 != j) {
                zv1Var.presentFragment(zv1.fa(j));
            } else {
                zv1Var.q1.e(false, false);
            }
        }
        if (yd2Var.getMessageObject().k.media instanceof TLRPC.TL_messageMediaGiveawayResults) {
            zv1Var.presentFragment(ProfileActivity.d3(((TLRPC.TL_messageMediaGiveawayResults) yd2Var.getMessageObject().k.media).winners.get(i).longValue()));
        }
    }

    @Override
    public final void n0(yd2 yd2Var) {
        fc7 messageObject = yd2Var.getMessageObject();
        TLRPC.MessageFwdHeader messageFwdHeader = messageObject.k.fwd_from;
        if (messageFwdHeader != null && !TextUtils.isEmpty(messageFwdHeader.psa_type)) {
            String N0 = wi6.N0("PsaMessageInfo_" + messageObject.k.fwd_from.psa_type);
            if (TextUtils.isEmpty(N0)) {
                N0 = wi6.M0(2131746186, null);
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(N0);
            fc7.d(spannableStringBuilder, false);
            ac7 currentMessagesGroup = yd2Var.getCurrentMessagesGroup();
            zv1 zv1Var = this.a;
            if (currentMessagesGroup != null) {
                ArrayList arrayList = currentMessagesGroup.e;
                int size = arrayList.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        break;
                    } else if ((((xb7) arrayList.get(i)).l & 1) != 0) {
                        fc7 fc7Var = (fc7) currentMessagesGroup.d.get(i);
                        if (fc7Var != messageObject) {
                            int childCount = zv1Var.B0.getChildCount();
                            for (int i2 = 0; i2 < childCount; i2++) {
                                View childAt = zv1Var.B0.getChildAt(i2);
                                if (childAt instanceof yd2) {
                                    yd2 yd2Var2 = (yd2) childAt;
                                    if (fc7Var.U(yd2Var2.getMessageObject())) {
                                        yd2Var = yd2Var2;
                                    }
                                }
                            }
                            messageObject = fc7Var;
                        }
                    } else {
                        i++;
                    }
                }
            }
            zv1Var.nc(messageObject, spannableStringBuilder, 1);
            yd2Var.Y3(1, false, true);
        }
    }

    @Override
    public final void o(yd2 yd2Var) {
        zv1 zv1Var = this.a;
        zv1Var.getNotificationCenter().k(xw7.t3, Long.valueOf(zv1Var.m6), yd2Var);
    }

    @Override
    public final void o1(yd2 yd2Var, float f, float f2) {
        ic9 ic9Var;
        int i;
        boolean z;
        boolean z2;
        float f3;
        jc9 jc9Var = this.a.Ba;
        if (jc9Var != null && (ic9Var = (ic9) jc9Var.a.get(jc9.b(yd2Var))) != null) {
            fc9[] fc9VarArr = ic9Var.x;
            RectF rectF = ic9Var.r;
            if (ic9Var.N) {
                float f4 = (f - rectF.left) + ic9Var.V;
                float f5 = (f2 - rectF.top) + ic9Var.W;
                int floor = (int) Math.floor((f4 - (bm.M(9.0f) - (bm.M(11.0f) / 2.0f))) / bm.M(53.0f));
                if ((-bm.M(37.0f)) < f5 && f5 < rectF.height()) {
                    i = t7f.b(floor, 0, fc9VarArr.length - 1);
                } else {
                    i = -1;
                }
                if (ic9Var.S != i) {
                    ic9Var.a.performHapticFeedback(3, 1);
                    ic9Var.S = i;
                    for (int i2 = 0; i2 < fc9VarArr.length; i2++) {
                        fc9 fc9Var = fc9VarArr[i2];
                        if (i == i2) {
                            z = true;
                        } else {
                            z = false;
                        }
                        float f6 = 1.0f;
                        if (fc9Var.p != z) {
                            ValueAnimator valueAnimator = fc9Var.n;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            fc9Var.p = z;
                            float f7 = fc9Var.o;
                            if (z) {
                                f3 = 1.0f;
                            } else {
                                f3 = 0.0f;
                            }
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(f7, f3);
                            fc9Var.n = ofFloat;
                            ofFloat.setDuration(180L);
                            fc9Var.n.addUpdateListener(fc9Var);
                            fc9Var.n.setInterpolator(hc9.a);
                            fc9Var.n.start();
                        }
                        fc9 fc9Var2 = fc9VarArr[i2];
                        if (i != i2 && i != -1) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        if (fc9Var2.m != z2) {
                            ValueAnimator valueAnimator2 = fc9Var2.k;
                            if (valueAnimator2 != null) {
                                valueAnimator2.cancel();
                            }
                            fc9Var2.m = z2;
                            float f8 = fc9Var2.l;
                            if (!z2) {
                                f6 = 0.0f;
                            }
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f8, f6);
                            fc9Var2.k = ofFloat2;
                            ofFloat2.setDuration(180L);
                            fc9Var2.k.addUpdateListener(fc9Var2);
                            fc9Var2.k.setInterpolator(hc9.a);
                            fc9Var2.k.start();
                        }
                    }
                }
            }
        }
    }

    @Override
    public final boolean p0(defpackage.yd2 r6, boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jv1.p0(yd2, boolean):boolean");
    }

    @Override
    public final void p1(yd2 yd2Var) {
        kr8 kr8Var = this.a.Qd;
        if (kr8Var != null && kr8Var.n == yd2Var) {
            kr8Var.x.getClass();
        }
    }

    @Override
    public final void p2(yd2 yd2Var, float f, float f2) {
        fc7 messageObject = yd2Var.getMessageObject();
        int i = messageObject.D;
        zv1 zv1Var = this.a;
        if (i == 16) {
            TLRPC.MessageAction messageAction = messageObject.k.action;
            int i2 = 0;
            if (messageAction instanceof TLRPC.TL_messageActionConferenceCall) {
                HashSet hashSet = new HashSet();
                hashSet.add(Long.valueOf(zv1Var.a()));
                ArrayList<TLRPC.Peer> arrayList = ((TLRPC.TL_messageActionConferenceCall) messageAction).other_participants;
                int size = arrayList.size();
                while (i2 < size) {
                    TLRPC.Peer peer = arrayList.get(i2);
                    i2++;
                    hashSet.add(Long.valueOf(qi3.n(peer)));
                }
                TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage = new TLRPC.TL_inputGroupCallInviteMessage();
                tL_inputGroupCallInviteMessage.msg_id = messageObject.i1();
                de deVar = new de(3, null, zv1Var.getParentActivity());
                TLMethod_phone_getGroupCall tLMethod_phone_getGroupCall = new TLMethod_phone_getGroupCall();
                tLMethod_phone_getGroupCall.call = tL_inputGroupCallInviteMessage;
                tLMethod_phone_getGroupCall.limit = zv1Var.getMessagesController().n4.L3.f();
                deVar.setOnCancelListener(new lu0(this, zv1Var.getConnectionsManager().sendRequest(tLMethod_phone_getGroupCall, new po0(this, deVar, hashSet, tL_inputGroupCallInviteMessage, messageObject, (byte) 5)), (byte) 2));
                deVar.r(600L);
                return;
            }
            TLRPC.User user = zv1Var.f;
            if (user != null) {
                boolean T4 = messageObject.T4();
                TLRPC.UserFull userFull = zv1Var.v8;
                if (userFull != null && userFull.video_calls_available) {
                    i2 = 1;
                }
                syc.m(user, T4, i2, zv1Var.getParentActivity(), zv1Var.getMessagesController().a2(zv1Var.f.id), zv1Var.getAccountInstance());
                return;
            }
            return;
        }
        zv1Var.X5(yd2Var, true, false, f, f2, messageObject.S3(), false, false);
    }

    @Override
    public final void q0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        zv1 zv1Var = this.a;
        if (!zv1Var.Z7()) {
            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) rtb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
            TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = (TL_keyboard.TL_inlineButtonTypeCopy) rtb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class);
            if (zv1Var.getParentActivity() != null) {
                if (zv1Var.e1.getVisibility() != 0 || tL_inlineButtonTypeUrl != null || tL_inlineButtonTypeCopy != null || rtb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || rtb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || rtb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || rtb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || rtb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || rtb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class)) {
                    if (tL_inlineButtonTypeCopy != null) {
                        String str = tL_inlineButtonTypeCopy.copy_text;
                        ry0 ry0Var = new ry0(1, (k0c) zv1Var.Ia, (Context) zv1Var.getParentActivity(), false);
                        ry0Var.F();
                        ry0Var.O = str;
                        ry0Var.P = false;
                        ry0Var.Q = true;
                        CharSequence[] charSequenceArr = {wi6.M0(2131751723, null)};
                        ii iiVar = new ii(zv1Var, str, (byte) 3);
                        ry0Var.L = charSequenceArr;
                        ry0Var.K = iiVar;
                        zv1Var.showDialog(ry0Var);
                    } else if (tL_inlineButtonTypeUrl != null) {
                        zv1Var.na(null, tL_inlineButtonTypeUrl.url, true, yd2Var, yd2Var.getMessageObject());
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
    public final boolean q1() {
        zv1 zv1Var = this.a;
        if (zv1Var.n1.getMeasuredWidth() > zv1Var.n1.getMeasuredHeight()) {
            return true;
        }
        return false;
    }

    @Override
    public final void q2() {
        this.a.N7();
    }

    @Override
    public final void r(yd2 yd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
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
        k0c k0cVar;
        k0c k0cVar2;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        fc7 messageObject = yd2Var.getMessageObject();
        TLRPC.MessageMedia q1 = fc7.q1(messageObject);
        if (messageMedia != null && messageObject != null && (q1 instanceof TLRPC.TL_messageMediaPoll)) {
            TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) q1;
            TLRPC.WebPage webPage = messageMedia.webpage;
            if (webPage != null) {
                D1(yd2Var, webPage, webPage.url, messageMedia.safe);
                return;
            }
            TLRPC.GeoPoint geoPoint = messageMedia.geo;
            zv1 zv1Var = this.a;
            if (geoPoint != null) {
                if (bm.L1(zv1Var)) {
                    ck6 ck6Var = new ck6(3);
                    k0cVar2 = ((e) zv1Var).resourceProvider;
                    ck6Var.setResourceProvider(k0cVar2);
                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                    tL_message.local_id = -1;
                    tL_message.peer_id = zv1Var.getMessagesController().A1(zv1Var.a());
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
                    ck6Var.V0 = false;
                    ck6Var.H0(new fc7(znc.t0, tL_message, false, false));
                    zv1Var.presentFragment(ck6Var);
                }
            } else if (fc7.T2(messageMedia.document)) {
                fz2.e().m(zv1Var.getParentActivity());
                fz2.e().l(new hv1(this, tL_messageMediaPoll, pollAnswer, yd2Var));
                fz2 e = fz2.e();
                TLRPC.Document document4 = messageMedia.document;
                if (fc7.N2(document4)) {
                    i9 = 2;
                } else {
                    i9 = 0;
                }
                fc7 messageObject2 = yd2Var.getMessageObject();
                k0cVar = ((e) zv1Var).resourceProvider;
                e.j(document4, null, "", null, null, i9, false, messageObject2, k0cVar, 200);
            } else if (fc7.T3(messageMedia.document)) {
                fc7 fc7Var = MediaController.y().v0;
                if (MediaController.y().H(messageObject) && fc7Var != null) {
                    boolean z3 = fc7Var.m0;
                    if (i == -3) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z3 == z2) {
                        if (MediaController.y().G()) {
                            MediaController.y().Q(fc7Var);
                            return;
                        } else {
                            MediaController.y().P(fc7Var, true);
                            return;
                        }
                    }
                }
                TLRPC.Message message = messageObject.k;
                TLRPC.TL_message N5 = zv1.N5(message);
                N5.media = messageMedia;
                N5.attachPath = vr8.c(i, message);
                ArrayList arrayList = new ArrayList();
                i8 = ((e) zv1Var).currentAccount;
                fc7 fc7Var2 = new fc7(i8, N5, false, true);
                if (i == -3) {
                    z = true;
                } else {
                    z = false;
                }
                fc7Var2.m0 = z;
                arrayList.add(fc7Var2);
                if (MediaController.y().H(messageObject)) {
                    MediaController.y().l(false, true, false, false);
                }
                MediaController.y().m0(arrayList, fc7Var2, 0L, true, null, 0L);
            } else {
                TLRPC.Document document5 = messageMedia.document;
                if (document5 != null && !fc7.U4(document5)) {
                    i6 = ((e) zv1Var).currentAccount;
                    TLRPC.Document document6 = messageMedia.document;
                    wg4 wg4Var = new wg4(i6, messageObject, document6, vr8.c(i, messageObject.k));
                    if (wg4Var.g) {
                        uf4.I(i6).g(document6);
                        wg4Var.a();
                        yd2Var.Y();
                        return;
                    } else if (!wg4Var.f) {
                        uf4.I(i6).a0(document6, messageObject, 2, 0);
                        wg4Var.a();
                        yd2Var.Y();
                        return;
                    } else {
                        TLRPC.Message message2 = messageObject.k;
                        TLRPC.TL_message N52 = zv1.N5(message2);
                        N52.media = messageMedia;
                        N52.attachPath = vr8.c(i, message2);
                        i7 = ((e) zv1Var).currentAccount;
                        fc7 fc7Var3 = new fc7(i7, N52, false, true);
                        if (fc7.y(messageMedia.document)) {
                            PhotoViewer.s0().U1(null, zv1Var, zv1Var.Ia);
                            PhotoViewer s0 = PhotoViewer.s0();
                            if (fc7Var3.D != 0) {
                                j = zv1Var.m6;
                                j2 = zv1Var.e7;
                                j3 = zv1Var.c();
                            } else {
                                j = 0;
                                j2 = 0;
                                j3 = 0;
                            }
                            s0.m1(fc7Var3, zv1Var, j, j2, j3, zv1Var.kb);
                            return;
                        }
                        try {
                            bm.v2(fc7Var3, zv1Var.getParentActivity(), zv1Var.Ia, false);
                            return;
                        } catch (Exception e2) {
                            zf4.g(e2, true);
                            zv1Var.E4(fc7Var3);
                            return;
                        }
                    }
                }
                TLRPC.Message message3 = messageObject.k;
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                TLRPC.MessageMedia messageMedia3 = tL_messageMediaPoll.attached_media;
                if (messageMedia3 != null && messageMedia3.geo == null && ((document3 = messageMedia3.document) == null || fc7.U4(document3))) {
                    if (messageMedia3 == messageMedia) {
                        i2 = arrayList3.size();
                    } else {
                        i2 = -1;
                    }
                    TLRPC.TL_message N53 = zv1.N5(message3);
                    N53.media = messageMedia3;
                    N53.attachPath = vr8.c(-2, message3);
                    i5 = ((e) zv1Var).currentAccount;
                    arrayList3.add(new fc7(i5, N53, false, true));
                    arrayList2.add(-2);
                } else {
                    i2 = -1;
                }
                if (messageObject.L0 && (pollResults = tL_messageMediaPoll.results) != null && (messageMedia2 = pollResults.solution_media) != null && messageMedia2.geo == null && ((document2 = messageMedia2.document) == null || fc7.U4(document2))) {
                    if (messageMedia2 == messageMedia) {
                        i2 = arrayList3.size();
                    }
                    TLRPC.TL_message N54 = zv1.N5(message3);
                    N54.media = messageMedia2;
                    N54.attachPath = vr8.c(-3, message3);
                    TLRPC.PollResults pollResults2 = tL_messageMediaPoll.results;
                    N54.message = pollResults2.solution;
                    N54.entities = pollResults2.solution_entities;
                    i4 = ((e) zv1Var).currentAccount;
                    arrayList3.add(new fc7(i4, N54, false, true));
                    arrayList2.add(-3);
                }
                c6c.b(tL_messageMediaPoll.poll, zv1Var.getUserConfig().e());
                TLRPC.Poll poll = tL_messageMediaPoll.poll;
                ArrayList<TLRPC.PollAnswer> arrayList4 = poll.shuffled_answers;
                if (arrayList4 == null) {
                    arrayList4 = poll.answers;
                }
                int i10 = i2;
                for (int i11 = 0; i11 < arrayList4.size(); i11++) {
                    TLRPC.PollAnswer pollAnswer2 = arrayList4.get(i11);
                    TLRPC.MessageMedia messageMedia4 = pollAnswer2.media;
                    if (messageMedia4 != null && messageMedia4.geo == null && ((document = messageMedia4.document) == null || fc7.U4(document))) {
                        if (pollAnswer2.unshuffled_index == i) {
                            i10 = arrayList3.size();
                        }
                        TLRPC.TL_message N55 = zv1.N5(message3);
                        N55.media = messageMedia4;
                        TLRPC.TL_textWithEntities tL_textWithEntities2 = pollAnswer2.text;
                        N55.message = tL_textWithEntities2.text;
                        N55.entities = tL_textWithEntities2.entities;
                        N55.attachPath = vr8.c(pollAnswer2.unshuffled_index, message3);
                        i3 = ((e) zv1Var).currentAccount;
                        arrayList3.add(new fc7(i3, N55, false, true));
                        arrayList2.add(Integer.valueOf(pollAnswer2.unshuffled_index));
                    }
                }
                if (i10 > -1 && !arrayList3.isEmpty()) {
                    messageObject.s0 = arrayList2;
                    PhotoViewer.s0().U1(null, zv1Var, zv1Var.Ia);
                    PhotoViewer.s0().o1(arrayList3, i10, zv1Var.a(), 0L, 0L, zv1Var.lb);
                }
            }
        }
    }

    @Override
    public final boolean r1(fc7 fc7Var) {
        iu1 iu1Var;
        zv1 zv1Var = this.a;
        if (zv1Var.Kb == 0 || fc7Var.i1() != zv1Var.Kb || fc7.E0(fc7Var.k) != zv1Var.m6 || zv1Var.h4 != 0) {
            if ((fc7.E0(fc7Var.k) == 1271266957 || ((iu1Var = zv1Var.E0) != null && iu1Var.O)) && zv1Var.h4 != 7) {
                return true;
            }
            return false;
        }
        return true;
    }

    @Override
    public final void r2(yd2 yd2Var) {
        zv1 zv1Var = this.a;
        zv1Var.bb.k(yd2Var, zv1Var, true);
        zv1Var.B0.P0(false);
    }

    @Override
    public final void s0(yd2 yd2Var, int i, int i2) {
        fc7 messageObject;
        TLRPC.TL_factCheck V0;
        String str;
        zv1 zv1Var = this.a;
        in5 in5Var = zv1Var.Q1;
        if (in5Var != null) {
            in5Var.f(true);
        }
        if (zv1Var.getParentActivity() != null && (messageObject = yd2Var.getMessageObject()) != null && (V0 = messageObject.V0()) != null && V0.country != null) {
            try {
                str = new Locale("", V0.country).getDisplayCountry(wi6.D0().y);
            } catch (Exception e) {
                zf4.g(e, true);
                str = V0.country;
            }
            in5 in5Var2 = new in5(zv1Var.getParentActivity(), 3);
            in5Var2.q(true);
            in5Var2.L = Layout.Alignment.ALIGN_NORMAL;
            in5Var2.d = -1L;
            in5Var2.U = true;
            in5Var2.e = true;
            in5Var2.r(12.0f);
            zv1Var.Q1 = in5Var2;
            in5Var2.r0 = new ek1(this, in5Var2, (byte) 21);
            in5Var2.u(bm.W2(wi6.a0(null, null, 2131750804, str)));
            zv1Var.Q1.l(zv1Var.M);
            zv1Var.n1.addView(zv1Var.Q1, n6f.d(-1, 520.0f, 55, 16.0f, 0.0f, 16.0f, 0.0f));
            zv1Var.n1.post(new cr1(this, yd2Var, i2, i, (byte) 2));
        }
    }

    @Override
    public final boolean s1(yd2 yd2Var, int i) {
        zv1 zv1Var = this.a;
        if (zv1Var.Ac != 0 && yd2Var.getMessageObject() != null && zv1Var.Ac == yd2Var.getMessageObject().i1() && zv1Var.Bc == i) {
            return true;
        }
        return false;
    }

    @Override
    public final void t() {
        this.a.Gc();
    }

    @Override
    public final boolean t0(yd2 yd2Var, TLRPC.Chat chat) {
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
        ts1 ts1Var;
        ss1 ss1Var;
        if (!f()) {
            return false;
        }
        boolean isEmpty = TextUtils.isEmpty(bf2.K(chat, false));
        zv1 zv1Var = this.a;
        if (!isEmpty && zv1Var.e != null && (((ts1Var = zv1Var.e1) == null || ts1Var.getVisibility() != 0) && ((ss1Var = zv1Var.U) == null || ss1Var.getVisibility() != 0))) {
            i = 1;
        } else {
            i = 0;
        }
        TLRPC.Chat chat2 = zv1Var.e;
        if (chat2 != null && ((zv1Var.t4 == 0 || zv1Var.y4) && (!bf2.T(chat2) || zv1Var.e.megagroup))) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        TLRPC.Chat chat3 = zv1Var.e;
        if (chat3 != null && chat3.id == chat.id && !zv1Var.i8()) {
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
        TLRPC.ChatFull N0 = zv1Var.getMessagesController().N0(chat.id);
        if (N0 == null) {
            i5 = ((e) zv1Var).classGuid;
            gu5 m = gu5.m(znc.t0, 0, chat);
            gu5 m2 = gu5.m(znc.t0, 1, chat);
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
            hd0Var = new hd0(m, m2, null, str, null, null, bitmapDrawable, chat, nd0VarArr, new jd0(i5, xw7.V, chat));
        } else {
            hd0Var = hd0.a(chat, N0, nd0VarArr);
            i7 = i;
            i8 = i2;
            i6 = i3;
            str2 = null;
        }
        if (sl4.i(hd0Var)) {
            sl4.t().I((ViewGroup) zv1Var.fragmentView, zv1Var.Ia, hd0Var, new cf(this, chat, yd2Var, (byte) 16));
            return true;
        }
        g16 K = g16.K(zv1Var, yd2Var);
        K.b(2131232280, wi6.M0(2131747379, str2), new vu1(this, chat, (byte) 1), false);
        if (chat.broadcast) {
            i9 = 2131232102;
            i10 = 2131747404;
        } else {
            i9 = 2131232127;
            i10 = 2131747392;
        }
        K.l(i9, wi6.M0(i10, str2), new op1(this, yd2Var, chat, (byte) 5), i6);
        K.l(2131232236, wi6.M0(2131748278, str2), new vu1(this, chat, (byte) 2), i7);
        K.l(2131232368, wi6.M0(2131753744, str2), new vu1(this, chat, (byte) 3), i8);
        K.t = false;
        K.i = (byte) 3;
        K.o0 = true;
        K.d0(0.0f, -bm.M(48.0f));
        K.c0();
        return true;
    }

    @Override
    public final void t1(yd2 yd2Var, boolean z) {
        e(yd2Var, z, false, false);
    }

    @Override
    public final void t2(yd2 yd2Var, boolean z, boolean z2) {
        e(yd2Var, z, true, z2);
    }

    @Override
    public final boolean u2(int i) {
        boolean z;
        tr5 tr5Var;
        tr5 tr5Var2;
        if (i != 16 && i != 2131296267 && i != 2131296264) {
            return false;
        }
        zv1 zv1Var = this.a;
        z = ((e) zv1Var).inPreviewMode;
        if (z && zv1Var.na) {
            tr5Var = ((e) zv1Var).parentLayout;
            if (tr5Var != null) {
                tr5Var2 = ((e) zv1Var).parentLayout;
                ((ActionBarLayout) tr5Var2).o();
            }
            return true;
        }
        return !b();
    }

    @Override
    public final void v0(defpackage.yd2 r26, float r27, float r28, boolean r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jv1.v0(yd2, float, float, boolean):void");
    }

    @Override
    public final void v1(cc7 cc7Var) {
        StaticLayout staticLayout = cc7Var.e;
        if (staticLayout != null && staticLayout.getText() != null) {
            String charSequence = cc7Var.e.getText().toString();
            SpannableString spannableString = new SpannableString(charSequence);
            spannableString.setSpan(new tm2(cc7Var.L, charSequence, false), 0, spannableString.length(), 33);
            bm.g(spannableString);
            j41.b0(this.a).i(wi6.M0(2131751978, null)).j();
        }
    }

    @Override
    public final boolean v2(yd2 yd2Var, fc7 fc7Var) {
        kn1 kn1Var;
        bh2 bh2Var;
        boolean z;
        k0c k0cVar;
        long j;
        c9a c9aVar;
        int i;
        boolean z2;
        int i2;
        d9a d9aVar;
        int i3;
        float f;
        in5 in5Var;
        int i4;
        s02 s02Var;
        boolean z3;
        long j2;
        s02 s02Var2;
        ArrayList arrayList = null;
        if (!fc7Var.c5() && !fc7Var.p4()) {
            if (!fc7.b5(fc7Var.k) && !fc7Var.q4()) {
                if (fc7Var.S3()) {
                    MediaController y = MediaController.y();
                    ArrayList G = this.a.E0.G();
                    zv1 zv1Var = this.a;
                    long j3 = zv1Var.e7;
                    boolean z4 = !zv1Var.E0.O;
                    if (zv1Var.y4) {
                        long c = zv1Var.c();
                        z3 = z4;
                        j2 = c;
                    } else {
                        z3 = z4;
                        j2 = 0;
                    }
                    boolean m0 = y.m0(G, fc7Var, j3, z3, null, j2);
                    if (m0 && (s02Var2 = this.a.d4) != null) {
                        s02Var2.a(fc7Var, "open_media", be4.f(fc7Var), null, true);
                    }
                    return m0;
                }
            } else {
                if (yd2Var.Q2()) {
                    float voiceHeaderTop = yd2Var.getVoiceHeaderTop() + yd2Var.getY();
                    zv1 zv1Var2 = this.a;
                    if (voiceHeaderTop >= zv1Var2.T9) {
                        zv1Var2.ba = fc7Var.i1();
                        this.a.ca = SystemClock.elapsedRealtime() + 1000;
                    }
                }
                boolean Q = MediaController.y().Q(fc7Var);
                if (!Q) {
                    this.a.ba = 0;
                }
                MediaController y2 = MediaController.y();
                if (Q) {
                    arrayList = this.a.i6(fc7Var, false);
                }
                y2.q0(arrayList, false);
                if (Q && (s02Var = this.a.d4) != null) {
                    s02Var.a(fc7Var, "open_media", be4.f(fc7Var), null, true);
                }
                return Q;
            }
        } else {
            e9a e9aVar = this.a.Da;
            if (e9aVar == null || e9aVar.c0) {
                try {
                    AudioManager audioManager = (AudioManager) a.b.getSystemService("audio");
                    int streamVolume = audioManager.getStreamVolume(3);
                    if (streamVolume == 0) {
                        audioManager.adjustStreamVolume(3, streamVolume, 1);
                        if (!fc7Var.Y3()) {
                            j41.b0(this.a).w(2131232826, wi6.M0(2131742987, null)).k(true);
                            return false;
                        }
                    }
                } catch (Exception unused) {
                }
                this.a.Da = new e9a(this.a.getParentActivity());
                e9a e9aVar2 = this.a.Da;
                if (!fc7Var.Y3()) {
                    kn1Var = this.a.Db(fc7Var, true);
                } else {
                    kn1Var = null;
                }
                if (!fc7Var.Y3()) {
                    bh2Var = this.a.Cb(fc7Var);
                } else {
                    bh2Var = null;
                }
                Activity activity = e9aVar2.a;
                c9a c9aVar2 = e9aVar2.c;
                e9aVar2.Y = kn1Var;
                e9aVar2.Z = bh2Var;
                d9a d9aVar2 = e9aVar2.O;
                if (d9aVar2 != null) {
                    c9aVar2.removeView(d9aVar2);
                    e9aVar2.O = null;
                }
                e9aVar2.P = yd2Var;
                fc7 messageObject = yd2Var.getMessageObject();
                e9aVar2.N = messageObject;
                if (messageObject != null && messageObject.q4()) {
                    z = true;
                } else {
                    z = false;
                }
                e9aVar2.T = z;
                yd2 yd2Var2 = e9aVar2.P;
                if (yd2Var2 != null) {
                    k0cVar = yd2Var2.getResourcesProvider();
                } else {
                    k0cVar = null;
                }
                e9aVar2.M = k0cVar;
                if (e9aVar2.P != null) {
                    e9aVar2.U = 0.0f;
                    e9aVar2.V = yd2Var.h;
                    if (yd2Var.getParent() instanceof View) {
                        View view = (View) yd2Var.getParent();
                        e9aVar2.U = view.getY() + e9aVar2.U;
                        e9aVar2.V = view.getY() + e9aVar2.V;
                    }
                    int width = e9aVar2.P.getWidth();
                    int height = e9aVar2.P.getHeight();
                    if (e9aVar2.T) {
                        height = Math.min(bm.M(360.0f), Math.min(width, bm.q.y));
                    }
                    e9aVar2.L = height - e9aVar2.P.getHeight();
                    int ceil = (int) Math.ceil((Math.min(width, height) * 0.92f) / bm.p);
                    j = 0;
                    int i5 = height;
                    c9aVar = c9aVar2;
                    d9a d9aVar3 = new d9a(e9aVar2, e9aVar2.getContext(), znc.t0, e9aVar2.P.getResourcesProvider(), width, i5);
                    e9aVar2.O = d9aVar3;
                    e9aVar2.P.u0(d9aVar3);
                    e9aVar2.O.t0(e9aVar2.P);
                    e9aVar2.O.setDelegate(new gxf((byte) 25));
                    d9a d9aVar4 = e9aVar2.O;
                    fc7 fc7Var2 = e9aVar2.N;
                    ac7 currentMessagesGroup = e9aVar2.P.getCurrentMessagesGroup();
                    yd2 yd2Var3 = e9aVar2.P;
                    d9aVar4.L3(fc7Var2, currentMessagesGroup, yd2Var3.F, yd2Var3.E, false, false);
                    if (!e9aVar2.T) {
                        x50 x50Var = new x50();
                        e9aVar2.W = x50Var;
                        d9a d9aVar5 = e9aVar2.O;
                        x50Var.i = d9aVar5;
                        d9aVar5.Xc = x50Var;
                        if (d9aVar5.getSeekBarWaveform() != null) {
                            t9a seekBarWaveform = e9aVar2.O.getSeekBarWaveform();
                            seekBarWaveform.L = e9aVar2.s;
                            yd2 yd2Var4 = seekBarWaveform.n;
                            if (yd2Var4 != null) {
                                yd2Var4.invalidate();
                            }
                        }
                    }
                    e9aVar2.I = false;
                    c9aVar.addView(e9aVar2.O, new FrameLayout.LayoutParams(e9aVar2.P.getWidth(), i5, 17));
                    i = ceil;
                } else {
                    j = 0;
                    c9aVar = c9aVar2;
                    i = 360;
                }
                TextureView textureView = e9aVar2.Q;
                if (textureView != null) {
                    c9aVar.removeView(textureView);
                    e9aVar2.Q = null;
                }
                if (e9aVar2.T) {
                    e9aVar2.R = false;
                    TextureView textureView2 = new TextureView(activity);
                    e9aVar2.Q = textureView2;
                    c9aVar.addView(textureView2, 0, n6f.c(i, i));
                }
                ctc ctcVar = MediaController.y().j0;
                if (ctcVar != null) {
                    ctcVar.f0();
                }
                ctc ctcVar2 = e9aVar2.x;
                if (ctcVar2 != null) {
                    ctcVar2.f0();
                    e9aVar2.x.l0();
                    e9aVar2.x = null;
                }
                yd2 yd2Var5 = e9aVar2.P;
                if (yd2Var5 != null && yd2Var5.getMessageObject() != null) {
                    uf4.I(e9aVar2.P.getMessageObject().K1);
                    File L = uf4.L(e9aVar2.P.getMessageObject().I0());
                    if (L != null && !L.exists()) {
                        L = new File(L.getPath() + ".enc");
                    }
                    if (L == null || !L.exists()) {
                        uf4.I(e9aVar2.P.getMessageObject().K1);
                        L = uf4.P(e9aVar2.P.getMessageObject().k, false, true);
                        if (L != null && !L.exists()) {
                            L = new File(L.getPath() + ".enc");
                        }
                    }
                    if ((L == null || !L.exists()) && e9aVar2.P.getMessageObject().k.attachPath != null) {
                        L = new File(e9aVar2.P.getMessageObject().k.attachPath);
                    }
                    if (L != null && L.exists()) {
                        ctc ctcVar3 = new ctc();
                        e9aVar2.x = ctcVar3;
                        ctcVar3.K = new hm8(e9aVar2, (byte) 15);
                        if (e9aVar2.W != null) {
                            ctcVar3.L = new wh8(e9aVar2, (byte) 15);
                        }
                        if (e9aVar2.T) {
                            ctcVar3.z0(e9aVar2.Q);
                        }
                        e9aVar2.x.i0(Uri.fromFile(L), "other");
                        e9aVar2.x.g0();
                        ew3 ew3Var = e9aVar2.F;
                        if (ew3Var != null) {
                            ew3Var.s = e9aVar2.x;
                            ew3Var.a();
                        }
                    }
                    zv1 zv1Var3 = this.a;
                    zv1Var3.showDialog(zv1Var3.Da);
                    return false;
                }
                in5 in5Var2 = e9aVar2.y;
                if (in5Var2 != null) {
                    c9aVar.removeView(in5Var2);
                    e9aVar2.y = null;
                }
                fc7 fc7Var3 = e9aVar2.N;
                if (fc7Var3 != null && fc7Var3.Y3()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                fc7 fc7Var4 = e9aVar2.N;
                if (fc7Var4 != null && fc7.E0(fc7Var4.k) != znc.h(e9aVar2.N.K1).e()) {
                    in5 in5Var3 = new in5(activity, 3);
                    e9aVar2.y = in5Var3;
                    in5Var3.q(true);
                    if (z2) {
                        long E0 = fc7.E0(e9aVar2.N.k);
                        int i6 = (E0 > j ? 1 : (E0 == j ? 0 : -1));
                        fc7 fc7Var5 = e9aVar2.N;
                        String str = "";
                        if (i6 > 0) {
                            TLRPC.User Z1 = pk7.u1(fc7Var5.K1).Z1(Long.valueOf(E0));
                            if (Z1 != null) {
                                str = moc.k(Z1, true);
                            }
                        } else {
                            TLRPC.Chat M0 = pk7.u1(fc7Var5.K1).M0(Long.valueOf(-E0));
                            if (M0 != null) {
                                str = M0.title;
                            }
                        }
                        in5 in5Var4 = e9aVar2.y;
                        if (e9aVar2.T) {
                            i4 = 2131743067;
                        } else {
                            i4 = 2131742988;
                        }
                        in5Var4.u(bm.W2(wi6.a0(null, null, i4, str)));
                    } else {
                        in5 in5Var5 = e9aVar2.y;
                        if (e9aVar2.T) {
                            i3 = 2131743068;
                        } else {
                            i3 = 2131742989;
                        }
                        in5Var5.u(bm.W2(wi6.M0(i3, null)));
                    }
                    e9aVar2.y.r(12.0f);
                    in5 in5Var6 = e9aVar2.y;
                    if (!z2 && !e9aVar2.P.F) {
                        f = 6.0f;
                    } else {
                        f = 0.0f;
                    }
                    in5Var6.setPadding(bm.M(f), 0, 0, 0);
                    boolean z5 = e9aVar2.T;
                    in5 in5Var7 = e9aVar2.y;
                    if (z5) {
                        in5Var7.p(0.5f, 0.0f);
                        in5Var = e9aVar2.y;
                        in5Var.L = Layout.Alignment.ALIGN_CENTER;
                    } else {
                        in5Var7.p(0.0f, bm.M(34.0f));
                        in5Var = e9aVar2.y;
                        in5Var.L = Layout.Alignment.ALIGN_NORMAL;
                    }
                    in5Var.w(14.0f);
                    in5 in5Var8 = e9aVar2.y;
                    in5Var8.h = in5.a(in5Var8.getText(), e9aVar2.y.getTextPaint());
                    boolean z6 = e9aVar2.T;
                    in5 in5Var9 = e9aVar2.y;
                    yd2 yd2Var6 = e9aVar2.P;
                    if (z6) {
                        c9aVar.addView(in5Var9, n6f.d((int) ((yd2Var6.getWidth() / bm.p) * 0.6f), 150.0f, 17, 0.0f, (-75.0f) - (((e9aVar2.P.getHeight() + e9aVar2.L) / bm.p) / 2.0f), 0.0f, 0.0f));
                    } else {
                        c9aVar.addView(in5Var9, n6f.d((int) ((yd2Var6.getWidth() / bm.p) * 0.6f), 150.0f, 17, ((((e9aVar2.P.getWidth() * (-0.39999998f)) / 2.0f) + e9aVar2.P.getBoundsLeft()) / bm.p) + 1.0f, ((-75.0f) - ((e9aVar2.P.getHeight() / bm.p) / 2.0f)) - 8.0f, 0.0f, 0.0f));
                    }
                    e9aVar2.y.x();
                }
                TextView textView = e9aVar2.E;
                if (textView != null) {
                    c9aVar.removeView(textView);
                    e9aVar2.E = null;
                }
                TextView textView2 = new TextView(activity);
                e9aVar2.E = textView2;
                textView2.setTextColor(-1);
                e9aVar2.E.setTypeface(bm.o());
                boolean o = p0c.I.o();
                TextView textView3 = e9aVar2.E;
                if (o) {
                    textView3.setBackground(p0c.h0(64, 64, 64, 64, 553648127, 872415231, 872415231));
                } else {
                    textView3.setBackground(p0c.h0(64, 64, 64, 64, 771751936, 1140850688, 1140850688));
                }
                e9aVar2.E.setPadding(bm.M(12.0f), bm.M(6.0f), bm.M(12.0f), bm.M(6.0f));
                bdf.a(e9aVar2.E);
                TextView textView4 = e9aVar2.E;
                if (z2) {
                    i2 = 2131742993;
                } else {
                    i2 = 2131742990;
                }
                textView4.setText(wi6.M0(i2, null));
                e9aVar2.E.setOnClickListener(new a9a(e9aVar2, (byte) 1));
                c9aVar.addView(e9aVar2.E, n6f.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 18.0f));
                if (!z2 && (d9aVar = e9aVar2.O) != null && d9aVar.getMessageObject() != null && e9aVar2.O.getMessageObject().k != null) {
                    e9aVar2.O.getMessageObject().k.media_unread = false;
                    e9aVar2.O.invalidate();
                }
                zv1 zv1Var32 = this.a;
                zv1Var32.showDialog(zv1Var32.Da);
                return false;
            }
        }
        return false;
    }

    @Override
    public final String w(long j) {
        TLRPC.Peer peer;
        String C0;
        zv1 zv1Var = this.a;
        if (!moc.w(zv1Var.f)) {
            TLRPC.Chat chat = zv1Var.e;
            if (chat != null && !bf2.V(chat) && (C0 = zv1Var.getMessagesController().C0(zv1Var.e.id, j)) != null) {
                return C0;
            }
            TLRPC.TL_forumTopic tL_forumTopic = zv1Var.s4;
            if (tL_forumTopic != null && (peer = tL_forumTopic.from_id) != null && (peer.user_id == j || peer.channel_id == j || peer.chat_id == j)) {
                return wi6.M0(2131743499, null);
            }
        }
        return null;
    }

    @Override
    public final void w0() {
        yd2 yd2Var;
        fc7 messageObject;
        fn l;
        zv1 zv1Var = this.a;
        if (!zv1Var.B3 && !hqa.u0 && zv1Var.B0 != null && zv1Var.getParentActivity() != null && zv1Var.fragmentView != null) {
            in5 in5Var = zv1Var.J2;
            if (in5Var != null) {
                if (in5Var.W) {
                    return;
                }
            } else {
                int indexOfChild = zv1Var.n1.indexOfChild(zv1Var.V);
                if (indexOfChild != -1) {
                    in5 w4 = zv1Var.w4(250.0f, 3, indexOfChild + 1, false);
                    zv1Var.J2 = w4;
                    w4.d = 10000L;
                    w4.m(zv1Var.getParentActivity().getResources().getDrawable(2131232826).mutate());
                    zv1Var.J2.u(wi6.M0(2131753748, null));
                } else {
                    return;
                }
            }
            int childCount = zv1Var.B0.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = zv1Var.B0.getChildAt(i);
                if ((childAt instanceof yd2) && (messageObject = (yd2Var = (yd2) childAt).getMessageObject()) != null && fc7.V4(messageObject.k) && (l = yd2Var.getPhotoImage().l()) != null && l.o() >= 3000 && !zv1Var.J2.W) {
                    ImageReceiver photoImage = yd2Var.getPhotoImage();
                    float u7 = zv1Var.u7(yd2Var, photoImage.M0);
                    float f = photoImage.O0;
                    View view = (View) yd2Var.getParent();
                    float u72 = zv1Var.u7(yd2Var, -yd2Var.getTop());
                    if (u7 <= bm.M(80.0f)) {
                        continue;
                    } else if ((u7 + f) - u72 <= (f / 4.0f) + view.getMeasuredHeight()) {
                        zv1Var.lc = yd2Var;
                        in5 in5Var2 = zv1Var.J2;
                        in5Var2.r0 = new ko1(zv1Var, (byte) 11);
                        in5Var2.y(zv1Var.t7(yd2Var, yd2Var.getNoSoundIconCenterX()), u7, true);
                        hqa.E(true);
                        return;
                    }
                }
            }
        }
    }

    @Override
    public final void w2() {
        zv1 zv1Var = this.a;
        if (zv1Var.getUserConfig().p()) {
            Bundle bundle = new Bundle();
            bundle.putLong("dialog_id", zv1Var.m6);
            bundle.putInt("start_from", 10);
            zv1Var.presentFragment(new bu6(bundle, zv1Var.q1.getSharedMediaPreloader()));
            return;
        }
        j41.b0(zv1Var).Q(2131624215, 36, bm.R2(wi6.H(',', "UnlockSimilarChannelsPremium", zv1Var.getMessagesController().n4.g2.f()), -1, 0, new su1(this, (byte) 4), null)).j();
    }

    @Override
    public final boolean x0(defpackage.yd2 r50, org.telegram.tgnet.TLRPC.PollAnswer r51) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jv1.x0(yd2, org.telegram.tgnet.TLRPC$PollAnswer):boolean");
    }

    @Override
    public final ryb x2() {
        return this.a.y9;
    }

    @Override
    public final void y2(yd2 yd2Var) {
        this.a.Ka(yd2Var);
    }

    @Override
    public final void z(yd2 yd2Var, float f, float f2) {
        zv1 zv1Var = this.a;
        zv1Var.X5(yd2Var, false, false, f, f2, true, false, false);
        zv1Var.B0.getClass();
        zv1Var.Ic(RecyclerView.U(yd2Var));
    }

    @Override
    public final void z0(yd2 yd2Var, long j) {
        Bundle k = j47.k(j, "user_id");
        e eVar = this.a;
        if (eVar.getMessagesController().C(k, eVar, yd2Var.getMessageObject(), null)) {
            eVar.presentFragment(new zv1(k));
        }
    }
}
