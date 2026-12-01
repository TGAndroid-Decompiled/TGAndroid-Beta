package defpackage;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import java.io.File;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class ta8 {
    public TL_stories.StoryItem a = null;
    public zab b = null;
    public TL_stories.StoryItem c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public CharSequence h;
    public zbb i;
    public zbb j;
    public final ua8 k;

    public ta8(ua8 ua8Var) {
        this.k = ua8Var;
    }

    public final boolean a() {
        zab zabVar = this.b;
        if (zabVar != null) {
            return zabVar.c.H0;
        }
        TL_stories.StoryItem storyItem = this.a;
        if (storyItem != null) {
            if (!storyItem.noforwards) {
                if (storyItem.pinned) {
                    TLRPC.Chat M0 = fg7.s1(this.k.s2).M0(Long.valueOf(-storyItem.dialogId));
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
        ua8 ua8Var = this.k;
        ta8 ta8Var = ua8Var.E1;
        if (ta8Var.a != null) {
            int i = (ua8Var.r1 > 0L ? 1 : (ua8Var.r1 == 0L ? 0 : -1));
            int i2 = ua8Var.s2;
            if (i > 0) {
                TLRPC.User X1 = fg7.s1(i2).X1(Long.valueOf(ua8Var.r1));
                if (lgc.p(X1) != null) {
                    if (ta8Var.f) {
                        return String.format(Locale.US, "https://t.me/%1$s/s/live", lgc.p(X1));
                    }
                    return String.format(Locale.US, "https://t.me/%1$s/s/%2$s", lgc.p(X1), Integer.valueOf(ta8Var.a.id));
                }
                return null;
            }
            TLRPC.Chat M0 = fg7.s1(i2).M0(Long.valueOf(-ua8Var.r1));
            if (ae2.K(M0, false) == null) {
                return null;
            }
            if (ta8Var.f) {
                return String.format(Locale.US, "https://t.me/%1$s/s/live", ae2.K(M0, false));
            }
            return String.format(Locale.US, "https://t.me/%1$s/s/%2$s", ae2.K(M0, false), Integer.valueOf(ta8Var.a.id));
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
                return jm9.k(sb, this.a.media.photo.dc_id, "dc");
            } else if (messageMedia.document != null) {
                StringBuilder sb2 = new StringBuilder("doc#");
                sb2.append(this.a.media.document.id);
                sb2.append("at");
                return jm9.k(sb2, this.a.media.document.dc_id, "dc");
            } else {
                return "unknown";
            }
        } else if (this.b != null) {
            return "uploading from " + this.b.e;
        } else {
            return "unknown";
        }
    }

    public final zbb e() {
        TL_stories.StoryItem storyItem;
        TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio;
        zbb zbbVar = this.i;
        if (zbbVar == null && (storyItem = this.a) != null) {
            TLRPC.Document document = storyItem.music;
            zbb zbbVar2 = null;
            if (document != null && (tL_documentAttributeAudio = (TLRPC.TL_documentAttributeAudio) gl.W(TLRPC.TL_documentAttributeAudio.class, document.attributes)) != null) {
                String str = tL_documentAttributeAudio.title;
                String str2 = tL_documentAttributeAudio.performer;
                if (!TextUtils.isEmpty(str) || !TextUtils.isEmpty(str2)) {
                    zbbVar2 = new zbb();
                    zbbVar2.f = true;
                    zbbVar2.g = document;
                    if (TextUtils.isEmpty(str)) {
                        zbbVar2.k = new SpannableStringBuilder(zbb.d()).append((CharSequence) " ").append((CharSequence) str2);
                    } else if (TextUtils.isEmpty(str2)) {
                        zbbVar2.k = new SpannableStringBuilder(zbb.d()).append((CharSequence) " ").append((CharSequence) str);
                    } else {
                        SpannableStringBuilder append = new SpannableStringBuilder(zbb.d()).append((CharSequence) " ").append((CharSequence) str2);
                        zbbVar2.k = append;
                        int length = append.length();
                        zbbVar2.k.append((CharSequence) " ・ ");
                        zbbVar2.k.setSpan(new CharacterStyle(), length, zbbVar2.k.length(), 33);
                        zbbVar2.k.append((CharSequence) str);
                    }
                }
            }
            this.i = zbbVar2;
            return zbbVar2;
        }
        return zbbVar;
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
            ua8 ua8Var = this.k;
            if (messageMedia != null && messageMedia.getDocument() != null) {
                ud4.H(ua8Var.s2);
                File J = ud4.J(abb.B(ua8Var.s2, this.a));
                if (J.exists()) {
                    return J;
                }
                TLRPC.Document document = this.a.media.document;
                if (document != null) {
                    File J2 = ud4.J(document);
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
                        File J3 = ud4.J(document3);
                        if (J3.exists()) {
                            return J3;
                        }
                    }
                }
                return ud4.J(this.a.media.getDocument());
            }
            TLRPC.MessageMedia messageMedia2 = this.a.media;
            if (messageMedia2 != null && (photo = messageMedia2.photo) != null) {
                TLRPC.PhotoSize x = ud4.x(photo.sizes, Integer.MAX_VALUE, false, null, false);
                ud4.H(ua8Var.s2);
                File L = ud4.L(x, null, true, true);
                if (!L.exists()) {
                    ud4.H(ua8Var.s2);
                    return ud4.L(x, null, false, true);
                }
                return L;
            }
        }
        return null;
    }

    public final zbb g() {
        ArrayList arrayList;
        TLRPC.Chat M0;
        CharSequence m2;
        TLRPC.Chat M02;
        CharSequence m22;
        CharSequence m23;
        String str;
        zbb zbbVar = this.j;
        if (zbbVar == null) {
            TL_stories.StoryItem storyItem = this.a;
            int i = 0;
            zbb zbbVar2 = null;
            if (storyItem != null) {
                int i2 = this.k.s2;
                if (storyItem.fwd_from != null) {
                    zbbVar2 = new zbb();
                    zbbVar2.a = i2;
                    TL_stories.StoryFwdHeader storyFwdHeader = storyItem.fwd_from;
                    TLRPC.Peer peer = storyFwdHeader.from;
                    if (peer != null) {
                        long n = bh3.n(peer);
                        zbbVar2.b = Long.valueOf(n);
                        if (n >= 0) {
                            zbbVar2.k = new SpannableStringBuilder(z77.g6()).append((CharSequence) " ").append((CharSequence) lgc.r(fg7.s1(i2).X1(Long.valueOf(n))));
                        } else {
                            TLRPC.Chat M03 = fg7.s1(i2).M0(Long.valueOf(-n));
                            if (ae2.V(M03)) {
                                m23 = z77.F();
                            } else {
                                m23 = z77.m2();
                            }
                            SpannableStringBuilder append = new SpannableStringBuilder(m23).append((CharSequence) " ");
                            if (M03 != null) {
                                str = M03.title;
                            } else {
                                str = "";
                            }
                            zbbVar2.k = append.append((CharSequence) str);
                        }
                    } else if (storyFwdHeader.from_name != null) {
                        zbbVar2.k = new SpannableStringBuilder(z77.g6()).append((CharSequence) " ").append((CharSequence) storyItem.fwd_from.from_name);
                    }
                    zbbVar2.f = true;
                    TL_stories.StoryFwdHeader storyFwdHeader2 = storyItem.fwd_from;
                    if ((storyFwdHeader2.flags & 4) != 0) {
                        zbbVar2.c = Integer.valueOf(storyFwdHeader2.story_id);
                    }
                    zbbVar2.c();
                } else if (storyItem.media_areas != null) {
                    TL_stories.TL_mediaAreaChannelPost tL_mediaAreaChannelPost = null;
                    while (i < storyItem.media_areas.size()) {
                        if (storyItem.media_areas.get(i) instanceof TL_stories.TL_mediaAreaChannelPost) {
                            tL_mediaAreaChannelPost = (TL_stories.TL_mediaAreaChannelPost) storyItem.media_areas.get(i);
                        }
                        i++;
                    }
                    if (tL_mediaAreaChannelPost != null && (M02 = fg7.s1(i2).M0(Long.valueOf(tL_mediaAreaChannelPost.channel_id))) != null) {
                        zbbVar2 = new zbb();
                        zbbVar2.b = Long.valueOf(-M02.id);
                        zbbVar2.e = true;
                        zbbVar2.a = i2;
                        zbbVar2.f = true;
                        zbbVar2.d = Integer.valueOf(tL_mediaAreaChannelPost.msg_id);
                        if (ae2.V(M02)) {
                            m22 = z77.F();
                        } else {
                            m22 = z77.m2();
                        }
                        zbbVar2.k = new SpannableStringBuilder(m22).append((CharSequence) " ").append((CharSequence) M02.title);
                    }
                }
                this.j = zbbVar2;
                return zbbVar2;
            }
            zab zabVar = this.b;
            if (zabVar != null) {
                zcb zcbVar = zabVar.c;
                if (zcbVar != null) {
                    if (zcbVar.n) {
                        zbbVar2 = new zbb();
                        zbbVar2.k = zcbVar.p;
                        String str2 = zcbVar.s;
                        zbbVar2.l = str2;
                        zbbVar2.f = TextUtils.isEmpty(str2);
                    } else if (zcbVar.u && (arrayList = zcbVar.v) != null && arrayList.size() > 0) {
                        z77 z77Var = (z77) zcbVar.v.get(0);
                        long p = zcb.p(z77Var);
                        if (p < 0 && (M0 = fg7.s1(z77Var.K1).M0(Long.valueOf(-p))) != null) {
                            zbbVar2 = new zbb();
                            zbbVar2.b = Long.valueOf(p);
                            zbbVar2.e = true;
                            zbbVar2.a = z77Var.K1;
                            zbbVar2.f = true;
                            Boolean C = zcb.C(z77Var);
                            if (C != null) {
                                if (C.booleanValue()) {
                                    i = z77Var.k.fwd_from.channel_post;
                                } else {
                                    i = z77Var.e1();
                                }
                            }
                            zbbVar2.d = Integer.valueOf(i);
                            if (ae2.V(M0)) {
                                m2 = z77.F();
                            } else {
                                m2 = z77.m2();
                            }
                            zbbVar2.k = new SpannableStringBuilder(m2).append((CharSequence) " ").append((CharSequence) M0.title);
                        }
                    }
                }
                this.j = zbbVar2;
                return zbbVar2;
            }
        }
        return zbbVar;
    }

    public final boolean h() {
        zab zabVar;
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
        return !zabVar.c.Y;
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
        zab zabVar = this.b;
        if (zabVar != null) {
            return zabVar.s;
        }
        TL_stories.StoryItem storyItem = this.a;
        if (storyItem != null && (messageMedia = storyItem.media) != null && messageMedia.getDocument() != null) {
            TLRPC.Document document = this.a.media.getDocument();
            if (!z77.J4(document) && !"video/mp4".equals(document.mime_type)) {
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
        ua8 ua8Var = this.k;
        da8 da8Var = ua8Var.A0;
        ta8 ta8Var = ua8Var.E1;
        zab zabVar = ta8Var.b;
        if (zabVar != null) {
            CharSequence charSequence = zabVar.c.C0;
            this.h = charSequence;
            CharSequence m = yw3.m(charSequence, da8Var.b0.getPaint().getFontMetricsInt(), false, null, 0);
            this.h = m;
            if (m == null) {
                valueOf = new SpannableStringBuilder();
            } else {
                valueOf = SpannableStringBuilder.valueOf(m);
            }
            TLRPC.User X1 = fg7.s1(ua8Var.s2).X1(Long.valueOf(ua8Var.r1));
            if (ua8Var.r1 < 0 || fg7.s1(ua8Var.s2).m5(X1)) {
                z77.d(valueOf, true);
                return;
            }
            return;
        }
        TL_stories.StoryItem storyItem = ta8Var.a;
        if (storyItem != null) {
            if (storyItem.translated && storyItem.translatedText != null && TextUtils.equals(storyItem.translatedLng, r8c.B0())) {
                this.g = true;
                TLRPC.TL_textWithEntities tL_textWithEntities = ta8Var.a.translatedText;
                String str = tL_textWithEntities.text;
                this.h = str;
                CharSequence m2 = yw3.m(str, da8Var.b0.getPaint().getFontMetricsInt(), false, null, 0);
                this.h = m2;
                if (m2 != null && tL_textWithEntities.entities != null) {
                    SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(z77.A5(new SpannableStringBuilder(tL_textWithEntities.text), tL_textWithEntities.entities, da8Var.b0.getPaint().getFontMetricsInt(), false));
                    SpannableStringBuilder.valueOf(yw3.m(valueOf2, da8Var.b0.getPaint().getFontMetricsInt(), false, null, 0));
                    TLRPC.User X12 = fg7.s1(ua8Var.s2).X1(Long.valueOf(ua8Var.r1));
                    if (ua8Var.r1 < 0 || fg7.s1(ua8Var.s2).m5(X12)) {
                        i = 1;
                    }
                    if (i != 0) {
                        z77.d(valueOf2, true);
                    }
                    z77.b(valueOf2, tL_textWithEntities.entities, false, true, true, false, i ^ 1);
                    this.h = valueOf2;
                    return;
                }
                return;
            }
            String str2 = ta8Var.a.caption;
            this.h = str2;
            CharSequence m3 = yw3.m(str2, da8Var.b0.getPaint().getFontMetricsInt(), false, null, 0);
            this.h = m3;
            if (m3 != null && ta8Var.a.entities != null) {
                SpannableStringBuilder valueOf3 = SpannableStringBuilder.valueOf(z77.A5(new SpannableStringBuilder(ta8Var.a.caption), ta8Var.a.entities, da8Var.b0.getPaint().getFontMetricsInt(), false));
                SpannableStringBuilder.valueOf(yw3.m(valueOf3, da8Var.b0.getPaint().getFontMetricsInt(), false, null, 0));
                TLRPC.User X13 = fg7.s1(ua8Var.s2).X1(Long.valueOf(ua8Var.r1));
                if (ua8Var.r1 < 0 || fg7.s1(ua8Var.s2).m5(X13)) {
                    i = 1;
                }
                if (i != 0) {
                    z77.d(valueOf3, true);
                }
                z77.b(valueOf3, ta8Var.a.entities, false, true, true, false, i ^ 1);
                this.h = valueOf3;
            }
        }
    }
}
