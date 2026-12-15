package defpackage;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import java.io.File;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class df8 {
    public TL_stories.StoryItem a = null;
    public agb b = null;
    public TL_stories.StoryItem c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public CharSequence h;
    public zgb i;
    public zgb j;
    public final ef8 k;

    public df8(ef8 ef8Var) {
        this.k = ef8Var;
    }

    public final boolean a() {
        agb agbVar = this.b;
        if (agbVar != null) {
            return agbVar.c.H0;
        }
        TL_stories.StoryItem storyItem = this.a;
        if (storyItem != null) {
            if (!storyItem.noforwards) {
                if (storyItem.pinned) {
                    TLRPC.Chat M0 = lj7.s1(this.k.d2).M0(Long.valueOf(-storyItem.dialogId));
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
        ef8 ef8Var = this.k;
        df8 df8Var = ef8Var.p1;
        if (df8Var.a != null) {
            int i = (ef8Var.c1 > 0L ? 1 : (ef8Var.c1 == 0L ? 0 : -1));
            int i2 = ef8Var.d2;
            if (i > 0) {
                TLRPC.User X1 = lj7.s1(i2).X1(Long.valueOf(ef8Var.c1));
                if (rlc.p(X1) != null) {
                    if (df8Var.f) {
                        return String.format(Locale.US, "https://t.me/%1$s/s/live", rlc.p(X1));
                    }
                    return String.format(Locale.US, "https://t.me/%1$s/s/%2$s", rlc.p(X1), Integer.valueOf(df8Var.a.id));
                }
                return null;
            }
            TLRPC.Chat M0 = lj7.s1(i2).M0(Long.valueOf(-ef8Var.c1));
            if (bf2.K(M0, false) == null) {
                return null;
            }
            if (df8Var.f) {
                return String.format(Locale.US, "https://t.me/%1$s/s/live", bf2.K(M0, false));
            }
            return String.format(Locale.US, "https://t.me/%1$s/s/%2$s", bf2.K(M0, false), Integer.valueOf(df8Var.a.id));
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
                return ps9.k(sb, this.a.media.photo.dc_id, "dc");
            } else if (messageMedia.document != null) {
                StringBuilder sb2 = new StringBuilder("doc#");
                sb2.append(this.a.media.document.id);
                sb2.append("at");
                return ps9.k(sb2, this.a.media.document.dc_id, "dc");
            } else {
                return "unknown";
            }
        } else if (this.b != null) {
            return "uploading from " + this.b.e;
        } else {
            return "unknown";
        }
    }

    public final zgb e() {
        TL_stories.StoryItem storyItem;
        TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio;
        zgb zgbVar = this.i;
        if (zgbVar == null && (storyItem = this.a) != null) {
            TLRPC.Document document = storyItem.music;
            zgb zgbVar2 = null;
            if (document != null && (tL_documentAttributeAudio = (TLRPC.TL_documentAttributeAudio) bm.W(TLRPC.TL_documentAttributeAudio.class, document.attributes)) != null) {
                String str = tL_documentAttributeAudio.title;
                String str2 = tL_documentAttributeAudio.performer;
                if (!TextUtils.isEmpty(str) || !TextUtils.isEmpty(str2)) {
                    zgbVar2 = new zgb();
                    zgbVar2.f = true;
                    zgbVar2.g = document;
                    if (TextUtils.isEmpty(str)) {
                        zgbVar2.k = new SpannableStringBuilder(zgb.d()).append((CharSequence) " ").append((CharSequence) str2);
                    } else if (TextUtils.isEmpty(str2)) {
                        zgbVar2.k = new SpannableStringBuilder(zgb.d()).append((CharSequence) " ").append((CharSequence) str);
                    } else {
                        SpannableStringBuilder append = new SpannableStringBuilder(zgb.d()).append((CharSequence) " ").append((CharSequence) str2);
                        zgbVar2.k = append;
                        int length = append.length();
                        zgbVar2.k.append((CharSequence) " ・ ");
                        zgbVar2.k.setSpan(new CharacterStyle(), length, zgbVar2.k.length(), 33);
                        zgbVar2.k.append((CharSequence) str);
                    }
                }
            }
            this.i = zgbVar2;
            return zgbVar2;
        }
        return zgbVar;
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
            ef8 ef8Var = this.k;
            if (messageMedia != null && messageMedia.getDocument() != null) {
                wf4.H(ef8Var.d2);
                File K = wf4.K(bgb.B(ef8Var.d2, this.a));
                if (K.exists()) {
                    return K;
                }
                TLRPC.Document document = this.a.media.document;
                if (document != null) {
                    File K2 = wf4.K(document);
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
                        File K3 = wf4.K(document3);
                        if (K3.exists()) {
                            return K3;
                        }
                    }
                }
                return wf4.K(this.a.media.getDocument());
            }
            TLRPC.MessageMedia messageMedia2 = this.a.media;
            if (messageMedia2 != null && (photo = messageMedia2.photo) != null) {
                TLRPC.PhotoSize x = wf4.x(photo.sizes, Integer.MAX_VALUE, false, null, false);
                wf4.H(ef8Var.d2);
                File L = wf4.L(x, null, true, true);
                if (!L.exists()) {
                    wf4.H(ef8Var.d2);
                    return wf4.L(x, null, false, true);
                }
                return L;
            }
        }
        return null;
    }

    public final zgb g() {
        ArrayList arrayList;
        TLRPC.Chat M0;
        CharSequence n2;
        TLRPC.Chat M02;
        CharSequence n22;
        CharSequence n23;
        String str;
        zgb zgbVar = this.j;
        if (zgbVar == null) {
            TL_stories.StoryItem storyItem = this.a;
            int i = 0;
            zgb zgbVar2 = null;
            if (storyItem != null) {
                int i2 = this.k.d2;
                if (storyItem.fwd_from != null) {
                    zgbVar2 = new zgb();
                    zgbVar2.a = i2;
                    TL_stories.StoryFwdHeader storyFwdHeader = storyItem.fwd_from;
                    TLRPC.Peer peer = storyFwdHeader.from;
                    if (peer != null) {
                        long n = si3.n(peer);
                        zgbVar2.b = Long.valueOf(n);
                        if (n >= 0) {
                            zgbVar2.k = new SpannableStringBuilder(ab7.l6()).append((CharSequence) " ").append((CharSequence) rlc.r(lj7.s1(i2).X1(Long.valueOf(n))));
                        } else {
                            TLRPC.Chat M03 = lj7.s1(i2).M0(Long.valueOf(-n));
                            if (bf2.V(M03)) {
                                n23 = ab7.F();
                            } else {
                                n23 = ab7.n2();
                            }
                            SpannableStringBuilder append = new SpannableStringBuilder(n23).append((CharSequence) " ");
                            if (M03 != null) {
                                str = M03.title;
                            } else {
                                str = "";
                            }
                            zgbVar2.k = append.append((CharSequence) str);
                        }
                    } else if (storyFwdHeader.from_name != null) {
                        zgbVar2.k = new SpannableStringBuilder(ab7.l6()).append((CharSequence) " ").append((CharSequence) storyItem.fwd_from.from_name);
                    }
                    zgbVar2.f = true;
                    TL_stories.StoryFwdHeader storyFwdHeader2 = storyItem.fwd_from;
                    if ((storyFwdHeader2.flags & 4) != 0) {
                        zgbVar2.c = Integer.valueOf(storyFwdHeader2.story_id);
                    }
                    zgbVar2.c();
                } else if (storyItem.media_areas != null) {
                    TL_stories.TL_mediaAreaChannelPost tL_mediaAreaChannelPost = null;
                    while (i < storyItem.media_areas.size()) {
                        if (storyItem.media_areas.get(i) instanceof TL_stories.TL_mediaAreaChannelPost) {
                            tL_mediaAreaChannelPost = (TL_stories.TL_mediaAreaChannelPost) storyItem.media_areas.get(i);
                        }
                        i++;
                    }
                    if (tL_mediaAreaChannelPost != null && (M02 = lj7.s1(i2).M0(Long.valueOf(tL_mediaAreaChannelPost.channel_id))) != null) {
                        zgbVar2 = new zgb();
                        zgbVar2.b = Long.valueOf(-M02.id);
                        zgbVar2.e = true;
                        zgbVar2.a = i2;
                        zgbVar2.f = true;
                        zgbVar2.d = Integer.valueOf(tL_mediaAreaChannelPost.msg_id);
                        if (bf2.V(M02)) {
                            n22 = ab7.F();
                        } else {
                            n22 = ab7.n2();
                        }
                        zgbVar2.k = new SpannableStringBuilder(n22).append((CharSequence) " ").append((CharSequence) M02.title);
                    }
                }
                this.j = zgbVar2;
                return zgbVar2;
            }
            agb agbVar = this.b;
            if (agbVar != null) {
                dib dibVar = agbVar.c;
                if (dibVar != null) {
                    if (dibVar.n) {
                        zgbVar2 = new zgb();
                        zgbVar2.k = dibVar.p;
                        String str2 = dibVar.s;
                        zgbVar2.l = str2;
                        zgbVar2.f = TextUtils.isEmpty(str2);
                    } else if (dibVar.u && (arrayList = dibVar.v) != null && arrayList.size() > 0) {
                        ab7 ab7Var = (ab7) dibVar.v.get(0);
                        long p = dib.p(ab7Var);
                        if (p < 0 && (M0 = lj7.s1(ab7Var.K1).M0(Long.valueOf(-p))) != null) {
                            zgbVar2 = new zgb();
                            zgbVar2.b = Long.valueOf(p);
                            zgbVar2.e = true;
                            zgbVar2.a = ab7Var.K1;
                            zgbVar2.f = true;
                            Boolean C = dib.C(ab7Var);
                            if (C != null) {
                                if (C.booleanValue()) {
                                    i = ab7Var.k.fwd_from.channel_post;
                                } else {
                                    i = ab7Var.f1();
                                }
                            }
                            zgbVar2.d = Integer.valueOf(i);
                            if (bf2.V(M0)) {
                                n2 = ab7.F();
                            } else {
                                n2 = ab7.n2();
                            }
                            zgbVar2.k = new SpannableStringBuilder(n2).append((CharSequence) " ").append((CharSequence) M0.title);
                        }
                    }
                }
                this.j = zgbVar2;
                return zgbVar2;
            }
        }
        return zgbVar;
    }

    public final boolean h() {
        agb agbVar;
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
        return !agbVar.c.Y;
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
        agb agbVar = this.b;
        if (agbVar != null) {
            return agbVar.s;
        }
        TL_stories.StoryItem storyItem = this.a;
        if (storyItem != null && (messageMedia = storyItem.media) != null && messageMedia.getDocument() != null) {
            TLRPC.Document document = this.a.media.getDocument();
            if (!ab7.M4(document) && !"video/mp4".equals(document.mime_type)) {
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
        ef8 ef8Var = this.k;
        oe8 oe8Var = ef8Var.l0;
        df8 df8Var = ef8Var.p1;
        agb agbVar = df8Var.b;
        if (agbVar != null) {
            CharSequence charSequence = agbVar.c.C0;
            this.h = charSequence;
            CharSequence m = qy3.m(charSequence, oe8Var.b0.getPaint().getFontMetricsInt(), false, null, 0);
            this.h = m;
            if (m == null) {
                valueOf = new SpannableStringBuilder();
            } else {
                valueOf = SpannableStringBuilder.valueOf(m);
            }
            TLRPC.User X1 = lj7.s1(ef8Var.d2).X1(Long.valueOf(ef8Var.c1));
            if (ef8Var.c1 < 0 || lj7.s1(ef8Var.d2).n5(X1)) {
                ab7.d(valueOf, true);
                return;
            }
            return;
        }
        TL_stories.StoryItem storyItem = df8Var.a;
        if (storyItem != null) {
            if (storyItem.translated && storyItem.translatedText != null && TextUtils.equals(storyItem.translatedLng, xdc.C0())) {
                this.g = true;
                TLRPC.TL_textWithEntities tL_textWithEntities = df8Var.a.translatedText;
                String str = tL_textWithEntities.text;
                this.h = str;
                CharSequence m2 = qy3.m(str, oe8Var.b0.getPaint().getFontMetricsInt(), false, null, 0);
                this.h = m2;
                if (m2 != null && tL_textWithEntities.entities != null) {
                    SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(ab7.E5(new SpannableStringBuilder(tL_textWithEntities.text), tL_textWithEntities.entities, oe8Var.b0.getPaint().getFontMetricsInt(), false));
                    SpannableStringBuilder.valueOf(qy3.m(valueOf2, oe8Var.b0.getPaint().getFontMetricsInt(), false, null, 0));
                    TLRPC.User X12 = lj7.s1(ef8Var.d2).X1(Long.valueOf(ef8Var.c1));
                    if (ef8Var.c1 < 0 || lj7.s1(ef8Var.d2).n5(X12)) {
                        i = 1;
                    }
                    if (i != 0) {
                        ab7.d(valueOf2, true);
                    }
                    ab7.b(valueOf2, tL_textWithEntities.entities, false, true, true, false, i ^ 1);
                    this.h = valueOf2;
                    return;
                }
                return;
            }
            String str2 = df8Var.a.caption;
            this.h = str2;
            CharSequence m3 = qy3.m(str2, oe8Var.b0.getPaint().getFontMetricsInt(), false, null, 0);
            this.h = m3;
            if (m3 != null && df8Var.a.entities != null) {
                SpannableStringBuilder valueOf3 = SpannableStringBuilder.valueOf(ab7.E5(new SpannableStringBuilder(df8Var.a.caption), df8Var.a.entities, oe8Var.b0.getPaint().getFontMetricsInt(), false));
                SpannableStringBuilder.valueOf(qy3.m(valueOf3, oe8Var.b0.getPaint().getFontMetricsInt(), false, null, 0));
                TLRPC.User X13 = lj7.s1(ef8Var.d2).X1(Long.valueOf(ef8Var.c1));
                if (ef8Var.c1 < 0 || lj7.s1(ef8Var.d2).n5(X13)) {
                    i = 1;
                }
                if (i != 0) {
                    ab7.d(valueOf3, true);
                }
                ab7.b(valueOf3, df8Var.a.entities, false, true, true, false, i ^ 1);
                this.h = valueOf3;
            }
        }
    }
}
