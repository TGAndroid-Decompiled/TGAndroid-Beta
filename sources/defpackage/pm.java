package defpackage;

import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.Components.ClippingImageView;
import org.telegram.ui.Components.PollVotesAlert$UserCell;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.SecretMediaViewer;
public final class pm extends qn {
    public final byte b;

    public pm(String str, byte b) {
        super(str, (byte) 0);
        this.b = b;
    }

    @Override
    public final void c(Object obj, float f) {
        switch (this.b) {
            case 0:
                qm qmVar = (qm) obj;
                if (qmVar.e != f) {
                    qmVar.e = f;
                    qmVar.g.invalidate();
                    return;
                }
                return;
            case 1:
                ((ImageReceiver) obj).i1 = f;
                return;
            case 2:
                ((ClippingImageView) obj).setAnimationProgress(f);
                return;
            case 3:
                ((PhotoViewer) obj).setAnimationValue(f);
                return;
            case 4:
                ((tg3) obj).setClipProgress(f);
                return;
            case 5:
                ((l21) obj).setInOutOffset(f);
                return;
            case 6:
                ov1.Ed = (int) f;
                return;
            case 7:
                ((yc2) obj).setTimeAlpha(f);
                return;
            case 8:
                ((v77) obj).d = f;
                return;
            case 9:
                ((d52) obj).b(f);
                return;
            case 10:
                ((PollVotesAlert$UserCell) obj).setPlaceholderAlpha(f);
                return;
            case 11:
                ((aw8) obj).setCrossfadeProgress(f);
                return;
            case 12:
                a69 a69Var = (a69) obj;
                a69Var.H = f;
                a69Var.c();
                a69Var.invalidateSelf();
                return;
            case 13:
                a69 a69Var2 = (a69) obj;
                a69Var2.I = f;
                a69Var2.invalidateSelf();
                return;
            case 14:
                ((SecretMediaViewer) obj).setVideoCrossfadeAlpha(f);
                return;
            case 15:
                ((SecretMediaViewer) obj).setAnimationValue(f);
                return;
            case 16:
                z2a z2aVar = (z2a) obj;
                if (z2aVar.a != f) {
                    z2aVar.a = f;
                    SecretMediaViewer secretMediaViewer = z2aVar.r;
                    secretMediaViewer.R.setAlpha(f);
                    if (z2aVar.b) {
                        era eraVar = secretMediaViewer.R;
                        eraVar.setPivotX(eraVar.getWidth());
                        era eraVar2 = secretMediaViewer.R;
                        eraVar2.setPivotY(eraVar2.getHeight());
                        float f2 = 1.0f - f;
                        float f3 = 1.0f - (0.1f * f2);
                        secretMediaViewer.R.setScaleX(f3);
                        secretMediaViewer.R.setScaleY(f3);
                        zkc zkcVar = secretMediaViewer.P;
                        if (zkcVar.y != f2) {
                            zkcVar.y = f2;
                            zkcVar.v.invalidate();
                            return;
                        }
                        return;
                    }
                    if (z2aVar.c) {
                        z2aVar.setTranslationY((1.0f - f) * gl.O(24.0f));
                    }
                    secretMediaViewer.Q.setAlpha(f);
                    return;
                }
                return;
            case 17:
                bqb bqbVar = (bqb) obj;
                bqbVar.setAnimationProgress(f);
                bqbVar.invalidate();
                return;
            case 18:
                cqb cqbVar = (cqb) obj;
                cqb.a(cqbVar, f);
                cqbVar.invalidate();
                return;
            case 19:
                arb arbVar = (arb) obj;
                arb.a(arbVar, f);
                arbVar.invalidate();
                return;
            default:
                ((dhc) obj).C0(f);
                return;
        }
    }

    @Override
    public final Object get(Object obj) {
        switch (this.b) {
            case 0:
                return Float.valueOf(((qm) obj).e);
            case 1:
                return Float.valueOf(((ImageReceiver) obj).i1);
            case 2:
                return Float.valueOf(((ClippingImageView) obj).getAnimationProgress());
            case 3:
                return Float.valueOf(((PhotoViewer) obj).getAnimationValue());
            case 4:
                return Float.valueOf(((tg3) obj).getClipProgress());
            case 5:
                return Float.valueOf(((l21) obj).inOutOffset);
            case 6:
                return Float.valueOf(ov1.Ed);
            case 7:
                return Float.valueOf(((yc2) obj).getTimeAlpha());
            case 8:
                return Float.valueOf(((v77) obj).d);
            case 9:
                return Float.valueOf(((d52) obj).d);
            case 10:
                return Float.valueOf(((PollVotesAlert$UserCell) obj).getPlaceholderAlpha());
            case 11:
                return Float.valueOf(((aw8) obj).T);
            case 12:
                return Float.valueOf(((a69) obj).H);
            case 13:
                return Float.valueOf(((a69) obj).I);
            case 14:
                return Float.valueOf(((SecretMediaViewer) obj).getVideoCrossfadeAlpha());
            case 15:
                return Float.valueOf(((SecretMediaViewer) obj).getAnimationValue());
            case 16:
                return Float.valueOf(((z2a) obj).a);
            case 17:
                return Float.valueOf(((bqb) obj).s);
            case 18:
                return Float.valueOf(((cqb) obj).h);
            case 19:
                return Float.valueOf(((arb) obj).f);
            default:
                return Float.valueOf(((dhc) obj).u1);
        }
    }
}
