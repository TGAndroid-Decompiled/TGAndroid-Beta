package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public abstract class mdc extends TLObject {
    public ndc coordinates;
    public boolean dark;
    public boolean flipped;
    public TLRPC.Reaction reaction;

    public static mdc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tL_mediaAreaWeather2;
        switch (i) {
            case -2057362882:
                tL_mediaAreaWeather2 = new TL_stories.TL_mediaAreaWeather2();
                break;
            case -1300094593:
                tL_mediaAreaWeather2 = new TLObject();
                break;
            case -1098720356:
                tL_mediaAreaWeather2 = new TLObject();
                break;
            case -891992787:
                tL_mediaAreaWeather2 = new TLObject();
                break;
            case -544523486:
                tL_mediaAreaWeather2 = new TLObject();
                break;
            case 340088945:
                tL_mediaAreaWeather2 = new TLObject();
                break;
            case 577893055:
                tL_mediaAreaWeather2 = new TLObject();
                break;
            case 926421125:
                tL_mediaAreaWeather2 = new TLObject();
                break;
            case 1132918857:
                tL_mediaAreaWeather2 = new TL_stories.TL_mediaAreaWeatherOld();
                break;
            case 1235637404:
                tL_mediaAreaWeather2 = new TLObject();
                break;
            case 1468491885:
                tL_mediaAreaWeather2 = new TLObject();
                break;
            case 1996756655:
                tL_mediaAreaWeather2 = new TLObject();
                break;
            default:
                tL_mediaAreaWeather2 = null;
                break;
        }
        return (mdc) TLObject.TLdeserialize("MediaArea", tL_mediaAreaWeather2, inputSerializedData, i, z);
    }
}
