package defpackage;

import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.Components.ClippingImageView;
import org.telegram.ui.Components.PollVotesAlert$UserCell;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.SecretMediaViewer;
public final class qm extends rn {
    public final byte b;

    public qm(String str, byte b) {
        super(str, (byte) 0);
        this.b = b;
    }

    @Override
    public final void b(Object obj, float f) {
        switch (this.b) {
            case 0:
                rm rmVar = (rm) obj;
                if (rmVar.e != f) {
                    rmVar.e = f;
                    rmVar.g.invalidate();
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
                ((ag3) obj).setClipProgress(f);
                return;
            case 5:
                ((a21) obj).setInOutOffset(f);
                return;
            case 6:
                cv1.Ed = (int) f;
                return;
            case 7:
                ((fc2) obj).setTimeAlpha(f);
                return;
            case 8:
                ((w67) obj).d = f;
                return;
            case 9:
                ((PollVotesAlert$UserCell) obj).setPlaceholderAlpha(f);
                return;
            case 10:
                ((wu8) obj).setCrossfadeProgress(f);
                return;
            case 11:
                w49 w49Var = (w49) obj;
                w49Var.H = f;
                w49Var.c();
                w49Var.invalidateSelf();
                return;
            case 12:
                w49 w49Var2 = (w49) obj;
                w49Var2.I = f;
                w49Var2.invalidateSelf();
                return;
            case 13:
                ((SecretMediaViewer) obj).setVideoCrossfadeAlpha(f);
                return;
            case 14:
                ((SecretMediaViewer) obj).setAnimationValue(f);
                return;
            case 15:
                w1a w1aVar = (w1a) obj;
                if (w1aVar.a != f) {
                    w1aVar.a = f;
                    SecretMediaViewer secretMediaViewer = w1aVar.r;
                    secretMediaViewer.R.setAlpha(f);
                    if (w1aVar.b) {
                        xpa xpaVar = secretMediaViewer.R;
                        xpaVar.setPivotX(xpaVar.getWidth());
                        xpa xpaVar2 = secretMediaViewer.R;
                        xpaVar2.setPivotY(xpaVar2.getHeight());
                        float f2 = 1.0f - f;
                        float f3 = 1.0f - (0.1f * f2);
                        secretMediaViewer.R.setScaleX(f3);
                        secretMediaViewer.R.setScaleY(f3);
                        rjc rjcVar = secretMediaViewer.P;
                        if (rjcVar.y != f2) {
                            rjcVar.y = f2;
                            rjcVar.v.invalidate();
                            return;
                        }
                        return;
                    }
                    if (w1aVar.c) {
                        w1aVar.setTranslationY((1.0f - f) * hl.O(24.0f));
                    }
                    secretMediaViewer.Q.setAlpha(f);
                    return;
                }
                return;
            case 16:
                tob tobVar = (tob) obj;
                tobVar.setAnimationProgress(f);
                tobVar.invalidate();
                return;
            case 17:
                uob uobVar = (uob) obj;
                uob.a(uobVar, f);
                uobVar.invalidate();
                return;
            case 18:
                spb spbVar = (spb) obj;
                spb.a(spbVar, f);
                spbVar.invalidate();
                return;
            default:
                ((vfc) obj).I0(f);
                return;
        }
    }

    @Override
    public final Object get(Object obj) {
        switch (this.b) {
            case 0:
                return Float.valueOf(((rm) obj).e);
            case 1:
                return Float.valueOf(((ImageReceiver) obj).i1);
            case 2:
                return Float.valueOf(((ClippingImageView) obj).getAnimationProgress());
            case 3:
                return Float.valueOf(((PhotoViewer) obj).getAnimationValue());
            case 4:
                return Float.valueOf(((ag3) obj).getClipProgress());
            case 5:
                return Float.valueOf(((a21) obj).inOutOffset);
            case 6:
                return Float.valueOf(cv1.Ed);
            case 7:
                return Float.valueOf(((fc2) obj).getTimeAlpha());
            case 8:
                return Float.valueOf(((w67) obj).d);
            case 9:
                return Float.valueOf(((PollVotesAlert$UserCell) obj).getPlaceholderAlpha());
            case 10:
                return Float.valueOf(((wu8) obj).T);
            case 11:
                return Float.valueOf(((w49) obj).H);
            case 12:
                return Float.valueOf(((w49) obj).I);
            case 13:
                return Float.valueOf(((SecretMediaViewer) obj).getVideoCrossfadeAlpha());
            case 14:
                return Float.valueOf(((SecretMediaViewer) obj).getAnimationValue());
            case 15:
                return Float.valueOf(((w1a) obj).a);
            case 16:
                return Float.valueOf(((tob) obj).s);
            case 17:
                return Float.valueOf(((uob) obj).h);
            case 18:
                return Float.valueOf(((spb) obj).f);
            default:
                return Float.valueOf(((vfc) obj).y1);
        }
    }
}
