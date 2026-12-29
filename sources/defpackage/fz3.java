package defpackage;

import android.net.Uri;
import java.util.HashMap;
import java.util.Locale;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.RadialProgressView;
public final class fz3 extends fwg {
    public final boolean a;
    public final hz3 b;

    public fz3(hz3 hz3Var, boolean z) {
        this.b = hz3Var;
        this.a = z;
    }

    @Override
    public final void a() {
        String str;
        int intValue;
        hz3 hz3Var = this.b;
        RadialProgressView radialProgressView = hz3Var.q1;
        dz3 dz3Var = hz3Var.k1;
        vzf vzfVar = hz3Var.l1;
        if (this.a && hz3Var.l1.g(hz3Var.D1, null, null, hz3Var.B1, true)) {
            radialProgressView.setVisibility(4);
            dz3Var.setVisibility(4);
            vzfVar.setVisibility(0);
            return;
        }
        radialProgressView.setVisibility(0);
        dz3Var.setVisibility(0);
        hz3Var.s1.setVisibility(0);
        hz3Var.t1.setVisibility(4);
        dz3Var.setKeepScreenOn(true);
        vzfVar.setVisibility(4);
        vzfVar.getControlsView().setVisibility(4);
        vzfVar.getTextureView().setVisibility(4);
        if (vzfVar.getTextureImageView() != null) {
            vzfVar.getTextureImageView().setVisibility(4);
        }
        hz3Var.l1.g(null, null, null, null, false);
        HashMap hashMap = new HashMap();
        hashMap.put("Referer", "messenger.telegram.org");
        try {
            String youtubeId = vzfVar.getYoutubeId();
            if (youtubeId != null) {
                hz3Var.p1.setVisibility(0);
                hz3Var.w1 = true;
                dz3Var.addJavascriptInterface(new gz3(hz3Var), "YoutubeProxy");
                String str2 = hz3Var.B1;
                if (str2 != null) {
                    try {
                        Uri parse = Uri.parse(str2);
                        int i = hz3Var.J1;
                        if (i > 0) {
                            str = String.valueOf(i);
                        } else {
                            str = null;
                        }
                        if (str == null && (str = parse.getQueryParameter("t")) == null) {
                            str = parse.getQueryParameter("time_continue");
                        }
                    } catch (Exception e) {
                        ug4.g(e, true);
                    }
                    if (str != null) {
                        if (str.contains("m")) {
                            String[] split = str.split("m");
                            intValue = (Utilities.A(split[0]).intValue() * 60) + Utilities.A(split[1]).intValue();
                        } else {
                            intValue = Utilities.A(str).intValue();
                        }
                        hz3Var.k1.loadDataWithBaseURL("https://messenger.telegram.org/", String.format(Locale.US, "<!DOCTYPE html><html><head><style>body { margin: 0; width:100%%; height:100%%;  background-color:#000; }html { width:100%%; height:100%%; background-color:#000; }.embed-container iframe,.embed-container object,   .embed-container embed {       position: absolute;       top: 0;       left: 0;       width: 100%% !important;       height: 100%% !important;   }   </style></head><body>   <div class=\"embed-container\">       <div id=\"player\"></div>   </div>   <script src=\"https://www.youtube.com/iframe_api\"></script>   <script>   var player;   var observer;   var videoEl;   var playing;   var posted = false;   YT.ready(function() {       player = new YT.Player(\"player\", {                              \"width\" : \"100%%\",                              \"events\" : {                              \"onReady\" : \"onReady\",                              \"onError\" : \"onError\",                              \"onStateChange\" : \"onStateChange\",                              },                              \"videoId\" : \"%1$s\",                              \"height\" : \"100%%\",                              \"playerVars\" : {                              \"start\" : %2$d,                              \"rel\" : 1,                              \"showinfo\" : 0,                              \"modestbranding\" : 0,                              \"iv_load_policy\" : 3,                              \"autohide\" : 1,                              \"autoplay\" : 1,                              \"cc_load_policy\" : 1,                              \"playsinline\" : 1,                              \"controls\" : 1                              }                            });        player.setSize(window.innerWidth, window.innerHeight);    });    function hideControls() {        playing = !videoEl.paused;       videoEl.controls = 0;       observer.observe(videoEl, {attributes: true});    }    function showControls() {        playing = !videoEl.paused;       observer.disconnect();       videoEl.controls = 1;    }    function onError(event) {       if (!posted) {            if (window.YoutubeProxy !== undefined) {                   YoutubeProxy.postEvent(\"loaded\", null);             }            posted = true;       }    }    function onStateChange(event) {       if (event.data == YT.PlayerState.PLAYING && !posted) {            if (window.YoutubeProxy !== undefined) {                   YoutubeProxy.postEvent(\"loaded\", null);             }            posted = true;       }    }    function onReady(event) {       player.playVideo();    }    window.onresize = function() {       player.setSize(window.innerWidth, window.innerHeight);       player.playVideo();    }    </script></body></html>", youtubeId, Integer.valueOf(intValue)), "text/html", "UTF-8", "https://youtube.com");
                        return;
                    }
                }
                intValue = 0;
                hz3Var.k1.loadDataWithBaseURL("https://messenger.telegram.org/", String.format(Locale.US, "<!DOCTYPE html><html><head><style>body { margin: 0; width:100%%; height:100%%;  background-color:#000; }html { width:100%%; height:100%%; background-color:#000; }.embed-container iframe,.embed-container object,   .embed-container embed {       position: absolute;       top: 0;       left: 0;       width: 100%% !important;       height: 100%% !important;   }   </style></head><body>   <div class=\"embed-container\">       <div id=\"player\"></div>   </div>   <script src=\"https://www.youtube.com/iframe_api\"></script>   <script>   var player;   var observer;   var videoEl;   var playing;   var posted = false;   YT.ready(function() {       player = new YT.Player(\"player\", {                              \"width\" : \"100%%\",                              \"events\" : {                              \"onReady\" : \"onReady\",                              \"onError\" : \"onError\",                              \"onStateChange\" : \"onStateChange\",                              },                              \"videoId\" : \"%1$s\",                              \"height\" : \"100%%\",                              \"playerVars\" : {                              \"start\" : %2$d,                              \"rel\" : 1,                              \"showinfo\" : 0,                              \"modestbranding\" : 0,                              \"iv_load_policy\" : 3,                              \"autohide\" : 1,                              \"autoplay\" : 1,                              \"cc_load_policy\" : 1,                              \"playsinline\" : 1,                              \"controls\" : 1                              }                            });        player.setSize(window.innerWidth, window.innerHeight);    });    function hideControls() {        playing = !videoEl.paused;       videoEl.controls = 0;       observer.observe(videoEl, {attributes: true});    }    function showControls() {        playing = !videoEl.paused;       observer.disconnect();       videoEl.controls = 1;    }    function onError(event) {       if (!posted) {            if (window.YoutubeProxy !== undefined) {                   YoutubeProxy.postEvent(\"loaded\", null);             }            posted = true;       }    }    function onStateChange(event) {       if (event.data == YT.PlayerState.PLAYING && !posted) {            if (window.YoutubeProxy !== undefined) {                   YoutubeProxy.postEvent(\"loaded\", null);             }            posted = true;       }    }    function onReady(event) {       player.playVideo();    }    window.onresize = function() {       player.setSize(window.innerWidth, window.innerHeight);       player.playVideo();    }    </script></body></html>", youtubeId, Integer.valueOf(intValue)), "text/html", "UTF-8", "https://youtube.com");
                return;
            }
            dz3Var.loadUrl(hz3Var.D1, hashMap);
        } catch (Exception e2) {
            ug4.g(e2, true);
        }
    }

    @Override
    public final boolean b() {
        hz3 hz3Var = this.b;
        vzf vzfVar = hz3Var.l1;
        boolean z = vzfVar.a0;
        if (z) {
            if (z) {
                vzfVar.a0 = false;
                vzfVar.m();
                vzfVar.l(false);
            }
            return false;
        }
        try {
            hz3Var.r1.getWindow().clearFlags(128);
            return true;
        } catch (Exception e) {
            ug4.g(e, true);
            return true;
        }
    }
}
