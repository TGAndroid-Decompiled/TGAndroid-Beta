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
public final class jp2 implements ngc {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;

    public jp2(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, String str, rva rvaVar) {
        this.a = (byte) 4;
        this.b = i;
        this.c = tL_starGiftUnique;
        this.d = str;
        this.e = rvaVar;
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
                boolean T = gd2.T(chat);
                int i2 = this.b;
                if (!T) {
                    id idVar = new id(3, null, eVar.getContext());
                    idVar.q(250L);
                    ef7.s1(i2).R(eVar.getParentActivity(), chat.id, eVar, new kp2(idVar, eVar, i2, j, booleanValue), null);
                    return;
                }
                long j2 = chat.id;
                ef7.s1(i2).Z2(-j2, j, false, booleanValue, new jy(eVar, j2, (byte) 1));
                return;
            case 1:
                xy3 xy3Var = (xy3) obj4;
                int[] iArr = (int[]) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                e eVar2 = xy3Var.m1;
                iArr[0] = iArr[0] + 1;
                if (((Boolean) obj).booleanValue()) {
                    iArr[1] = iArr[1] + 1;
                }
                if (iArr[0] == i && iArr[1] > 0) {
                    xy3Var.dismiss();
                    w21.g(eVar2, new h7b(eVar2.getFragmentView().getContext(), (TLObject) arrayList.get(0), iArr[1], 2, null, eVar2.getResourceProvider()), 1500).j();
                    return;
                }
                return;
            case 2:
                e eVar3 = (e) obj4;
                a36 a36Var = (a36) obj2;
                ((pva) obj3).a(Boolean.FALSE);
                if (!((Boolean) obj).booleanValue()) {
                    w21 Q = e31.Y().Q(2131624012, 36, xd6.M0(2131749272, null));
                    Q.j = 5000;
                    Q.j();
                    return;
                } else if (LaunchActivity.S() == eVar3 && wec.t0 == i) {
                    a36Var.run();
                    return;
                } else {
                    w21 Q2 = e31.Y().Q(2131623990, 36, xd6.M0(2131749273, null));
                    Q2.j = 5000;
                    Q2.j();
                    return;
                }
            case 3:
                LaunchActivity launchActivity = (LaunchActivity) obj4;
                qi5 qi5Var = (qi5) obj3;
                Long l = (Long) obj2;
                TL_stories.TL_storyAlbum tL_storyAlbum = (TL_stories.TL_storyAlbum) obj;
                String str = LaunchActivity.C1;
                try {
                    qi5Var.run();
                } catch (Exception e) {
                    ed4.g(e, true);
                }
                LaunchActivity.Q();
                if (tL_storyAlbum == null) {
                    e31 Y = e31.Y();
                    if (Y != null) {
                        ls2.u(null, 2131744379, Y, 2131624233, 36);
                        return;
                    }
                    return;
                }
                Bundle bundle = new Bundle();
                if (l.longValue() > 0) {
                    bundle.putLong("user_id", l.longValue());
                    if (l.longValue() == wec.h(launchActivity.P).e()) {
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
                rva rvaVar = (rva) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    lw7.o(i, tL_starGiftUnique.slug, false);
                    lw7.v(tL_starGiftUnique, xd6.a0(null, null, 2131749573, str2));
                    return;
                }
                e1b.v(i, false).O(tL_starGiftUnique.slug);
                rvaVar.run();
                lw7.v(tL_starGiftUnique, xd6.a0(null, null, 2131749376, str2));
                return;
            case 5:
                PhotoViewer photoViewer = (PhotoViewer) obj4;
                y8c y8cVar = (y8c) obj3;
                a77 a77Var = (a77) obj2;
                String str3 = (String) obj;
                Drawable[] drawableArr = PhotoViewer.e9;
                if (i == photoViewer.P4) {
                    photoViewer.n5 = str3;
                    if (y8cVar.r() && y8cVar.a(a77Var, photoViewer.n5)) {
                        boolean z2 = photoViewer.m5;
                        r7 r7Var = photoViewer.p0;
                        if (z2) {
                            r7Var.S(20);
                            photoViewer.p0.u(19);
                            return;
                        }
                        r7Var.S(19);
                        photoViewer.p0.u(20);
                        return;
                    }
                    photoViewer.p0.u(19);
                    photoViewer.p0.u(20);
                    return;
                }
                return;
            case 6:
                aq9 aq9Var = (aq9) obj4;
                mk0 mk0Var = (mk0) obj3;
                String str4 = (String) obj2;
                SpannableString spannableString = (SpannableString) obj;
                if (i == aq9Var.J && aq9Var.y == mk0Var) {
                    Editable text = aq9Var.f.getText();
                    if (TextUtils.equals(str4, text)) {
                        for (pk2 pk2Var : (pk2[]) text.getSpans(0, text.length(), pk2.class)) {
                            text.removeSpan(pk2Var);
                        }
                        pk2[] pk2VarArr = (pk2[]) spannableString.getSpans(0, spannableString.length(), pk2.class);
                        int length = text.length();
                        for (int i3 = 0; i3 < pk2VarArr.length; i3++) {
                            int spanStart = spannableString.getSpanStart(pk2VarArr[i3]);
                            int spanEnd = spannableString.getSpanEnd(pk2VarArr[i3]);
                            if (spanStart >= 0 && spanEnd <= length && spanStart < spanEnd) {
                                text.setSpan(pk2VarArr[i3], spanStart, spanEnd, 33);
                            }
                        }
                        aq9Var.I = str4;
                        return;
                    }
                    return;
                }
                return;
            case 7:
                z41 z41Var = (z41) obj4;
                Context context = (Context) obj3;
                trb trbVar = (trb) obj2;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj;
                if (savedStarGift != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(z41Var.getText());
                    spannableStringBuilder.append((CharSequence) " ").append((CharSequence) a51.b(xd6.M0(2131744868, null), new lja(this.b, context, trbVar, savedStarGift, (byte) 3), trbVar, null));
                    z41Var.setText(spannableStringBuilder);
                    return;
                }
                return;
            default:
                DictationAsr.e0((String) obj4, ((String[]) obj3)[((Integer) obj).intValue()]);
                ((ngc) obj2).a(Integer.valueOf(i));
                return;
        }
    }

    public jp2(xy3 xy3Var, int[] iArr, int i, ArrayList arrayList) {
        this.a = (byte) 1;
        this.c = xy3Var;
        this.d = iArr;
        this.b = i;
        this.e = arrayList;
    }

    public jp2(pva pvaVar, e eVar, int i, a36 a36Var) {
        this.a = (byte) 2;
        this.d = pvaVar;
        this.c = eVar;
        this.b = i;
        this.e = a36Var;
    }

    public jp2(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public jp2(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }
}
