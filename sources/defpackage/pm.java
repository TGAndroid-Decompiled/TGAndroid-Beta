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
                ((wv8) obj).setCrossfadeProgress(f);
                return;
            case 12:
                v59 v59Var = (v59) obj;
                v59Var.H = f;
                v59Var.c();
                v59Var.invalidateSelf();
                return;
            case 13:
                v59 v59Var2 = (v59) obj;
                v59Var2.I = f;
                v59Var2.invalidateSelf();
                return;
            case 14:
                ((SecretMediaViewer) obj).setVideoCrossfadeAlpha(f);
                return;
            case 15:
                ((SecretMediaViewer) obj).setAnimationValue(f);
                return;
            case 16:
                v2a v2aVar = (v2a) obj;
                if (v2aVar.a != f) {
                    v2aVar.a = f;
                    SecretMediaViewer secretMediaViewer = v2aVar.r;
                    secretMediaViewer.R.setAlpha(f);
                    if (v2aVar.b) {
                        ara araVar = secretMediaViewer.R;
                        araVar.setPivotX(araVar.getWidth());
                        ara araVar2 = secretMediaViewer.R;
                        araVar2.setPivotY(araVar2.getHeight());
                        float f2 = 1.0f - f;
                        float f3 = 1.0f - (0.1f * f2);
                        secretMediaViewer.R.setScaleX(f3);
                        secretMediaViewer.R.setScaleY(f3);
                        tkc tkcVar = secretMediaViewer.P;
                        if (tkcVar.y != f2) {
                            tkcVar.y = f2;
                            tkcVar.v.invalidate();
                            return;
                        }
                        return;
                    }
                    if (v2aVar.c) {
                        v2aVar.setTranslationY((1.0f - f) * gl.O(24.0f));
                    }
                    secretMediaViewer.Q.setAlpha(f);
                    return;
                }
                return;
            case 17:
                wpb wpbVar = (wpb) obj;
                wpbVar.setAnimationProgress(f);
                wpbVar.invalidate();
                return;
            case 18:
                xpb xpbVar = (xpb) obj;
                xpb.a(xpbVar, f);
                xpbVar.invalidate();
                return;
            case 19:
                vqb vqbVar = (vqb) obj;
                vqb.a(vqbVar, f);
                vqbVar.invalidate();
                return;
            default:
                ((xgc) obj).C0(f);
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
                return Float.valueOf(((wv8) obj).T);
            case 12:
                return Float.valueOf(((v59) obj).H);
            case 13:
                return Float.valueOf(((v59) obj).I);
            case 14:
                return Float.valueOf(((SecretMediaViewer) obj).getVideoCrossfadeAlpha());
            case 15:
                return Float.valueOf(((SecretMediaViewer) obj).getAnimationValue());
            case 16:
                return Float.valueOf(((v2a) obj).a);
            case 17:
                return Float.valueOf(((wpb) obj).s);
            case 18:
                return Float.valueOf(((xpb) obj).h);
            case 19:
                return Float.valueOf(((vqb) obj).f);
            default:
                return Float.valueOf(((xgc) obj).u1);
        }
    }
}
