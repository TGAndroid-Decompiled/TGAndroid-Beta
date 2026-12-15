package defpackage;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import java.io.File;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class af8 {
    public TL_stories.StoryItem a = null;
    public xfb b = null;
    public TL_stories.StoryItem c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public CharSequence h;
    public wgb i;
    public wgb j;
    public final bf8 k;

    public af8(bf8 bf8Var) {
        this.k = bf8Var;
    }

    public final boolean a() {
        xfb xfbVar = this.b;
        if (xfbVar != null) {
            return xfbVar.c.H0;
        }
        TL_stories.StoryItem storyItem = this.a;
        if (storyItem != null) {
            if (!storyItem.noforwards) {
                if (storyItem.pinned) {
                    TLRPC.Chat M0 = ij7.s1(this.k.d2).M0(Long.valueOf(-storyItem.dialogId));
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
        bf8 bf8Var = this.k;
        af8 af8Var = bf8Var.p1;
        if (af8Var.a != null) {
            int i = (bf8Var.c1 > 0L ? 1 : (bf8Var.c1 == 0L ? 0 : -1));
            int i2 = bf8Var.d2;
            if (i > 0) {
                TLRPC.User X1 = ij7.s1(i2).X1(Long.valueOf(bf8Var.c1));
                if (klc.p(X1) != null) {
                    if (af8Var.f) {
                        return String.format(Locale.US, "https://t.me/%1$s/s/live", klc.p(X1));
                    }
                    return String.format(Locale.US, "https://t.me/%1$s/s/%2$s", klc.p(X1), Integer.valueOf(af8Var.a.id));
                }
                return null;
            }
            TLRPC.Chat M0 = ij7.s1(i2).M0(Long.valueOf(-bf8Var.c1));
            if (bf2.K(M0, false) == null) {
                return null;
            }
            if (af8Var.f) {
                return String.format(Locale.US, "https://t.me/%1$s/s/live", bf2.K(M0, false));
            }
            return String.format(Locale.US, "https://t.me/%1$s/s/%2$s", bf2.K(M0, false), Integer.valueOf(af8Var.a.id));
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
                return ms9.k(sb, this.a.media.photo.dc_id, "dc");
            } else if (messageMedia.document != null) {
                StringBuilder sb2 = new StringBuilder("doc#");
                sb2.append(this.a.media.document.id);
                sb2.append("at");
                return ms9.k(sb2, this.a.media.document.dc_id, "dc");
            } else {
                return "unknown";
            }
        } else if (this.b != null) {
            return "uploading from " + this.b.e;
        } else {
            return "unknown";
        }
    }

    public final wgb e() {
        TL_stories.StoryItem storyItem;
        TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio;
        wgb wgbVar = this.i;
        if (wgbVar == null && (storyItem = this.a) != null) {
            TLRPC.Document document = storyItem.music;
            wgb wgbVar2 = null;
            if (document != null && (tL_documentAttributeAudio = (TLRPC.TL_documentAttributeAudio) bm.W(TLRPC.TL_documentAttributeAudio.class, document.attributes)) != null) {
                String str = tL_documentAttributeAudio.title;
                String str2 = tL_documentAttributeAudio.performer;
                if (!TextUtils.isEmpty(str) || !TextUtils.isEmpty(str2)) {
                    wgbVar2 = new wgb();
                    wgbVar2.f = true;
                    wgbVar2.g = document;
                    if (TextUtils.isEmpty(str)) {
                        wgbVar2.k = new SpannableStringBuilder(wgb.d()).append((CharSequence) " ").append((CharSequence) str2);
                    } else if (TextUtils.isEmpty(str2)) {
                        wgbVar2.k = new SpannableStringBuilder(wgb.d()).append((CharSequence) " ").append((CharSequence) str);
                    } else {
                        SpannableStringBuilder append = new SpannableStringBuilder(wgb.d()).append((CharSequence) " ").append((CharSequence) str2);
                        wgbVar2.k = append;
                        int length = append.length();
                        wgbVar2.k.append((CharSequence) " ・ ");
                        wgbVar2.k.setSpan(new CharacterStyle(), length, wgbVar2.k.length(), 33);
                        wgbVar2.k.append((CharSequence) str);
                    }
                }
            }
            this.i = wgbVar2;
            return wgbVar2;
        }
        return wgbVar;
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
            bf8 bf8Var = this.k;
            if (messageMedia != null && messageMedia.getDocument() != null) {
                uf4.H(bf8Var.d2);
                File K = uf4.K(yfb.B(bf8Var.d2, this.a));
                if (K.exists()) {
                    return K;
                }
                TLRPC.Document document = this.a.media.document;
                if (document != null) {
                    File K2 = uf4.K(document);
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
                        File K3 = uf4.K(document3);
                        if (K3.exists()) {
                            return K3;
                        }
                    }
                }
                return uf4.K(this.a.media.getDocument());
            }
            TLRPC.MessageMedia messageMedia2 = this.a.media;
            if (messageMedia2 != null && (photo = messageMedia2.photo) != null) {
                TLRPC.PhotoSize x = uf4.x(photo.sizes, Integer.MAX_VALUE, false, null, false);
                uf4.H(bf8Var.d2);
                File L = uf4.L(x, null, true, true);
                if (!L.exists()) {
                    uf4.H(bf8Var.d2);
                    return uf4.L(x, null, false, true);
                }
                return L;
            }
        }
        return null;
    }

    public final wgb g() {
        ArrayList arrayList;
        TLRPC.Chat M0;
        CharSequence n2;
        TLRPC.Chat M02;
        CharSequence n22;
        CharSequence n23;
        String str;
        wgb wgbVar = this.j;
        if (wgbVar == null) {
            TL_stories.StoryItem storyItem = this.a;
            int i = 0;
            wgb wgbVar2 = null;
            if (storyItem != null) {
                int i2 = this.k.d2;
                if (storyItem.fwd_from != null) {
                    wgbVar2 = new wgb();
                    wgbVar2.a = i2;
                    TL_stories.StoryFwdHeader storyFwdHeader = storyItem.fwd_from;
                    TLRPC.Peer peer = storyFwdHeader.from;
                    if (peer != null) {
                        long n = ri3.n(peer);
                        wgbVar2.b = Long.valueOf(n);
                        if (n >= 0) {
                            wgbVar2.k = new SpannableStringBuilder(xa7.l6()).append((CharSequence) " ").append((CharSequence) klc.r(ij7.s1(i2).X1(Long.valueOf(n))));
                        } else {
                            TLRPC.Chat M03 = ij7.s1(i2).M0(Long.valueOf(-n));
                            if (bf2.V(M03)) {
                                n23 = xa7.F();
                            } else {
                                n23 = xa7.n2();
                            }
                            SpannableStringBuilder append = new SpannableStringBuilder(n23).append((CharSequence) " ");
                            if (M03 != null) {
                                str = M03.title;
                            } else {
                                str = "";
                            }
                            wgbVar2.k = append.append((CharSequence) str);
                        }
                    } else if (storyFwdHeader.from_name != null) {
                        wgbVar2.k = new SpannableStringBuilder(xa7.l6()).append((CharSequence) " ").append((CharSequence) storyItem.fwd_from.from_name);
                    }
                    wgbVar2.f = true;
                    TL_stories.StoryFwdHeader storyFwdHeader2 = storyItem.fwd_from;
                    if ((storyFwdHeader2.flags & 4) != 0) {
                        wgbVar2.c = Integer.valueOf(storyFwdHeader2.story_id);
                    }
                    wgbVar2.c();
                } else if (storyItem.media_areas != null) {
                    TL_stories.TL_mediaAreaChannelPost tL_mediaAreaChannelPost = null;
                    while (i < storyItem.media_areas.size()) {
                        if (storyItem.media_areas.get(i) instanceof TL_stories.TL_mediaAreaChannelPost) {
                            tL_mediaAreaChannelPost = (TL_stories.TL_mediaAreaChannelPost) storyItem.media_areas.get(i);
                        }
                        i++;
                    }
                    if (tL_mediaAreaChannelPost != null && (M02 = ij7.s1(i2).M0(Long.valueOf(tL_mediaAreaChannelPost.channel_id))) != null) {
                        wgbVar2 = new wgb();
                        wgbVar2.b = Long.valueOf(-M02.id);
                        wgbVar2.e = true;
                        wgbVar2.a = i2;
                        wgbVar2.f = true;
                        wgbVar2.d = Integer.valueOf(tL_mediaAreaChannelPost.msg_id);
                        if (bf2.V(M02)) {
                            n22 = xa7.F();
                        } else {
                            n22 = xa7.n2();
                        }
                        wgbVar2.k = new SpannableStringBuilder(n22).append((CharSequence) " ").append((CharSequence) M02.title);
                    }
                }
                this.j = wgbVar2;
                return wgbVar2;
            }
            xfb xfbVar = this.b;
            if (xfbVar != null) {
                whb whbVar = xfbVar.c;
                if (whbVar != null) {
                    if (whbVar.n) {
                        wgbVar2 = new wgb();
                        wgbVar2.k = whbVar.p;
                        String str2 = whbVar.s;
                        wgbVar2.l = str2;
                        wgbVar2.f = TextUtils.isEmpty(str2);
                    } else if (whbVar.u && (arrayList = whbVar.v) != null && arrayList.size() > 0) {
                        xa7 xa7Var = (xa7) whbVar.v.get(0);
                        long p = whb.p(xa7Var);
                        if (p < 0 && (M0 = ij7.s1(xa7Var.K1).M0(Long.valueOf(-p))) != null) {
                            wgbVar2 = new wgb();
                            wgbVar2.b = Long.valueOf(p);
                            wgbVar2.e = true;
                            wgbVar2.a = xa7Var.K1;
                            wgbVar2.f = true;
                            Boolean C = whb.C(xa7Var);
                            if (C != null) {
                                if (C.booleanValue()) {
                                    i = xa7Var.k.fwd_from.channel_post;
                                } else {
                                    i = xa7Var.f1();
                                }
                            }
                            wgbVar2.d = Integer.valueOf(i);
                            if (bf2.V(M0)) {
                                n2 = xa7.F();
                            } else {
                                n2 = xa7.n2();
                            }
                            wgbVar2.k = new SpannableStringBuilder(n2).append((CharSequence) " ").append((CharSequence) M0.title);
                        }
                    }
                }
                this.j = wgbVar2;
                return wgbVar2;
            }
        }
        return wgbVar;
    }

    public final boolean h() {
        xfb xfbVar;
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
        return !xfbVar.c.Y;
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
        xfb xfbVar = this.b;
        if (xfbVar != null) {
            return xfbVar.s;
        }
        TL_stories.StoryItem storyItem = this.a;
        if (storyItem != null && (messageMedia = storyItem.media) != null && messageMedia.getDocument() != null) {
            TLRPC.Document document = this.a.media.getDocument();
            if (!xa7.M4(document) && !"video/mp4".equals(document.mime_type)) {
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
        bf8 bf8Var = this.k;
        le8 le8Var = bf8Var.l0;
        af8 af8Var = bf8Var.p1;
        xfb xfbVar = af8Var.b;
        if (xfbVar != null) {
            CharSequence charSequence = xfbVar.c.C0;
            this.h = charSequence;
            CharSequence m = oy3.m(charSequence, le8Var.b0.getPaint().getFontMetricsInt(), false, null, 0);
            this.h = m;
            if (m == null) {
                valueOf = new SpannableStringBuilder();
            } else {
                valueOf = SpannableStringBuilder.valueOf(m);
            }
            TLRPC.User X1 = ij7.s1(bf8Var.d2).X1(Long.valueOf(bf8Var.c1));
            if (bf8Var.c1 < 0 || ij7.s1(bf8Var.d2).n5(X1)) {
                xa7.d(valueOf, true);
                return;
            }
            return;
        }
        TL_stories.StoryItem storyItem = af8Var.a;
        if (storyItem != null) {
            if (storyItem.translated && storyItem.translatedText != null && TextUtils.equals(storyItem.translatedLng, qdc.C0())) {
                this.g = true;
                TLRPC.TL_textWithEntities tL_textWithEntities = af8Var.a.translatedText;
                String str = tL_textWithEntities.text;
                this.h = str;
                CharSequence m2 = oy3.m(str, le8Var.b0.getPaint().getFontMetricsInt(), false, null, 0);
                this.h = m2;
                if (m2 != null && tL_textWithEntities.entities != null) {
                    SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(xa7.E5(new SpannableStringBuilder(tL_textWithEntities.text), tL_textWithEntities.entities, le8Var.b0.getPaint().getFontMetricsInt(), false));
                    SpannableStringBuilder.valueOf(oy3.m(valueOf2, le8Var.b0.getPaint().getFontMetricsInt(), false, null, 0));
                    TLRPC.User X12 = ij7.s1(bf8Var.d2).X1(Long.valueOf(bf8Var.c1));
                    if (bf8Var.c1 < 0 || ij7.s1(bf8Var.d2).n5(X12)) {
                        i = 1;
                    }
                    if (i != 0) {
                        xa7.d(valueOf2, true);
                    }
                    xa7.b(valueOf2, tL_textWithEntities.entities, false, true, true, false, i ^ 1);
                    this.h = valueOf2;
                    return;
                }
                return;
            }
            String str2 = af8Var.a.caption;
            this.h = str2;
            CharSequence m3 = oy3.m(str2, le8Var.b0.getPaint().getFontMetricsInt(), false, null, 0);
            this.h = m3;
            if (m3 != null && af8Var.a.entities != null) {
                SpannableStringBuilder valueOf3 = SpannableStringBuilder.valueOf(xa7.E5(new SpannableStringBuilder(af8Var.a.caption), af8Var.a.entities, le8Var.b0.getPaint().getFontMetricsInt(), false));
                SpannableStringBuilder.valueOf(oy3.m(valueOf3, le8Var.b0.getPaint().getFontMetricsInt(), false, null, 0));
                TLRPC.User X13 = ij7.s1(bf8Var.d2).X1(Long.valueOf(bf8Var.c1));
                if (bf8Var.c1 < 0 || ij7.s1(bf8Var.d2).n5(X13)) {
                    i = 1;
                }
                if (i != 0) {
                    xa7.d(valueOf3, true);
                }
                xa7.b(valueOf3, af8Var.a.entities, false, true, true, false, i ^ 1);
                this.h = valueOf3;
            }
        }
    }
}
