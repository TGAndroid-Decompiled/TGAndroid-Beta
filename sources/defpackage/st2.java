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
public final class st2 implements kyc {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;

    public st2(kyc kycVar, e eVar, int i, m98 m98Var) {
        this.a = (byte) 2;
        this.d = kycVar;
        this.c = eVar;
        this.b = i;
        this.e = m98Var;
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
                boolean T = hh2.T(chat);
                int i2 = this.b;
                if (!T) {
                    ef efVar = new ef(3, null, eVar.getContext());
                    efVar.r(250L);
                    pq7.v1(i2).R(eVar.getParentActivity(), chat.id, eVar, new tt2(efVar, eVar, i2, j, booleanValue), null);
                    return;
                }
                long j2 = chat.id;
                pq7.v1(i2).c3(-j2, j, false, booleanValue, new a10(eVar, j2, (byte) 1));
                return;
            case 1:
                o54 o54Var = (o54) obj4;
                int[] iArr = (int[]) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                e eVar2 = o54Var.l1;
                iArr[0] = iArr[0] + 1;
                if (((Boolean) obj).booleanValue()) {
                    iArr[1] = iArr[1] + 1;
                }
                if (iArr[0] == i && iArr[1] > 0) {
                    o54Var.dismiss();
                    w51.g(eVar2, new cnb(eVar2.getFragmentView().getContext(), (TLObject) arrayList.get(0), iArr[1], 2, null, eVar2.getResourceProvider()), 1500).j();
                    return;
                }
                return;
            case 2:
                e eVar3 = (e) obj4;
                m98 m98Var = (m98) obj2;
                ((kyc) obj3).a(Boolean.FALSE);
                if (!((Boolean) obj).booleanValue()) {
                    w51 Q = d61.Y().Q(2131624012, 36, xo6.M0(2131749165, null));
                    Q.j = 5000;
                    Q.j();
                    return;
                } else if (LaunchActivity.T() == eVar3 && hwc.w0 == i) {
                    m98Var.run();
                    return;
                } else {
                    w51 Q2 = d61.Y().Q(2131623990, 36, xo6.M0(2131749166, null));
                    Q2.j = 5000;
                    Q2.j();
                    return;
                }
            case 3:
                LaunchActivity launchActivity = (LaunchActivity) obj4;
                pc6 pc6Var = (pc6) obj3;
                Long l = (Long) obj2;
                TL_stories.TL_storyAlbum tL_storyAlbum = (TL_stories.TL_storyAlbum) obj;
                String str = LaunchActivity.J1;
                try {
                    pc6Var.run();
                } catch (Exception e) {
                    tk4.g(e, true);
                }
                LaunchActivity.R();
                if (tL_storyAlbum == null) {
                    d61 Y = d61.Y();
                    if (Y != null) {
                        ax2.v(null, 2131744180, Y, 2131624248, 36);
                        return;
                    }
                    return;
                }
                Bundle bundle = new Bundle();
                if (l.longValue() > 0) {
                    bundle.putLong("user_id", l.longValue());
                    if (l.longValue() == hwc.h(launchActivity.S).e()) {
                        z = true;
                    }
                    bundle.putBoolean("my_profile", z);
                } else {
                    bundle.putLong("chat_id", -l.longValue());
                }
                bundle.putInt("open_story_album_id", i);
                launchActivity.u0(new ProfileActivity(bundle, null));
                return;
            case 4:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj4;
                String str2 = (String) obj3;
                kbb kbbVar = (kbb) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    z98.q(i, tL_starGiftUnique.slug, false);
                    z98.x(tL_starGiftUnique, xo6.a0(null, null, 2131749481, str2), null);
                    return;
                }
                ygb.v(i, false).O(tL_starGiftUnique.slug);
                kbbVar.run();
                z98.x(tL_starGiftUnique, xo6.a0(null, null, 2131749281, str2), null);
                return;
            case 5:
                PhotoViewer photoViewer = (PhotoViewer) obj4;
                hqc hqcVar = (hqc) obj3;
                fi7 fi7Var = (fi7) obj2;
                String str3 = (String) obj;
                Drawable[] drawableArr = PhotoViewer.i9;
                if (i == photoViewer.S4) {
                    photoViewer.q5 = str3;
                    if (hqcVar.s() && hqcVar.b(fi7Var, photoViewer.q5)) {
                        boolean z2 = photoViewer.p5;
                        t7 t7Var = photoViewer.s0;
                        if (z2) {
                            t7Var.S(20);
                            photoViewer.s0.u(19);
                            return;
                        }
                        t7Var.S(19);
                        photoViewer.s0.u(20);
                        return;
                    }
                    photoViewer.s0.u(19);
                    photoViewer.s0.u(20);
                    return;
                }
                return;
            case 6:
                w3a w3aVar = (w3a) obj4;
                nn0 nn0Var = (nn0) obj3;
                String str4 = (String) obj2;
                SpannableString spannableString = (SpannableString) obj;
                if (i == w3aVar.M && w3aVar.y == nn0Var) {
                    Editable text = w3aVar.f.getText();
                    if (TextUtils.equals(str4, text)) {
                        for (vo2 vo2Var : (vo2[]) text.getSpans(0, text.length(), vo2.class)) {
                            text.removeSpan(vo2Var);
                        }
                        vo2[] vo2VarArr = (vo2[]) spannableString.getSpans(0, spannableString.length(), vo2.class);
                        int length = text.length();
                        for (int i3 = 0; i3 < vo2VarArr.length; i3++) {
                            int spanStart = spannableString.getSpanStart(vo2VarArr[i3]);
                            int spanEnd = spannableString.getSpanEnd(vo2VarArr[i3]);
                            if (spanStart >= 0 && spanEnd <= length && spanStart < spanEnd) {
                                text.setSpan(vo2VarArr[i3], spanStart, spanEnd, 33);
                            }
                        }
                        w3aVar.L = str4;
                        return;
                    }
                    return;
                }
                return;
            case 7:
                meb mebVar = (meb) obj4;
                n18 n18Var = (n18) obj3;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    mebVar.u2();
                    n18Var.a(Boolean.FALSE);
                    return;
                }
                cn.h3(new at1(tL_starGiftUnique2.slug, this.b, new vh9(mebVar, n18Var, (byte) 18), 0, (byte) 12), meb.E3[0]);
                return;
            case 8:
                meb mebVar2 = (meb) obj4;
                ArrayList arrayList2 = (ArrayList) obj3;
                n18 n18Var2 = (n18) obj2;
                if (((Boolean) obj).booleanValue()) {
                    mebVar2.g2(arrayList2, i + 1, n18Var2);
                    return;
                }
                return;
            case 9:
                b81 b81Var = (b81) obj4;
                Context context = (Context) obj3;
                h8c h8cVar = (h8c) obj2;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj;
                if (savedStarGift != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(b81Var.getText());
                    spannableStringBuilder.append((CharSequence) " ").append((CharSequence) c81.b(xo6.M0(2131744669, null), new qxa(this.b, context, h8cVar, savedStarGift, (byte) 6), h8cVar, null));
                    b81Var.setText(spannableStringBuilder);
                    return;
                }
                return;
            case 10:
                x88 x88Var = (x88) obj3;
                we5 we5Var = (we5) obj2;
                kyc kycVar = (kyc) obj;
                if (oxc.c(i, (String) obj4)) {
                    x88Var.dismiss();
                    kycVar.a(null);
                    return;
                }
                kycVar.a(we5Var);
                return;
            default:
                DictationAsr.F0((String) obj4, ((String[]) obj3)[((Integer) obj).intValue()]);
                ((kyc) obj2).a(Integer.valueOf(i));
                return;
        }
    }

    public st2(i01 i01Var, Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = i01Var;
        this.d = obj;
        this.b = i;
        this.e = obj2;
    }

    public st2(int i, Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }

    public st2(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public st2(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }
}
