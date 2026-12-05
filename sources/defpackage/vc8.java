package defpackage;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import java.io.File;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class vc8 {
    public TL_stories.StoryItem a = null;
    public ldb b = null;
    public TL_stories.StoryItem c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public CharSequence h;
    public leb i;
    public leb j;
    public final wc8 k;

    public vc8(wc8 wc8Var) {
        this.k = wc8Var;
    }

    public final boolean a() {
        ldb ldbVar = this.b;
        if (ldbVar != null) {
            return ldbVar.c.H0;
        }
        TL_stories.StoryItem storyItem = this.a;
        if (storyItem != null) {
            if (!storyItem.noforwards) {
                if (storyItem.pinned) {
                    TLRPC.Chat M0 = kh7.s1(this.k.w2).M0(Long.valueOf(-storyItem.dialogId));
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
        wc8 wc8Var = this.k;
        vc8 vc8Var = wc8Var.I1;
        if (vc8Var.a != null) {
            int i = (wc8Var.v1 > 0L ? 1 : (wc8Var.v1 == 0L ? 0 : -1));
            int i2 = wc8Var.w2;
            if (i > 0) {
                TLRPC.User X1 = kh7.s1(i2).X1(Long.valueOf(wc8Var.v1));
                if (bjc.p(X1) != null) {
                    if (vc8Var.f) {
                        return String.format(Locale.US, "https://t.me/%1$s/s/live", bjc.p(X1));
                    }
                    return String.format(Locale.US, "https://t.me/%1$s/s/%2$s", bjc.p(X1), Integer.valueOf(vc8Var.a.id));
                }
                return null;
            }
            TLRPC.Chat M0 = kh7.s1(i2).M0(Long.valueOf(-wc8Var.v1));
            if (ne2.K(M0, false) == null) {
                return null;
            }
            if (vc8Var.f) {
                return String.format(Locale.US, "https://t.me/%1$s/s/live", ne2.K(M0, false));
            }
            return String.format(Locale.US, "https://t.me/%1$s/s/%2$s", ne2.K(M0, false), Integer.valueOf(vc8Var.a.id));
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
                return io9.k(sb, this.a.media.photo.dc_id, "dc");
            } else if (messageMedia.document != null) {
                StringBuilder sb2 = new StringBuilder("doc#");
                sb2.append(this.a.media.document.id);
                sb2.append("at");
                return io9.k(sb2, this.a.media.document.dc_id, "dc");
            } else {
                return "unknown";
            }
        } else if (this.b != null) {
            return "uploading from " + this.b.e;
        } else {
            return "unknown";
        }
    }

    public final leb e() {
        TL_stories.StoryItem storyItem;
        TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio;
        leb lebVar = this.i;
        if (lebVar == null && (storyItem = this.a) != null) {
            TLRPC.Document document = storyItem.music;
            leb lebVar2 = null;
            if (document != null && (tL_documentAttributeAudio = (TLRPC.TL_documentAttributeAudio) pl.W(TLRPC.TL_documentAttributeAudio.class, document.attributes)) != null) {
                String str = tL_documentAttributeAudio.title;
                String str2 = tL_documentAttributeAudio.performer;
                if (!TextUtils.isEmpty(str) || !TextUtils.isEmpty(str2)) {
                    lebVar2 = new leb();
                    lebVar2.f = true;
                    lebVar2.g = document;
                    if (TextUtils.isEmpty(str)) {
                        lebVar2.k = new SpannableStringBuilder(leb.d()).append((CharSequence) " ").append((CharSequence) str2);
                    } else if (TextUtils.isEmpty(str2)) {
                        lebVar2.k = new SpannableStringBuilder(leb.d()).append((CharSequence) " ").append((CharSequence) str);
                    } else {
                        SpannableStringBuilder append = new SpannableStringBuilder(leb.d()).append((CharSequence) " ").append((CharSequence) str2);
                        lebVar2.k = append;
                        int length = append.length();
                        lebVar2.k.append((CharSequence) " ・ ");
                        lebVar2.k.setSpan(new CharacterStyle(), length, lebVar2.k.length(), 33);
                        lebVar2.k.append((CharSequence) str);
                    }
                }
            }
            this.i = lebVar2;
            return lebVar2;
        }
        return lebVar;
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
            wc8 wc8Var = this.k;
            if (messageMedia != null && messageMedia.getDocument() != null) {
                ze4.H(wc8Var.w2);
                File K = ze4.K(mdb.B(wc8Var.w2, this.a));
                if (K.exists()) {
                    return K;
                }
                TLRPC.Document document = this.a.media.document;
                if (document != null) {
                    File K2 = ze4.K(document);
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
                        File K3 = ze4.K(document3);
                        if (K3.exists()) {
                            return K3;
                        }
                    }
                }
                return ze4.K(this.a.media.getDocument());
            }
            TLRPC.MessageMedia messageMedia2 = this.a.media;
            if (messageMedia2 != null && (photo = messageMedia2.photo) != null) {
                TLRPC.PhotoSize x = ze4.x(photo.sizes, Integer.MAX_VALUE, false, null, false);
                ze4.H(wc8Var.w2);
                File L = ze4.L(x, null, true, true);
                if (!L.exists()) {
                    ze4.H(wc8Var.w2);
                    return ze4.L(x, null, false, true);
                }
                return L;
            }
        }
        return null;
    }

    public final leb g() {
        ArrayList arrayList;
        TLRPC.Chat M0;
        CharSequence n2;
        TLRPC.Chat M02;
        CharSequence n22;
        CharSequence n23;
        String str;
        leb lebVar = this.j;
        if (lebVar == null) {
            TL_stories.StoryItem storyItem = this.a;
            int i = 0;
            leb lebVar2 = null;
            if (storyItem != null) {
                int i2 = this.k.w2;
                if (storyItem.fwd_from != null) {
                    lebVar2 = new leb();
                    lebVar2.a = i2;
                    TL_stories.StoryFwdHeader storyFwdHeader = storyItem.fwd_from;
                    TLRPC.Peer peer = storyFwdHeader.from;
                    if (peer != null) {
                        long n = uh3.n(peer);
                        lebVar2.b = Long.valueOf(n);
                        if (n >= 0) {
                            lebVar2.k = new SpannableStringBuilder(e97.i6()).append((CharSequence) " ").append((CharSequence) bjc.r(kh7.s1(i2).X1(Long.valueOf(n))));
                        } else {
                            TLRPC.Chat M03 = kh7.s1(i2).M0(Long.valueOf(-n));
                            if (ne2.V(M03)) {
                                n23 = e97.F();
                            } else {
                                n23 = e97.n2();
                            }
                            SpannableStringBuilder append = new SpannableStringBuilder(n23).append((CharSequence) " ");
                            if (M03 != null) {
                                str = M03.title;
                            } else {
                                str = "";
                            }
                            lebVar2.k = append.append((CharSequence) str);
                        }
                    } else if (storyFwdHeader.from_name != null) {
                        lebVar2.k = new SpannableStringBuilder(e97.i6()).append((CharSequence) " ").append((CharSequence) storyItem.fwd_from.from_name);
                    }
                    lebVar2.f = true;
                    TL_stories.StoryFwdHeader storyFwdHeader2 = storyItem.fwd_from;
                    if ((storyFwdHeader2.flags & 4) != 0) {
                        lebVar2.c = Integer.valueOf(storyFwdHeader2.story_id);
                    }
                    lebVar2.c();
                } else if (storyItem.media_areas != null) {
                    TL_stories.TL_mediaAreaChannelPost tL_mediaAreaChannelPost = null;
                    while (i < storyItem.media_areas.size()) {
                        if (storyItem.media_areas.get(i) instanceof TL_stories.TL_mediaAreaChannelPost) {
                            tL_mediaAreaChannelPost = (TL_stories.TL_mediaAreaChannelPost) storyItem.media_areas.get(i);
                        }
                        i++;
                    }
                    if (tL_mediaAreaChannelPost != null && (M02 = kh7.s1(i2).M0(Long.valueOf(tL_mediaAreaChannelPost.channel_id))) != null) {
                        lebVar2 = new leb();
                        lebVar2.b = Long.valueOf(-M02.id);
                        lebVar2.e = true;
                        lebVar2.a = i2;
                        lebVar2.f = true;
                        lebVar2.d = Integer.valueOf(tL_mediaAreaChannelPost.msg_id);
                        if (ne2.V(M02)) {
                            n22 = e97.F();
                        } else {
                            n22 = e97.n2();
                        }
                        lebVar2.k = new SpannableStringBuilder(n22).append((CharSequence) " ").append((CharSequence) M02.title);
                    }
                }
                this.j = lebVar2;
                return lebVar2;
            }
            ldb ldbVar = this.b;
            if (ldbVar != null) {
                lfb lfbVar = ldbVar.c;
                if (lfbVar != null) {
                    if (lfbVar.n) {
                        lebVar2 = new leb();
                        lebVar2.k = lfbVar.p;
                        String str2 = lfbVar.s;
                        lebVar2.l = str2;
                        lebVar2.f = TextUtils.isEmpty(str2);
                    } else if (lfbVar.u && (arrayList = lfbVar.v) != null && arrayList.size() > 0) {
                        e97 e97Var = (e97) lfbVar.v.get(0);
                        long p = lfb.p(e97Var);
                        if (p < 0 && (M0 = kh7.s1(e97Var.K1).M0(Long.valueOf(-p))) != null) {
                            lebVar2 = new leb();
                            lebVar2.b = Long.valueOf(p);
                            lebVar2.e = true;
                            lebVar2.a = e97Var.K1;
                            lebVar2.f = true;
                            Boolean C = lfb.C(e97Var);
                            if (C != null) {
                                if (C.booleanValue()) {
                                    i = e97Var.k.fwd_from.channel_post;
                                } else {
                                    i = e97Var.f1();
                                }
                            }
                            lebVar2.d = Integer.valueOf(i);
                            if (ne2.V(M0)) {
                                n2 = e97.F();
                            } else {
                                n2 = e97.n2();
                            }
                            lebVar2.k = new SpannableStringBuilder(n2).append((CharSequence) " ").append((CharSequence) M0.title);
                        }
                    }
                }
                this.j = lebVar2;
                return lebVar2;
            }
        }
        return lebVar;
    }

    public final boolean h() {
        ldb ldbVar;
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
        return !ldbVar.c.Y;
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
        ldb ldbVar = this.b;
        if (ldbVar != null) {
            return ldbVar.s;
        }
        TL_stories.StoryItem storyItem = this.a;
        if (storyItem != null && (messageMedia = storyItem.media) != null && messageMedia.getDocument() != null) {
            TLRPC.Document document = this.a.media.getDocument();
            if (!e97.K4(document) && !"video/mp4".equals(document.mime_type)) {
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
        wc8 wc8Var = this.k;
        hc8 hc8Var = wc8Var.E0;
        vc8 vc8Var = wc8Var.I1;
        ldb ldbVar = vc8Var.b;
        if (ldbVar != null) {
            CharSequence charSequence = ldbVar.c.C0;
            this.h = charSequence;
            CharSequence m = ux3.m(charSequence, hc8Var.b0.getPaint().getFontMetricsInt(), false, null, 0);
            this.h = m;
            if (m == null) {
                valueOf = new SpannableStringBuilder();
            } else {
                valueOf = SpannableStringBuilder.valueOf(m);
            }
            TLRPC.User X1 = kh7.s1(wc8Var.w2).X1(Long.valueOf(wc8Var.v1));
            if (wc8Var.v1 < 0 || kh7.s1(wc8Var.w2).n5(X1)) {
                e97.d(valueOf, true);
                return;
            }
            return;
        }
        TL_stories.StoryItem storyItem = vc8Var.a;
        if (storyItem != null) {
            if (storyItem.translated && storyItem.translatedText != null && TextUtils.equals(storyItem.translatedLng, dbc.C0())) {
                this.g = true;
                TLRPC.TL_textWithEntities tL_textWithEntities = vc8Var.a.translatedText;
                String str = tL_textWithEntities.text;
                this.h = str;
                CharSequence m2 = ux3.m(str, hc8Var.b0.getPaint().getFontMetricsInt(), false, null, 0);
                this.h = m2;
                if (m2 != null && tL_textWithEntities.entities != null) {
                    SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(e97.C5(new SpannableStringBuilder(tL_textWithEntities.text), tL_textWithEntities.entities, hc8Var.b0.getPaint().getFontMetricsInt(), false));
                    SpannableStringBuilder.valueOf(ux3.m(valueOf2, hc8Var.b0.getPaint().getFontMetricsInt(), false, null, 0));
                    TLRPC.User X12 = kh7.s1(wc8Var.w2).X1(Long.valueOf(wc8Var.v1));
                    if (wc8Var.v1 < 0 || kh7.s1(wc8Var.w2).n5(X12)) {
                        i = 1;
                    }
                    if (i != 0) {
                        e97.d(valueOf2, true);
                    }
                    e97.b(valueOf2, tL_textWithEntities.entities, false, true, true, false, i ^ 1);
                    this.h = valueOf2;
                    return;
                }
                return;
            }
            String str2 = vc8Var.a.caption;
            this.h = str2;
            CharSequence m3 = ux3.m(str2, hc8Var.b0.getPaint().getFontMetricsInt(), false, null, 0);
            this.h = m3;
            if (m3 != null && vc8Var.a.entities != null) {
                SpannableStringBuilder valueOf3 = SpannableStringBuilder.valueOf(e97.C5(new SpannableStringBuilder(vc8Var.a.caption), vc8Var.a.entities, hc8Var.b0.getPaint().getFontMetricsInt(), false));
                SpannableStringBuilder.valueOf(ux3.m(valueOf3, hc8Var.b0.getPaint().getFontMetricsInt(), false, null, 0));
                TLRPC.User X13 = kh7.s1(wc8Var.w2).X1(Long.valueOf(wc8Var.v1));
                if (wc8Var.v1 < 0 || kh7.s1(wc8Var.w2).n5(X13)) {
                    i = 1;
                }
                if (i != 0) {
                    e97.d(valueOf3, true);
                }
                e97.b(valueOf3, vc8Var.a.entities, false, true, true, false, i ^ 1);
                this.h = valueOf3;
            }
        }
    }
}
