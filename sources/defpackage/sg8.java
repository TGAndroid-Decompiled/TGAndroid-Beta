package defpackage;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import java.io.File;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class sg8 {
    public TL_stories.StoryItem a = null;
    public wfb b = null;
    public TL_stories.StoryItem c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public CharSequence h;
    public ugb i;
    public ugb j;
    public final tg8 k;

    public sg8(tg8 tg8Var) {
        this.k = tg8Var;
    }

    public final boolean a() {
        wfb wfbVar = this.b;
        if (wfbVar != null) {
            return wfbVar.c.H0;
        }
        TL_stories.StoryItem storyItem = this.a;
        if (storyItem != null) {
            if (!storyItem.noforwards) {
                if (storyItem.pinned) {
                    bxb O0 = mk7.w1(this.k.g2).O0(Long.valueOf(-storyItem.dialogId));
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
        tg8 tg8Var = this.k;
        sg8 sg8Var = tg8Var.s1;
        if (sg8Var.a != null) {
            int i = (tg8Var.f1 > 0L ? 1 : (tg8Var.f1 == 0L ? 0 : -1));
            int i2 = tg8Var.g2;
            if (i > 0) {
                k2d b2 = mk7.w1(i2).b2(Long.valueOf(tg8Var.f1));
                if (faf.p(b2) != null) {
                    if (sg8Var.f) {
                        return String.format(Locale.US, "https://t.me/%1$s/s/live", faf.p(b2));
                    }
                    return String.format(Locale.US, "https://t.me/%1$s/s/%2$s", faf.p(b2), Integer.valueOf(sg8Var.a.id));
                }
                return null;
            }
            bxb O0 = mk7.w1(i2).O0(Long.valueOf(-tg8Var.f1));
            if (qe2.K(O0, false) == null) {
                return null;
            }
            if (sg8Var.f) {
                return String.format(Locale.US, "https://t.me/%1$s/s/live", qe2.K(O0, false));
            }
            return String.format(Locale.US, "https://t.me/%1$s/s/%2$s", qe2.K(O0, false), Integer.valueOf(sg8Var.a.id));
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
                return mob.k(sb, this.a.media.photo.dc_id, "dc");
            } else if (messageMedia.document != null) {
                StringBuilder sb2 = new StringBuilder("doc#");
                sb2.append(this.a.media.document.id);
                sb2.append("at");
                return mob.k(sb2, this.a.media.document.dc_id, "dc");
            } else {
                return "unknown";
            }
        } else if (this.b != null) {
            return "uploading from " + this.b.e;
        } else {
            return "unknown";
        }
    }

    public final ugb e() {
        TL_stories.StoryItem storyItem;
        TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio;
        ugb ugbVar = this.i;
        if (ugbVar == null && (storyItem = this.a) != null) {
            TLRPC.Document document = storyItem.music;
            ugb ugbVar2 = null;
            if (document != null && (tL_documentAttributeAudio = (TLRPC.TL_documentAttributeAudio) nm.W(TLRPC.TL_documentAttributeAudio.class, document.attributes)) != null) {
                String str = tL_documentAttributeAudio.title;
                String str2 = tL_documentAttributeAudio.performer;
                if (!TextUtils.isEmpty(str) || !TextUtils.isEmpty(str2)) {
                    ugbVar2 = new ugb();
                    ugbVar2.f = true;
                    ugbVar2.g = document;
                    if (TextUtils.isEmpty(str)) {
                        ugbVar2.k = new SpannableStringBuilder(ugb.d()).append((CharSequence) " ").append((CharSequence) str2);
                    } else if (TextUtils.isEmpty(str2)) {
                        ugbVar2.k = new SpannableStringBuilder(ugb.d()).append((CharSequence) " ").append((CharSequence) str);
                    } else {
                        SpannableStringBuilder append = new SpannableStringBuilder(ugb.d()).append((CharSequence) " ").append((CharSequence) str2);
                        ugbVar2.k = append;
                        int length = append.length();
                        ugbVar2.k.append((CharSequence) " ・ ");
                        ugbVar2.k.setSpan(new CharacterStyle(), length, ugbVar2.k.length(), 33);
                        ugbVar2.k.append((CharSequence) str);
                    }
                }
            }
            this.i = ugbVar2;
            return ugbVar2;
        }
        return ugbVar;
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
            tg8 tg8Var = this.k;
            if (messageMedia != null && jmd.a(messageMedia) != null) {
                pg4.I(tg8Var.g2);
                File L = pg4.L(xfb.B(tg8Var.g2, this.a));
                if (L.exists()) {
                    return L;
                }
                TLRPC.Document document = this.a.media.document;
                if (document != null) {
                    File L2 = pg4.L(document);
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
                        File L3 = pg4.L(document3);
                        if (L3.exists()) {
                            return L3;
                        }
                    }
                }
                return pg4.L(jmd.a(this.a.media));
            }
            TLRPC.MessageMedia messageMedia2 = this.a.media;
            if (messageMedia2 != null && (photo = messageMedia2.photo) != null) {
                TLRPC.PhotoSize y = pg4.y(photo.sizes, Integer.MAX_VALUE, false, null, false);
                pg4.I(tg8Var.g2);
                File M = pg4.M(y, null, true, true);
                if (!M.exists()) {
                    pg4.I(tg8Var.g2);
                    return pg4.M(y, null, false, true);
                }
                return M;
            }
        }
        return null;
    }

    public final ugb g() {
        ArrayList arrayList;
        bxb O0;
        CharSequence w2;
        bxb O02;
        CharSequence w22;
        CharSequence w23;
        String str;
        ugb ugbVar = this.j;
        if (ugbVar == null) {
            TL_stories.StoryItem storyItem = this.a;
            int i = 0;
            ugb ugbVar2 = null;
            if (storyItem != null) {
                int i2 = this.k.g2;
                if (storyItem.fwd_from != null) {
                    ugbVar2 = new ugb();
                    ugbVar2.a = i2;
                    quc qucVar = storyItem.fwd_from;
                    ukc ukcVar = qucVar.from;
                    if (ukcVar != null) {
                        long n = gj3.n(ukcVar);
                        ugbVar2.b = Long.valueOf(n);
                        if (n >= 0) {
                            ugbVar2.k = new SpannableStringBuilder(dc7.x6()).append((CharSequence) " ").append((CharSequence) faf.r(mk7.w1(i2).b2(Long.valueOf(n))));
                        } else {
                            bxb O03 = mk7.w1(i2).O0(Long.valueOf(-n));
                            if (qe2.V(O03)) {
                                w23 = dc7.G();
                            } else {
                                w23 = dc7.w2();
                            }
                            SpannableStringBuilder append = new SpannableStringBuilder(w23).append((CharSequence) " ");
                            if (O03 != null) {
                                str = O03.title;
                            } else {
                                str = "";
                            }
                            ugbVar2.k = append.append((CharSequence) str);
                        }
                    } else if (qucVar.from_name != null) {
                        ugbVar2.k = new SpannableStringBuilder(dc7.x6()).append((CharSequence) " ").append((CharSequence) storyItem.fwd_from.from_name);
                    }
                    ugbVar2.f = true;
                    quc qucVar2 = storyItem.fwd_from;
                    if ((qucVar2.flags & 4) != 0) {
                        ugbVar2.c = Integer.valueOf(qucVar2.story_id);
                    }
                    ugbVar2.c();
                } else if (storyItem.media_areas != null) {
                    sdc sdcVar = null;
                    while (i < storyItem.media_areas.size()) {
                        if (storyItem.media_areas.get(i) instanceof sdc) {
                            sdcVar = (sdc) storyItem.media_areas.get(i);
                        }
                        i++;
                    }
                    if (sdcVar != null && (O02 = mk7.w1(i2).O0(Long.valueOf(sdcVar.channel_id))) != null) {
                        ugbVar2 = new ugb();
                        ugbVar2.b = Long.valueOf(-O02.id);
                        ugbVar2.e = true;
                        ugbVar2.a = i2;
                        ugbVar2.f = true;
                        ugbVar2.d = Integer.valueOf(sdcVar.msg_id);
                        if (qe2.V(O02)) {
                            w22 = dc7.G();
                        } else {
                            w22 = dc7.w2();
                        }
                        ugbVar2.k = new SpannableStringBuilder(w22).append((CharSequence) " ").append((CharSequence) O02.title);
                    }
                }
                this.j = ugbVar2;
                return ugbVar2;
            }
            wfb wfbVar = this.b;
            if (wfbVar != null) {
                fib fibVar = wfbVar.c;
                if (fibVar != null) {
                    if (fibVar.n) {
                        ugbVar2 = new ugb();
                        ugbVar2.k = fibVar.p;
                        String str2 = fibVar.s;
                        ugbVar2.l = str2;
                        ugbVar2.f = TextUtils.isEmpty(str2);
                    } else if (fibVar.u && (arrayList = fibVar.v) != null && arrayList.size() > 0) {
                        dc7 dc7Var = (dc7) fibVar.v.get(0);
                        long p = fib.p(dc7Var);
                        if (p < 0 && (O0 = mk7.w1(dc7Var.K1).O0(Long.valueOf(-p))) != null) {
                            ugbVar2 = new ugb();
                            ugbVar2.b = Long.valueOf(p);
                            ugbVar2.e = true;
                            ugbVar2.a = dc7Var.K1;
                            ugbVar2.f = true;
                            Boolean C = fib.C(dc7Var);
                            if (C != null) {
                                if (C.booleanValue()) {
                                    i = dc7Var.k.fwd_from.channel_post;
                                } else {
                                    i = dc7Var.j1();
                                }
                            }
                            ugbVar2.d = Integer.valueOf(i);
                            if (qe2.V(O0)) {
                                w2 = dc7.G();
                            } else {
                                w2 = dc7.w2();
                            }
                            ugbVar2.k = new SpannableStringBuilder(w2).append((CharSequence) " ").append((CharSequence) O0.title);
                        }
                    }
                }
                this.j = ugbVar2;
                return ugbVar2;
            }
        }
        return ugbVar;
    }

    public final boolean h() {
        wfb wfbVar;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Document a;
        if (!this.e) {
            return false;
        }
        TL_stories.StoryItem storyItem = this.a;
        if (storyItem != null && (messageMedia = storyItem.media) != null && (a = jmd.a(messageMedia)) != null) {
            for (int i = 0; i < a.attributes.size(); i++) {
                u0c u0cVar = a.attributes.get(i);
                if ((u0cVar instanceof b1c) && u0cVar.nosound) {
                    return false;
                }
            }
            return true;
        }
        if (this.b == null) {
            return true;
        }
        return !wfbVar.c.Y;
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
        wfb wfbVar = this.b;
        if (wfbVar != null) {
            return wfbVar.s;
        }
        TL_stories.StoryItem storyItem = this.a;
        if (storyItem != null && (messageMedia = storyItem.media) != null && jmd.a(messageMedia) != null) {
            TLRPC.Document a = jmd.a(this.a.media);
            if (!dc7.Y4(a) && !"video/mp4".equals(a.mime_type)) {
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
        tg8 tg8Var = this.k;
        eg8 eg8Var = tg8Var.o0;
        sg8 sg8Var = tg8Var.s1;
        wfb wfbVar = sg8Var.b;
        if (wfbVar != null) {
            CharSequence charSequence = wfbVar.c.C0;
            this.h = charSequence;
            CharSequence m = oz3.m(charSequence, eg8Var.e0.getPaint().getFontMetricsInt(), false, null, 0);
            this.h = m;
            if (m == null) {
                valueOf = new SpannableStringBuilder();
            } else {
                valueOf = SpannableStringBuilder.valueOf(m);
            }
            k2d b2 = mk7.w1(tg8Var.g2).b2(Long.valueOf(tg8Var.f1));
            if (tg8Var.f1 < 0 || mk7.w1(tg8Var.g2).r5(b2)) {
                dc7.d(valueOf, true);
                return;
            }
            return;
        }
        TL_stories.StoryItem storyItem = sg8Var.a;
        if (storyItem != null) {
            if (storyItem.translated && storyItem.translatedText != null && TextUtils.equals(storyItem.translatedLng, h2f.E0())) {
                this.g = true;
                TLRPC.TL_textWithEntities tL_textWithEntities = sg8Var.a.translatedText;
                String str = tL_textWithEntities.text;
                this.h = str;
                CharSequence m2 = oz3.m(str, eg8Var.e0.getPaint().getFontMetricsInt(), false, null, 0);
                this.h = m2;
                if (m2 != null && tL_textWithEntities.entities != null) {
                    SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(dc7.Q5(new SpannableStringBuilder(tL_textWithEntities.text), tL_textWithEntities.entities, eg8Var.e0.getPaint().getFontMetricsInt(), false));
                    SpannableStringBuilder.valueOf(oz3.m(valueOf2, eg8Var.e0.getPaint().getFontMetricsInt(), false, null, 0));
                    k2d b22 = mk7.w1(tg8Var.g2).b2(Long.valueOf(tg8Var.f1));
                    if (tg8Var.f1 < 0 || mk7.w1(tg8Var.g2).r5(b22)) {
                        i = 1;
                    }
                    if (i != 0) {
                        dc7.d(valueOf2, true);
                    }
                    dc7.b(valueOf2, tL_textWithEntities.entities, false, true, true, false, i ^ 1);
                    this.h = valueOf2;
                    return;
                }
                return;
            }
            String str2 = sg8Var.a.caption;
            this.h = str2;
            CharSequence m3 = oz3.m(str2, eg8Var.e0.getPaint().getFontMetricsInt(), false, null, 0);
            this.h = m3;
            if (m3 != null && sg8Var.a.entities != null) {
                SpannableStringBuilder valueOf3 = SpannableStringBuilder.valueOf(dc7.Q5(new SpannableStringBuilder(sg8Var.a.caption), sg8Var.a.entities, eg8Var.e0.getPaint().getFontMetricsInt(), false));
                SpannableStringBuilder.valueOf(oz3.m(valueOf3, eg8Var.e0.getPaint().getFontMetricsInt(), false, null, 0));
                k2d b23 = mk7.w1(tg8Var.g2).b2(Long.valueOf(tg8Var.f1));
                if (tg8Var.f1 < 0 || mk7.w1(tg8Var.g2).r5(b23)) {
                    i = 1;
                }
                if (i != 0) {
                    dc7.d(valueOf3, true);
                }
                dc7.b(valueOf3, sg8Var.a.entities, false, true, true, false, i ^ 1);
                this.h = valueOf3;
            }
        }
    }
}
