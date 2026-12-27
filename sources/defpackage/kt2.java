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
public final class kt2 implements qhe {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;

    public kt2(qhe qheVar, e eVar, int i, h98 h98Var) {
        this.a = (byte) 2;
        this.d = qheVar;
        this.c = eVar;
        this.b = i;
        this.e = h98Var;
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
                boolean T = yg2.T(chat);
                int i2 = this.b;
                if (!T) {
                    df dfVar = new df(3, null, eVar.getContext());
                    dfVar.r(250L);
                    kq7.w1(i2).R(eVar.getParentActivity(), chat.id, eVar, new lt2(dfVar, eVar, i2, j, booleanValue), null);
                    return;
                }
                long j2 = chat.id;
                kq7.w1(i2).d3(-j2, j, false, booleanValue, new y00(eVar, j2, (byte) 1));
                return;
            case 1:
                i54 i54Var = (i54) obj4;
                int[] iArr = (int[]) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                e eVar2 = i54Var.l1;
                iArr[0] = iArr[0] + 1;
                if (((Boolean) obj).booleanValue()) {
                    iArr[1] = iArr[1] + 1;
                }
                if (iArr[0] == i && iArr[1] > 0) {
                    i54Var.dismiss();
                    q51.g(eVar2, new vmb(eVar2.getFragmentView().getContext(), (TLObject) arrayList.get(0), iArr[1], 2, null, eVar2.getResourceProvider()), 1500).j();
                    return;
                }
                return;
            case 2:
                e eVar3 = (e) obj4;
                h98 h98Var = (h98) obj2;
                ((qhe) obj3).a(Boolean.FALSE);
                if (!((Boolean) obj).booleanValue()) {
                    q51 Q = x51.Y().Q(2131624012, 36, qo6.M0(2131749168, null));
                    Q.j = 5000;
                    Q.j();
                    return;
                } else if (LaunchActivity.T() == eVar3 && mfe.w0 == i) {
                    h98Var.run();
                    return;
                } else {
                    q51 Q2 = x51.Y().Q(2131623990, 36, qo6.M0(2131749169, null));
                    Q2.j = 5000;
                    Q2.j();
                    return;
                }
            case 3:
                LaunchActivity launchActivity = (LaunchActivity) obj4;
                hc6 hc6Var = (hc6) obj3;
                Long l = (Long) obj2;
                TL_stories.TL_storyAlbum tL_storyAlbum = (TL_stories.TL_storyAlbum) obj;
                String str = LaunchActivity.I1;
                try {
                    hc6Var.run();
                } catch (Exception e) {
                    mk4.g(e, true);
                }
                LaunchActivity.R();
                if (tL_storyAlbum == null) {
                    x51 Y = x51.Y();
                    if (Y != null) {
                        sw2.v(null, 2131744183, Y, 2131624248, 36);
                        return;
                    }
                    return;
                }
                Bundle bundle = new Bundle();
                if (l.longValue() > 0) {
                    bundle.putLong("user_id", l.longValue());
                    if (l.longValue() == mfe.h(launchActivity.S).e()) {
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
                bbb bbbVar = (bbb) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    u98.q(i, tL_starGiftUnique.slug, false);
                    u98.x(tL_starGiftUnique, qo6.a0(null, null, 2131749484, str2), null);
                    return;
                }
                sgb.v(i, false).O(tL_starGiftUnique.slug);
                bbbVar.run();
                u98.x(tL_starGiftUnique, qo6.a0(null, null, 2131749284, str2), null);
                return;
            case 5:
                PhotoViewer photoViewer = (PhotoViewer) obj4;
                l9e l9eVar = (l9e) obj3;
                vh7 vh7Var = (vh7) obj2;
                String str3 = (String) obj;
                Drawable[] drawableArr = PhotoViewer.i9;
                if (i == photoViewer.S4) {
                    photoViewer.q5 = str3;
                    if (l9eVar.t() && l9eVar.b(vh7Var, photoViewer.q5)) {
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
                p3a p3aVar = (p3a) obj4;
                jn0 jn0Var = (jn0) obj3;
                String str4 = (String) obj2;
                SpannableString spannableString = (SpannableString) obj;
                if (i == p3aVar.M && p3aVar.y == jn0Var) {
                    Editable text = p3aVar.f.getText();
                    if (TextUtils.equals(str4, text)) {
                        for (no2 no2Var : (no2[]) text.getSpans(0, text.length(), no2.class)) {
                            text.removeSpan(no2Var);
                        }
                        no2[] no2VarArr = (no2[]) spannableString.getSpans(0, spannableString.length(), no2.class);
                        int length = text.length();
                        for (int i3 = 0; i3 < no2VarArr.length; i3++) {
                            int spanStart = spannableString.getSpanStart(no2VarArr[i3]);
                            int spanEnd = spannableString.getSpanEnd(no2VarArr[i3]);
                            if (spanStart >= 0 && spanEnd <= length && spanStart < spanEnd) {
                                text.setSpan(no2VarArr[i3], spanStart, spanEnd, 33);
                            }
                        }
                        p3aVar.L = str4;
                        return;
                    }
                    return;
                }
                return;
            case 7:
                geb gebVar = (geb) obj4;
                mn7 mn7Var = (mn7) obj3;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    gebVar.u2();
                    mn7Var.a(Boolean.FALSE);
                    return;
                }
                an.i3(new us1(tL_starGiftUnique2.slug, this.b, new pu9(gebVar, mn7Var, (byte) 17), 0, (byte) 12), geb.E3[0]);
                return;
            case 8:
                geb gebVar2 = (geb) obj4;
                ArrayList arrayList2 = (ArrayList) obj3;
                mn7 mn7Var2 = (mn7) obj2;
                if (((Boolean) obj).booleanValue()) {
                    gebVar2.g2(arrayList2, i + 1, mn7Var2);
                    return;
                }
                return;
            case 9:
                v71 v71Var = (v71) obj4;
                Context context = (Context) obj3;
                krd krdVar = (krd) obj2;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj;
                if (savedStarGift != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(v71Var.getText());
                    spannableStringBuilder.append((CharSequence) " ").append((CharSequence) w71.b(qo6.M0(2131744672, null), new ixa(this.b, context, krdVar, savedStarGift, (byte) 6), krdVar, null));
                    v71Var.setText(spannableStringBuilder);
                    return;
                }
                return;
            case 10:
                s88 s88Var = (s88) obj3;
                pe5 pe5Var = (pe5) obj2;
                qhe qheVar = (qhe) obj;
                if (uge.c(i, (String) obj4)) {
                    s88Var.dismiss();
                    qheVar.a(null);
                    return;
                }
                qheVar.a(pe5Var);
                return;
            case 11:
                String str5 = (String) obj4;
                TLRPC.User user = (TLRPC.User) obj3;
                s88 s88Var2 = (s88) obj2;
                String str6 = (String) obj;
                if ("WALLET_SEND_UNCERTAIN".equals(str6)) {
                    uge.h(i, str5, user.id);
                    tge.j(tge.k(), str6);
                    return;
                }
                uge.a(i, str5);
                tge.j(s88Var2.j(), str6);
                return;
            default:
                DictationAsr.F0((String) obj4, ((String[]) obj3)[((Integer) obj).intValue()]);
                ((qhe) obj2).a(Integer.valueOf(i));
                return;
        }
    }

    public kt2(d01 d01Var, Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = d01Var;
        this.d = obj;
        this.b = i;
        this.e = obj2;
    }

    public kt2(int i, Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }

    public kt2(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public kt2(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }
}
