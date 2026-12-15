package defpackage;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import java.io.File;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class gf8 {
    public TL_stories.StoryItem a = null;
    public dgb b = null;
    public TL_stories.StoryItem c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public CharSequence h;
    public chb i;
    public chb j;
    public final hf8 k;

    public gf8(hf8 hf8Var) {
        this.k = hf8Var;
    }

    public final boolean a() {
        dgb dgbVar = this.b;
        if (dgbVar != null) {
            return dgbVar.c.H0;
        }
        TL_stories.StoryItem storyItem = this.a;
        if (storyItem != null) {
            if (!storyItem.noforwards) {
                if (storyItem.pinned) {
                    TLRPC.Chat M0 = oj7.s1(this.k.d2).M0(Long.valueOf(-storyItem.dialogId));
                    if (M0 != null && M0.noforwards) {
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
        hf8 hf8Var = this.k;
        gf8 gf8Var = hf8Var.p1;
        if (gf8Var.a != null) {
            int i = (hf8Var.c1 > 0L ? 1 : (hf8Var.c1 == 0L ? 0 : -1));
            int i2 = hf8Var.d2;
            if (i > 0) {
                TLRPC.User X1 = oj7.s1(i2).X1(Long.valueOf(hf8Var.c1));
                if (wlc.p(X1) != null) {
                    if (gf8Var.f) {
                        return String.format(Locale.US, "https://t.me/%1$s/s/live", wlc.p(X1));
                    }
                    return String.format(Locale.US, "https://t.me/%1$s/s/%2$s", wlc.p(X1), Integer.valueOf(gf8Var.a.id));
                }
                return null;
            }
            TLRPC.Chat M0 = oj7.s1(i2).M0(Long.valueOf(-hf8Var.c1));
            if (bf2.K(M0, false) == null) {
                return null;
            }
            if (gf8Var.f) {
                return String.format(Locale.US, "https://t.me/%1$s/s/live", bf2.K(M0, false));
            }
            return String.format(Locale.US, "https://t.me/%1$s/s/%2$s", bf2.K(M0, false), Integer.valueOf(gf8Var.a.id));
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
                return ss9.k(sb, this.a.media.photo.dc_id, "dc");
            } else if (messageMedia.document != null) {
                StringBuilder sb2 = new StringBuilder("doc#");
                sb2.append(this.a.media.document.id);
                sb2.append("at");
                return ss9.k(sb2, this.a.media.document.dc_id, "dc");
            } else {
                return "unknown";
            }
        } else if (this.b != null) {
            return "uploading from " + this.b.e;
        } else {
            return "unknown";
        }
    }

    public final chb e() {
        TL_stories.StoryItem storyItem;
        TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio;
        chb chbVar = this.i;
        if (chbVar == null && (storyItem = this.a) != null) {
            TLRPC.Document document = storyItem.music;
            chb chbVar2 = null;
            if (document != null && (tL_documentAttributeAudio = (TLRPC.TL_documentAttributeAudio) bm.W(TLRPC.TL_documentAttributeAudio.class, document.attributes)) != null) {
                String str = tL_documentAttributeAudio.title;
                String str2 = tL_documentAttributeAudio.performer;
                if (!TextUtils.isEmpty(str) || !TextUtils.isEmpty(str2)) {
                    chbVar2 = new chb();
                    chbVar2.f = true;
                    chbVar2.g = document;
                    if (TextUtils.isEmpty(str)) {
                        chbVar2.k = new SpannableStringBuilder(chb.d()).append((CharSequence) " ").append((CharSequence) str2);
                    } else if (TextUtils.isEmpty(str2)) {
                        chbVar2.k = new SpannableStringBuilder(chb.d()).append((CharSequence) " ").append((CharSequence) str);
                    } else {
                        SpannableStringBuilder append = new SpannableStringBuilder(chb.d()).append((CharSequence) " ").append((CharSequence) str2);
                        chbVar2.k = append;
                        int length = append.length();
                        chbVar2.k.append((CharSequence) " ・ ");
                        chbVar2.k.setSpan(new CharacterStyle(), length, chbVar2.k.length(), 33);
                        chbVar2.k.append((CharSequence) str);
                    }
                }
            }
            this.i = chbVar2;
            return chbVar2;
        }
        return chbVar;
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
            hf8 hf8Var = this.k;
            if (messageMedia != null && messageMedia.getDocument() != null) {
                xf4.H(hf8Var.d2);
                File K = xf4.K(egb.B(hf8Var.d2, this.a));
                if (K.exists()) {
                    return K;
                }
                TLRPC.Document document = this.a.media.document;
                if (document != null) {
                    File K2 = xf4.K(document);
                    if (K2.exists()) {
                        return K2;
                    }
                }
                ArrayList<TLRPC.Document> arrayList = this.a.media.alt_documents;
                int size = arrayList.size();
                while (i < size) {
                    TLRPC.Document document2 = arrayList.get(i);
                    i++;
                    TLRPC.Document document3 = document2;
                    if (document3 != null) {
                        File K3 = xf4.K(document3);
                        if (K3.exists()) {
                            return K3;
                        }
                    }
                }
                return xf4.K(this.a.media.getDocument());
            }
            TLRPC.MessageMedia messageMedia2 = this.a.media;
            if (messageMedia2 != null && (photo = messageMedia2.photo) != null) {
                TLRPC.PhotoSize x = xf4.x(photo.sizes, Integer.MAX_VALUE, false, null, false);
                xf4.H(hf8Var.d2);
                File L = xf4.L(x, null, true, true);
                if (!L.exists()) {
                    xf4.H(hf8Var.d2);
                    return xf4.L(x, null, false, true);
                }
                return L;
            }
        }
        return null;
    }

    public final chb g() {
        ArrayList arrayList;
        TLRPC.Chat M0;
        CharSequence n2;
        TLRPC.Chat M02;
        CharSequence n22;
        CharSequence n23;
        String str;
        chb chbVar = this.j;
        if (chbVar == null) {
            TL_stories.StoryItem storyItem = this.a;
            int i = 0;
            chb chbVar2 = null;
            if (storyItem != null) {
                int i2 = this.k.d2;
                if (storyItem.fwd_from != null) {
                    chbVar2 = new chb();
                    chbVar2.a = i2;
                    TL_stories.StoryFwdHeader storyFwdHeader = storyItem.fwd_from;
                    TLRPC.Peer peer = storyFwdHeader.from;
                    if (peer != null) {
                        long n = si3.n(peer);
                        chbVar2.b = Long.valueOf(n);
                        if (n >= 0) {
                            chbVar2.k = new SpannableStringBuilder(db7.l6()).append((CharSequence) " ").append((CharSequence) wlc.r(oj7.s1(i2).X1(Long.valueOf(n))));
                        } else {
                            TLRPC.Chat M03 = oj7.s1(i2).M0(Long.valueOf(-n));
                            if (bf2.V(M03)) {
                                n23 = db7.F();
                            } else {
                                n23 = db7.n2();
                            }
                            SpannableStringBuilder append = new SpannableStringBuilder(n23).append((CharSequence) " ");
                            if (M03 != null) {
                                str = M03.title;
                            } else {
                                str = "";
                            }
                            chbVar2.k = append.append((CharSequence) str);
                        }
                    } else if (storyFwdHeader.from_name != null) {
                        chbVar2.k = new SpannableStringBuilder(db7.l6()).append((CharSequence) " ").append((CharSequence) storyItem.fwd_from.from_name);
                    }
                    chbVar2.f = true;
                    TL_stories.StoryFwdHeader storyFwdHeader2 = storyItem.fwd_from;
                    if ((storyFwdHeader2.flags & 4) != 0) {
                        chbVar2.c = Integer.valueOf(storyFwdHeader2.story_id);
                    }
                    chbVar2.c();
                } else if (storyItem.media_areas != null) {
                    TL_stories.TL_mediaAreaChannelPost tL_mediaAreaChannelPost = null;
                    while (i < storyItem.media_areas.size()) {
                        if (storyItem.media_areas.get(i) instanceof TL_stories.TL_mediaAreaChannelPost) {
                            tL_mediaAreaChannelPost = (TL_stories.TL_mediaAreaChannelPost) storyItem.media_areas.get(i);
                        }
                        i++;
                    }
                    if (tL_mediaAreaChannelPost != null && (M02 = oj7.s1(i2).M0(Long.valueOf(tL_mediaAreaChannelPost.channel_id))) != null) {
                        chbVar2 = new chb();
                        chbVar2.b = Long.valueOf(-M02.id);
                        chbVar2.e = true;
                        chbVar2.a = i2;
                        chbVar2.f = true;
                        chbVar2.d = Integer.valueOf(tL_mediaAreaChannelPost.msg_id);
                        if (bf2.V(M02)) {
                            n22 = db7.F();
                        } else {
                            n22 = db7.n2();
                        }
                        chbVar2.k = new SpannableStringBuilder(n22).append((CharSequence) " ").append((CharSequence) M02.title);
                    }
                }
                this.j = chbVar2;
                return chbVar2;
            }
            dgb dgbVar = this.b;
            if (dgbVar != null) {
                iib iibVar = dgbVar.c;
                if (iibVar != null) {
                    if (iibVar.n) {
                        chbVar2 = new chb();
                        chbVar2.k = iibVar.p;
                        String str2 = iibVar.s;
                        chbVar2.l = str2;
                        chbVar2.f = TextUtils.isEmpty(str2);
                    } else if (iibVar.u && (arrayList = iibVar.v) != null && arrayList.size() > 0) {
                        db7 db7Var = (db7) iibVar.v.get(0);
                        long p = iib.p(db7Var);
                        if (p < 0 && (M0 = oj7.s1(db7Var.K1).M0(Long.valueOf(-p))) != null) {
                            chbVar2 = new chb();
                            chbVar2.b = Long.valueOf(p);
                            chbVar2.e = true;
                            chbVar2.a = db7Var.K1;
                            chbVar2.f = true;
                            Boolean C = iib.C(db7Var);
                            if (C != null) {
                                if (C.booleanValue()) {
                                    i = db7Var.k.fwd_from.channel_post;
                                } else {
                                    i = db7Var.f1();
                                }
                            }
                            chbVar2.d = Integer.valueOf(i);
                            if (bf2.V(M0)) {
                                n2 = db7.F();
                            } else {
                                n2 = db7.n2();
                            }
                            chbVar2.k = new SpannableStringBuilder(n2).append((CharSequence) " ").append((CharSequence) M0.title);
                        }
                    }
                }
                this.j = chbVar2;
                return chbVar2;
            }
        }
        return chbVar;
    }

    public final boolean h() {
        dgb dgbVar;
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
        return !dgbVar.c.Y;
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
        dgb dgbVar = this.b;
        if (dgbVar != null) {
            return dgbVar.s;
        }
        TL_stories.StoryItem storyItem = this.a;
        if (storyItem != null && (messageMedia = storyItem.media) != null && messageMedia.getDocument() != null) {
            TLRPC.Document document = this.a.media.getDocument();
            if (!db7.M4(document) && !"video/mp4".equals(document.mime_type)) {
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
        hf8 hf8Var = this.k;
        re8 re8Var = hf8Var.l0;
        gf8 gf8Var = hf8Var.p1;
        dgb dgbVar = gf8Var.b;
        if (dgbVar != null) {
            CharSequence charSequence = dgbVar.c.C0;
            this.h = charSequence;
            CharSequence m = ry3.m(charSequence, re8Var.b0.getPaint().getFontMetricsInt(), false, null, 0);
            this.h = m;
            if (m == null) {
                valueOf = new SpannableStringBuilder();
            } else {
                valueOf = SpannableStringBuilder.valueOf(m);
            }
            TLRPC.User X1 = oj7.s1(hf8Var.d2).X1(Long.valueOf(hf8Var.c1));
            if (hf8Var.c1 < 0 || oj7.s1(hf8Var.d2).n5(X1)) {
                db7.d(valueOf, true);
                return;
            }
            return;
        }
        TL_stories.StoryItem storyItem = gf8Var.a;
        if (storyItem != null) {
            if (storyItem.translated && storyItem.translatedText != null && TextUtils.equals(storyItem.translatedLng, bec.C0())) {
                this.g = true;
                TLRPC.TL_textWithEntities tL_textWithEntities = gf8Var.a.translatedText;
                String str = tL_textWithEntities.text;
                this.h = str;
                CharSequence m2 = ry3.m(str, re8Var.b0.getPaint().getFontMetricsInt(), false, null, 0);
                this.h = m2;
                if (m2 != null && tL_textWithEntities.entities != null) {
                    SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(db7.E5(new SpannableStringBuilder(tL_textWithEntities.text), tL_textWithEntities.entities, re8Var.b0.getPaint().getFontMetricsInt(), false));
                    SpannableStringBuilder.valueOf(ry3.m(valueOf2, re8Var.b0.getPaint().getFontMetricsInt(), false, null, 0));
                    TLRPC.User X12 = oj7.s1(hf8Var.d2).X1(Long.valueOf(hf8Var.c1));
                    if (hf8Var.c1 < 0 || oj7.s1(hf8Var.d2).n5(X12)) {
                        i = 1;
                    }
                    if (i != 0) {
                        db7.d(valueOf2, true);
                    }
                    db7.b(valueOf2, tL_textWithEntities.entities, false, true, true, false, i ^ 1);
                    this.h = valueOf2;
                    return;
                }
                return;
            }
            String str2 = gf8Var.a.caption;
            this.h = str2;
            CharSequence m3 = ry3.m(str2, re8Var.b0.getPaint().getFontMetricsInt(), false, null, 0);
            this.h = m3;
            if (m3 != null && gf8Var.a.entities != null) {
                SpannableStringBuilder valueOf3 = SpannableStringBuilder.valueOf(db7.E5(new SpannableStringBuilder(gf8Var.a.caption), gf8Var.a.entities, re8Var.b0.getPaint().getFontMetricsInt(), false));
                SpannableStringBuilder.valueOf(ry3.m(valueOf3, re8Var.b0.getPaint().getFontMetricsInt(), false, null, 0));
                TLRPC.User X13 = oj7.s1(hf8Var.d2).X1(Long.valueOf(hf8Var.c1));
                if (hf8Var.c1 < 0 || oj7.s1(hf8Var.d2).n5(X13)) {
                    i = 1;
                }
                if (i != 0) {
                    db7.d(valueOf3, true);
                }
                db7.b(valueOf3, gf8Var.a.entities, false, true, true, false, i ^ 1);
                this.h = valueOf3;
            }
        }
    }
}
