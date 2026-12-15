package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
public final class kr2 implements qmc {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;

    public kr2(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, String str, m1b m1bVar) {
        this.a = (byte) 4;
        this.b = i;
        this.c = tL_starGiftUnique;
        this.d = str;
        this.e = m1bVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = false;
        int i = this.b;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                e eVar = (e) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                long j = ((TLRPC.Chat) obj2).id;
                boolean booleanValue = ((Boolean) obj).booleanValue();
                boolean T = bf2.T(chat);
                int i2 = this.b;
                if (!T) {
                    de deVar = new de(3, null, eVar.getContext());
                    deVar.r(250L);
                    ij7.s1(i2).R(eVar.getParentActivity(), chat.id, eVar, new lr2(deVar, eVar, i2, j, booleanValue), null);
                    return;
                }
                long j2 = chat.id;
                ij7.s1(i2).Z2(-j2, j, false, booleanValue, new tz(eVar, j2, (byte) 1));
                return;
            case 1:
                j14 j14Var = (j14) obj4;
                int[] iArr = (int[]) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                e eVar2 = j14Var.i1;
                iArr[0] = iArr[0] + 1;
                if (((Boolean) obj).booleanValue()) {
                    iArr[1] = iArr[1] + 1;
                }
                if (iArr[0] == i && iArr[1] > 0) {
                    j14Var.dismiss();
                    e41.g(eVar2, new gdb(eVar2.getFragmentView().getContext(), (TLObject) arrayList.get(0), iArr[1], 2, null, eVar2.getResourceProvider()), 1500).j();
                    return;
                }
                return;
            case 2:
                e eVar3 = (e) obj4;
                g18 g18Var = (g18) obj2;
                ((qmc) obj3).a(Boolean.FALSE);
                if (!((Boolean) obj).booleanValue()) {
                    e41 Q = m41.Y().Q(2131624012, 36, fi6.M0(2131749247, null));
                    Q.j = 5000;
                    Q.j();
                    return;
                } else if (LaunchActivity.S() == eVar3 && wkc.t0 == i) {
                    g18Var.run();
                    return;
                } else {
                    e41 Q2 = m41.Y().Q(2131623990, 36, fi6.M0(2131749248, null));
                    Q2.j = 5000;
                    Q2.j();
                    return;
                }
            case 3:
                LaunchActivity launchActivity = (LaunchActivity) obj4;
                x76 x76Var = (x76) obj3;
                Long l = (Long) obj2;
                TL_stories.TL_storyAlbum tL_storyAlbum = (TL_stories.TL_storyAlbum) obj;
                String str = LaunchActivity.D1;
                try {
                    x76Var.run();
                } catch (Exception e) {
                    zf4.g(e, true);
                }
                LaunchActivity.Q();
                if (tL_storyAlbum == null) {
                    m41 Y = m41.Y();
                    if (Y != null) {
                        zu2.u(null, 2131744290, Y, 2131624234, 36);
                        return;
                    }
                    return;
                }
                Bundle bundle = new Bundle();
                if (l.longValue() > 0) {
                    bundle.putLong("user_id", l.longValue());
                    if (l.longValue() == wkc.h(launchActivity.P).e()) {
                        z = true;
                    }
                    bundle.putBoolean("my_profile", z);
                } else {
                    bundle.putLong("chat_id", -l.longValue());
                }
                bundle.putInt("open_story_album_id", i);
                launchActivity.t0(new ProfileActivity(bundle, null));
                return;
            case 4:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj4;
                String str2 = (String) obj3;
                m1b m1bVar = (m1b) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    s18.q(i, tL_starGiftUnique.slug, false);
                    s18.x(tL_starGiftUnique, fi6.a0(null, null, 2131749551, str2), null);
                    return;
                }
                a7b.v(i, false).O(tL_starGiftUnique.slug);
                m1bVar.run();
                s18.x(tL_starGiftUnique, fi6.a0(null, null, 2131749351, str2), null);
                return;
            case 5:
                PhotoViewer photoViewer = (PhotoViewer) obj4;
                afc afcVar = (afc) obj3;
                xa7 xa7Var = (xa7) obj2;
                String str3 = (String) obj;
                Drawable[] drawableArr = PhotoViewer.f9;
                if (i == photoViewer.P4) {
                    photoViewer.n5 = str3;
                    if (afcVar.s() && afcVar.b(xa7Var, photoViewer.n5)) {
                        boolean z2 = photoViewer.m5;
                        t7 t7Var = photoViewer.p0;
                        if (z2) {
                            t7Var.S(20);
                            photoViewer.p0.u(19);
                            return;
                        }
                        t7Var.S(19);
                        photoViewer.p0.u(20);
                        return;
                    }
                    photoViewer.p0.u(19);
                    photoViewer.p0.u(20);
                    return;
                }
                return;
            case 6:
                cv9 cv9Var = (cv9) obj4;
                wl0 wl0Var = (wl0) obj3;
                String str4 = (String) obj2;
                SpannableString spannableString = (SpannableString) obj;
                if (i == cv9Var.J && cv9Var.y == wl0Var) {
                    Editable text = cv9Var.f.getText();
                    if (TextUtils.equals(str4, text)) {
                        for (qm2 qm2Var : (qm2[]) text.getSpans(0, text.length(), qm2.class)) {
                            text.removeSpan(qm2Var);
                        }
                        qm2[] qm2VarArr = (qm2[]) spannableString.getSpans(0, spannableString.length(), qm2.class);
                        int length = text.length();
                        for (int i3 = 0; i3 < qm2VarArr.length; i3++) {
                            int spanStart = spannableString.getSpanStart(qm2VarArr[i3]);
                            int spanEnd = spannableString.getSpanEnd(qm2VarArr[i3]);
                            if (spanStart >= 0 && spanEnd <= length && spanStart < spanEnd) {
                                text.setSpan(qm2VarArr[i3], spanStart, spanEnd, 33);
                            }
                        }
                        cv9Var.I = str4;
                        return;
                    }
                    return;
                }
                return;
            case 7:
                k61 k61Var = (k61) obj4;
                Context context = (Context) obj3;
                rxb rxbVar = (rxb) obj2;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj;
                if (savedStarGift != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(k61Var.getText());
                    spannableStringBuilder.append((CharSequence) " ").append((CharSequence) l61.b(fi6.M0(2131744779, null), new mla(this.b, context, rxbVar, savedStarGift, (byte) 7), rxbVar, null));
                    k61Var.setText(spannableStringBuilder);
                    return;
                }
                return;
            default:
                DictationAsr.r0((String) obj4, ((String[]) obj3)[((Integer) obj).intValue()]);
                ((qmc) obj2).a(Integer.valueOf(i));
                return;
        }
    }

    public kr2(j14 j14Var, int[] iArr, int i, ArrayList arrayList) {
        this.a = (byte) 1;
        this.c = j14Var;
        this.d = iArr;
        this.b = i;
        this.e = arrayList;
    }

    public kr2(qmc qmcVar, e eVar, int i, g18 g18Var) {
        this.a = (byte) 2;
        this.d = qmcVar;
        this.c = eVar;
        this.b = i;
        this.e = g18Var;
    }

    public kr2(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public kr2(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }
}
