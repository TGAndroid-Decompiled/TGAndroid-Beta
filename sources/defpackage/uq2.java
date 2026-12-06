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
public final class uq2 implements mkc {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;

    public uq2(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, String str, mza mzaVar) {
        this.a = (byte) 4;
        this.b = i;
        this.c = tL_starGiftUnique;
        this.d = str;
        this.e = mzaVar;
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
                boolean T = se2.T(chat);
                int i2 = this.b;
                if (!T) {
                    wd wdVar = new wd(3, null, eVar.getContext());
                    wdVar.t(250L);
                    qh7.s1(i2).R(eVar.getParentActivity(), chat.id, eVar, new vq2(wdVar, eVar, i2, j, booleanValue), null);
                    return;
                }
                long j2 = chat.id;
                qh7.s1(i2).Z2(-j2, j, false, booleanValue, new oz(eVar, j2, (byte) 1));
                return;
            case 1:
                t04 t04Var = (t04) obj4;
                int[] iArr = (int[]) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                e eVar2 = t04Var.i1;
                iArr[0] = iArr[0] + 1;
                if (((Boolean) obj).booleanValue()) {
                    iArr[1] = iArr[1] + 1;
                }
                if (iArr[0] == i && iArr[1] > 0) {
                    t04Var.dismiss();
                    z31.g(eVar2, new cbb(eVar2.getFragmentView().getContext(), (TLObject) arrayList.get(0), iArr[1], 2, null, eVar2.getResourceProvider()), 1500).j();
                    return;
                }
                return;
            case 2:
                e eVar3 = (e) obj4;
                h56 h56Var = (h56) obj2;
                ((kza) obj3).a(Boolean.FALSE);
                if (!((Boolean) obj).booleanValue()) {
                    z31 Q = h41.Y().Q(2131624012, 36, fg6.M0(2131749273, null));
                    Q.j = 5000;
                    Q.j();
                    return;
                } else if (LaunchActivity.S() == eVar3 && uic.t0 == i) {
                    h56Var.run();
                    return;
                } else {
                    z31 Q2 = h41.Y().Q(2131623990, 36, fg6.M0(2131749274, null));
                    Q2.j = 5000;
                    Q2.j();
                    return;
                }
            case 3:
                LaunchActivity launchActivity = (LaunchActivity) obj4;
                uh5 uh5Var = (uh5) obj3;
                Long l = (Long) obj2;
                TL_stories.TL_storyAlbum tL_storyAlbum = (TL_stories.TL_storyAlbum) obj;
                String str = LaunchActivity.C1;
                try {
                    uh5Var.run();
                } catch (Exception e) {
                    if4.g(e, true);
                }
                LaunchActivity.Q();
                if (tL_storyAlbum == null) {
                    h41 Y = h41.Y();
                    if (Y != null) {
                        gu2.u(null, 2131744329, Y, 2131624234, 36);
                        return;
                    }
                    return;
                }
                Bundle bundle = new Bundle();
                if (l.longValue() > 0) {
                    bundle.putLong("user_id", l.longValue());
                    if (l.longValue() == uic.h(launchActivity.P).e()) {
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
                mza mzaVar = (mza) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    wz7.p(i, tL_starGiftUnique.slug, false);
                    wz7.w(tL_starGiftUnique, fg6.a0(null, null, 2131749574, str2));
                    return;
                }
                x4b.v(i, false).O(tL_starGiftUnique.slug);
                mzaVar.run();
                wz7.w(tL_starGiftUnique, fg6.a0(null, null, 2131749377, str2));
                return;
            case 5:
                PhotoViewer photoViewer = (PhotoViewer) obj4;
                tcc tccVar = (tcc) obj3;
                k97 k97Var = (k97) obj2;
                String str3 = (String) obj;
                Drawable[] drawableArr = PhotoViewer.e9;
                if (i == photoViewer.P4) {
                    photoViewer.n5 = str3;
                    if (tccVar.s() && tccVar.b(k97Var, photoViewer.n5)) {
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
                kt9 kt9Var = (kt9) obj4;
                ql0 ql0Var = (ql0) obj3;
                String str4 = (String) obj2;
                SpannableString spannableString = (SpannableString) obj;
                if (i == kt9Var.J && kt9Var.y == ql0Var) {
                    Editable text = kt9Var.f.getText();
                    if (TextUtils.equals(str4, text)) {
                        for (am2 am2Var : (am2[]) text.getSpans(0, text.length(), am2.class)) {
                            text.removeSpan(am2Var);
                        }
                        am2[] am2VarArr = (am2[]) spannableString.getSpans(0, spannableString.length(), am2.class);
                        int length = text.length();
                        for (int i3 = 0; i3 < am2VarArr.length; i3++) {
                            int spanStart = spannableString.getSpanStart(am2VarArr[i3]);
                            int spanEnd = spannableString.getSpanEnd(am2VarArr[i3]);
                            if (spanStart >= 0 && spanEnd <= length && spanStart < spanEnd) {
                                text.setSpan(am2VarArr[i3], spanStart, spanEnd, 33);
                            }
                        }
                        kt9Var.I = str4;
                        return;
                    }
                    return;
                }
                return;
            case 7:
                c61 c61Var = (c61) obj4;
                Context context = (Context) obj3;
                nvb nvbVar = (nvb) obj2;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj;
                if (savedStarGift != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(c61Var.getText());
                    spannableStringBuilder.append((CharSequence) " ").append((CharSequence) d61.b(fg6.M0(2131744818, null), new xla(this.b, context, nvbVar, savedStarGift, (byte) 5), nvbVar, null));
                    c61Var.setText(spannableStringBuilder);
                    return;
                }
                return;
            default:
                DictationAsr.p0((String) obj4, ((String[]) obj3)[((Integer) obj).intValue()]);
                ((mkc) obj2).a(Integer.valueOf(i));
                return;
        }
    }

    public uq2(t04 t04Var, int[] iArr, int i, ArrayList arrayList) {
        this.a = (byte) 1;
        this.c = t04Var;
        this.d = iArr;
        this.b = i;
        this.e = arrayList;
    }

    public uq2(kza kzaVar, e eVar, int i, h56 h56Var) {
        this.a = (byte) 2;
        this.d = kzaVar;
        this.c = eVar;
        this.b = i;
        this.e = h56Var;
    }

    public uq2(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public uq2(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }
}
