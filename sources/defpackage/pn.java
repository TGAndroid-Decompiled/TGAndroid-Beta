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
                ((xa7) obj).d = f;
                return;
            case 9:
                ((v52) obj).b(f);
                return;
            case 10:
                ((PollVotesAlert$UserCell) obj).setPlaceholderAlpha(f);
                return;
            case 11:
                ((j09) obj).setCrossfadeProgress(f);
                return;
            case 12:
                la9 la9Var = (la9) obj;
                la9Var.H = f;
                la9Var.c();
                la9Var.invalidateSelf();
                return;
            case 13:
                la9 la9Var2 = (la9) obj;
                la9Var2.I = f;
                la9Var2.invalidateSelf();
                return;
            case 14:
                ((SecretMediaViewer) obj).setVideoCrossfadeAlpha(f);
                return;
            case 15:
                ((SecretMediaViewer) obj).setAnimationValue(f);
                return;
            case 16:
                b7a b7aVar = (b7a) obj;
                if (b7aVar.a != f) {
                    b7aVar.a = f;
                    SecretMediaViewer secretMediaViewer = b7aVar.r;
                    secretMediaViewer.R.setAlpha(f);
                    if (b7aVar.b) {
                        wva wvaVar = secretMediaViewer.R;
                        wvaVar.setPivotX(wvaVar.getWidth());
                        wva wvaVar2 = secretMediaViewer.R;
                        wvaVar2.setPivotY(wvaVar2.getHeight());
                        float f2 = 1.0f - f;
                        float f3 = 1.0f - (0.1f * f2);
                        secretMediaViewer.R.setScaleX(f3);
                        secretMediaViewer.R.setScaleY(f3);
                        eqc eqcVar = secretMediaViewer.P;
                        if (eqcVar.y != f2) {
                            eqcVar.y = f2;
                            eqcVar.v.invalidate();
                            return;
                        }
                        return;
                    }
                    if (b7aVar.c) {
                        b7aVar.setTranslationY((1.0f - f) * bm.O(24.0f));
                    }
                    secretMediaViewer.Q.setAlpha(f);
                    return;
                }
                return;
            case 17:
                cvb cvbVar = (cvb) obj;
                cvbVar.setAnimationProgress(f);
                cvbVar.invalidate();
                return;
            case 18:
                dvb dvbVar = (dvb) obj;
                dvb.a(dvbVar, f);
                dvbVar.invalidate();
                return;
            case 19:
                bwb bwbVar = (bwb) obj;
                bwb.a(bwbVar, f);
                bwbVar.invalidate();
                return;
            default:
                ((gmc) obj).C0(f);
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
                return Float.valueOf(((xa7) obj).d);
            case 9:
                return Float.valueOf(((v52) obj).d);
            case 10:
                return Float.valueOf(((PollVotesAlert$UserCell) obj).getPlaceholderAlpha());
            case 11:
                return Float.valueOf(((j09) obj).T);
            case 12:
                return Float.valueOf(((la9) obj).H);
            case 13:
                return Float.valueOf(((la9) obj).I);
            case 14:
                return Float.valueOf(((SecretMediaViewer) obj).getVideoCrossfadeAlpha());
            case 15:
                return Float.valueOf(((SecretMediaViewer) obj).getAnimationValue());
            case 16:
                return Float.valueOf(((b7a) obj).a);
            case 17:
                return Float.valueOf(((cvb) obj).s);
            case 18:
                return Float.valueOf(((dvb) obj).h);
            case 19:
                return Float.valueOf(((bwb) obj).f);
            default:
                return Float.valueOf(((gmc) obj).u1);
        }
    }
}
