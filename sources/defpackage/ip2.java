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
public final class ip2 implements gfc {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;

    public ip2(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, String str, jua juaVar) {
        this.a = (byte) 4;
        this.b = i;
        this.c = tL_starGiftUnique;
        this.d = str;
        this.e = juaVar;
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
                boolean T = fd2.T(chat);
                int i2 = this.b;
                if (!T) {
                    hd hdVar = new hd(3, null, eVar.getContext());
                    hdVar.q(250L);
                    ce7.s1(i2).R(eVar.getParentActivity(), chat.id, eVar, new jp2(hdVar, eVar, i2, j, booleanValue), null);
                    return;
                }
                long j2 = chat.id;
                ce7.s1(i2).Z2(-j2, j, false, booleanValue, new jy(eVar, j2, (byte) 1));
                return;
            case 1:
                uy3 uy3Var = (uy3) obj4;
                int[] iArr = (int[]) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                e eVar2 = uy3Var.m1;
                iArr[0] = iArr[0] + 1;
                if (((Boolean) obj).booleanValue()) {
                    iArr[1] = iArr[1] + 1;
                }
                if (iArr[0] == i && iArr[1] > 0) {
                    uy3Var.dismiss();
                    w21.g(eVar2, new b6b(eVar2.getFragmentView().getContext(), (TLObject) arrayList.get(0), iArr[1], 2, null, eVar2.getResourceProvider()), 1500).j();
                    return;
                }
                return;
            case 2:
                e eVar3 = (e) obj4;
                x16 x16Var = (x16) obj2;
                ((hua) obj3).a(Boolean.FALSE);
                if (!((Boolean) obj).booleanValue()) {
                    w21 Q = e31.Y().Q(2131624012, 36, sc6.M0(2131749272, null));
                    Q.j = 5000;
                    Q.j();
                    return;
                } else if (LaunchActivity.S() == eVar3 && pdc.t0 == i) {
                    x16Var.run();
                    return;
                } else {
                    w21 Q2 = e31.Y().Q(2131623990, 36, sc6.M0(2131749273, null));
                    Q2.j = 5000;
                    Q2.j();
                    return;
                }
            case 3:
                LaunchActivity launchActivity = (LaunchActivity) obj4;
                sh5 sh5Var = (sh5) obj3;
                Long l = (Long) obj2;
                TL_stories.TL_storyAlbum tL_storyAlbum = (TL_stories.TL_storyAlbum) obj;
                String str = LaunchActivity.C1;
                try {
                    sh5Var.run();
                } catch (Exception e) {
                    yc4.g(e, true);
                }
                LaunchActivity.Q();
                if (tL_storyAlbum == null) {
                    e31 Y = e31.Y();
                    if (Y != null) {
                        ks2.v(null, 2131744379, Y, 2131624233, 36);
                        return;
                    }
                    return;
                }
                Bundle bundle = new Bundle();
                if (l.longValue() > 0) {
                    bundle.putLong("user_id", l.longValue());
                    if (l.longValue() == pdc.h(launchActivity.P).e()) {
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
                jua juaVar = (jua) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    ev7.o(i, tL_starGiftUnique.slug, false);
                    ev7.v(tL_starGiftUnique, sc6.a0(null, null, 2131749573, str2));
                    return;
                }
                wza.v(i, false).O(tL_starGiftUnique.slug);
                juaVar.run();
                ev7.v(tL_starGiftUnique, sc6.a0(null, null, 2131749376, str2));
                return;
            case 5:
                PhotoViewer photoViewer = (PhotoViewer) obj4;
                r7c r7cVar = (r7c) obj3;
                y57 y57Var = (y57) obj2;
                String str3 = (String) obj;
                Drawable[] drawableArr = PhotoViewer.d9;
                if (i == photoViewer.P4) {
                    photoViewer.n5 = str3;
                    if (r7cVar.r() && r7cVar.a(y57Var, photoViewer.n5)) {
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
                so9 so9Var = (so9) obj4;
                mk0 mk0Var = (mk0) obj3;
                String str4 = (String) obj2;
                SpannableString spannableString = (SpannableString) obj;
                if (i == so9Var.J && so9Var.y == mk0Var) {
                    Editable text = so9Var.f.getText();
                    if (TextUtils.equals(str4, text)) {
                        for (ok2 ok2Var : (ok2[]) text.getSpans(0, text.length(), ok2.class)) {
                            text.removeSpan(ok2Var);
                        }
                        ok2[] ok2VarArr = (ok2[]) spannableString.getSpans(0, spannableString.length(), ok2.class);
                        int length = text.length();
                        for (int i3 = 0; i3 < ok2VarArr.length; i3++) {
                            int spanStart = spannableString.getSpanStart(ok2VarArr[i3]);
                            int spanEnd = spannableString.getSpanEnd(ok2VarArr[i3]);
                            if (spanStart >= 0 && spanEnd <= length && spanStart < spanEnd) {
                                text.setSpan(ok2VarArr[i3], spanStart, spanEnd, 33);
                            }
                        }
                        so9Var.I = str4;
                        return;
                    }
                    return;
                }
                return;
            case 7:
                z41 z41Var = (z41) obj4;
                Context context = (Context) obj3;
                kqb kqbVar = (kqb) obj2;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj;
                if (savedStarGift != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(z41Var.getText());
                    spannableStringBuilder.append((CharSequence) " ").append((CharSequence) a51.b(sc6.M0(2131744868, null), new fia(this.b, context, kqbVar, savedStarGift, (byte) 3), kqbVar, null));
                    z41Var.setText(spannableStringBuilder);
                    return;
                }
                return;
            default:
                DictationAsr.d0((String) obj4, ((String[]) obj3)[((Integer) obj).intValue()]);
                ((gfc) obj2).a(Integer.valueOf(i));
                return;
        }
    }

    public ip2(uy3 uy3Var, int[] iArr, int i, ArrayList arrayList) {
        this.a = (byte) 1;
        this.c = uy3Var;
        this.d = iArr;
        this.b = i;
        this.e = arrayList;
    }

    public ip2(hua huaVar, e eVar, int i, x16 x16Var) {
        this.a = (byte) 2;
        this.d = huaVar;
        this.c = eVar;
        this.b = i;
        this.e = x16Var;
    }

    public ip2(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public ip2(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }
}
