package defpackage;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import java.io.File;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class in8 {
    public TL_stories.StoryItem a = null;
    public tpb b = null;
    public TL_stories.StoryItem c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public CharSequence h;
    public sqb i;
    public sqb j;
    public final jn8 k;

    public in8(jn8 jn8Var) {
        this.k = jn8Var;
    }

    public final boolean a() {
        tpb tpbVar = this.b;
        if (tpbVar != null) {
            return tpbVar.c.H0;
        }
        TL_stories.StoryItem storyItem = this.a;
        if (storyItem != null) {
            if (!storyItem.noforwards) {
                if (storyItem.pinned) {
                    TLRPC.Chat N0 = pq7.v1(this.k.g2).N0(Long.valueOf(-storyItem.dialogId));
                    if (N0 != null && N0.noforwards) {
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
        jn8 jn8Var = this.k;
        in8 in8Var = jn8Var.s1;
        if (in8Var.a != null) {
            int i = (jn8Var.f1 > 0L ? 1 : (jn8Var.f1 == 0L ? 0 : -1));
            int i2 = jn8Var.g2;
            if (i > 0) {
                TLRPC.User a2 = pq7.v1(i2).a2(Long.valueOf(jn8Var.f1));
                if (uwc.p(a2) != null) {
                    if (in8Var.f) {
                        return String.format(Locale.US, "https://t.me/%1$s/s/live", uwc.p(a2));
                    }
                    return String.format(Locale.US, "https://t.me/%1$s/s/%2$s", uwc.p(a2), Integer.valueOf(in8Var.a.id));
                }
                return null;
            }
            TLRPC.Chat N0 = pq7.v1(i2).N0(Long.valueOf(-jn8Var.f1));
            if (hh2.K(N0, false) == null) {
                return null;
            }
            if (in8Var.f) {
                return String.format(Locale.US, "https://t.me/%1$s/s/live", hh2.K(N0, false));
            }
            return String.format(Locale.US, "https://t.me/%1$s/s/%2$s", hh2.K(N0, false), Integer.valueOf(in8Var.a.id));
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
                return xyb.i(sb, this.a.media.photo.dc_id, "dc");
            } else if (messageMedia.document != null) {
                StringBuilder sb2 = new StringBuilder("doc#");
                sb2.append(this.a.media.document.id);
                sb2.append("at");
                return xyb.i(sb2, this.a.media.document.dc_id, "dc");
            } else {
                return "unknown";
            }
        } else if (this.b != null) {
            return "uploading from " + this.b.e;
        } else {
            return "unknown";
        }
    }

    public final sqb e() {
        TL_stories.StoryItem storyItem;
        TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio;
        sqb sqbVar = this.i;
        if (sqbVar == null && (storyItem = this.a) != null) {
            TLRPC.Document document = storyItem.music;
            sqb sqbVar2 = null;
            if (document != null && (tL_documentAttributeAudio = (TLRPC.TL_documentAttributeAudio) cn.W(TLRPC.TL_documentAttributeAudio.class, document.attributes)) != null) {
                String str = tL_documentAttributeAudio.title;
                String str2 = tL_documentAttributeAudio.performer;
                if (!TextUtils.isEmpty(str) || !TextUtils.isEmpty(str2)) {
                    sqbVar2 = new sqb();
                    sqbVar2.f = true;
                    sqbVar2.g = document;
                    if (TextUtils.isEmpty(str)) {
                        sqbVar2.k = new SpannableStringBuilder(sqb.d()).append((CharSequence) " ").append((CharSequence) str2);
                    } else if (TextUtils.isEmpty(str2)) {
                        sqbVar2.k = new SpannableStringBuilder(sqb.d()).append((CharSequence) " ").append((CharSequence) str);
                    } else {
                        SpannableStringBuilder append = new SpannableStringBuilder(sqb.d()).append((CharSequence) " ").append((CharSequence) str2);
                        sqbVar2.k = append;
                        int length = append.length();
                        sqbVar2.k.append((CharSequence) " ・ ");
                        sqbVar2.k.setSpan(new CharacterStyle(), length, sqbVar2.k.length(), 33);
                        sqbVar2.k.append((CharSequence) str);
                    }
                }
            }
            this.i = sqbVar2;
            return sqbVar2;
        }
        return sqbVar;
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
            jn8 jn8Var = this.k;
            if (messageMedia != null && messageMedia.getDocument() != null) {
                ok4.I(jn8Var.g2);
                File L = ok4.L(upb.B(jn8Var.g2, this.a));
                if (L.exists()) {
                    return L;
                }
                TLRPC.Document document = this.a.media.document;
                if (document != null) {
                    File L2 = ok4.L(document);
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
                        File L3 = ok4.L(document3);
                        if (L3.exists()) {
                            return L3;
                        }
                    }
                }
                return ok4.L(this.a.media.getDocument());
            }
            TLRPC.MessageMedia messageMedia2 = this.a.media;
            if (messageMedia2 != null && (photo = messageMedia2.photo) != null) {
                TLRPC.PhotoSize y = ok4.y(photo.sizes, Integer.MAX_VALUE, false, null, false);
                ok4.I(jn8Var.g2);
                File M = ok4.M(y, null, true, true);
                if (!M.exists()) {
                    ok4.I(jn8Var.g2);
                    return ok4.M(y, null, false, true);
                }
                return M;
            }
        }
        return null;
    }

    public final sqb g() {
        ArrayList arrayList;
        TLRPC.Chat N0;
        CharSequence u2;
        TLRPC.Chat N02;
        CharSequence u22;
        CharSequence u23;
        String str;
        sqb sqbVar = this.j;
        if (sqbVar == null) {
            TL_stories.StoryItem storyItem = this.a;
            int i = 0;
            sqb sqbVar2 = null;
            if (storyItem != null) {
                int i2 = this.k.g2;
                if (storyItem.fwd_from != null) {
                    sqbVar2 = new sqb();
                    sqbVar2.a = i2;
                    TL_stories.StoryFwdHeader storyFwdHeader = storyItem.fwd_from;
                    TLRPC.Peer peer = storyFwdHeader.from;
                    if (peer != null) {
                        long n = km3.n(peer);
                        sqbVar2.b = Long.valueOf(n);
                        if (n >= 0) {
                            sqbVar2.k = new SpannableStringBuilder(fi7.v6()).append((CharSequence) " ").append((CharSequence) uwc.r(pq7.v1(i2).a2(Long.valueOf(n))));
                        } else {
                            TLRPC.Chat N03 = pq7.v1(i2).N0(Long.valueOf(-n));
                            if (hh2.V(N03)) {
                                u23 = fi7.G();
                            } else {
                                u23 = fi7.u2();
                            }
                            SpannableStringBuilder append = new SpannableStringBuilder(u23).append((CharSequence) " ");
                            if (N03 != null) {
                                str = N03.title;
                            } else {
                                str = "";
                            }
                            sqbVar2.k = append.append((CharSequence) str);
                        }
                    } else if (storyFwdHeader.from_name != null) {
                        sqbVar2.k = new SpannableStringBuilder(fi7.v6()).append((CharSequence) " ").append((CharSequence) storyItem.fwd_from.from_name);
                    }
                    sqbVar2.f = true;
                    TL_stories.StoryFwdHeader storyFwdHeader2 = storyItem.fwd_from;
                    if ((storyFwdHeader2.flags & 4) != 0) {
                        sqbVar2.c = Integer.valueOf(storyFwdHeader2.story_id);
                    }
                    sqbVar2.c();
                } else if (storyItem.media_areas != null) {
                    TL_stories.TL_mediaAreaChannelPost tL_mediaAreaChannelPost = null;
                    while (i < storyItem.media_areas.size()) {
                        if (storyItem.media_areas.get(i) instanceof TL_stories.TL_mediaAreaChannelPost) {
                            tL_mediaAreaChannelPost = (TL_stories.TL_mediaAreaChannelPost) storyItem.media_areas.get(i);
                        }
                        i++;
                    }
                    if (tL_mediaAreaChannelPost != null && (N02 = pq7.v1(i2).N0(Long.valueOf(tL_mediaAreaChannelPost.channel_id))) != null) {
                        sqbVar2 = new sqb();
                        sqbVar2.b = Long.valueOf(-N02.id);
                        sqbVar2.e = true;
                        sqbVar2.a = i2;
                        sqbVar2.f = true;
                        sqbVar2.d = Integer.valueOf(tL_mediaAreaChannelPost.msg_id);
                        if (hh2.V(N02)) {
                            u22 = fi7.G();
                        } else {
                            u22 = fi7.u2();
                        }
                        sqbVar2.k = new SpannableStringBuilder(u22).append((CharSequence) " ").append((CharSequence) N02.title);
                    }
                }
                this.j = sqbVar2;
                return sqbVar2;
            }
            tpb tpbVar = this.b;
            if (tpbVar != null) {
                bsb bsbVar = tpbVar.c;
                if (bsbVar != null) {
                    if (bsbVar.n) {
                        sqbVar2 = new sqb();
                        sqbVar2.k = bsbVar.p;
                        String str2 = bsbVar.s;
                        sqbVar2.l = str2;
                        sqbVar2.f = TextUtils.isEmpty(str2);
                    } else if (bsbVar.u && (arrayList = bsbVar.v) != null && arrayList.size() > 0) {
                        fi7 fi7Var = (fi7) bsbVar.v.get(0);
                        long p = bsb.p(fi7Var);
                        if (p < 0 && (N0 = pq7.v1(fi7Var.K1).N0(Long.valueOf(-p))) != null) {
                            sqbVar2 = new sqb();
                            sqbVar2.b = Long.valueOf(p);
                            sqbVar2.e = true;
                            sqbVar2.a = fi7Var.K1;
                            sqbVar2.f = true;
                            Boolean C = bsb.C(fi7Var);
                            if (C != null) {
                                if (C.booleanValue()) {
                                    i = fi7Var.k.fwd_from.channel_post;
                                } else {
                                    i = fi7Var.i1();
                                }
                            }
                            sqbVar2.d = Integer.valueOf(i);
                            if (hh2.V(N0)) {
                                u2 = fi7.G();
                            } else {
                                u2 = fi7.u2();
                            }
                            sqbVar2.k = new SpannableStringBuilder(u2).append((CharSequence) " ").append((CharSequence) N0.title);
                        }
                    }
                }
                this.j = sqbVar2;
                return sqbVar2;
            }
        }
        return sqbVar;
    }

    public final boolean h() {
        tpb tpbVar;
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
        return !tpbVar.c.Y;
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
        tpb tpbVar = this.b;
        if (tpbVar != null) {
            return tpbVar.s;
        }
        TL_stories.StoryItem storyItem = this.a;
        if (storyItem != null && (messageMedia = storyItem.media) != null && messageMedia.getDocument() != null) {
            TLRPC.Document document = this.a.media.getDocument();
            if (!fi7.W4(document) && !"video/mp4".equals(document.mime_type)) {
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
        jn8 jn8Var = this.k;
        um8 um8Var = jn8Var.o0;
        in8 in8Var = jn8Var.s1;
        tpb tpbVar = in8Var.b;
        if (tpbVar != null) {
            CharSequence charSequence = tpbVar.c.C0;
            this.h = charSequence;
            CharSequence m = u24.m(charSequence, um8Var.e0.getPaint().getFontMetricsInt(), false, null, 0);
            this.h = m;
            if (m == null) {
                valueOf = new SpannableStringBuilder();
            } else {
                valueOf = SpannableStringBuilder.valueOf(m);
            }
            TLRPC.User a2 = pq7.v1(jn8Var.g2).a2(Long.valueOf(jn8Var.f1));
            if (jn8Var.f1 < 0 || pq7.v1(jn8Var.g2).r5(a2)) {
                fi7.d(valueOf, true);
                return;
            }
            return;
        }
        TL_stories.StoryItem storyItem = in8Var.a;
        if (storyItem != null) {
            if (storyItem.translated && storyItem.translatedText != null && TextUtils.equals(storyItem.translatedLng, voc.D0())) {
                this.g = true;
                TLRPC.TL_textWithEntities tL_textWithEntities = in8Var.a.translatedText;
                String str = tL_textWithEntities.text;
                this.h = str;
                CharSequence m2 = u24.m(str, um8Var.e0.getPaint().getFontMetricsInt(), false, null, 0);
                this.h = m2;
                if (m2 != null && tL_textWithEntities.entities != null) {
                    SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(fi7.O5(new SpannableStringBuilder(tL_textWithEntities.text), tL_textWithEntities.entities, um8Var.e0.getPaint().getFontMetricsInt(), false));
                    SpannableStringBuilder.valueOf(u24.m(valueOf2, um8Var.e0.getPaint().getFontMetricsInt(), false, null, 0));
                    TLRPC.User a22 = pq7.v1(jn8Var.g2).a2(Long.valueOf(jn8Var.f1));
                    if (jn8Var.f1 < 0 || pq7.v1(jn8Var.g2).r5(a22)) {
                        i = 1;
                    }
                    if (i != 0) {
                        fi7.d(valueOf2, true);
                    }
                    fi7.b(valueOf2, tL_textWithEntities.entities, false, true, true, false, i ^ 1);
                    this.h = valueOf2;
                    return;
                }
                return;
            }
            String str2 = in8Var.a.caption;
            this.h = str2;
            CharSequence m3 = u24.m(str2, um8Var.e0.getPaint().getFontMetricsInt(), false, null, 0);
            this.h = m3;
            if (m3 != null && in8Var.a.entities != null) {
                SpannableStringBuilder valueOf3 = SpannableStringBuilder.valueOf(fi7.O5(new SpannableStringBuilder(in8Var.a.caption), in8Var.a.entities, um8Var.e0.getPaint().getFontMetricsInt(), false));
                SpannableStringBuilder.valueOf(u24.m(valueOf3, um8Var.e0.getPaint().getFontMetricsInt(), false, null, 0));
                TLRPC.User a23 = pq7.v1(jn8Var.g2).a2(Long.valueOf(jn8Var.f1));
                if (jn8Var.f1 < 0 || pq7.v1(jn8Var.g2).r5(a23)) {
                    i = 1;
                }
                if (i != 0) {
                    fi7.d(valueOf3, true);
                }
                fi7.b(valueOf3, in8Var.a.entities, false, true, true, false, i ^ 1);
                this.h = valueOf3;
            }
        }
    }
}
