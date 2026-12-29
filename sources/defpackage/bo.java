package defpackage;

import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.Components.ClippingImageView;
import org.telegram.ui.Components.PollVotesAlert$UserCell;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.SecretMediaViewer;
public final class bo extends ep {
    public final byte b;

    public bo(String str, byte b) {
        super(str, (byte) 0);
        this.b = b;
    }

    @Override
    public final void c(Object obj, float f) {
        switch (this.b) {
            case 0:
                co coVar = (co) obj;
                if (coVar.e != f) {
                    coVar.e = f;
                    coVar.g.invalidate();
                    return;
                }
                return;
            case 1:
                ((ImageReceiver) obj).l1 = f;
                return;
            case 2:
                ((ClippingImageView) obj).setAnimationProgress(f);
                return;
            case 3:
                ((PhotoViewer) obj).setAnimationValue(f);
                return;
            case 4:
                ((yi3) obj).setClipProgress(f);
                return;
            case 5:
                ((t31) obj).setInOutOffset(f);
                return;
            case 6:
                yv1.Yd = (int) f;
                return;
            case 7:
                ((pd2) obj).setTimeAlpha(f);
                return;
            case 8:
                ((yb7) obj).d = f;
                return;
            case 9:
                ((o52) obj).b(f);
                return;
            case 10:
                ((PollVotesAlert$UserCell) obj).setPlaceholderAlpha(f);
                return;
            case 11:
                ((k19) obj).setCrossfadeProgress(f);
                return;
            case 12:
                pb9 pb9Var = (pb9) obj;
                pb9Var.K = f;
                pb9Var.c();
                pb9Var.invalidateSelf();
                return;
            case 13:
                pb9 pb9Var2 = (pb9) obj;
                pb9Var2.L = f;
                pb9Var2.invalidateSelf();
                return;
            case 14:
                ((SecretMediaViewer) obj).setVideoCrossfadeAlpha(f);
                return;
            case 15:
                ((SecretMediaViewer) obj).setAnimationValue(f);
                return;
            case 16:
                b8a b8aVar = (b8a) obj;
                if (b8aVar.a != f) {
                    b8aVar.a = f;
                    SecretMediaViewer secretMediaViewer = b8aVar.r;
                    secretMediaViewer.U.setAlpha(f);
                    if (b8aVar.b) {
                        bwa bwaVar = secretMediaViewer.U;
                        bwaVar.setPivotX(bwaVar.getWidth());
                        bwa bwaVar2 = secretMediaViewer.U;
                        bwaVar2.setPivotY(bwaVar2.getHeight());
                        float f2 = 1.0f - f;
                        float f3 = 1.0f - (0.1f * f2);
                        secretMediaViewer.U.setScaleX(f3);
                        secretMediaViewer.U.setScaleY(f3);
                        igf igfVar = secretMediaViewer.S;
                        if (igfVar.y != f2) {
                            igfVar.y = f2;
                            igfVar.v.invalidate();
                            return;
                        }
                        return;
                    }
                    if (b8aVar.c) {
                        b8aVar.setTranslationY((1.0f - f) * nm.O(24.0f));
                    }
                    secretMediaViewer.T.setAlpha(f);
                    return;
                }
                return;
            case 17:
                tie tieVar = (tie) obj;
                tieVar.setAnimationProgress(f);
                tieVar.invalidate();
                return;
            case 18:
                uie uieVar = (uie) obj;
                uie.a(uieVar, f);
                uieVar.invalidate();
                return;
            case 19:
                sje sjeVar = (sje) obj;
                sje.a(sjeVar, f);
                sjeVar.invalidate();
                return;
            default:
                ((cbf) obj).D0(f);
                return;
        }
    }

    @Override
    public final Object get(Object obj) {
        switch (this.b) {
            case 0:
                return Float.valueOf(((co) obj).e);
            case 1:
                return Float.valueOf(((ImageReceiver) obj).l1);
            case 2:
                return Float.valueOf(((ClippingImageView) obj).getAnimationProgress());
            case 3:
                return Float.valueOf(((PhotoViewer) obj).getAnimationValue());
            case 4:
                return Float.valueOf(((yi3) obj).getClipProgress());
            case 5:
                return Float.valueOf(((t31) obj).inOutOffset);
            case 6:
                return Float.valueOf(yv1.Yd);
            case 7:
                return Float.valueOf(((pd2) obj).getTimeAlpha());
            case 8:
                return Float.valueOf(((yb7) obj).d);
            case 9:
                return Float.valueOf(((o52) obj).d);
            case 10:
                return Float.valueOf(((PollVotesAlert$UserCell) obj).getPlaceholderAlpha());
            case 11:
                return Float.valueOf(((k19) obj).W);
            case 12:
                return Float.valueOf(((pb9) obj).K);
            case 13:
                return Float.valueOf(((pb9) obj).L);
            case 14:
                return Float.valueOf(((SecretMediaViewer) obj).getVideoCrossfadeAlpha());
            case 15:
                return Float.valueOf(((SecretMediaViewer) obj).getAnimationValue());
            case 16:
                return Float.valueOf(((b8a) obj).a);
            case 17:
                return Float.valueOf(((tie) obj).s);
            case 18:
                return Float.valueOf(((uie) obj).h);
            case 19:
                return Float.valueOf(((sje) obj).f);
            default:
                return Float.valueOf(((cbf) obj).x1);
        }
    }
}
