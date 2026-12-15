package defpackage;

import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.Components.ClippingImageView;
import org.telegram.ui.Components.PollVotesAlert$UserCell;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.SecretMediaViewer;
public final class pn extends so {
    public final byte b;

    public pn(String str, byte b) {
        super(str, (byte) 0);
        this.b = b;
    }

    @Override
    public final void c(Object obj, float f) {
        switch (this.b) {
            case 0:
                qn qnVar = (qn) obj;
                if (qnVar.e != f) {
                    qnVar.e = f;
                    qnVar.g.invalidate();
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
                ((ki3) obj).setClipProgress(f);
                return;
            case 5:
                ((i31) obj).setInOutOffset(f);
                return;
            case 6:
                gw1.Pd = (int) f;
                return;
            case 7:
                ((yd2) obj).setTimeAlpha(f);
                return;
            case 8:
                ((wa7) obj).d = f;
                return;
            case 9:
                ((v52) obj).b(f);
                return;
            case 10:
                ((PollVotesAlert$UserCell) obj).setPlaceholderAlpha(f);
                return;
            case 11:
                ((i09) obj).setCrossfadeProgress(f);
                return;
            case 12:
                ka9 ka9Var = (ka9) obj;
                ka9Var.H = f;
                ka9Var.c();
                ka9Var.invalidateSelf();
                return;
            case 13:
                ka9 ka9Var2 = (ka9) obj;
                ka9Var2.I = f;
                ka9Var2.invalidateSelf();
                return;
            case 14:
                ((SecretMediaViewer) obj).setVideoCrossfadeAlpha(f);
                return;
            case 15:
                ((SecretMediaViewer) obj).setAnimationValue(f);
                return;
            case 16:
                a7a a7aVar = (a7a) obj;
                if (a7aVar.a != f) {
                    a7aVar.a = f;
                    SecretMediaViewer secretMediaViewer = a7aVar.r;
                    secretMediaViewer.R.setAlpha(f);
                    if (a7aVar.b) {
                        vva vvaVar = secretMediaViewer.R;
                        vvaVar.setPivotX(vvaVar.getWidth());
                        vva vvaVar2 = secretMediaViewer.R;
                        vvaVar2.setPivotY(vvaVar2.getHeight());
                        float f2 = 1.0f - f;
                        float f3 = 1.0f - (0.1f * f2);
                        secretMediaViewer.R.setScaleX(f3);
                        secretMediaViewer.R.setScaleY(f3);
                        cqc cqcVar = secretMediaViewer.P;
                        if (cqcVar.y != f2) {
                            cqcVar.y = f2;
                            cqcVar.v.invalidate();
                            return;
                        }
                        return;
                    }
                    if (a7aVar.c) {
                        a7aVar.setTranslationY((1.0f - f) * bm.O(24.0f));
                    }
                    secretMediaViewer.Q.setAlpha(f);
                    return;
                }
                return;
            case 17:
                avb avbVar = (avb) obj;
                avbVar.setAnimationProgress(f);
                avbVar.invalidate();
                return;
            case 18:
                bvb bvbVar = (bvb) obj;
                bvb.a(bvbVar, f);
                bvbVar.invalidate();
                return;
            case 19:
                zvb zvbVar = (zvb) obj;
                zvb.a(zvbVar, f);
                zvbVar.invalidate();
                return;
            default:
                ((emc) obj).C0(f);
                return;
        }
    }

    @Override
    public final Object get(Object obj) {
        switch (this.b) {
            case 0:
                return Float.valueOf(((qn) obj).e);
            case 1:
                return Float.valueOf(((ImageReceiver) obj).i1);
            case 2:
                return Float.valueOf(((ClippingImageView) obj).getAnimationProgress());
            case 3:
                return Float.valueOf(((PhotoViewer) obj).getAnimationValue());
            case 4:
                return Float.valueOf(((ki3) obj).getClipProgress());
            case 5:
                return Float.valueOf(((i31) obj).inOutOffset);
            case 6:
                return Float.valueOf(gw1.Pd);
            case 7:
                return Float.valueOf(((yd2) obj).getTimeAlpha());
            case 8:
                return Float.valueOf(((wa7) obj).d);
            case 9:
                return Float.valueOf(((v52) obj).d);
            case 10:
                return Float.valueOf(((PollVotesAlert$UserCell) obj).getPlaceholderAlpha());
            case 11:
                return Float.valueOf(((i09) obj).T);
            case 12:
                return Float.valueOf(((ka9) obj).H);
            case 13:
                return Float.valueOf(((ka9) obj).I);
            case 14:
                return Float.valueOf(((SecretMediaViewer) obj).getVideoCrossfadeAlpha());
            case 15:
                return Float.valueOf(((SecretMediaViewer) obj).getAnimationValue());
            case 16:
                return Float.valueOf(((a7a) obj).a);
            case 17:
                return Float.valueOf(((avb) obj).s);
            case 18:
                return Float.valueOf(((bvb) obj).h);
            case 19:
                return Float.valueOf(((zvb) obj).f);
            default:
                return Float.valueOf(((emc) obj).u1);
        }
    }
}
