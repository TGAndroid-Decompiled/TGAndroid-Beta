package defpackage;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import java.io.File;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class l88 {
    public TL_stories.StoryItem a = null;
    public r8b b = null;
    public TL_stories.StoryItem c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public CharSequence h;
    public q9b i;
    public q9b j;
    public final m88 k;

    public l88(m88 m88Var) {
        this.k = m88Var;
    }

    public final boolean a() {
        r8b r8bVar = this.b;
        if (r8bVar != null) {
            return r8bVar.c.H0;
        }
        TL_stories.StoryItem storyItem = this.a;
        if (storyItem != null) {
            if (!storyItem.noforwards) {
                if (storyItem.pinned) {
                    TLRPC.Chat M0 = ce7.s1(this.k.m2).M0(Long.valueOf(-storyItem.dialogId));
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
        m88 m88Var = this.k;
        l88 l88Var = m88Var.y1;
        if (l88Var.a != null) {
            int i = (m88Var.l1 > 0L ? 1 : (m88Var.l1 == 0L ? 0 : -1));
            int i2 = m88Var.m2;
            if (i > 0) {
                TLRPC.User X1 = ce7.s1(i2).X1(Long.valueOf(m88Var.l1));
                if (cec.p(X1) != null) {
                    if (l88Var.f) {
                        return String.format(Locale.US, "https://t.me/%1$s/s/live", cec.p(X1));
                    }
                    return String.format(Locale.US, "https://t.me/%1$s/s/%2$s", cec.p(X1), Integer.valueOf(l88Var.a.id));
                }
                return null;
            }
            TLRPC.Chat M0 = ce7.s1(i2).M0(Long.valueOf(-m88Var.l1));
            if (fd2.K(M0, false) == null) {
                return null;
            }
            if (l88Var.f) {
                return String.format(Locale.US, "https://t.me/%1$s/s/live", fd2.K(M0, false));
            }
            return String.format(Locale.US, "https://t.me/%1$s/s/%2$s", fd2.K(M0, false), Integer.valueOf(l88Var.a.id));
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
                return ck9.l(sb, this.a.media.photo.dc_id, "dc");
            } else if (messageMedia.document != null) {
                StringBuilder sb2 = new StringBuilder("doc#");
                sb2.append(this.a.media.document.id);
                sb2.append("at");
                return ck9.l(sb2, this.a.media.document.dc_id, "dc");
            } else {
                return "unknown";
            }
        } else if (this.b != null) {
            return "uploading from " + this.b.e;
        } else {
            return "unknown";
        }
    }

    public final q9b e() {
        TL_stories.StoryItem storyItem;
        TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio;
        q9b q9bVar = this.i;
        if (q9bVar == null && (storyItem = this.a) != null) {
            TLRPC.Document document = storyItem.music;
            q9b q9bVar2 = null;
            if (document != null && (tL_documentAttributeAudio = (TLRPC.TL_documentAttributeAudio) gl.W(TLRPC.TL_documentAttributeAudio.class, document.attributes)) != null) {
                String str = tL_documentAttributeAudio.title;
                String str2 = tL_documentAttributeAudio.performer;
                if (!TextUtils.isEmpty(str) || !TextUtils.isEmpty(str2)) {
                    q9bVar2 = new q9b();
                    q9bVar2.f = true;
                    q9bVar2.g = document;
                    if (TextUtils.isEmpty(str)) {
                        q9bVar2.k = new SpannableStringBuilder(q9b.d()).append((CharSequence) " ").append((CharSequence) str2);
                    } else if (TextUtils.isEmpty(str2)) {
                        q9bVar2.k = new SpannableStringBuilder(q9b.d()).append((CharSequence) " ").append((CharSequence) str);
                    } else {
                        SpannableStringBuilder append = new SpannableStringBuilder(q9b.d()).append((CharSequence) " ").append((CharSequence) str2);
                        q9bVar2.k = append;
                        int length = append.length();
                        q9bVar2.k.append((CharSequence) " ・ ");
                        q9bVar2.k.setSpan(new CharacterStyle(), length, q9bVar2.k.length(), 33);
                        q9bVar2.k.append((CharSequence) str);
                    }
                }
            }
            this.i = q9bVar2;
            return q9bVar2;
        }
        return q9bVar;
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
            m88 m88Var = this.k;
            if (messageMedia != null && messageMedia.getDocument() != null) {
                tc4.H(m88Var.m2);
                File J = tc4.J(s8b.B(m88Var.m2, this.a));
                if (J.exists()) {
                    return J;
                }
                TLRPC.Document document = this.a.media.document;
                if (document != null) {
                    File J2 = tc4.J(document);
                    if (J2.exists()) {
                        return J2;
                    }
                }
                ArrayList<TLRPC.Document> arrayList = this.a.media.alt_documents;
                int size = arrayList.size();
                while (i < size) {
                    TLRPC.Document document2 = arrayList.get(i);
                    i++;
                    TLRPC.Document document3 = document2;
                    if (document3 != null) {
                        File J3 = tc4.J(document3);
                        if (J3.exists()) {
                            return J3;
                        }
                    }
                }
                return tc4.J(this.a.media.getDocument());
            }
            TLRPC.MessageMedia messageMedia2 = this.a.media;
            if (messageMedia2 != null && (photo = messageMedia2.photo) != null) {
                TLRPC.PhotoSize x = tc4.x(photo.sizes, Integer.MAX_VALUE, false, null, false);
                tc4.H(m88Var.m2);
                File K = tc4.K(x, null, true, true);
                if (!K.exists()) {
                    tc4.H(m88Var.m2);
                    return tc4.K(x, null, false, true);
                }
                return K;
            }
        }
        return null;
    }

    public final q9b g() {
        ArrayList arrayList;
        TLRPC.Chat M0;
        CharSequence m2;
        TLRPC.Chat M02;
        CharSequence m22;
        CharSequence m23;
        String str;
        q9b q9bVar = this.j;
        if (q9bVar == null) {
            TL_stories.StoryItem storyItem = this.a;
            int i = 0;
            q9b q9bVar2 = null;
            if (storyItem != null) {
                int i2 = this.k.m2;
                if (storyItem.fwd_from != null) {
                    q9bVar2 = new q9b();
                    q9bVar2.a = i2;
                    TL_stories.StoryFwdHeader storyFwdHeader = storyItem.fwd_from;
                    TLRPC.Peer peer = storyFwdHeader.from;
                    if (peer != null) {
                        long n = fg3.n(peer);
                        q9bVar2.b = Long.valueOf(n);
                        if (n >= 0) {
                            q9bVar2.k = new SpannableStringBuilder(y57.g6()).append((CharSequence) " ").append((CharSequence) cec.r(ce7.s1(i2).X1(Long.valueOf(n))));
                        } else {
                            TLRPC.Chat M03 = ce7.s1(i2).M0(Long.valueOf(-n));
                            if (fd2.V(M03)) {
                                m23 = y57.F();
                            } else {
                                m23 = y57.m2();
                            }
                            SpannableStringBuilder append = new SpannableStringBuilder(m23).append((CharSequence) " ");
                            if (M03 != null) {
                                str = M03.title;
                            } else {
                                str = "";
                            }
                            q9bVar2.k = append.append((CharSequence) str);
                        }
                    } else if (storyFwdHeader.from_name != null) {
                        q9bVar2.k = new SpannableStringBuilder(y57.g6()).append((CharSequence) " ").append((CharSequence) storyItem.fwd_from.from_name);
                    }
                    q9bVar2.f = true;
                    TL_stories.StoryFwdHeader storyFwdHeader2 = storyItem.fwd_from;
                    if ((storyFwdHeader2.flags & 4) != 0) {
                        q9bVar2.c = Integer.valueOf(storyFwdHeader2.story_id);
                    }
                    q9bVar2.c();
                } else if (storyItem.media_areas != null) {
                    TL_stories.TL_mediaAreaChannelPost tL_mediaAreaChannelPost = null;
                    while (i < storyItem.media_areas.size()) {
                        if (storyItem.media_areas.get(i) instanceof TL_stories.TL_mediaAreaChannelPost) {
                            tL_mediaAreaChannelPost = (TL_stories.TL_mediaAreaChannelPost) storyItem.media_areas.get(i);
                        }
                        i++;
                    }
                    if (tL_mediaAreaChannelPost != null && (M02 = ce7.s1(i2).M0(Long.valueOf(tL_mediaAreaChannelPost.channel_id))) != null) {
                        q9bVar2 = new q9b();
                        q9bVar2.b = Long.valueOf(-M02.id);
                        q9bVar2.e = true;
                        q9bVar2.a = i2;
                        q9bVar2.f = true;
                        q9bVar2.d = Integer.valueOf(tL_mediaAreaChannelPost.msg_id);
                        if (fd2.V(M02)) {
                            m22 = y57.F();
                        } else {
                            m22 = y57.m2();
                        }
                        q9bVar2.k = new SpannableStringBuilder(m22).append((CharSequence) " ").append((CharSequence) M02.title);
                    }
                }
                this.j = q9bVar2;
                return q9bVar2;
            }
            r8b r8bVar = this.b;
            if (r8bVar != null) {
                rab rabVar = r8bVar.c;
                if (rabVar != null) {
                    if (rabVar.n) {
                        q9bVar2 = new q9b();
                        q9bVar2.k = rabVar.p;
                        String str2 = rabVar.s;
                        q9bVar2.l = str2;
                        q9bVar2.f = TextUtils.isEmpty(str2);
                    } else if (rabVar.u && (arrayList = rabVar.v) != null && arrayList.size() > 0) {
                        y57 y57Var = (y57) rabVar.v.get(0);
                        long p = rab.p(y57Var);
                        if (p < 0 && (M0 = ce7.s1(y57Var.K1).M0(Long.valueOf(-p))) != null) {
                            q9bVar2 = new q9b();
                            q9bVar2.b = Long.valueOf(p);
                            q9bVar2.e = true;
                            q9bVar2.a = y57Var.K1;
                            q9bVar2.f = true;
                            Boolean C = rab.C(y57Var);
                            if (C != null) {
                                if (C.booleanValue()) {
                                    i = y57Var.k.fwd_from.channel_post;
                                } else {
                                    i = y57Var.e1();
                                }
                            }
                            q9bVar2.d = Integer.valueOf(i);
                            if (fd2.V(M0)) {
                                m2 = y57.F();
                            } else {
                                m2 = y57.m2();
                            }
                            q9bVar2.k = new SpannableStringBuilder(m2).append((CharSequence) " ").append((CharSequence) M0.title);
                        }
                    }
                }
                this.j = q9bVar2;
                return q9bVar2;
            }
        }
        return q9bVar;
    }

    public final boolean h() {
        r8b r8bVar;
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
        return !r8bVar.c.Y;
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
        r8b r8bVar = this.b;
        if (r8bVar != null) {
            return r8bVar.s;
        }
        TL_stories.StoryItem storyItem = this.a;
        if (storyItem != null && (messageMedia = storyItem.media) != null && messageMedia.getDocument() != null) {
            TLRPC.Document document = this.a.media.getDocument();
            if (!y57.J4(document) && !"video/mp4".equals(document.mime_type)) {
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
        m88 m88Var = this.k;
        w78 w78Var = m88Var.u0;
        l88 l88Var = m88Var.y1;
        r8b r8bVar = l88Var.b;
        if (r8bVar != null) {
            CharSequence charSequence = r8bVar.c.C0;
            this.h = charSequence;
            CharSequence m = yv3.m(charSequence, w78Var.b0.getPaint().getFontMetricsInt(), false, null, 0);
            this.h = m;
            if (m == null) {
                valueOf = new SpannableStringBuilder();
            } else {
                valueOf = SpannableStringBuilder.valueOf(m);
            }
            TLRPC.User X1 = ce7.s1(m88Var.m2).X1(Long.valueOf(m88Var.l1));
            if (m88Var.l1 < 0 || ce7.s1(m88Var.m2).m5(X1)) {
                y57.d(valueOf, true);
                return;
            }
            return;
        }
        TL_stories.StoryItem storyItem = l88Var.a;
        if (storyItem != null) {
            if (storyItem.translated && storyItem.translatedText != null && TextUtils.equals(storyItem.translatedLng, i6c.H0())) {
                this.g = true;
                TLRPC.TL_textWithEntities tL_textWithEntities = l88Var.a.translatedText;
                String str = tL_textWithEntities.text;
                this.h = str;
                CharSequence m2 = yv3.m(str, w78Var.b0.getPaint().getFontMetricsInt(), false, null, 0);
                this.h = m2;
                if (m2 != null && tL_textWithEntities.entities != null) {
                    SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(y57.A5(new SpannableStringBuilder(tL_textWithEntities.text), tL_textWithEntities.entities, w78Var.b0.getPaint().getFontMetricsInt(), false));
                    SpannableStringBuilder.valueOf(yv3.m(valueOf2, w78Var.b0.getPaint().getFontMetricsInt(), false, null, 0));
                    TLRPC.User X12 = ce7.s1(m88Var.m2).X1(Long.valueOf(m88Var.l1));
                    if (m88Var.l1 < 0 || ce7.s1(m88Var.m2).m5(X12)) {
                        i = 1;
                    }
                    if (i != 0) {
                        y57.d(valueOf2, true);
                    }
                    y57.b(valueOf2, tL_textWithEntities.entities, false, true, true, false, i ^ 1);
                    this.h = valueOf2;
                    return;
                }
                return;
            }
            String str2 = l88Var.a.caption;
            this.h = str2;
            CharSequence m3 = yv3.m(str2, w78Var.b0.getPaint().getFontMetricsInt(), false, null, 0);
            this.h = m3;
            if (m3 != null && l88Var.a.entities != null) {
                SpannableStringBuilder valueOf3 = SpannableStringBuilder.valueOf(y57.A5(new SpannableStringBuilder(l88Var.a.caption), l88Var.a.entities, w78Var.b0.getPaint().getFontMetricsInt(), false));
                SpannableStringBuilder.valueOf(yv3.m(valueOf3, w78Var.b0.getPaint().getFontMetricsInt(), false, null, 0));
                TLRPC.User X13 = ce7.s1(m88Var.m2).X1(Long.valueOf(m88Var.l1));
                if (m88Var.l1 < 0 || ce7.s1(m88Var.m2).m5(X13)) {
                    i = 1;
                }
                if (i != 0) {
                    y57.d(valueOf3, true);
                }
                y57.b(valueOf3, l88Var.a.entities, false, true, true, false, i ^ 1);
                this.h = valueOf3;
            }
        }
    }
}
