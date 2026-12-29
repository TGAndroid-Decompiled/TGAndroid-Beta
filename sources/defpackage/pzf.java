package defpackage;

import android.os.AsyncTask;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Locale;
import java.util.regex.Matcher;
import org.json.JSONArray;
import org.json.JSONObject;
public final class pzf extends AsyncTask {
    public final byte a;
    public String b;
    public final String[] c;
    public final vzf d;

    public pzf(vzf vzfVar, String str, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.d = vzfVar;
                this.c = new String[4];
                this.b = str;
                return;
            case 2:
                this.d = vzfVar;
                this.c = new String[2];
                this.b = str;
                return;
            case 3:
                this.d = vzfVar;
                this.c = new String[2];
                this.b = str;
                return;
            case 4:
                this.d = vzfVar;
                this.c = new String[2];
                this.b = str;
                return;
            default:
                this.d = vzfVar;
                this.c = new String[2];
                this.b = str;
                return;
        }
    }

    @Override
    public final Object doInBackground(Object[] objArr) {
        byte b = this.a;
        vzf vzfVar = this.d;
        String[] strArr = this.c;
        switch (b) {
            case 0:
                Void[] voidArr = (Void[]) objArr;
                Locale locale = Locale.US;
                vzfVar.getClass();
                String c = vzf.c(this, "http://www.aparat.com/video/video/embed/vt/frame/showvideo/yes/videohash/" + this.b, null, true);
                if (isCancelled()) {
                    return null;
                }
                try {
                    Matcher matcher = vzf.v0.matcher(c);
                    if (matcher.find()) {
                        JSONArray b2 = j0i.b(matcher.group(1));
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
                    ug4.g(e, true);
                }
                if (isCancelled()) {
                    return null;
                }
                return strArr[0];
            case 1:
                Void[] voidArr2 = (Void[]) objArr;
                Locale locale2 = Locale.US;
                vzfVar.getClass();
                String c2 = vzf.c(this, "https://coub.com/api/v2/coubs/" + this.b + ".json", null, true);
                if (isCancelled()) {
                    return null;
                }
                try {
                    JSONObject jSONObject2 = j0i.c(c2).getJSONObject("file_versions").getJSONObject("mobile");
                    String string = jSONObject2.getString("video");
                    String string2 = jSONObject2.getJSONArray("audio").getString(0);
                    if (string != null && string2 != null) {
                        strArr[0] = string;
                        strArr[1] = "other";
                        strArr[2] = string2;
                        strArr[3] = "other";
                    }
                } catch (Exception e2) {
                    ug4.g(e2, true);
                }
                if (isCancelled()) {
                    return null;
                }
                return strArr[0];
            case 2:
                Void[] voidArr3 = (Void[]) objArr;
                String str = this.b;
                vzfVar.getClass();
                String c3 = vzf.c(this, str, null, false);
                if (isCancelled()) {
                    return null;
                }
                try {
                    Matcher matcher2 = vzf.w0.matcher(c3);
                    if (matcher2.find()) {
                        strArr[0] = j0i.c(matcher2.group(1)).getJSONArray("quality_options").getJSONObject(0).getString("source");
                        strArr[1] = "other";
                    }
                } catch (Exception e3) {
                    ug4.g(e3, true);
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
                vzfVar.getClass();
                String c4 = vzf.c(this, "https://api.twitch.tv/kraken/streams/" + this.b + "?stream_type=all", hashMap, false);
                if (isCancelled()) {
                    return null;
                }
                try {
                    j0i.c(c4).getJSONObject("stream");
                    JSONObject c5 = j0i.c(vzf.c(this, "https://api.twitch.tv/api/channels/" + this.b + "/access_token", hashMap, false));
                    String encode = URLEncoder.encode(c5.getString("sig"), "UTF-8");
                    String encode2 = URLEncoder.encode(c5.getString("token"), "UTF-8");
                    URLEncoder.encode("https://youtube.googleapis.com/v/" + this.b, "UTF-8");
                    String str2 = this.b;
                    strArr[0] = "https://usher.ttvnw.net/api/channel/hls/" + str2 + ".m3u8?" + ("allow_source=true&allow_audio_only=true&allow_spectre=true&player=twitchweb&segment_preference=4&p=" + ((int) (Math.random() * 1.0E7d)) + "&sig=" + encode + "&token=" + encode2);
                    strArr[1] = "hls";
                } catch (Exception e4) {
                    ug4.g(e4, true);
                }
                if (isCancelled()) {
                    return null;
                }
                return strArr[0];
            default:
                Void[] voidArr5 = (Void[]) objArr;
                Locale locale4 = Locale.US;
                vzfVar.getClass();
                String c6 = vzf.c(this, "https://player.vimeo.com/video/" + this.b + "/config", null, true);
                if (isCancelled()) {
                    return null;
                }
                try {
                    JSONObject jSONObject3 = j0i.c(c6).getJSONObject("request").getJSONObject("files");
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
                    ug4.g(e5, true);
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
        vzf vzfVar = this.d;
        switch (b) {
            case 0:
                String str = (String) obj;
                if (str != null) {
                    vzfVar.x = true;
                    vzfVar.y = str;
                    vzfVar.H = strArr[1];
                    if (vzfVar.s) {
                        vzfVar.i();
                    }
                    vzfVar.j(false, true);
                    vzfVar.j0.d(true, true);
                    return;
                } else if (!isCancelled()) {
                    vzfVar.h();
                    return;
                } else {
                    return;
                }
            case 1:
                String str2 = (String) obj;
                if (str2 != null) {
                    vzfVar.x = true;
                    vzfVar.y = str2;
                    vzfVar.H = strArr[1];
                    vzfVar.I = strArr[2];
                    vzfVar.J = strArr[3];
                    if (vzfVar.s) {
                        vzfVar.i();
                    }
                    vzfVar.j(false, true);
                    vzfVar.j0.d(true, true);
                    return;
                } else if (!isCancelled()) {
                    vzfVar.h();
                    return;
                } else {
                    return;
                }
            case 2:
                String str3 = (String) obj;
                if (str3 != null) {
                    vzfVar.x = true;
                    vzfVar.y = str3;
                    vzfVar.H = strArr[1];
                    if (vzfVar.s) {
                        vzfVar.i();
                    }
                    vzfVar.j(false, true);
                    vzfVar.j0.d(true, true);
                    return;
                } else if (!isCancelled()) {
                    vzfVar.h();
                    return;
                } else {
                    return;
                }
            case 3:
                String str4 = (String) obj;
                if (str4 != null) {
                    vzfVar.x = true;
                    vzfVar.y = str4;
                    vzfVar.H = strArr[1];
                    if (vzfVar.s) {
                        vzfVar.i();
                    }
                    vzfVar.j(false, true);
                    vzfVar.j0.d(true, true);
                    return;
                } else if (!isCancelled()) {
                    vzfVar.h();
                    return;
                } else {
                    return;
                }
            default:
                String str5 = (String) obj;
                if (str5 != null) {
                    vzfVar.x = true;
                    vzfVar.y = str5;
                    vzfVar.H = strArr[1];
                    if (vzfVar.s) {
                        vzfVar.i();
                    }
                    vzfVar.j(false, true);
                    vzfVar.j0.d(true, true);
                    return;
                } else if (!isCancelled()) {
                    vzfVar.h();
                    return;
                } else {
                    return;
                }
        }
    }
}
