package defpackage;

import android.os.AsyncTask;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Locale;
import java.util.regex.Matcher;
import org.json.JSONArray;
import org.json.JSONObject;
public final class h7g extends AsyncTask {
    public final byte a;
    public String b;
    public final String[] c;
    public final n7g d;

    public h7g(n7g n7gVar, String str, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.d = n7gVar;
                this.c = new String[4];
                this.b = str;
                return;
            case 2:
                this.d = n7gVar;
                this.c = new String[2];
                this.b = str;
                return;
            case 3:
                this.d = n7gVar;
                this.c = new String[2];
                this.b = str;
                return;
            case 4:
                this.d = n7gVar;
                this.c = new String[2];
                this.b = str;
                return;
            default:
                this.d = n7gVar;
                this.c = new String[2];
                this.b = str;
                return;
        }
    }

    @Override
    public final Object doInBackground(Object[] objArr) {
        byte b = this.a;
        n7g n7gVar = this.d;
        String[] strArr = this.c;
        switch (b) {
            case 0:
                Void[] voidArr = (Void[]) objArr;
                Locale locale = Locale.US;
                n7gVar.getClass();
                String c = n7g.c(this, "http://www.aparat.com/video/video/embed/vt/frame/showvideo/yes/videohash/" + this.b, null, true);
                if (isCancelled()) {
                    return null;
                }
                try {
                    Matcher matcher = n7g.v0.matcher(c);
                    if (matcher.find()) {
                        JSONArray b2 = l8i.b(matcher.group(1));
                        for (int i = 0; i < b2.length(); i++) {
                            JSONArray jSONArray = b2.getJSONArray(i);
                            if (jSONArray.length() != 0) {
                                JSONObject jSONObject = jSONArray.getJSONObject(0);
                                if (jSONObject.has("file")) {
                                    strArr[0] = jSONObject.getString("file");
                                    strArr[1] = "other";
                                }
                            }
                        }
                    }
                } catch (Exception e) {
                    qe4.g(e, true);
                }
                if (isCancelled()) {
                    return null;
                }
                return strArr[0];
            case 1:
                Void[] voidArr2 = (Void[]) objArr;
                Locale locale2 = Locale.US;
                n7gVar.getClass();
                String c2 = n7g.c(this, "https://coub.com/api/v2/coubs/" + this.b + ".json", null, true);
                if (isCancelled()) {
                    return null;
                }
                try {
                    JSONObject jSONObject2 = l8i.c(c2).getJSONObject("file_versions").getJSONObject("mobile");
                    String string = jSONObject2.getString("video");
                    String string2 = jSONObject2.getJSONArray("audio").getString(0);
                    if (string != null && string2 != null) {
                        strArr[0] = string;
                        strArr[1] = "other";
                        strArr[2] = string2;
                        strArr[3] = "other";
                    }
                } catch (Exception e2) {
                    qe4.g(e2, true);
                }
                if (isCancelled()) {
                    return null;
                }
                return strArr[0];
            case 2:
                Void[] voidArr3 = (Void[]) objArr;
                String str = this.b;
                n7gVar.getClass();
                String c3 = n7g.c(this, str, null, false);
                if (isCancelled()) {
                    return null;
                }
                try {
                    Matcher matcher2 = n7g.w0.matcher(c3);
                    if (matcher2.find()) {
                        strArr[0] = l8i.c(matcher2.group(1)).getJSONArray("quality_options").getJSONObject(0).getString("source");
                        strArr[1] = "other";
                    }
                } catch (Exception e3) {
                    qe4.g(e3, true);
                }
                if (isCancelled()) {
                    return null;
                }
                return strArr[0];
            case 3:
                Void[] voidArr4 = (Void[]) objArr;
                HashMap hashMap = new HashMap();
                hashMap.put("Client-ID", "jzkbprff40iqj646a697cyrvl0zt2m6");
                int indexOf = this.b.indexOf(38);
                if (indexOf > 0) {
                    this.b = this.b.substring(0, indexOf);
                }
                Locale locale3 = Locale.US;
                n7gVar.getClass();
                String c4 = n7g.c(this, "https://api.twitch.tv/kraken/streams/" + this.b + "?stream_type=all", hashMap, false);
                if (isCancelled()) {
                    return null;
                }
                try {
                    l8i.c(c4).getJSONObject("stream");
                    JSONObject c5 = l8i.c(n7g.c(this, "https://api.twitch.tv/api/channels/" + this.b + "/access_token", hashMap, false));
                    String encode = URLEncoder.encode(c5.getString("sig"), "UTF-8");
                    String encode2 = URLEncoder.encode(c5.getString("token"), "UTF-8");
                    URLEncoder.encode("https://youtube.googleapis.com/v/" + this.b, "UTF-8");
                    String str2 = this.b;
                    strArr[0] = "https://usher.ttvnw.net/api/channel/hls/" + str2 + ".m3u8?" + ("allow_source=true&allow_audio_only=true&allow_spectre=true&player=twitchweb&segment_preference=4&p=" + ((int) (Math.random() * 1.0E7d)) + "&sig=" + encode + "&token=" + encode2);
                    strArr[1] = "hls";
                } catch (Exception e4) {
                    qe4.g(e4, true);
                }
                if (isCancelled()) {
                    return null;
                }
                return strArr[0];
            default:
                Void[] voidArr5 = (Void[]) objArr;
                Locale locale4 = Locale.US;
                n7gVar.getClass();
                String c6 = n7g.c(this, "https://player.vimeo.com/video/" + this.b + "/config", null, true);
                if (isCancelled()) {
                    return null;
                }
                try {
                    JSONObject jSONObject3 = l8i.c(c6).getJSONObject("request").getJSONObject("files");
                    if (jSONObject3.has("hls")) {
                        JSONObject jSONObject4 = jSONObject3.getJSONObject("hls");
                        try {
                            strArr[0] = jSONObject4.getString("url");
                        } catch (Exception unused) {
                            strArr[0] = jSONObject4.getJSONObject("cdns").getJSONObject(jSONObject4.getString("default_cdn")).getString("url");
                        }
                        strArr[1] = "hls";
                    } else if (jSONObject3.has("progressive")) {
                        strArr[1] = "other";
                        strArr[0] = jSONObject3.getJSONArray("progressive").getJSONObject(0).getString("url");
                    }
                } catch (Exception e5) {
                    qe4.g(e5, true);
                }
                if (isCancelled()) {
                    return null;
                }
                return strArr[0];
        }
    }

    @Override
    public final void onPostExecute(Object obj) {
        byte b = this.a;
        String[] strArr = this.c;
        n7g n7gVar = this.d;
        switch (b) {
            case 0:
                String str = (String) obj;
                if (str != null) {
                    n7gVar.x = true;
                    n7gVar.y = str;
                    n7gVar.H = strArr[1];
                    if (n7gVar.s) {
                        n7gVar.i();
                    }
                    n7gVar.j(false, true);
                    n7gVar.j0.d(true, true);
                    return;
                } else if (!isCancelled()) {
                    n7gVar.h();
                    return;
                } else {
                    return;
                }
            case 1:
                String str2 = (String) obj;
                if (str2 != null) {
                    n7gVar.x = true;
                    n7gVar.y = str2;
                    n7gVar.H = strArr[1];
                    n7gVar.I = strArr[2];
                    n7gVar.J = strArr[3];
                    if (n7gVar.s) {
                        n7gVar.i();
                    }
                    n7gVar.j(false, true);
                    n7gVar.j0.d(true, true);
                    return;
                } else if (!isCancelled()) {
                    n7gVar.h();
                    return;
                } else {
                    return;
                }
            case 2:
                String str3 = (String) obj;
                if (str3 != null) {
                    n7gVar.x = true;
                    n7gVar.y = str3;
                    n7gVar.H = strArr[1];
                    if (n7gVar.s) {
                        n7gVar.i();
                    }
                    n7gVar.j(false, true);
                    n7gVar.j0.d(true, true);
                    return;
                } else if (!isCancelled()) {
                    n7gVar.h();
                    return;
                } else {
                    return;
                }
            case 3:
                String str4 = (String) obj;
                if (str4 != null) {
                    n7gVar.x = true;
                    n7gVar.y = str4;
                    n7gVar.H = strArr[1];
                    if (n7gVar.s) {
                        n7gVar.i();
                    }
                    n7gVar.j(false, true);
                    n7gVar.j0.d(true, true);
                    return;
                } else if (!isCancelled()) {
                    n7gVar.h();
                    return;
                } else {
                    return;
                }
            default:
                String str5 = (String) obj;
                if (str5 != null) {
                    n7gVar.x = true;
                    n7gVar.y = str5;
                    n7gVar.H = strArr[1];
                    if (n7gVar.s) {
                        n7gVar.i();
                    }
                    n7gVar.j(false, true);
                    n7gVar.j0.d(true, true);
                    return;
                } else if (!isCancelled()) {
                    n7gVar.h();
                    return;
                } else {
                    return;
                }
        }
    }
}
