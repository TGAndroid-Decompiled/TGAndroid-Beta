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
public final class pq2 implements pic {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;

    public pq2(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, String str, oxa oxaVar) {
        this.a = (byte) 4;
        this.b = i;
        this.c = tL_starGiftUnique;
        this.d = str;
        this.e = oxaVar;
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
                boolean T = ne2.T(chat);
                int i2 = this.b;
                if (!T) {
                    pd pdVar = new pd(3, null, eVar.getContext());
                    pdVar.q(250L);
                    yg7.s1(i2).R(eVar.getParentActivity(), chat.id, eVar, new qq2(pdVar, eVar, i2, j, booleanValue), null);
                    return;
                }
                long j2 = chat.id;
                yg7.s1(i2).Y2(-j2, j, false, booleanValue, new iz(eVar, j2, (byte) 1));
                return;
            case 1:
                o04 o04Var = (o04) obj4;
                int[] iArr = (int[]) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                e eVar2 = o04Var.i1;
                iArr[0] = iArr[0] + 1;
                if (((Boolean) obj).booleanValue()) {
                    iArr[1] = iArr[1] + 1;
                }
                if (iArr[0] == i && iArr[1] > 0) {
                    o04Var.dismiss();
                    t31.g(eVar2, new f9b(eVar2.getFragmentView().getContext(), (TLObject) arrayList.get(0), iArr[1], 2, null, eVar2.getResourceProvider()), 1500).j();
                    return;
                }
                return;
            case 2:
                e eVar3 = (e) obj4;
                r46 r46Var = (r46) obj2;
                ((mxa) obj3).a(Boolean.FALSE);
                if (!((Boolean) obj).booleanValue()) {
                    t31 Q = b41.Y().Q(2131624012, 36, of6.M0(2131749272, null));
                    Q.j = 5000;
                    Q.j();
                    return;
                } else if (LaunchActivity.S() == eVar3 && xgc.t0 == i) {
                    r46Var.run();
                    return;
                } else {
                    t31 Q2 = b41.Y().Q(2131623990, 36, of6.M0(2131749273, null));
                    Q2.j = 5000;
                    Q2.j();
                    return;
                }
            case 3:
                LaunchActivity launchActivity = (LaunchActivity) obj4;
                nk5 nk5Var = (nk5) obj3;
                Long l = (Long) obj2;
                TL_stories.TL_storyAlbum tL_storyAlbum = (TL_stories.TL_storyAlbum) obj;
                String str = LaunchActivity.C1;
                try {
                    nk5Var.run();
                } catch (Exception e) {
                    ue4.g(e, true);
                }
                LaunchActivity.Q();
                if (tL_storyAlbum == null) {
                    b41 Y = b41.Y();
                    if (Y != null) {
                        wt2.v(null, 2131744373, Y, 2131624233, 36);
                        return;
                    }
                    return;
                }
                Bundle bundle = new Bundle();
                if (l.longValue() > 0) {
                    bundle.putLong("user_id", l.longValue());
                    if (l.longValue() == xgc.h(launchActivity.P).e()) {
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
                oxa oxaVar = (oxa) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    fy7.o(i, tL_starGiftUnique.slug, false);
                    fy7.v(tL_starGiftUnique, of6.a0(null, null, 2131749573, str2));
                    return;
                }
                b3b.v(i, false).O(tL_starGiftUnique.slug);
                oxaVar.run();
                fy7.v(tL_starGiftUnique, of6.a0(null, null, 2131749376, str2));
                return;
            case 5:
                PhotoViewer photoViewer = (PhotoViewer) obj4;
                yac yacVar = (yac) obj3;
                s87 s87Var = (s87) obj2;
                String str3 = (String) obj;
                Drawable[] drawableArr = PhotoViewer.e9;
                if (i == photoViewer.P4) {
                    photoViewer.n5 = str3;
                    if (yacVar.r() && yacVar.a(s87Var, photoViewer.n5)) {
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
                tr9 tr9Var = (tr9) obj4;
                jl0 jl0Var = (jl0) obj3;
                String str4 = (String) obj2;
                SpannableString spannableString = (SpannableString) obj;
                if (i == tr9Var.J && tr9Var.y == jl0Var) {
                    Editable text = tr9Var.f.getText();
                    if (TextUtils.equals(str4, text)) {
                        for (vl2 vl2Var : (vl2[]) text.getSpans(0, text.length(), vl2.class)) {
                            text.removeSpan(vl2Var);
                        }
                        vl2[] vl2VarArr = (vl2[]) spannableString.getSpans(0, spannableString.length(), vl2.class);
                        int length = text.length();
                        for (int i3 = 0; i3 < vl2VarArr.length; i3++) {
                            int spanStart = spannableString.getSpanStart(vl2VarArr[i3]);
                            int spanEnd = spannableString.getSpanEnd(vl2VarArr[i3]);
                            if (spanStart >= 0 && spanEnd <= length && spanStart < spanEnd) {
                                text.setSpan(vl2VarArr[i3], spanStart, spanEnd, 33);
                            }
                        }
                        tr9Var.I = str4;
                        return;
                    }
                    return;
                }
                return;
            case 7:
                w51 w51Var = (w51) obj4;
                Context context = (Context) obj3;
                rtb rtbVar = (rtb) obj2;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj;
                if (savedStarGift != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(w51Var.getText());
                    spannableStringBuilder.append((CharSequence) " ").append((CharSequence) x51.b(of6.M0(2131744862, null), new ska(this.b, context, rtbVar, savedStarGift, (byte) 4), rtbVar, null));
                    w51Var.setText(spannableStringBuilder);
                    return;
                }
                return;
            default:
                DictationAsr.k0((String) obj4, ((String[]) obj3)[((Integer) obj).intValue()]);
                ((pic) obj2).a(Integer.valueOf(i));
                return;
        }
    }

    public pq2(o04 o04Var, int[] iArr, int i, ArrayList arrayList) {
        this.a = (byte) 1;
        this.c = o04Var;
        this.d = iArr;
        this.b = i;
        this.e = arrayList;
    }

    public pq2(mxa mxaVar, e eVar, int i, r46 r46Var) {
        this.a = (byte) 2;
        this.d = mxaVar;
        this.c = eVar;
        this.b = i;
        this.e = r46Var;
    }

    public pq2(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public pq2(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }
}
