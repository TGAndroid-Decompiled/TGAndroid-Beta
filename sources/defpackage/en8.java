package defpackage;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import java.io.File;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class en8 {
    public TL_stories.StoryItem a = null;
    public mpb b = null;
    public TL_stories.StoryItem c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public CharSequence h;
    public lqb i;
    public lqb j;
    public final fn8 k;

    public en8(fn8 fn8Var) {
        this.k = fn8Var;
    }

    public final boolean a() {
        mpb mpbVar = this.b;
        if (mpbVar != null) {
            return mpbVar.c.H0;
        }
        TL_stories.StoryItem storyItem = this.a;
        if (storyItem != null) {
            if (!storyItem.noforwards) {
                if (storyItem.pinned) {
                    TLRPC.Chat O0 = kq7.w1(this.k.g2).O0(Long.valueOf(-storyItem.dialogId));
                    if (O0 != null && O0.noforwards) {
                        return false;
                    }
                    return true;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final String b() {
        fn8 fn8Var = this.k;
        en8 en8Var = fn8Var.s1;
        if (en8Var.a != null) {
            int i = (fn8Var.f1 > 0L ? 1 : (fn8Var.f1 == 0L ? 0 : -1));
            int i2 = fn8Var.g2;
            if (i > 0) {
                TLRPC.User b2 = kq7.w1(i2).b2(Long.valueOf(fn8Var.f1));
                if (zfe.p(b2) != null) {
                    if (en8Var.f) {
                        return String.format(Locale.US, "https://t.me/%1$s/s/live", zfe.p(b2));
                    }
                    return String.format(Locale.US, "https://t.me/%1$s/s/%2$s", zfe.p(b2), Integer.valueOf(en8Var.a.id));
                }
                return null;
            }
            TLRPC.Chat O0 = kq7.w1(i2).O0(Long.valueOf(-fn8Var.f1));
            if (yg2.K(O0, false) == null) {
                return null;
            }
            if (en8Var.f) {
                return String.format(Locale.US, "https://t.me/%1$s/s/live", yg2.K(O0, false));
            }
            return String.format(Locale.US, "https://t.me/%1$s/s/%2$s", yg2.K(O0, false), Integer.valueOf(en8Var.a.id));
        }
        return null;
    }

    public final String c() {
        TL_stories.StoryItem storyItem = this.a;
        if (storyItem != null) {
            return storyItem.attachPath;
        }
        return null;
    }

    public final String d() {
        TLRPC.MessageMedia messageMedia;
        TL_stories.StoryItem storyItem = this.a;
        if (storyItem != null && (messageMedia = storyItem.media) != null) {
            if (messageMedia.photo != null) {
                StringBuilder sb = new StringBuilder("photo#");
                sb.append(this.a.media.photo.id);
                sb.append("at");
                return ayb.j(sb, this.a.media.photo.dc_id, "dc");
            } else if (messageMedia.document != null) {
                StringBuilder sb2 = new StringBuilder("doc#");
                sb2.append(this.a.media.document.id);
                sb2.append("at");
                return ayb.j(sb2, this.a.media.document.dc_id, "dc");
            } else {
                return "unknown";
            }
        } else if (this.b != null) {
            return "uploading from " + this.b.e;
        } else {
            return "unknown";
        }
    }

    public final lqb e() {
        TL_stories.StoryItem storyItem;
        TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio;
        lqb lqbVar = this.i;
        if (lqbVar == null && (storyItem = this.a) != null) {
            TLRPC.Document document = storyItem.music;
            lqb lqbVar2 = null;
            if (document != null && (tL_documentAttributeAudio = (TLRPC.TL_documentAttributeAudio) an.W(TLRPC.TL_documentAttributeAudio.class, document.attributes)) != null) {
                String str = tL_documentAttributeAudio.title;
                String str2 = tL_documentAttributeAudio.performer;
                if (!TextUtils.isEmpty(str) || !TextUtils.isEmpty(str2)) {
                    lqbVar2 = new lqb();
                    lqbVar2.f = true;
                    lqbVar2.g = document;
                    if (TextUtils.isEmpty(str)) {
                        lqbVar2.k = new SpannableStringBuilder(lqb.d()).append((CharSequence) " ").append((CharSequence) str2);
                    } else if (TextUtils.isEmpty(str2)) {
                        lqbVar2.k = new SpannableStringBuilder(lqb.d()).append((CharSequence) " ").append((CharSequence) str);
                    } else {
                        SpannableStringBuilder append = new SpannableStringBuilder(lqb.d()).append((CharSequence) " ").append((CharSequence) str2);
                        lqbVar2.k = append;
                        int length = append.length();
                        lqbVar2.k.append((CharSequence) " ・ ");
                        lqbVar2.k.setSpan(new CharacterStyle(), length, lqbVar2.k.length(), 33);
                        lqbVar2.k.append((CharSequence) str);
                    }
                }
            }
            this.i = lqbVar2;
            return lqbVar2;
        }
        return lqbVar;
    }

    public final File f() {
        TLRPC.Photo photo;
        if (c() != null) {
            return new File(c());
        }
        TL_stories.StoryItem storyItem = this.a;
        if (storyItem != null) {
            TLRPC.MessageMedia messageMedia = storyItem.media;
            int i = 0;
            fn8 fn8Var = this.k;
            if (messageMedia != null && messageMedia.getDocument() != null) {
                hk4.I(fn8Var.g2);
                File L = hk4.L(npb.B(fn8Var.g2, this.a));
                if (L.exists()) {
                    return L;
                }
                TLRPC.Document document = this.a.media.document;
                if (document != null) {
                    File L2 = hk4.L(document);
                    if (L2.exists()) {
                        return L2;
                    }
                }
                ArrayList<TLRPC.Document> arrayList = this.a.media.alt_documents;
                int size = arrayList.size();
                while (i < size) {
                    TLRPC.Document document2 = arrayList.get(i);
                    i++;
                    TLRPC.Document document3 = document2;
                    if (document3 != null) {
                        File L3 = hk4.L(document3);
                        if (L3.exists()) {
                            return L3;
                        }
                    }
                }
                return hk4.L(this.a.media.getDocument());
            }
            TLRPC.MessageMedia messageMedia2 = this.a.media;
            if (messageMedia2 != null && (photo = messageMedia2.photo) != null) {
                TLRPC.PhotoSize y = hk4.y(photo.sizes, Integer.MAX_VALUE, false, null, false);
                hk4.I(fn8Var.g2);
                File M = hk4.M(y, null, true, true);
                if (!M.exists()) {
                    hk4.I(fn8Var.g2);
                    return hk4.M(y, null, false, true);
                }
                return M;
            }
        }
        return null;
    }

    public final lqb g() {
        ArrayList arrayList;
        TLRPC.Chat O0;
        CharSequence u2;
        TLRPC.Chat O02;
        CharSequence u22;
        CharSequence u23;
        String str;
        lqb lqbVar = this.j;
        if (lqbVar == null) {
            TL_stories.StoryItem storyItem = this.a;
            int i = 0;
            lqb lqbVar2 = null;
            if (storyItem != null) {
                int i2 = this.k.g2;
                if (storyItem.fwd_from != null) {
                    lqbVar2 = new lqb();
                    lqbVar2.a = i2;
                    TL_stories.StoryFwdHeader storyFwdHeader = storyItem.fwd_from;
                    TLRPC.Peer peer = storyFwdHeader.from;
                    if (peer != null) {
                        long n = dm3.n(peer);
                        lqbVar2.b = Long.valueOf(n);
                        if (n >= 0) {
                            lqbVar2.k = new SpannableStringBuilder(vh7.v6()).append((CharSequence) " ").append((CharSequence) zfe.r(kq7.w1(i2).b2(Long.valueOf(n))));
                        } else {
                            TLRPC.Chat O03 = kq7.w1(i2).O0(Long.valueOf(-n));
                            if (yg2.V(O03)) {
                                u23 = vh7.G();
                            } else {
                                u23 = vh7.u2();
                            }
                            SpannableStringBuilder append = new SpannableStringBuilder(u23).append((CharSequence) " ");
                            if (O03 != null) {
                                str = O03.title;
                            } else {
                                str = "";
                            }
                            lqbVar2.k = append.append((CharSequence) str);
                        }
                    } else if (storyFwdHeader.from_name != null) {
                        lqbVar2.k = new SpannableStringBuilder(vh7.v6()).append((CharSequence) " ").append((CharSequence) storyItem.fwd_from.from_name);
                    }
                    lqbVar2.f = true;
                    TL_stories.StoryFwdHeader storyFwdHeader2 = storyItem.fwd_from;
                    if ((storyFwdHeader2.flags & 4) != 0) {
                        lqbVar2.c = Integer.valueOf(storyFwdHeader2.story_id);
                    }
                    lqbVar2.c();
                } else if (storyItem.media_areas != null) {
                    TL_stories.TL_mediaAreaChannelPost tL_mediaAreaChannelPost = null;
                    while (i < storyItem.media_areas.size()) {
                        if (storyItem.media_areas.get(i) instanceof TL_stories.TL_mediaAreaChannelPost) {
                            tL_mediaAreaChannelPost = (TL_stories.TL_mediaAreaChannelPost) storyItem.media_areas.get(i);
                        }
                        i++;
                    }
                    if (tL_mediaAreaChannelPost != null && (O02 = kq7.w1(i2).O0(Long.valueOf(tL_mediaAreaChannelPost.channel_id))) != null) {
                        lqbVar2 = new lqb();
                        lqbVar2.b = Long.valueOf(-O02.id);
                        lqbVar2.e = true;
                        lqbVar2.a = i2;
                        lqbVar2.f = true;
                        lqbVar2.d = Integer.valueOf(tL_mediaAreaChannelPost.msg_id);
                        if (yg2.V(O02)) {
                            u22 = vh7.G();
                        } else {
                            u22 = vh7.u2();
                        }
                        lqbVar2.k = new SpannableStringBuilder(u22).append((CharSequence) " ").append((CharSequence) O02.title);
                    }
                }
                this.j = lqbVar2;
                return lqbVar2;
            }
            mpb mpbVar = this.b;
            if (mpbVar != null) {
                urb urbVar = mpbVar.c;
                if (urbVar != null) {
                    if (urbVar.n) {
                        lqbVar2 = new lqb();
                        lqbVar2.k = urbVar.p;
                        String str2 = urbVar.s;
                        lqbVar2.l = str2;
                        lqbVar2.f = TextUtils.isEmpty(str2);
                    } else if (urbVar.u && (arrayList = urbVar.v) != null && arrayList.size() > 0) {
                        vh7 vh7Var = (vh7) urbVar.v.get(0);
                        long p = urb.p(vh7Var);
                        if (p < 0 && (O0 = kq7.w1(vh7Var.K1).O0(Long.valueOf(-p))) != null) {
                            lqbVar2 = new lqb();
                            lqbVar2.b = Long.valueOf(p);
                            lqbVar2.e = true;
                            lqbVar2.a = vh7Var.K1;
                            lqbVar2.f = true;
                            Boolean C = urb.C(vh7Var);
                            if (C != null) {
                                if (C.booleanValue()) {
                                    i = vh7Var.k.fwd_from.channel_post;
                                } else {
                                    i = vh7Var.i1();
                                }
                            }
                            lqbVar2.d = Integer.valueOf(i);
                            if (yg2.V(O0)) {
                                u2 = vh7.G();
                            } else {
                                u2 = vh7.u2();
                            }
                            lqbVar2.k = new SpannableStringBuilder(u2).append((CharSequence) " ").append((CharSequence) O0.title);
                        }
                    }
                }
                this.j = lqbVar2;
                return lqbVar2;
            }
        }
        return lqbVar;
    }

    public final boolean h() {
        mpb mpbVar;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Document document;
        if (!this.e) {
            return false;
        }
        TL_stories.StoryItem storyItem = this.a;
        if (storyItem != null && (messageMedia = storyItem.media) != null && (document = messageMedia.getDocument()) != null) {
            for (int i = 0; i < document.attributes.size(); i++) {
                TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeVideo) && documentAttribute.nosound) {
                    return false;
                }
            }
            return true;
        }
        if (this.b == null) {
            return true;
        }
        return !mpbVar.c.Y;
    }

    public final boolean i(long j) {
        TL_stories.StoryItem storyItem = this.a;
        if (storyItem != null) {
            TLRPC.MessageMedia messageMedia = storyItem.media;
            if ((messageMedia instanceof TLRPC.TL_messageMediaVideoStream) && j == ((TLRPC.TL_messageMediaVideoStream) messageMedia).call.id) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean j() {
        String str;
        TLRPC.MessageMedia messageMedia;
        mpb mpbVar = this.b;
        if (mpbVar != null) {
            return mpbVar.s;
        }
        TL_stories.StoryItem storyItem = this.a;
        if (storyItem != null && (messageMedia = storyItem.media) != null && messageMedia.getDocument() != null) {
            TLRPC.Document document = this.a.media.getDocument();
            if (!vh7.W4(document) && !"video/mp4".equals(document.mime_type)) {
                return false;
            }
            return true;
        }
        TL_stories.StoryItem storyItem2 = this.a;
        if (storyItem2 == null || storyItem2.media != null || (str = storyItem2.attachPath) == null) {
            return false;
        }
        return str.toLowerCase().endsWith(".mp4");
    }

    public final void k(TL_stories.StoryItem storyItem) {
        boolean z;
        TLRPC.MessageMedia messageMedia;
        this.a = storyItem;
        this.j = null;
        this.i = null;
        this.b = null;
        this.d = storyItem instanceof TL_stories.TL_storyItemSkipped;
        this.e = j();
        TL_stories.StoryItem storyItem2 = this.a;
        if (storyItem2 != null && (messageMedia = storyItem2.media) != null && (messageMedia instanceof TLRPC.TL_messageMediaVideoStream)) {
            z = true;
        } else {
            z = false;
        }
        this.f = z;
    }

    public final void l() {
        SpannableStringBuilder valueOf;
        int i = 0;
        this.g = false;
        fn8 fn8Var = this.k;
        qm8 qm8Var = fn8Var.o0;
        en8 en8Var = fn8Var.s1;
        mpb mpbVar = en8Var.b;
        if (mpbVar != null) {
            CharSequence charSequence = mpbVar.c.C0;
            this.h = charSequence;
            CharSequence m = p24.m(charSequence, qm8Var.e0.getPaint().getFontMetricsInt(), false, null, 0);
            this.h = m;
            if (m == null) {
                valueOf = new SpannableStringBuilder();
            } else {
                valueOf = SpannableStringBuilder.valueOf(m);
            }
            TLRPC.User b2 = kq7.w1(fn8Var.g2).b2(Long.valueOf(fn8Var.f1));
            if (fn8Var.f1 < 0 || kq7.w1(fn8Var.g2).t5(b2)) {
                vh7.d(valueOf, true);
                return;
            }
            return;
        }
        TL_stories.StoryItem storyItem = en8Var.a;
        if (storyItem != null) {
            if (storyItem.translated && storyItem.translatedText != null && TextUtils.equals(storyItem.translatedLng, a8e.D0())) {
                this.g = true;
                TLRPC.TL_textWithEntities tL_textWithEntities = en8Var.a.translatedText;
                String str = tL_textWithEntities.text;
                this.h = str;
                CharSequence m2 = p24.m(str, qm8Var.e0.getPaint().getFontMetricsInt(), false, null, 0);
                this.h = m2;
                if (m2 != null && tL_textWithEntities.entities != null) {
                    SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(vh7.O5(new SpannableStringBuilder(tL_textWithEntities.text), tL_textWithEntities.entities, qm8Var.e0.getPaint().getFontMetricsInt(), false));
                    SpannableStringBuilder.valueOf(p24.m(valueOf2, qm8Var.e0.getPaint().getFontMetricsInt(), false, null, 0));
                    TLRPC.User b22 = kq7.w1(fn8Var.g2).b2(Long.valueOf(fn8Var.f1));
                    if (fn8Var.f1 < 0 || kq7.w1(fn8Var.g2).t5(b22)) {
                        i = 1;
                    }
                    if (i != 0) {
                        vh7.d(valueOf2, true);
                    }
                    vh7.b(valueOf2, tL_textWithEntities.entities, false, true, true, false, i ^ 1);
                    this.h = valueOf2;
                    return;
                }
                return;
            }
            String str2 = en8Var.a.caption;
            this.h = str2;
            CharSequence m3 = p24.m(str2, qm8Var.e0.getPaint().getFontMetricsInt(), false, null, 0);
            this.h = m3;
            if (m3 != null && en8Var.a.entities != null) {
                SpannableStringBuilder valueOf3 = SpannableStringBuilder.valueOf(vh7.O5(new SpannableStringBuilder(en8Var.a.caption), en8Var.a.entities, qm8Var.e0.getPaint().getFontMetricsInt(), false));
                SpannableStringBuilder.valueOf(p24.m(valueOf3, qm8Var.e0.getPaint().getFontMetricsInt(), false, null, 0));
                TLRPC.User b23 = kq7.w1(fn8Var.g2).b2(Long.valueOf(fn8Var.f1));
                if (fn8Var.f1 < 0 || kq7.w1(fn8Var.g2).t5(b23)) {
                    i = 1;
                }
                if (i != 0) {
                    vh7.d(valueOf3, true);
                }
                vh7.b(valueOf3, en8Var.a.entities, false, true, true, false, i ^ 1);
                this.h = valueOf3;
            }
        }
    }
}
